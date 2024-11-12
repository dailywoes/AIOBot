package com.runemate.dailywoes.aiobot.Listeners;

import com.runemate.dailywoes.Bot;
import com.runemate.game.api.hybrid.region.Players;
import com.runemate.game.api.script.framework.listeners.EngineListener;
import com.runemate.game.api.script.framework.listeners.events.EngineEvent;
import lombok.extern.log4j.Log4j2;

@Log4j2
public class DebugListener implements EngineListener {

    private final Bot bot;

    public DebugListener(Bot bot) {
        this.bot = bot;
    }

    public void onEngineEvent(EngineEvent event) {
        if(event.getType() != EngineEvent.Type.SERVER_TICK) return;
        if (bot != null && !bot.isPaused()) {
            if (Players.getLocal() != null && Players.getLocal().getServerPosition() != null) bot.getDebugVariables().setPPos(Players.getLocal().getServerPosition());
        }
    }
}