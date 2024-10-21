package com.runemate.dailywoes.aiobot.Listeners;

import com.runemate.dailywoes.Bot;
import com.runemate.game.api.hybrid.Environment;
import com.runemate.game.api.hybrid.entities.GameObject;
import com.runemate.game.api.hybrid.local.hud.interfaces.Inventory;
import com.runemate.game.api.hybrid.region.GameObjects;
import com.runemate.game.api.script.Execution;
import com.runemate.game.api.script.framework.AbstractBot;
import com.runemate.game.api.script.framework.listeners.ChatboxListener;
import com.runemate.game.api.script.framework.listeners.EngineListener;
import com.runemate.game.api.script.framework.listeners.events.EngineEvent;
import com.runemate.game.api.script.framework.listeners.events.MessageEvent;
import lombok.extern.log4j.Log4j2;

import static com.runemate.dailywoes.aiobot.Utils.Utils.delay;

@Log4j2
public class CannonListener implements EngineListener, ChatboxListener {
    private final Bot bot;
    private boolean isActive = false;
    private boolean isLoaded = false;

    public CannonListener(Bot bot) {
        this.bot = bot;
    }

    public void onEngineEvent(EngineEvent event) {
        if(event.getType() != EngineEvent.Type.SERVER_TICK) return;
        AbstractBot abstractBot = Environment.getBot();
        if (abstractBot != null && !abstractBot.isPaused()) {
            if (isActive) {
                //if(!Utils.checkCannon()){
                if (Inventory.contains("Cannonball")) {
                    if (!isLoaded) {
                        GameObject cannon = GameObjects.newQuery().names("Dwarf multicannon").results().first();
                        bot.getCombatVariables().setIdle(true);
                        if (cannon != null) {
                            Execution.delay(25, 50);
                            log.info("Attempting to fire cannon.");
                            if (cannon.interact("Fire")) {
                                Execution.delay(25, 50);
                            } else {
                                //TODO not firing
                            }
                        }
                        bot.getCombatVariables().setIdle(false);
                    }
                    delay(50, 100);
                    //TODO make sure cannnon is mine
                } else {
                    //TODO bank
                }
                //}
            }
        }
    }

    @Override
    public void onMessageReceived(MessageEvent messageEvent) {
        String message = messageEvent.getMessage();

        if (message.equals("Your cannon is out of ammo!")) {
            log.info("Cannon Empty.");
            isLoaded = false;
            bot.getCombatVariables().setIdle(true);
        }
        if (message.contains("You load the cannon with")) {
            log.info("Cannon loaded.");
            isLoaded = true;
            bot.getCombatVariables().setIdle(false);
        }
    }

    public void setActive(boolean flag) {
        isActive = flag;
    }

    public boolean getActive() {
        return isActive;
    }
}
