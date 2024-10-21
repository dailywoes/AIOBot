package com.runemate.dailywoes.aiobot.Combat;

import com.runemate.dailywoes.Bot;
import com.runemate.dailywoes.aiobot.Utils.PathingUtils;
import com.runemate.game.api.hybrid.location.Coordinate;
import com.runemate.game.api.script.framework.tree.BranchTask;
import com.runemate.game.api.script.framework.tree.TreeTask;
import com.runemate.game.api.hybrid.entities.Player;
import lombok.AllArgsConstructor;
import lombok.extern.log4j.Log4j2;

@Log4j2
@AllArgsConstructor
public class IsThereAvoidableAttack extends BranchTask {
    private final Bot bot;
    private final Player player;

    @Override
    public boolean validate() {
        Coordinate pPos = bot.getCombatVariables().getPPos();
        if(pPos != null){
            //if(bot.getSlayerVariables().getBoss() != null && bot.getSlayerVariables().getBoss() != Bosses.TZKAL_ZUK){
                try{
                    return PathingUtils.checkCoordinateForDanger(bot, pPos);
                }catch(IndexOutOfBoundsException e){
                    return false;
                }
            //}
        }
        return false;
    }

    @Override
    public TreeTask successTask() {
        log.info("There is a dodge-able attack.");
        bot.getCombatVariables().setEventDestination(PathingUtils.nearestSafeCoordinateAroundDestination(bot, bot.getCombatVariables().getPPos()));
        return new DodgeAttack(bot, player);
    }

    @Override
    public TreeTask failureTask() {
        log.info("There is no dodge-able attack.");
        return new IsThereCombatEvent(bot, player);
    }
}
