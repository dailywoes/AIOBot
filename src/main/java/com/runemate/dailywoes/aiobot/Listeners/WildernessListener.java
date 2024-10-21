package com.runemate.dailywoes.aiobot.Listeners;

import com.runemate.dailywoes.Bot;
import com.runemate.game.api.hybrid.Environment;
import com.runemate.game.api.script.framework.AbstractBot;
import com.runemate.game.api.script.framework.listeners.EngineListener;
import com.runemate.game.api.script.framework.listeners.events.EngineEvent;

public class WildernessListener implements EngineListener {
    private final Bot bot;
    private boolean isActive = false;

    public WildernessListener(Bot bot) {
        this.bot = bot;
    }

    @Override
    public void onEngineEvent(EngineEvent event) {
        if(event.getType() != EngineEvent.Type.SERVER_TICK) return;
        AbstractBot abstractBot = Environment.getBot();

        if (abstractBot != null && !abstractBot.isPaused()) {
            if (isActive) {

            }
        }
    }

    public void setActive(boolean flag) {
        this.isActive = flag;
    }

    public boolean getActive() {
        return this.isActive;
    }
}