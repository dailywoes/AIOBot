package com.runemate.dailywoes.aiobot.Combat;

import com.runemate.dailywoes.Bot;
import com.runemate.dailywoes.aiobot.Data.Monster;
import com.runemate.dailywoes.aiobot.Utils.CombatUtils;
import com.runemate.game.api.script.framework.tree.BranchTask;
import com.runemate.game.api.script.framework.tree.TreeTask;
import com.runemate.game.api.hybrid.entities.Player;
import com.runemate.game.api.hybrid.local.Varbits;
import com.runemate.game.api.hybrid.local.Varbit;
import lombok.AllArgsConstructor;
import lombok.extern.log4j.Log4j2;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Log4j2
@AllArgsConstructor
public class IsThereNewTarget extends BranchTask {
    private final Bot bot;
    private final Player player;

    @Override
    public boolean validate() {
        List<Monster> monsters = CombatUtils.getAvailableMonsters(bot);

        if (monsters.isEmpty()) return false;
        if (isInvalidBossTask()) return false;
        if (bot.getCombatVariables().isPriorityOverride()) return true;

        return hasValidTarget();
    }

    private boolean isInvalidBossTask() {
        Varbit multi = Varbits.load(CombatUtils.MULTI_COMBAT_VARBIT);
        return bot.getSlayerVariables().isBossTask() && multi == null;
    }

    private boolean hasValidTarget() {
        if(Objects.equals(bot.getSlayerVariables().getBoss().getKey(), "TZKAL_ZUK")){
            return CombatUtils.attackPriority(bot, player, true, true) ||
                    CombatUtils.attackPriority(bot, player, false, true) ||
                    CombatUtils.attackPriority(bot, player, true, false) ||
                    CombatUtils.attackPriority(bot, player, false, false);
        }else{
            return CombatUtils.attackPriority(bot, player, false, false);
        }
    }

    @Override
    public TreeTask successTask() {
        log.info("New target.");
        bot.getCombatVariables().setPrefight(false);
        return new AttackTarget(bot, player);
    }

    @Override
    public TreeTask failureTask() {
        log.info("No new target.");
        return new AmIAttacking(bot, player);
    }
}
