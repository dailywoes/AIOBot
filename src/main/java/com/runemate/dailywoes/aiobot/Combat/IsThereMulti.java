package com.runemate.dailywoes.aiobot.Combat;

import com.runemate.dailywoes.Bot;
import com.runemate.game.api.hybrid.local.Varbit;
import com.runemate.game.api.script.framework.tree.BranchTask;
import com.runemate.game.api.script.framework.tree.TreeTask;
import com.runemate.game.api.hybrid.entities.Player;
import com.runemate.game.api.hybrid.local.Varbits;
import lombok.AllArgsConstructor;
import lombok.extern.log4j.Log4j2;

@Log4j2
@AllArgsConstructor
public class IsThereMulti extends BranchTask {
    private final Bot bot;
    private final Player player;

    @Override
    public boolean validate() {
        Varbit multi = Varbits.load(4605);
        if (multi != null) {
            return (multi.getValue() == 1);
        } else {
            return false;
        }
    }

    @Override
    public TreeTask successTask() {
        //log.info("I am in multi.");
        return new AmIAttacking(bot, player);
    }

    @Override
    public TreeTask failureTask() {
        //log.info("I am not in multi.");
        return new AmITargeted(bot, player);
    }
}
