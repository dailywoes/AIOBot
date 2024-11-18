package com.runemate.dailywoes.aiobot.Listeners;

import com.runemate.dailywoes.Bot;
import com.runemate.dailywoes.aiobot.Data.Monster;
import com.runemate.game.api.hybrid.region.Players;
import com.runemate.game.api.script.framework.listeners.EngineListener;
import com.runemate.game.api.script.framework.listeners.events.EngineEvent;
import lombok.extern.log4j.Log4j2;

import java.util.ArrayList;
import java.util.List;

@Log4j2
public class DebugListener implements EngineListener {

    private final Bot bot;

    public DebugListener(Bot bot) {
        this.bot = bot;
    }

    public void onEngineEvent(EngineEvent event) {
        //if(event.getType() != EngineEvent.Type.SERVER_TICK) return;
        if (bot != null && !bot.isPaused()) {
            if (Players.getLocal() != null && Players.getLocal().getServerPosition() != null){
                bot.getDebugVariables().setPPos(Players.getLocal().getServerPosition());
                bot.getDebugVariables().setCombatListenerActive(bot.getCombatListener().getActive());
                bot.getDebugVariables().setMonsters(bot.getCombatVariables().getMonsters());
                bot.getDebugVariables().setMonsterTargets(getMonsterTargets(bot.getCombatVariables().getMonsters()));
                bot.getDebugVariables().setTarget(bot.getCombatVariables().getTarget());
            }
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
}