package com.runemate.dailywoes.aiobot.Combat;

import com.runemate.dailywoes.aiobot.Data.Monster;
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

import java.util.List;
import java.util.Objects;

@Log4j2
@AllArgsConstructor
public class AttackNearest extends LeafTask {
    private final Bot bot;
    private final Player player;

    @Override
    public void execute() {
        Monster monster;

        List<Monster> monsters = CombatUtils.getAvailableMonstersTargetingNobody(bot);
        monsters = CombatUtils.getNearbySlayerMonsters(bot, monsters);
        monsters = CombatUtils.getReachableMonsters(bot, monsters);
        monster = CombatUtils.findNearestMonster(player, monsters);

        if (monster != null) {
            CombatUtils.attackingFlow(bot, player, monster);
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
