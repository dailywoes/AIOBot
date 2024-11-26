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
        log.info("Withdrawing {}", item.getName());

        if(BankUtils.checkIfItemIsTools(bot, true, item)) return;
        if(BankUtils.checkIfItemIsAmmunition(bot, item)) return;
        if(BankUtils.checkIfItemIsFood(bot, item, qty)) return;
        if(BankUtils.checkIfItemIsCoins(bot, item)) return;

        if (Bank.contains(item.getName())) {
            if (item.getName().contains("teleport")) {
                BankUtils.withdraw(bot, item.getName(), 10);
            } else if (item.getName().equals("Cannonball")) {
                BankUtils.withdraw(bot, item.getName(), 1000);
            } else {
                BankUtils.withdraw(bot, item.getName(), qty);
            }
        }
        else if (item.getName().contains("(") || item.getName().contains(")")) {
            if (item.hasVariants()) {
                BankUtils.withdrawItemWithVersions(bot, item, qty);
            } else {
                log.info("case 1");
                BankUtils.outOfItem(bot, item.getName());
            }
        }
        else if (item.hasVariants()) {
            BankUtils.withdrawItemWithVersions(bot, item, qty);
        } else {
            log.info("case 2");
            BankUtils.outOfItem(bot, item.getName());
        }
        Execution.delay(50, 150);
    }
}