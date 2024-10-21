package com.runemate.dailywoes.aiobot.Bank;

import com.runemate.dailywoes.aiobot.Data.Items;
import com.runemate.dailywoes.Bot;
import com.runemate.dailywoes.aiobot.Utility.DoNothing;
import com.runemate.dailywoes.aiobot.Utils.BankUtils;
import com.runemate.game.api.hybrid.input.direct.DirectInput;
import com.runemate.game.api.hybrid.input.direct.MenuAction;
import com.runemate.game.api.hybrid.local.hud.interfaces.*;
import com.runemate.game.api.script.framework.tree.BranchTask;
import com.runemate.game.api.script.framework.tree.TreeTask;
import lombok.AllArgsConstructor;
import lombok.extern.log4j.Log4j2;

import java.util.regex.Pattern;

import static com.runemate.dailywoes.aiobot.Utils.BankUtils.checkIfRunePouchIsFull;
import static com.runemate.dailywoes.aiobot.Utils.Utils.*;

@Log4j2
@AllArgsConstructor
public class IsBankOpen extends BranchTask {
    private final Bot bot;
    private final String item;
    private final int qty;

    @Override
    public boolean validate() {
        return Bank.isOpen();
    }

    @Override
    public TreeTask successTask() {
        log.info("Bank is open");
        if(bot.getBankVariables().isDeposit()) return new DepositItems(bot);
        log.info("Looking for: " + item);
        log.info("Check if item is rune: " + BankUtils.checkIfItemIsRune(bot, item));
        if(!BankUtils.checkIfItemIsRune(bot, item)) return new WithdrawItems(bot, item, qty);
        if(bot.getConfig().RUNE_POUCH == null) return new WithdrawItems(bot, item, qty);
        InterfaceComponent runepouch_interface = Interfaces.newQuery().containers(15).actions(Pattern.compile("Deposit runes")).results().first();
        if(checkIfRunePouchIsFull(bot)){
            log.info("Rune pouch is full, close it");
            if(runepouch_interface != null && runepouch_interface.isVisible()){
                DirectInput.send(MenuAction.builder().identifier(1).param0(-1).param1(983062).opcode(57).build());
                delay(1500, 2000);
            }
            return new WithdrawItems(bot, item, qty);
        }
        if(runepouch_interface != null && runepouch_interface.isVisible()){
            return new WithdrawItems(bot, item, qty);
        }else{
            SpriteItem runepouch = Inventory.getItems(Items.valueOf(bot.getConfig().RUNE_POUCH).getFullName()).first();
            if(runepouch == null) return new DoNothing();
            runepouch.interact(Pattern.compile("Configure"));
            delay(500, 750);
            runepouch_interface.interact(Pattern.compile("Deposit runes"));
            return new DoNothing();
        }
    }

    @Override
    public TreeTask failureTask() {
        log.info("Bank is NOT open");
        return new OpenBank(bot);
    }
}
