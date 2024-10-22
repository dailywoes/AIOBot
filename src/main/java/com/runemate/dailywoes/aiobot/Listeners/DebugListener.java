package com.runemate.dailywoes.aiobot.Listeners;

import com.runemate.dailywoes.Bot;
import com.runemate.dailywoes.aiobot.Data.MonstersData;
import com.runemate.game.api.client.ClientUI;
import com.runemate.game.api.hybrid.Environment;
import com.runemate.game.api.hybrid.Scene;
import com.runemate.game.api.hybrid.entities.Player;
import com.runemate.game.api.hybrid.input.Keyboard;
import com.runemate.game.api.hybrid.location.Area;
import com.runemate.game.api.hybrid.location.Chunk;
import com.runemate.game.api.hybrid.location.Coordinate;
import com.runemate.game.api.hybrid.region.Npcs;
import com.runemate.game.api.hybrid.region.Players;
import com.runemate.game.api.osrs.local.hud.interfaces.Prayer;
import com.runemate.game.api.script.Execution;
import com.runemate.game.api.script.framework.AbstractBot;
import com.runemate.game.api.script.framework.listeners.EngineListener;
import com.runemate.game.api.script.framework.listeners.SkillListener;
import com.runemate.game.api.script.framework.listeners.events.EngineEvent;
import com.runemate.game.api.script.framework.listeners.events.SkillEvent;
import lombok.Getter;
import lombok.Setter;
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