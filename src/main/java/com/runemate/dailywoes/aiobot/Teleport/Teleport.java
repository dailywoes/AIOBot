package com.runemate.dailywoes.aiobot.Teleport;

import com.runemate.dailywoes.aiobot.BotStates.SlayerStates.SlayerStates;
import com.runemate.dailywoes.Bot;
import com.runemate.dailywoes.aiobot.Utility.DoNothing;
import com.runemate.dailywoes.aiobot.Data.TeleportLocations;
import com.runemate.game.api.hybrid.entities.Player;
import com.runemate.game.api.hybrid.region.Players;
import com.runemate.game.api.script.framework.tree.BranchTask;
import com.runemate.game.api.script.framework.tree.TreeTask;
import lombok.extern.log4j.Log4j2;

@Log4j2
public class Teleport extends BranchTask {
    private final TeleportLocations teleport;
    private final Bot bot;
    private final Player player;
    private final boolean step;


    public Teleport(Bot bot, TeleportLocations teleport, boolean step) {
        this.player = Players.getLocal();
        this.teleport = teleport;
        this.step = step;
        this.bot = bot;
    }

    @Override
    public boolean validate() {
        log.info("Input is " + teleport);
        if (player != null) {
            if (teleport != TeleportLocations.POH) {
                return teleport.getTeleportArea().contains(player.getServerPosition());
            }
        }
        return false;
    }

    @Override
    public TreeTask successTask() {
        log.info("Teleport is: " + teleport);
        log.info("We are at the teleport area.");
        if (player != null) {
            bot.getSlayerVariables().setState(SlayerStates.PATHING_SETUP);
            return new DoNothing();
        } else {
            return null;
        }
    }

    @Override
    public TreeTask failureTask() {
        log.info("We are NOT at the teleport area.");
        return new IsTeleportObjectMenuOpen(bot, teleport, step);
    }

    public TeleportLocations getTeleport() {
        return teleport;
    }
}