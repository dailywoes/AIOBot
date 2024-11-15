package com.runemate.dailywoes.aiobot.Combat;

import com.runemate.dailywoes.aiobot.Data.GameData.ItemsData;
import com.runemate.dailywoes.aiobot.Data.GameData.Monster;
import com.runemate.dailywoes.aiobot.Looting.IsThereBossLoot;
import com.runemate.dailywoes.Bot;
import com.runemate.dailywoes.aiobot.Utility.DoNothing;
import com.runemate.game.api.hybrid.entities.Player;
import com.runemate.game.api.script.framework.tree.BranchTask;
import com.runemate.game.api.script.framework.tree.TreeTask;
import lombok.AllArgsConstructor;
import lombok.extern.log4j.Log4j2;

import java.util.ArrayList;
import java.util.List;

import static com.runemate.dailywoes.aiobot.Utils.Utils.haveFood;

@Log4j2
@AllArgsConstructor
public class IsThereMonsters extends BranchTask {
    private final Bot bot;
    private final Player player;

    @Override
    public boolean validate() {
        List<Monster> monsters = new ArrayList<>(bot.getCombatVariables().getMonsters().stream().filter((m) -> m != null && m.getMonster() != null && !m.getIgnore() && m.isAlive()).toList());
        return monsters.size() != 0;
    }

    @Override
    public TreeTask successTask() {
        //log.info("There are monsters.");
        return new IsThereAvoidableAttack(bot, player);
    }

    @Override
    public TreeTask failureTask() {
        //log.info("There are no monsters.");
        if (bot.getCombatVariables().isPrefight()) {
            log.info("Checking if there's loot before starting fight.");
            return new IsThereBossLoot(bot, player);
        } else if (!bot.getBankVariables().getHealing().equals("NONE") && !haveFood(ItemsData.getItem(bot.getBankVariables().getHealing()).getFullName())) {
            log.info("Checking if there's food on the ground when inventory is out of food.");
            return new IsThereBossLoot(bot, player);
        } else {
            if (player.getTarget() == null) {
                log.info("We are done the boss fight, setting pre-fight to true.");
                bot.getCombatVariables().setPrefight(true);
            }
            return new DoNothing();
        }
    }
}
