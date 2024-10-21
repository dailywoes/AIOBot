package com.runemate.dailywoes.aiobot.Pathing;

import com.runemate.dailywoes.Bot;
import com.runemate.game.api.hybrid.entities.Player;
import com.runemate.game.api.script.framework.tree.BranchTask;
import com.runemate.game.api.script.framework.tree.TreeTask;
import lombok.AllArgsConstructor;
import lombok.extern.log4j.Log4j2;

@Log4j2
@AllArgsConstructor
public class HaveObstacles extends BranchTask {
    private final Bot bot;
    private final Player player;


    @Override
    public boolean validate() {
        return bot.getPathingVariables().getObstacles().size() > 0;
    }

    @Override
    public TreeTask successTask() {
        log.info("There are obstacles to destination");
        log.info("Obstacles are " + String.join(",", bot.getPathingVariables().getObstacles()));
        return new IsRegionObstacle(bot, player);
    }

    @Override
    public TreeTask failureTask() {
        log.info("No obstacles to destination");
        return new IsRegionDestination(bot, player);
    }
}