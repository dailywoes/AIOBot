package com.runemate.dailywoes.aiobot.Bank;

import com.runemate.dailywoes.Bot;
import com.runemate.dailywoes.aiobot.Data.GameData.ItemsData;
import com.runemate.dailywoes.aiobot.Utils.BankUtils;

import com.runemate.game.api.hybrid.local.hud.interfaces.Bank;
import com.runemate.game.api.script.framework.tree.LeafTask;
import com.runemate.game.api.script.Execution;
import lombok.AllArgsConstructor;
import lombok.extern.log4j.Log4j2;

@Log4j2
@AllArgsConstructor
public class WithdrawItems extends LeafTask {
    private final Bot bot;
    private final ItemsData.Item item;
    private final int qty;


    @Override
    public void execute() {
        log.info("Withdrawing " + item.getFullName());

        if(BankUtils.checkIfItemIsTools(bot, true, item)) return;
        if(BankUtils.checkIfItemIsAmmunition(bot, item)) return;
        if(BankUtils.checkIfItemIsFood(bot, item, qty)) return;
        if(BankUtils.checkIfItemIsCoins(bot, item)) return;

        if (Bank.contains(item.getFullName())) {
            if (item.getFullName().contains("teleport")) {
                BankUtils.withdraw(bot, item.getFullName(), 10);
            } else if (item.getFullName().equals("Cannonball")) {
                BankUtils.withdraw(bot, item.getFullName(), 1000);
            } else {
                BankUtils.withdraw(bot, item.getFullName(), qty);
            }
        }
        else if (item.getFullName().contains("(") || item.getFullName().contains(")")) {
            if (item.hasVersions()) {
                withdrawItemWithVersions(item);
            } else {
                log.info("case 1");
                BankUtils.outOfItem(bot, item.getFullName());
            }
        }
        else if (item.hasVersions()) {
            withdrawItemWithVersions(item);
        } else {
            log.info("case 2");
            BankUtils.outOfItem(bot, item.getFullName());
        }
        Execution.delay(50, 150);
    }

    public void withdrawItemWithVersions(ItemsData.Item item){
        boolean exists = false;
        for (String i : item.getVersionNames()) {
            log.info("Looking for: " + i);
            if (Bank.contains(i)) {
                if(BankUtils.withdraw(bot, i, qty)) return;
            }
        }
        if (!exists) {
            BankUtils.outOfItem(bot, item.getFullName());
        }
    }
}