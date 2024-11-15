package com.runemate.dailywoes.aiobot.Combat;

import com.runemate.dailywoes.Bot;
import com.runemate.dailywoes.aiobot.Data.GameData.Monster;
import com.runemate.dailywoes.aiobot.Utils.PathingUtils;
import com.runemate.game.api.hybrid.input.direct.DirectInput;
import com.runemate.game.api.hybrid.location.Area;
import com.runemate.game.api.hybrid.location.Coordinate;
import com.runemate.game.api.hybrid.region.Players;
import com.runemate.game.api.script.framework.tree.LeafTask;
import com.runemate.game.api.hybrid.entities.Player;
import lombok.AllArgsConstructor;
import lombok.extern.log4j.Log4j2;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import static com.runemate.dailywoes.aiobot.Utils.Utils.convertName;
import static com.runemate.dailywoes.aiobot.Utils.Utils.delayWhileWaitingForAttackAnimation;

@Log4j2
@AllArgsConstructor
public class HandleEvent extends LeafTask {
    private final Bot bot;
    //Event cases
    //1 -- movement
    //2 -- casting a spell

    @Override
    public void execute() {
        Player player = Players.getLocal();
        //log.info("Combat event is: " + bot.getCombatVariables().getCombatEventCase());
        if (player != null) {
            if (bot.getCombatVariables().getCombatEventCase() == 1) {
                Coordinate pPos = Players.getLocal().getServerPosition();
                if (!Objects.equals(pPos, bot.getCombatVariables().getEventDestination())) {
                    //log.info("destination is: " + bot.getCombatVariables().getEventDestination());
                    Coordinate goal = bot.getCombatVariables().getEventDestination();
                    if(goal == null) return;

                    if (PathingUtils.checkCoordinateForDanger(bot, goal)) {
                        goal = PathingUtils.nearestSafeCoordinateAroundDestination(bot, goal);
                    }
                    if(goal == null) return;

                    if(bot.getCombatVariables().getPathCoords() != null && (bot.getCombatVariables().getPathCoords().size() == 0 || player.getServerPosition().equals(bot.getCombatVariables().getPathCoords().get(0)))){
                        PathingUtils.generateAndWalkPath(bot, pPos, goal, false, false);
                    }
                } else {
                    bot.getCombatVariables().setCombatEventTicks(-1);
                }
            }
            else if (bot.getCombatVariables().getCombatEventCase() == 2) {
                List<Monster> monsters = new ArrayList<>(bot.getCombatVariables().getMonsters().stream().filter((m) -> m != null && m.getMonster() != null && !m.getIgnore() && m.isAlive()).toList());
                if(bot.getCombatVariables().getDICounter() >= bot.getConfig().DI_COUNTER_THRESHOLD) return;
                if(bot.getCombatVariables().getDISpell() >= 1) return;
                for(Monster m : monsters){
                    if(m.getIndex() == bot.getCombatVariables().getEventTarget().getIndex()){
                        if(bot.getCombatVariables().getDICounter() >= bot.getConfig().DI_COUNTER_THRESHOLD) return;
                        if(Objects.equals(convertName(bot.getCombatVariables().getEventTarget().getName()), "JAL_NIB")){
                            if(bot.getCombatVariables().isFirstFreeze()){
                                bot.getCombatVariables().setFirstFreeze(false);

                                int plane = Players.getLocal().getServerPosition().getPlane();
                                Coordinate bottomLeft = Coordinate.instance(new Coordinate(2266, 5346, plane));
                                Coordinate topRight = Coordinate.instance(new Coordinate(2273, 5353, plane));

                                if(bottomLeft == null || topRight == null) return;
                                Area.Rectangular safe = new Area.Rectangular(bottomLeft, topRight);
                                if(!safe.contains(bot.getCombatVariables().getEventTarget().getServerPosition())) return;
                            }
                        }
                        if(bot.getCombatVariables().getDISpell() == 0) bot.getCombatVariables().setDISpell(4);
                        log.info("Casting " + bot.getCombatVariables().getEventSpell() + " on " + bot.getCombatVariables().getEventTarget());
                        DirectInput.sendSpellCastOn(bot.getCombatVariables().getEventSpell(), bot.getCombatVariables().getEventTarget());
                        delayWhileWaitingForAttackAnimation(0, 600);
                        //if(bot.getCombatVariables().getWaveTicks() != 0)
                    }
                }
            }
        }
    }
}
