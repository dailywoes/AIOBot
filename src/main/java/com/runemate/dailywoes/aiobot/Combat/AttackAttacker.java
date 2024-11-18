package com.runemate.dailywoes.aiobot.Combat;

import com.runemate.dailywoes.Bot;
import com.runemate.dailywoes.aiobot.Data.Monster;
import com.runemate.dailywoes.aiobot.Utils.CombatUtils;
import com.runemate.game.api.script.framework.tree.LeafTask;
import com.runemate.game.api.hybrid.entities.Player;
import com.runemate.game.api.hybrid.entities.Npc;
import lombok.AllArgsConstructor;
import lombok.extern.log4j.Log4j2;

import static com.runemate.dailywoes.aiobot.Utils.CombatUtils.attackingFlow;

@Log4j2
@AllArgsConstructor
public class AttackAttacker extends LeafTask {
    private final Bot bot;
    private final Player player;
    private final Monster monster;

    @Override
    public void execute() {
        if (player != null) {
            log.info("Attacking attacker: {}", monster);
            try{
                CombatUtils.attackingFlow(bot, player, monster);
            } catch (NullPointerException ignored) {}
        }
    }
}




