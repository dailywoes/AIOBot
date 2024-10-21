package com.runemate.dailywoes.aiobot.Combat;

import com.runemate.dailywoes.aiobot.Data.SlayerMonsters;
import com.runemate.dailywoes.Bot;
import com.runemate.game.api.script.framework.tree.BranchTask;
import com.runemate.game.api.script.framework.tree.TreeTask;
import com.runemate.game.api.hybrid.entities.Player;
import com.runemate.game.api.hybrid.region.Npcs;
import lombok.AllArgsConstructor;
import lombok.extern.log4j.Log4j2;

@Log4j2
@AllArgsConstructor
public class IsThereSuperior extends BranchTask {
    private final Bot bot;
    private final Player player;

    @Override
    public boolean validate() {
        SlayerMonsters sm = SlayerMonsters.lookupMonster();
        if (sm == null) return false;
        String superior = sm.getSuperiorName(bot.getSlayerVariables().getTaskParameters()[bot.getSlayerVariables().getLocationIndex()]);
        if (superior == null) return false;

        //log.info("Looking for " + superior);
        return Npcs.newQuery().names(superior).results().nearest() != null;
    }

    @Override
    public TreeTask successTask() {
        //log.info("Attacking superior.");
        return new AttackSuperior(bot, player);
    }

    @Override
    public TreeTask failureTask() {
        log.info("No superior.");
        return new IsThereMulti(bot, player);
    }
}
