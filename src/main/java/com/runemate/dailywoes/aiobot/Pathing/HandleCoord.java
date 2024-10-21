package com.runemate.dailywoes.aiobot.Pathing;

import com.runemate.dailywoes.Bot;
import com.runemate.game.api.script.framework.tree.LeafTask;
import lombok.AllArgsConstructor;

@AllArgsConstructor
public class HandleCoord extends LeafTask {
    private final Bot bot;

    @Override
    public void execute() {
        bot.getPathingVariables().removeObstacle();
    }
}