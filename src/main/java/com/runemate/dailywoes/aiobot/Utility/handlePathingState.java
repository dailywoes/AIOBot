package com.runemate.dailywoes.aiobot.Utility;

import static com.runemate.dailywoes.aiobot.BotStates.SlayerStates.SlayerStates.*;

import com.runemate.dailywoes.aiobot.BotStates.SlayerStates.SlayerStates;
import com.runemate.dailywoes.Bot;
import com.runemate.dailywoes.aiobot.Utils.SlayerUtils;
import com.runemate.game.api.script.framework.tree.LeafTask;
import lombok.extern.log4j.Log4j2;

@Log4j2
public class handlePathingState extends LeafTask {
    private final Bot bot;

    public handlePathingState(Bot bot) {
        this.bot = bot;
    }

    @Override
    public void execute() {
        log.info("Arrived at Destination");
        bot.getSlayerVariables().setArrived(false);
        switch (bot.getGeneralVariables().getPathingState()) {
            case DONE -> {
                bot.getSlayerVariables().setState(GET_TASK);
                bot.getGeneralVariables().setRetry(0);
            }
            case BANK -> {
                bot.getSlayerVariables().setState(BANKING);
                bot.getGeneralVariables().setRetry(0);
            }
            case SLAY -> {
                SlayerUtils.startSlaying(bot);
                bot.getGeneralVariables().setRetry(0);
            }
            case TELEPORT_DONE, TELEPORT_BANK, TELEPORT_SLAY -> {
                bot.getSlayerVariables().setState(SlayerStates.TELEPORT);
                bot.getGeneralVariables().setRetry(0);
            }
        }
    }
}

