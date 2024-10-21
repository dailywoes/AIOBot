package com.runemate.dailywoes.aiobot.Combat;

import com.runemate.dailywoes.Bot;
import com.runemate.dailywoes.aiobot.Utility.DoNothing;
import com.runemate.game.api.hybrid.entities.Player;
import com.runemate.game.api.script.framework.tree.BranchTask;
import com.runemate.game.api.script.framework.tree.TreeTask;
import lombok.extern.log4j.Log4j2;

@Log4j2
public class IsThereStartingAction extends BranchTask {
    private final Bot bot;
    private final Player player;

    private String obstacle;

    public IsThereStartingAction(Bot bot, Player player){
        this.player = player;
        this.bot = bot;
    }
    @Override
    public boolean validate() {
        obstacle = bot.getSlayerVariables().getBoss().startingAction(bot);
        return !java.util.Objects.equals(obstacle, null);
    }

    @Override
    public TreeTask successTask() {
        return new StartFight(bot, player, obstacle);
    }

    @Override
    public TreeTask failureTask() {
        log.info("This shouldn't fire.");
        return new DoNothing();
    }
}

