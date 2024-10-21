package com.runemate.dailywoes.aiobot.Combat;

import com.runemate.dailywoes.aiobot.Data.SlayerMonsters;
import com.runemate.dailywoes.Bot;
import com.runemate.dailywoes.aiobot.Utils.CombatUtils;
import com.runemate.dailywoes.aiobot.Utils.SlayerUtils;
import com.runemate.game.api.script.framework.tree.LeafTask;
import com.runemate.game.api.hybrid.entities.Player;
import com.runemate.game.api.hybrid.location.Area;
import com.runemate.game.api.hybrid.entities.Npc;
import com.runemate.game.api.hybrid.region.Npcs;
import lombok.AllArgsConstructor;
import lombok.extern.log4j.Log4j2;

@Log4j2
@AllArgsConstructor
public class AttackNearest extends LeafTask {
    private final Bot bot;
    private final Player player;

    @Override
    public void execute() {
        Npc cTarget = bot.getCombatVariables().getTarget();
        if ((cTarget != null) && (cTarget.isValid())) {
            CombatUtils.attackingFlow(bot, player, cTarget);
        }

        if(player == null) return;
        Area attackRadius = player.getArea().grow(10, 10);
        SlayerMonsters sm = SlayerMonsters.valueOf(bot.getSlayerVariables().getTaskParameters()[bot.getSlayerVariables().getMonsterIndex()]);
        cTarget = Npcs.newQuery().names(sm.getFullName(bot.getSlayerVariables().getTaskParameters()[bot.getSlayerVariables().getLocationIndex()])).within(attackRadius).reachable().targeting(null, player).results().nearest();
        if (cTarget != null) {
            CombatUtils.attackingFlow(bot, player, cTarget);
        } else {
            if (SlayerUtils.checkIfWeAreAtDestination(bot)) {
                SlayerUtils.resetTaskPosition(bot);
            } else {
                log.info("We're nowhere near the task location.");
                SlayerUtils.bankTask(bot);
            }
        }
    }
}
