package com.runemate.dailywoes.aiobot.Combat;

import com.runemate.dailywoes.Bot;
import com.runemate.dailywoes.aiobot.Utils.PathingUtils;
import com.runemate.game.api.hybrid.location.Coordinate;
import com.runemate.game.api.script.framework.tree.BranchTask;
import com.runemate.game.api.script.framework.tree.TreeTask;
import com.runemate.game.api.hybrid.entities.Player;
import lombok.AllArgsConstructor;
import lombok.extern.log4j.Log4j2;

@Log4j2
@AllArgsConstructor
public class IsThereAvoidableAttack extends BranchTask {
    private final Bot bot;
    private final Player player;

    @Override
    public boolean validate() {
        Coordinate playerPosition = player.getServerPosition();
        if (playerPosition == null) return false;
        return isPositionDangerous(playerPosition);
    }

    @Override
    public TreeTask successTask() {
        log.info("There is a dodge-able attack.");
        updateEventDestination();
        return new DodgeAttack(bot, player);
    }

    @Override
    public TreeTask failureTask() {
        log.info("There is no dodge-able attack.");
        return new IsThereCombatEvent(bot, player);
    }

    private boolean isPositionDangerous(Coordinate position) {
        try {
            return PathingUtils.checkCoordinateForDanger(bot, position);
        } catch (IndexOutOfBoundsException e) {
            log.debug("Error checking coordinate danger: {}", e.getMessage());
            return false;
        }
    }

    private void updateEventDestination() {
        Coordinate safeCoordinate = PathingUtils.nearestSafeCoordinateAroundDestination(
                bot,
                bot.getCombatVariables().getPPos()
        );
        bot.getCombatVariables().setEventDestination(safeCoordinate);
    }
}
