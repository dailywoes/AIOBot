package com.runemate.dailywoes.aiobot.Pathing;


import com.runemate.dailywoes.Bot;
import com.runemate.game.api.hybrid.location.Coordinate;
import com.runemate.game.api.script.framework.tree.BranchTask;
import com.runemate.dailywoes.aiobot.Data.GameObjectsData;
import com.runemate.game.api.script.framework.tree.TreeTask;
import com.runemate.game.api.hybrid.entities.GameObject;
import com.runemate.game.api.hybrid.entities.Player;
import lombok.AllArgsConstructor;
import lombok.extern.log4j.Log4j2;

import static com.runemate.dailywoes.aiobot.Utils.Utils.createNewArea;

@Log4j2
@AllArgsConstructor
public class IsRegionDestination extends BranchTask {
    private final Bot bot;
    private final Player player;


    @Override
    public boolean validate() {
        if (bot.getPathingVariables().getDestination().length == 3) {
            return createNewArea(bot.getPathingVariables().getDestination(), 8).contains(player);
            //TODO ensure testing is fullproof
        } else if (bot.getPathingVariables().getDestinationType() == 1) {
            //Destination is instanced, check if we're within bounds of an object area
            GameObject object = com.runemate.game.api.hybrid.region.GameObjects.newQuery().names(GameObjectsData.valueOf(bot.getSlayerVariables().getTaskParameters()[bot.getSlayerVariables().getDestinationIndex()]).getFullName()).results().first();
            if (object != null) {
                Coordinate objectPos = object.getPosition();
                if (objectPos != null) {
                    return objectPos.getArea().grow(50, 50).contains(player);
                }
            }
        } else {
            return createNewArea(bot.getPathingVariables().getDestination(), 8).contains(player);
        }
        return false;
    }

    @Override
    public TreeTask successTask() {
        log.info("Player is at destination location.");
        bot.getPathingVariables().resetWebPath();
        bot.getPathingVariables().resetScenePath();
        return new DonePathing(bot);
    }

    @Override
    public TreeTask failureTask() {
        log.info("Player is NOT at destination location.");
        return new WalkToDestination(bot);
    }
}
