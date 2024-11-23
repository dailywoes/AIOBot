package com.runemate.dailywoes.aiobot.Combat;

import com.runemate.dailywoes.Bot;
import com.runemate.game.api.hybrid.local.Varbit;
import com.runemate.game.api.script.framework.tree.BranchTask;
import com.runemate.game.api.script.framework.tree.TreeTask;
import com.runemate.game.api.hybrid.entities.Player;
import com.runemate.game.api.hybrid.local.Varbits;
import lombok.AllArgsConstructor;
import lombok.extern.log4j.Log4j2;

import java.util.Optional;

import static com.runemate.dailywoes.aiobot.Utils.CombatUtils.MULTI_COMBAT_VALUE;
import static com.runemate.dailywoes.aiobot.Utils.CombatUtils.MULTI_COMBAT_VARBIT;

@Log4j2
@AllArgsConstructor
public class IsThereMulti extends BranchTask {
    private final Bot bot;
    private final Player player;

    @Override
    public boolean validate() {
        return Optional.ofNullable(Varbits.load(MULTI_COMBAT_VARBIT))
                .map(varbit -> varbit.getValue() == MULTI_COMBAT_VALUE)
                .orElse(false);
    }

    @Override
    public TreeTask successTask() {
        log.debug("Player is in multi-combat area");
        return new IsThereNewTarget(bot, player);
    }

    @Override
    public TreeTask failureTask() {
        log.debug("Player is in single-combat area");
        return new AmITargeted(bot, player);
    }
}