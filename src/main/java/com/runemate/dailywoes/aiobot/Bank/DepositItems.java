package com.runemate.dailywoes.aiobot.Bank;

import com.runemate.dailywoes.Bot;
import com.runemate.game.api.hybrid.local.hud.interfaces.Bank;
import com.runemate.game.api.script.framework.tree.LeafTask;
import lombok.AllArgsConstructor;
import lombok.extern.log4j.Log4j2;

import java.util.ArrayList;

@Log4j2
@AllArgsConstructor
public class DepositItems extends LeafTask {
    private final Bot bot;

    @Override
    public void execute() {
        log.info("Depositing items");
        ArrayList<String> important = new ArrayList<>();
        //important.addAll(Banking.getEquipment());
        //important.addAll(Banking.getTeleportItems());
        //important.addAll(Banking.getAdditionalItems());
        Bank.depositAllExcept(important.toArray(new String[0]));
        bot.getBankVariables().setDeposit(false);
    }
}
