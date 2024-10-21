package com.runemate.dailywoes.aiobot.Teleport;

import com.runemate.dailywoes.aiobot.BotStates.PathingStates.PathingStates;
import com.runemate.dailywoes.aiobot.BotStates.SlayerStates.SlayerStates;
import com.runemate.dailywoes.Bot;
import com.runemate.dailywoes.aiobot.Utility.DoNothing;

import com.runemate.dailywoes.aiobot.Data.TeleportLocations;
import com.runemate.dailywoes.aiobot.Data.TeleportObjects;
import com.runemate.game.api.hybrid.entities.Player;
import com.runemate.game.api.hybrid.util.calculations.Distance;
import com.runemate.game.api.script.framework.tree.BranchTask;
import com.runemate.game.api.script.framework.tree.TreeTask;
import com.runemate.game.api.hybrid.region.Players;
import com.runemate.game.api.hybrid.location.Area;
import lombok.extern.log4j.Log4j2;

import static com.runemate.dailywoes.aiobot.Utils.Utils.createNewArea;

@Log4j2
public class IsTeleportObjectRegion extends BranchTask {

    private final TeleportLocations teleport;
    private final Bot bot;

    public IsTeleportObjectRegion(Bot bot, TeleportLocations teleport) {
        this.teleport = teleport;
        this.bot = bot;
    }

    @Override
    public boolean validate() {
        Player player = Players.getLocal();
        String[] coords = TeleportObjects.valueOf(teleport.getTeleportObject(bot)).getParameters()[0].split(", ");
        Area objectLocation = createNewArea(coords, 5);
        return (Distance.between(objectLocation, player) < 200);
    }

    @Override
    public TreeTask successTask() {
        log.info("We are in the teleport object region.");
        bot.getGeneralVariables().setTeleportParameters(TeleportObjects.valueOf(teleport.getTeleportObject(bot)).getParameters());
        switch (bot.getGeneralVariables().getPathingState()) {
            case DONE -> {
                bot.getGeneralVariables().setPathingState(PathingStates.TELEPORT_DONE);
                bot.getSlayerVariables().setState(SlayerStates.PATHING_SETUP);
                bot.getGeneralVariables().setRetry(0);
            }
            case BANK -> {
                bot.getGeneralVariables().setPathingState(PathingStates.TELEPORT_BANK);
                bot.getSlayerVariables().setState(SlayerStates.PATHING_SETUP);
                bot.getGeneralVariables().setRetry(0);
            }
            case SLAY -> {
                bot.getGeneralVariables().setPathingState(PathingStates.TELEPORT_SLAY);
                bot.getSlayerVariables().setState(SlayerStates.PATHING_SETUP);
                bot.getGeneralVariables().setRetry(0);
            }
        }
        return new DoNothing();
    }

    @Override
    public TreeTask failureTask() {
        log.info("We are not the teleport object region.");
        return new Teleport(bot, TeleportLocations.valueOf("VARROCK"), true);
    }
}