package com.runemate.dailywoes.aiobot.Combat;

import com.runemate.dailywoes.Bot;
import com.runemate.dailywoes.aiobot.Utils.CombatUtils;
import com.runemate.game.api.script.framework.tree.BranchTask;
import com.runemate.game.api.script.framework.tree.TreeTask;
import com.runemate.game.api.hybrid.entities.Player;
import lombok.AllArgsConstructor;
import lombok.extern.log4j.Log4j2;

@Log4j2
@AllArgsConstructor
public class IsThereCombatEvent extends BranchTask {
    private final Bot bot;
    private final Player player;

    @Override
    public boolean validate() {
        CombatUtils.checkForCombatEvents(bot, player);
        return bot.getCombatVariables().isCombatEvent();
    }

    @Override
    public TreeTask successTask() {
        log.debug("Combat event detected");
        return new HandleEvent(bot);
    }

    @Override
    public TreeTask failureTask() {
        log.debug("No combat event detected");
        return new IsThereNewTarget(bot, player);
    }
}