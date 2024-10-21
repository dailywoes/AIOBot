package com.runemate.dailywoes.aiobot.Slayer;

import com.runemate.dailywoes.aiobot.BotStates.SlayerStates.SlayerStates;
import com.runemate.dailywoes.Bot;
import com.runemate.dailywoes.aiobot.Utils.SlayerUtils;
import com.runemate.dailywoes.aiobot.Pathing.Pathing;
import com.runemate.dailywoes.aiobot.Combat.Combat;

import com.runemate.dailywoes.aiobot.Bank.Banking;
import com.runemate.dailywoes.aiobot.Data.Banks;
import com.runemate.dailywoes.aiobot.Utility.*;
import com.runemate.game.api.script.framework.tree.*;
import lombok.extern.log4j.Log4j2;

@Log4j2
public class Slayer extends BranchTask {

    private final Bot bot;

    public Slayer(Bot bot){
        this.bot = bot;
        //TODO should go elsewhere
        bot.getGeneralVariables().setBankParameters(Banks.getBankParameters(bot, Banks.valueOf(bot.getConfig().BANK)));
    }

    @Override
    public boolean validate() {
        return true;
    }

    @Override
    public TreeTask successTask() {
        if(bot.getSlayerVariables().isArrived() && bot.getSlayerVariables().getState() == SlayerStates.PATHING){
            return new handlePathingState(bot);
        }
        return switch(bot.getSlayerVariables().getState()){
            case BANKING                    -> new Banking(bot);
            case TELEPORT                   -> handleTeleportState();
            case PATHING                    -> new Pathing(bot);
            case PATHING_SETUP              -> handlePathingSetupState();
            case SLAYING_SETUP              -> new GetSlayerInfo(bot);
            case SLAYING                    -> new Combat(bot);
            case COMPLETED                  -> handleCompleted();
            case GET_TASK                   -> new GetSlayerTask(bot);
            case SKIP_TASK                  -> new SkipSlayerTask(bot);
        };
    }

    @Override
    public TreeTask failureTask() {
        return null;
    }
    public handleTeleportState handleTeleportState(){
        return new handleTeleportState(bot);
    }
    public handlePathingSetupState handlePathingSetupState(){
        return new handlePathingSetupState(bot);
    }
    public DoNothing handleCompleted(){
        SlayerUtils.deactivateSlayerListeners(bot);
        bot.getSlayerVariables().setState(SlayerStates.SLAYING_SETUP);
        return new DoNothing();
    }
}
