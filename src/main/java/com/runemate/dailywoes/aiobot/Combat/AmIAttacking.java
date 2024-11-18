package com.runemate.dailywoes.aiobot.Combat;

import com.runemate.dailywoes.Bot;
import com.runemate.dailywoes.aiobot.Utility.DoNothing;
import com.runemate.game.api.script.framework.tree.BranchTask;
import com.runemate.game.api.script.framework.tree.TreeTask;
import com.runemate.game.api.hybrid.entities.Player;
import com.runemate.game.api.hybrid.entities.Npc;
import lombok.AllArgsConstructor;
import lombok.extern.log4j.Log4j2;

import static com.runemate.dailywoes.aiobot.Utils.Utils.activateConsumablesListener;

@Log4j2
@AllArgsConstructor
public class AmIAttacking extends BranchTask {
    private final Bot bot;
    private final Player player;

    @Override
    public boolean validate() {
        return player != null && player.getTarget() instanceof Npc;
    }

    @Override
    public TreeTask successTask() {
        log.debug("Player is currently attacking a target");
        return new DoNothing();
    }

    @Override
    public TreeTask failureTask() {
        log.debug("Player is not attacking any target");
        return new IsThereTarget(bot, player);
    }
}

