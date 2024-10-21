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
        if (player != null) {
            Npc pTarget = (Npc) player.getTarget();
            return pTarget != null;
        }
        return false;
    }

    @Override
    public TreeTask successTask() {
        log.info("I am attacking.");
        activateConsumablesListener(bot);
        //activatePrayerListener(bot);
        return new DoNothing();
    }

    @Override
    public TreeTask failureTask() {
        log.info("I am not attacking.");
        return new IsThereTarget(bot, player);
    }
}

