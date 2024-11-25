package com.runemate.dailywoes.aiobot.Combat;

import com.runemate.dailywoes.aiobot.Data.GameData.SlayerMonsterData;
import com.runemate.dailywoes.aiobot.Data.Monster;
import com.runemate.dailywoes.Bot;
import com.runemate.dailywoes.aiobot.Utils.CombatUtils;
import com.runemate.game.api.script.framework.tree.BranchTask;
import com.runemate.game.api.script.framework.tree.TreeTask;
import com.runemate.game.api.hybrid.entities.Player;
import lombok.AllArgsConstructor;
import lombok.extern.log4j.Log4j2;

import java.util.List;

@Log4j2
@AllArgsConstructor
public class IsThereSuperior extends BranchTask {
    private final Bot bot;
    private final Player player;

    @Override
    public boolean validate() {
        String superior;
        try{
            SlayerMonsterData.SlayerMonster sm = SlayerMonsterData.loadMonster();
            String location = bot.getSlayerVariables().getTask().getLocation();
            if(sm == null) return false;

            if(location == null) superior = sm.getSuperiorName();
            else superior = sm.getSuperiorName(location);

            if(superior == null) return false;
        }catch (NullPointerException e){
            return false;
        }

        log.info("Looking for {}", superior);

        List<Monster> monsters = CombatUtils.getAvailableMonsters(bot);
        monsters.stream().filter(m -> (
                m.getNpc().getTarget() == null ||
                m.getNpc().getTarget() == player) &&
                m.getName().equals(superior)
                )
                .findAny()
                .ifPresent(bot.getCombatVariables()::setTarget);

        monsters.stream().filter(m -> m.getName().equals(superior)).findAny().ifPresent(
                m -> log.info("Found superior: {}", m)
        );
        return monsters.stream().anyMatch(m ->
                m.getName().equals(superior) &&
               (m.getNpc().getTarget() == null ||
                m.getNpc().getTarget() == player)
        );
    }

    @Override
    public TreeTask successTask() {
        log.info("Attacking superior.");
        log.info("Trying to attack superior by setting target");
        return new AttackTarget(bot, player);
    }

    @Override
    public TreeTask failureTask() {
        log.info("No superior.");
        return new IsThereMulti(bot, player);
    }
}
