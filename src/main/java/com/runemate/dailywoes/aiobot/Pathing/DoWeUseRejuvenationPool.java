package com.runemate.dailywoes.aiobot.Pathing;

import com.runemate.dailywoes.aiobot.Data.TeleportLocations;
import com.runemate.dailywoes.Bot;
import com.runemate.game.api.hybrid.location.navigation.Traversal;
import com.runemate.game.api.hybrid.util.calculations.Distance;
import com.runemate.game.api.script.framework.tree.BranchTask;
import com.runemate.game.api.script.framework.tree.TreeTask;
import com.runemate.game.api.hybrid.entities.GameObject;
import com.runemate.game.api.hybrid.region.GameObjects;
import com.runemate.game.api.hybrid.entities.Player;
import com.runemate.game.api.hybrid.region.Players;
import com.runemate.game.api.hybrid.local.Skill;
import lombok.AllArgsConstructor;
import lombok.extern.log4j.Log4j2;

import java.util.regex.Pattern;

@Log4j2
@AllArgsConstructor
public class DoWeUseRejuvenationPool extends BranchTask {
    private final Bot bot;
    private final Player player;

    @Override
    public boolean validate() {
        Player player = Players.getLocal();
        //TODO expand on this
        GameObject pool = GameObjects.newQuery().names(Pattern.compile("Rejuvenation")).results().first();
        if (pool != null) {
            return (Distance.between(pool, player) < 30);
        } else {
            return false;
        }
    }

    @Override
    public TreeTask successTask() {
        //TODO expand on this
        if (Skill.PRAYER.getCurrentLevel() < Skill.PRAYER.getBaseLevel() || Traversal.getRunEnergy() < 80) {
            return new UseRejuvenationPool();
        } else {
            return new DoWeUseSpellbookAltar(bot, player);
        }
    }

    @Override
    public TreeTask failureTask() {
        return new DoWeUseSpellbookAltar(bot, player);
    }
}
