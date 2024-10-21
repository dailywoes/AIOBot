package com.runemate.dailywoes.aiobot.Combat;

import com.runemate.dailywoes.Bot;
import com.runemate.dailywoes.aiobot.Utils.CombatUtils;
import com.runemate.game.api.script.framework.tree.BranchTask;
import com.runemate.game.api.script.framework.tree.TreeTask;
import com.runemate.game.api.hybrid.entities.Player;
import lombok.extern.log4j.Log4j2;

@Log4j2
public class IsThereCombatEvent extends BranchTask {
    private final Bot bot;
    private final Player player;

    public IsThereCombatEvent(Bot bot, Player player) {
        this.player = player;
        this.bot = bot;
    }

    @Override
    public boolean validate() {
        CombatUtils.checkForCombatEvents(bot, player);
        return bot.getCombatVariables().isCombatEvent();
    }

    @Override
    public TreeTask successTask() {
        log.info("There is a combat event.");
        return new HandleEvent(bot);
    }

    @Override
    public TreeTask failureTask() {
        log.info("There is NO combat event.");
        return new IsThereNewTarget(bot, player);
    }
}