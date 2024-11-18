package com.runemate.dailywoes.aiobot.Combat;

import com.runemate.dailywoes.aiobot.Data.Monster;
import com.runemate.dailywoes.aiobot.Data.SlayerMonsters;
import com.runemate.dailywoes.Bot;
import com.runemate.dailywoes.aiobot.Data.Bosses;
import com.runemate.dailywoes.aiobot.Utils.CombatUtils;
import com.runemate.game.api.hybrid.entities.definitions.NpcDefinition;

import com.runemate.game.api.hybrid.region.Npcs;
import com.runemate.game.api.hybrid.region.Players;
import com.runemate.game.api.script.framework.tree.BranchTask;
import com.runemate.game.api.script.framework.tree.TreeTask;
import com.runemate.game.api.hybrid.entities.Player;
import com.runemate.game.api.hybrid.entities.Actor;
import com.runemate.game.api.hybrid.local.Varbits;
import com.runemate.game.api.hybrid.local.Varbit;
import com.runemate.game.api.hybrid.entities.Npc;
import lombok.extern.log4j.Log4j2;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import static com.runemate.dailywoes.aiobot.Utils.Utils.activateConsumablesListener;

@Log4j2
public class AmITargeted extends BranchTask {
    private final Bot bot;
    private final Player player;
    private Monster monster;

    public AmITargeted(Bot bot, Player player) {
        this.player = player;
        this.bot = bot;
    }

    @Override
    public boolean validate() {
        List<Monster> monsters = CombatUtils.getAvailableMonstersTargetingPlayer(bot, player);
        log.info("Monsters targeting me size is: {}", monsters.size());
        for (Monster m : monsters) {
            log.info("Checking which monster is attacking me");
            if (m.isLOS()) {
                log.info("Monster does have line of sight");
                boolean flag;
                if (bot.getSlayerVariables().isBossTask()) {
                    flag = Objects.equals(m.getMonster().getFullName(), Bosses.valueOf(bot.getSlayerVariables().getTask().getMonster()).getName());
                } else {
                    flag = Objects.equals(m.getMonster().getFullName(), SlayerMonsters.valueOf(bot.getSlayerVariables().getTask().getMonster()).getFullName(bot.getSlayerVariables().getTask().getLocation()));
                }
                if (flag) {
                    this.monster = m;
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public TreeTask successTask() {
        log.info("I am being targeted.");
        return new AmITargetingAttacker(bot, player, monster);
    }

    @Override
    public TreeTask failureTask() {
        log.info("I am not being targeted.");
        return new IsThereTarget(bot, player);
    }
}