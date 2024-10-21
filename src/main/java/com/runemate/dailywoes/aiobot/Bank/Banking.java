package com.runemate.dailywoes.aiobot.Bank;

import com.runemate.dailywoes.Bot;
import com.runemate.game.api.hybrid.local.hud.interfaces.Inventory;
import com.runemate.game.api.script.framework.tree.BranchTask;
import com.runemate.game.api.script.framework.tree.TreeTask;
import lombok.AllArgsConstructor;
import lombok.extern.log4j.Log4j2;

@Log4j2
@AllArgsConstructor
public class Banking extends BranchTask {

    private final Bot bot;

    @Override
    public boolean validate() {
        return Inventory.isFull() && bot.getBankVariables().isDeposit();
    }

    @Override
    public TreeTask successTask() {
        log.info("We are banking");
        return new AreWeAtBank(bot, null, 0);
    }

    @Override
    public TreeTask failureTask() {
        return new HaveEquipment(bot);
    }
}
