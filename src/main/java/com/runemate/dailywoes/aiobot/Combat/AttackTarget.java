package com.runemate.dailywoes.aiobot.Combat;

import com.runemate.dailywoes.Bot;
import com.runemate.dailywoes.aiobot.Utils.CombatUtils;
import com.runemate.game.api.script.framework.tree.LeafTask;
import com.runemate.game.api.hybrid.entities.Player;
import lombok.AllArgsConstructor;
import lombok.extern.log4j.Log4j2;

@Log4j2
@AllArgsConstructor
public class AttackTarget extends LeafTask {
    private final Bot bot;
    private final Player player;


    @Override
    public void execute() {
        log.info("Attacking target.");
        CombatUtils.attackingFlow(bot, player, bot.getCombatVariables().getTarget());
    }
}
