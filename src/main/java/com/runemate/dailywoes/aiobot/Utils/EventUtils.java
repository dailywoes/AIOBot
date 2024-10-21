package com.runemate.dailywoes.aiobot.Utils;

import com.runemate.dailywoes.Bot;
import com.runemate.game.api.hybrid.entities.Player;
import com.runemate.game.api.hybrid.location.Coordinate;
import com.runemate.game.api.hybrid.util.calculations.Distance;

import java.util.Objects;

import static com.runemate.dailywoes.aiobot.Utils.PathingUtils.adjustDestination;
import static com.runemate.dailywoes.aiobot.Utils.PathingUtils.isDestinationValid;

public class EventUtils {

    public static void setType1Event(Bot bot, Player player, Coordinate pos, int xOffset, int yOffset, int zOffset, boolean eventToggle, Runnable additional) {
        Coordinate eventPos = new Coordinate(pos.getX() + xOffset, pos.getY() + yOffset, pos.getPlane() + zOffset);
        prepEventDestination(bot, eventPos);
        if (!Objects.equals(player.getServerPosition(), bot.getCombatVariables().getEventDestination())) {
            prepEventConditions(bot, 1, eventToggle);
        } else {
            bot.getCombatVariables().setCombatEventToggle(false);
            bot.getCombatVariables().setCombatEvent(false);
            additional.run();
        }
    }

    public static void setType1EventVorkathSpecialCase(Bot bot, Player player, Coordinate pos, int xOffset, int yOffset, int zOffset, boolean eventToggle, Runnable additional) {
        Coordinate eventPos = new Coordinate(pos.getX() + xOffset, pos.getY() + yOffset, pos.getPlane() + zOffset);
        prepEventDestination(bot, eventPos);
        if (Distance.between(player.getServerPosition(), eventPos) > 3) {
            prepEventConditions(bot, 1, false);
        } else {
            additional.run();
        }
    }

    public static void prepEventDestination(Bot bot, Coordinate eventPos) {
        bot.getCombatVariables().setEventDestination(eventPos);
        if (!isDestinationValid(bot)) {
            adjustDestination(bot);
        }
    }

    public static void prepEventConditions(Bot bot, int type, boolean toggle) {
        bot.getCombatVariables().setCombatEventToggle(toggle);
        bot.getCombatVariables().setCombatEventCase(type);
        bot.getCombatVariables().setCombatEvent(true);
    }


}
