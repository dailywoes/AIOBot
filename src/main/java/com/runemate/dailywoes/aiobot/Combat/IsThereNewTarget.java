package com.runemate.dailywoes.aiobot.Combat;

import com.runemate.dailywoes.Bot;
import com.runemate.dailywoes.aiobot.Data.GameData.Monster;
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

@Log4j2
@AllArgsConstructor
public class IsThereNewTarget extends BranchTask {
    private final Bot bot;
    private final Player player;


    @Override
    public boolean validate() {
        List<Monster> monsters = new ArrayList<>(bot.getCombatVariables().getMonsters().stream().filter((m) -> m != null && m.getMonster() != null && !m.getIgnore() && m.isAlive()).toList());
        Varbit multi = Varbits.load(4605);
        if(monsters.isEmpty()) return false;
        if(bot.getSlayerVariables().isBossTask() && multi == null) return false;
        if (bot.getCombatVariables().isPriorityOverride()) return true;
        if (CombatUtils.attackPriority(bot, player, true, true)) return true;
        if (CombatUtils.attackPriority(bot, player, false, true)) return true;
        if (CombatUtils.attackPriority(bot, player, true, false)) return true;
        return  CombatUtils.attackPriority(bot, player, false, false);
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
        return new IsThereSuperior(bot, player);
    }
}
