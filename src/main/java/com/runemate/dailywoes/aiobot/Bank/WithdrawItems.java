package com.runemate.dailywoes.aiobot.Bank;

import com.runemate.dailywoes.Bot;
import com.runemate.dailywoes.aiobot.Utils.BankUtils;

import com.runemate.dailywoes.aiobot.Data.Items;
import com.runemate.game.api.hybrid.local.hud.interfaces.Bank;
import com.runemate.game.api.script.framework.tree.LeafTask;
import com.runemate.game.api.script.Execution;
import lombok.AllArgsConstructor;
import lombok.extern.log4j.Log4j2;

import static com.runemate.dailywoes.aiobot.Utils.Utils.convertName;

@Log4j2
@AllArgsConstructor
public class WithdrawItems extends LeafTask {
    private final Bot bot;
    private final String item;
    private final int qty;


    @Override
    public void execute() {
        log.info("Withdrawing " + item);

        if (item.equals("")) {
            return;
        }

        if(BankUtils.checkIfItemIsTools(bot, true, item)) return;
        if(BankUtils.checkIfItemIsAmmunition(bot, item)) return;
        if(BankUtils.checkIfItemIsFood(bot, item, qty)) return;
        if(BankUtils.checkIfItemIsCoins(bot, item)) return;

        if (Bank.contains(item)) {
            if (item.contains("teleport")) {
                BankUtils.withdraw(bot, item, 10);
            } else if (item.equals("Cannonball")) {
                BankUtils.withdraw(bot, item, 1000);
            } else {
                BankUtils.withdraw(bot, item, qty);
            }
        }
        else if (item.contains("(") || item.contains(")")) {
            if (Items.valueOf(convertName(item)).hasVersions()) {
                withdrawItemWithVersions(item);
            } else {
                log.info("case 1");
                BankUtils.outOfItem(bot, item);
            }
        }
        else if (Items.valueOf(convertName(item)).hasVersions()) {
            withdrawItemWithVersions(convertName(item));
        } else {
            log.info("case 2");
            BankUtils.outOfItem(bot, item);
        }
        Execution.delay(50, 150);
    }

    public void withdrawItemWithVersions(String item){
        boolean exists = false;
        for (String i : Items.valueOf(item).getVersions()) {
            log.info("Looking for: " + i);
            if (Bank.contains(i)) {
                if(BankUtils.withdraw(bot, i, qty)) return;
            }
        }
        if (!exists) {
            log.info("case 3");
            BankUtils.outOfItem(bot, item);
        }
    }
}