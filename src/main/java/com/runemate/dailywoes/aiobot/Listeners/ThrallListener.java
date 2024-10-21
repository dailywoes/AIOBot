package com.runemate.dailywoes.aiobot.Listeners;

import com.runemate.dailywoes.Bot;
import com.runemate.game.api.hybrid.Environment;
import com.runemate.game.api.hybrid.input.direct.DirectInput;
import com.runemate.game.api.hybrid.local.hud.interfaces.Inventory;
import com.runemate.game.api.script.Execution;
import com.runemate.game.api.script.framework.AbstractBot;
import com.runemate.game.api.script.framework.listeners.ChatboxListener;
import com.runemate.game.api.script.framework.listeners.EngineListener;
import com.runemate.game.api.script.framework.listeners.events.EngineEvent;
import com.runemate.game.api.script.framework.listeners.events.MessageEvent;
import lombok.extern.log4j.Log4j2;

import java.util.Objects;

import static com.runemate.dailywoes.aiobot.Utils.Utils.getThrallSpell;

@Log4j2
public class ThrallListener implements EngineListener, ChatboxListener {
    private final Bot bot;
    private boolean isActive = false;
    private boolean isAlive = false;

    public ThrallListener(Bot bot) {
        this.bot = bot;
    }

    @Override
    public void onEngineEvent(EngineEvent event) {
        if(event.getType() != EngineEvent.Type.SERVER_TICK) return;
        AbstractBot abstractBot = Environment.getBot();

        if (abstractBot != null && !abstractBot.isPaused()) {
            if (isActive) {
                if (Inventory.contains("Book of the dead")) {
                    if (!isAlive && bot.getCombatVariables().getTarget() != null) {
                        if(bot.getCombatVariables().getDICounter() >= bot.getConfig().DI_COUNTER_THRESHOLD) return;
                        Execution.delay(25, 50);
                        log.info("Attempting to summon thrall.");
                        DirectInput.send(getThrallSpell());
                        //DirectInput.setSelectedSpell(getThrallSpell());
                        this.isAlive = true;
                        Execution.delay(200, 250);
                    }
                } else {
                    //TODO missing book
                }
            }
        }
    }

    @Override
    public void onMessageReceived(MessageEvent messageEvent) {
        if (Objects.equals(messageEvent.getType().toString(), "Server")) {
            String message = messageEvent.getMessage();
            if (message.contains("returns to the grave.")) {
                log.info("Thrall died.");
                this.isAlive = false;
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
