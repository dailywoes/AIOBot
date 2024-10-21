package com.runemate.dailywoes.aiobot.Pathing;

import com.runemate.dailywoes.aiobot.BotStates.PathingStates.PathingStates;
import com.runemate.dailywoes.Bot;
import com.runemate.dailywoes.aiobot.Utility.DoNothing;
import com.runemate.dailywoes.aiobot.Utils.EquipmentUtils;
import com.runemate.dailywoes.aiobot.Utils.SlayerUtils;
import com.runemate.game.api.hybrid.entities.Player;
import com.runemate.game.api.hybrid.region.Players;
import com.runemate.game.api.script.framework.tree.BranchTask;
import com.runemate.game.api.script.framework.tree.TreeTask;

public class Pathing extends BranchTask {
    private final Bot bot;
    private final Player player;


    public Pathing(Bot bot) {
        bot.getCombatVariables().setDICounter(0);
        this.bot = bot;
        if (bot.getGeneralVariables().getPathingState() == PathingStates.SLAY) {
            SlayerUtils.setStyle(bot);
            EquipmentUtils.doWeNeedToChangeEquipment(bot, false);
        }
        player = Players.getLocal();
    }

    @Override
    public boolean validate() {
        return player != null;
    }

    @Override
    public TreeTask successTask() {
        return new HaveObstacles(bot, player);
    }

    @Override
    public TreeTask failureTask() {
        return new DoNothing();
    }
}