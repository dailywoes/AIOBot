package com.runemate.dailywoes.aiobot.Combat;

import com.runemate.dailywoes.Bot;
import com.runemate.dailywoes.aiobot.Utils.CombatUtils;
import com.runemate.game.api.script.framework.tree.LeafTask;
import com.runemate.game.api.hybrid.location.Coordinate;
import com.runemate.game.api.hybrid.entities.Player;
import com.runemate.game.api.hybrid.entities.Npc;
import com.runemate.game.api.hybrid.local.Camera;
import lombok.AllArgsConstructor;
import lombok.extern.log4j.Log4j2;

import java.util.Objects;

import static com.runemate.dailywoes.aiobot.Utils.Utils.delay;

@Log4j2
@AllArgsConstructor
public class AttackTarget extends LeafTask {
    private final Bot bot;
    private final Player player;


    @Override
    public void execute() {
        if(player == null) return;
        Npc pTarget = (Npc) player.getTarget();
        Npc cTarget = bot.getCombatVariables().getTarget();
        if(cTarget == null) return;

        if (cTarget.getLevel() == -1) {
            bot.getCombatVariables().setTarget(null);
            return;
        }

        log.info("Target is " + cTarget);
        Coordinate cPos = cTarget.getServerPosition();
        Coordinate pPos = player.getServerPosition();
        if(cPos == null || pPos == null) return;

        if (!cTarget.isVisible()) {
            Camera.turnTo(cTarget);
        }

        if ((cTarget.isValid()) || (pTarget != null && !Objects.equals(pTarget.getName(), cTarget.getName()))) {
            CombatUtils.attackingFlow(bot, player, cTarget);
            delay(150, 200);
        }
    }
}
