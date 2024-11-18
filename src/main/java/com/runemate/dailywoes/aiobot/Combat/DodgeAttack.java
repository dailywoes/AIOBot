package com.runemate.dailywoes.aiobot.Combat;

import com.runemate.dailywoes.Bot;
import com.runemate.dailywoes.aiobot.Utils.PathingUtils;
import com.runemate.game.api.hybrid.location.Coordinate;
import com.runemate.game.api.script.framework.tree.LeafTask;
import com.runemate.game.api.hybrid.entities.Player;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.log4j.Log4j2;

import java.util.Objects;

import static com.runemate.dailywoes.aiobot.Utils.Utils.delay;

@Getter
@Setter
@Log4j2
@AllArgsConstructor
public class DodgeAttack extends LeafTask {
    private final Bot bot;
    private final Player player;

    @Override
    public void execute() {
        handleDodge();
    }

    private void handleDodge() {
        Coordinate currentPosition = bot.getCombatVariables().getPPos();
        Coordinate destination = bot.getCombatVariables().getEventDestination();

        if (currentPosition.equals(destination)) return;

        PathingUtils.generateAndWalkPath(bot, currentPosition, destination, false, false);
        handleDelayedAOE();
    }

    private void handleDelayedAOE() {
        if (!bot.getCombatVariables().isDelayedAOE()) {
            return;
        }

        delay(1200, 1200);
        bot.getCombatVariables().setDelayedAOE(false);
    }
}
