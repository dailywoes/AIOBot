package com.runemate.dailywoes.aiobot.Utility;

import com.runemate.dailywoes.aiobot.BotStates.SlayerStates.SlayerStates;
import com.runemate.dailywoes.Bot;
import com.runemate.game.api.script.framework.tree.LeafTask;
import lombok.extern.log4j.Log4j2;

@Log4j2
public class handlePathingTeleportState extends LeafTask {
    private final Bot bot;

    public handlePathingTeleportState(Bot bot){
        this.bot = bot;
    }

    @Override
    public void execute() {
        log.info("Arrived at teleport Object");
        bot.getSlayerVariables().setArrived(false);
        switch(bot.getGeneralVariables().getState()){
            case SLAYING -> {
                bot.getSlayerVariables().setState(SlayerStates.TELEPORT);
            }
//            case FISHING -> {
//                Fishing.setArrived(false);
//                Fishing.setState(FishingStates.TELEPORT);
//            }
        }
    }
}
