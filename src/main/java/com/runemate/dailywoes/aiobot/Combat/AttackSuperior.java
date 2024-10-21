package com.runemate.dailywoes.aiobot.Combat;

import com.runemate.dailywoes.aiobot.Data.SlayerMonsters;
import com.runemate.dailywoes.Bot;
import com.runemate.dailywoes.aiobot.Utils.CombatUtils;
import com.runemate.game.api.script.framework.tree.LeafTask;
import com.runemate.game.api.hybrid.entities.Player;
import com.runemate.game.api.hybrid.entities.Actor;
import com.runemate.game.api.hybrid.entities.Npc;
import com.runemate.game.api.hybrid.region.Npcs;
import lombok.AllArgsConstructor;
import lombok.extern.log4j.Log4j2;

import java.util.Objects;

@Log4j2
@AllArgsConstructor
public class AttackSuperior extends LeafTask {
    private final Bot bot;
    private final Player player;


    @Override
    public void execute() {
        Actor pTarget = player.getTarget();
        log.info("Attacking superior.");
        SlayerMonsters sm = SlayerMonsters.lookupMonster();
        if (bot.getCombatVariables().isSuperior()) {
            if(sm == null) return;
            String name = sm.getSuperiorName(bot.getSlayerVariables().getTaskParameters()[bot.getSlayerVariables().getLocationIndex()]);
            Npc monster = Npcs.newQuery().names(name).targeting(null, player).results().nearest();
            if(monster == null) return;
            if(pTarget == null || !Objects.equals(pTarget.getServerPosition(), monster.getServerPosition())) CombatUtils.attackingFlow(bot, player, monster);
        } else {
            log.info("That is not my superior.");
        }
        bot.getCombatVariables().setSuperior(false);
    }
}
