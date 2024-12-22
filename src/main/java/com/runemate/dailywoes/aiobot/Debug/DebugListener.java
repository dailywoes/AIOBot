package com.runemate.dailywoes.aiobot.Debug;

import com.runemate.dailywoes.Bot;
import com.runemate.dailywoes.aiobot.Data.Monster;
import com.runemate.game.api.hybrid.location.Coordinate;
import com.runemate.game.api.hybrid.region.Players;
import com.runemate.game.api.script.framework.listeners.EngineListener;
import com.runemate.game.api.script.framework.listeners.events.EngineEvent;
import lombok.extern.log4j.Log4j2;

import java.util.ArrayList;
import java.util.List;

import static com.runemate.dailywoes.aiobot.Utils.CombatUtils.getWeaponRange;
import static com.runemate.dailywoes.aiobot.Utils.CombatUtils.hasLOS;
import static com.runemate.dailywoes.aiobot.Utils.PathingUtils.checkDanger;

@Log4j2
public class DebugListener implements EngineListener {

    private final Bot bot;

    public DebugListener(Bot bot) {
        this.bot = bot;
    }

    public void onEngineEvent(EngineEvent event) {
        if(bot == null) return;
        if(bot.isPaused()) return; //Remove this if you want to refresh data while paused.

        //Here you can set variables / objects that you want rendered.

        if (Players.getLocal() != null && Players.getLocal().getServerPosition() != null){
            bot.getDebugVariables().setPPos(Players.getLocal().getServerPosition());
            //Nearby NPCs example
            //bot.getDebugVariables().setMonsters(Insert NPC list here);
            //NPC Targets
            //bot.getDebugVariables().setMonsterTargets(Insert NPC targets here);
            //Player Target
            //bot.getDebugVariables().setTarget(Insert player target here);



            bot.getDebugVariables().setBit26(getBitCoordinates(
                    bot.getCombatVariables().getSceneCoords(),
                    bot.getCombatVariables().getCollisionFlags(),
                    26
            ));
            bot.getDebugVariables().setBit27(getBitCoordinates(
                    bot.getCombatVariables().getSceneCoords(),
                    bot.getCombatVariables().getCollisionFlags(),
                    27
            ));
            bot.getDebugVariables().setBit28(getBitCoordinates(
                    bot.getCombatVariables().getSceneCoords(),
                    bot.getCombatVariables().getCollisionFlags(),
                    28
            ));
            bot.getDebugVariables().setBit29(getBitCoordinates(
                    bot.getCombatVariables().getSceneCoords(),
                    bot.getCombatVariables().getCollisionFlags(),
                    29
            ));

//            ArrayList<Coordinate> pArea = new ArrayList<>(Players.getLocal().getServerPosition().getArea()
//                    //.grow(getWeaponRange(), getWeaponRange())
//                    .grow(2, 2).getCoordinates());
//            log.info("PArea = " + pArea);

            bot.getDebugVariables().setPLOS(
                    new ArrayList<>(Players.getLocal().getServerPosition().getArea()
                            .grow(getWeaponRange(), getWeaponRange())
                            //.grow(2, 2)
                            .getCoordinates().stream().filter(
                                    (c) -> hasLOS(bot, Players.getLocal().getServerPosition(), c)
                            ).toList()
                    )
            );

            bot.getDebugVariables().setCombatListenerActive(bot.getCombatListener().getActive());
            bot.getDebugVariables().setMonsters(bot.getCombatVariables().getMonsters());
            bot.getDebugVariables().setMonsterTargets(getMonsterTargets(bot.getCombatVariables().getMonsters()));
            bot.getDebugVariables().setTarget(bot.getCombatVariables().getTarget());
        }
    }

    public ArrayList<String> getMonsterTargets(List<Monster> monsters){
        ArrayList<String> monsterTargets = new ArrayList<>();
        for(Monster monster : monsters){
            if(monster.getNpc() != null && monster.getNpc().getTarget() != null){
                monsterTargets.add(monster.getNpc().getTarget().getName());
            }else{
                monsterTargets.add(null);
            }
        }
        return monsterTargets;
    }

    public ArrayList<Coordinate> getBitCoordinates(List<Coordinate> Scene, int[][] collisionFlags, int bit){
        ArrayList<Coordinate> bitCoordinates = new ArrayList<>();
        int flags;

        for (Coordinate c : Scene) {
            flags = collisionFlags[c.getSceneOffset().getX()][c.getSceneOffset().getY()];
            if (checkDanger(flags, bit)) {
                bitCoordinates.add(c);
            }
        }
        return bitCoordinates;
    }
}