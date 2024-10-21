package com.runemate.dailywoes.aiobot.Utility;

import static com.runemate.dailywoes.aiobot.BotStates.SlayerStates.SlayerStates.BANKING;
import static com.runemate.dailywoes.aiobot.Utils.Utils.retry;

import com.runemate.dailywoes.aiobot.BotStates.PathingStates.PathingStates;
import com.runemate.dailywoes.Bot;
import com.runemate.dailywoes.aiobot.Data.TeleportLocations;
import com.runemate.dailywoes.aiobot.Teleport.Teleport;
import com.runemate.game.api.hybrid.entities.GameObject;
import com.runemate.game.api.hybrid.entities.Player;
import com.runemate.game.api.hybrid.util.calculations.Distance;
import com.runemate.game.api.script.framework.tree.BranchTask;
import com.runemate.game.api.script.framework.tree.TreeTask;
import com.runemate.game.api.hybrid.region.GameObjects;
import com.runemate.game.api.hybrid.region.Players;
import lombok.AllArgsConstructor;
import lombok.extern.log4j.Log4j2;

@Log4j2
@AllArgsConstructor
public class handleTeleportState extends BranchTask {
    private final Bot bot;

    @Override
    public boolean validate() {
        return true;
    }

    @Override
    public TreeTask successTask() {
        //If we are near a bank during banking states.
        if (bot.getGeneralVariables().getPathingState() == PathingStates.BANK) {
            GameObject bank = GameObjects.newQuery().actions("Bank").results().nearest();
            Player player = Players.getLocal();
            if (player != null && bank != null) {
                if (Distance.between(bank.getPosition(), player.getPosition()) < 10) {
                    bot.getSlayerVariables().setState(BANKING);
                    new DoNothing();
                }
            }
        }
        return switch (bot.getGeneralVariables().getPathingState()) {
            case DONE, TELEPORT_DONE ->
                    new Teleport(bot, TeleportLocations.valueOf(bot.getSlayerVariables().getMasterParameters()[0]), false);
            case BANK, TELEPORT_BANK ->
                    new Teleport(bot, TeleportLocations.valueOf(bot.getGeneralVariables().getBankParameters()[bot.getSlayerVariables().getTeleportIndex()]), false);
            case SLAY, TELEPORT_SLAY ->
                    new Teleport(bot, TeleportLocations.valueOf(bot.getSlayerVariables().getTaskParameters()[bot.getSlayerVariables().getTeleportIndex()]), false);
            default -> null;
        };
    }

    @Override
    public TreeTask failureTask() {
        log.info("Unknown teleport state.");
        retry(bot, "Unknown teleport state.");
        return new DoNothing();
    }
}
