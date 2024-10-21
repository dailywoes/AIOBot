package com.runemate.dailywoes.aiobot.Bank;

import com.runemate.dailywoes.Bot;
import com.runemate.dailywoes.aiobot.Utility.EquipItems;
import com.runemate.game.api.hybrid.local.hud.interfaces.Inventory;
import com.runemate.game.api.script.framework.tree.BranchTask;
import com.runemate.game.api.script.framework.tree.TreeTask;
import lombok.AllArgsConstructor;
import lombok.extern.log4j.Log4j2;

@Log4j2
@AllArgsConstructor
public class EquipEquipment extends BranchTask {
    private final Bot bot;
    private final String item;

    @Override
    public boolean validate() {
        log.info("Checking inventory for: " + item + ".");
        return Inventory.contains(item);
    }

    @Override
    public TreeTask successTask() {
        log.info("Inventory contains: " + item + ".");
        //This will deposit old equipment after equipping.
        bot.getBankVariables().setDeposit(true);
        return new EquipItems(bot, item);
    }

    @Override
    public TreeTask failureTask() {
        log.info("Inventory does not contain: " + item + ".");
        return new WithdrawItems(bot, item, 1);
    }
}
