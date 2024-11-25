package com.runemate.dailywoes.aiobot.Combat;

import com.runemate.dailywoes.aiobot.Data.GameData.SlayerMonsterData;
import com.runemate.dailywoes.aiobot.Data.Monster;
import com.runemate.dailywoes.Bot;
import com.runemate.dailywoes.aiobot.Utils.CombatUtils;

import com.runemate.game.api.script.framework.tree.BranchTask;
import com.runemate.game.api.script.framework.tree.TreeTask;
import com.runemate.game.api.hybrid.entities.Player;
import lombok.extern.log4j.Log4j2;

import java.util.List;
import java.util.Objects;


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
                    flag = Objects.equals(m.getMonster().getName(), bot.getSlayerVariables().getBoss().getName());
                } else {
                    flag = Objects.equals(m.getMonster().getName(), bot.getSlayerVariables().getMonster().getName());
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