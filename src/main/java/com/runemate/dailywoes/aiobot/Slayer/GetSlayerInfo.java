package com.runemate.dailywoes.aiobot.Slayer;

import com.runemate.dailywoes.aiobot.BotStates.PathingStates.PathingStates;
import com.runemate.dailywoes.aiobot.BotStates.SlayerStates.SlayerStates;
import com.runemate.dailywoes.Bot;
import com.runemate.dailywoes.aiobot.Utils.*;
import com.runemate.game.api.hybrid.local.hud.interfaces.Bank;
import com.runemate.game.api.script.framework.tree.LeafTask;
import lombok.AllArgsConstructor;
import lombok.extern.log4j.Log4j2;

@Log4j2
@AllArgsConstructor
public class GetSlayerInfo extends LeafTask {

    private final Bot bot;

    @Override
    public void execute() {
        bot.resetBankVariables();
        bot.resetCombatVariables();
        SlayerUtils.lookupTaskParameters(bot);
        if (bot.getParams()[1].equals("0")) SlayerUtils.lookupMasterParameters(bot);
        //TODO
//        if(!SlayerUtils.checkIfConsumablesAreConfigured(bot)){
//            return;
//        }
        if (!SlayerUtils.checkIfEquipmentIsConfigured(bot)) {
            return;
        }
        if (SlayerUtils.checkTask(bot) || (SlayerUtils.checkSkip(bot))) {
            BankUtils.setBankingParameters(bot);
            doneOrSkipTask();
        } else if (!SlayerUtils.checkIfWeAreAtDestination(bot)) {
            BankUtils.setBankingParameters(bot);
            setupTask();
        } else {
            log.info("We can start combat");
            SlayerUtils.startSlaying(bot);
            bot.getGeneralVariables().setPathingState(PathingStates.SLAY);
        }
    }

    public void doneOrSkipTask() {
        log.info("We need to get a new task or skip the current task");
        bot.getGeneralVariables().setPathingState(PathingStates.DONE);
        if (SlayerUtils.checkIfWeAreAtMaster(bot)) {
            log.info("We are at the slayer master");
            if ((SlayerUtils.checkSkip(bot))) {
                log.info("We are skipping this task");
                bot.getSlayerVariables().setState(SlayerStates.SKIP_TASK);
            } else {
                log.info("We are getting a new task");
                bot.getSlayerVariables().setState(SlayerStates.GET_TASK);
            }
        } else {
            log.info("We are not at the slayer master");
            bot.getSlayerVariables().setState(SlayerStates.PATHING_SETUP);
        }
    }

    public void setupTask() {
        if (
                BankUtils.checkIfWeHaveItems(bot) &&
                EquipmentUtils.checkIfWeHaveEquipment(bot, bot.getBankVariables().getEquipment())
        ) {
            log.info("We have the required items");
            if(Bank.isOpen()) Bank.close();
            bot.getSlayerVariables().setState(SlayerStates.PATHING_SETUP);
            bot.getGeneralVariables().setPathingState(PathingStates.SLAY);
        } else {
            log.info("We dont have the required items");
            SlayerUtils.bankTask(bot);
        }
    }
}
