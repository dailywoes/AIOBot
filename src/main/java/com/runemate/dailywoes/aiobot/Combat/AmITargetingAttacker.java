package com.runemate.dailywoes.aiobot.Combat;

import com.runemate.dailywoes.Bot;
import com.runemate.dailywoes.aiobot.Data.Monster;
import com.runemate.dailywoes.aiobot.Utility.DoNothing;
import com.runemate.game.api.script.framework.tree.BranchTask;
import com.runemate.game.api.script.framework.tree.TreeTask;
import com.runemate.game.api.hybrid.entities.Player;
import com.runemate.game.api.hybrid.entities.Npc;
import lombok.AllArgsConstructor;
import lombok.extern.log4j.Log4j2;

@Log4j2
@AllArgsConstructor
public class AmITargetingAttacker extends BranchTask {
    private final Bot bot;
    private final Player player;
    private final Monster monster;

    @Override
    public boolean validate() {
        if (player == null) return false;
        Npc pTarget = (Npc) player.getTarget();
        return pTarget != null && pTarget.getIndex() == monster.getIndex();
    }

    @Override
    public TreeTask successTask() {
        log.info("My target is the monster attacking me.");
        return new DoNothing();
    }

    @Override
    public TreeTask failureTask() {
        log.info("My target is not the monster attacking me.");
        return new AttackAttacker(bot, player, monster);
    }
}
