package com.runemate.dailywoes.aiobot.Pathing;

import com.runemate.dailywoes.Bot;
import com.runemate.dailywoes.aiobot.Utility.DoNothing;
import com.runemate.game.api.hybrid.entities.Player;
import com.runemate.game.api.hybrid.region.Players;
import com.runemate.game.api.script.framework.tree.BranchTask;
import com.runemate.game.api.script.framework.tree.TreeTask;
import lombok.AllArgsConstructor;
import lombok.extern.log4j.Log4j2;

@Log4j2
@AllArgsConstructor
public class Pathing extends BranchTask {
    private final Bot bot;
    private final Player player;


    public Pathing(Bot bot) {
        bot.getCombatVariables().setDICounter(0);
        player = Players.getLocal();
        this.bot = bot;
    }

    @Override
    public boolean validate() {
        return player != null;
    }

    @Override
    public TreeTask successTask() {
        return new DoWeUseRejuvenationPool(bot, player);
    }

    @Override
    public TreeTask failureTask() {
        return new DoNothing();
    }
}