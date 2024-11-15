package com.runemate.dailywoes.aiobot.Bank;

import com.runemate.dailywoes.Bot;
import com.runemate.dailywoes.aiobot.Data.GameData.ItemsData;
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
    private final ItemsData.Item item;

    @Override
    public boolean validate() {
        log.info("Checking inventory for: " + item.getFullName() + ".");
        return Inventory.contains(item.getFullName());
    }

    @Override
    public TreeTask successTask() {
        log.info("Inventory contains: " + item.getFullName() + ".");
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
