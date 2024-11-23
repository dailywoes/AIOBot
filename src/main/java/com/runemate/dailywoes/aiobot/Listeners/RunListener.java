package com.runemate.dailywoes.aiobot.Listeners;

import com.runemate.dailywoes.aiobot.Data.GameData.ItemsData;
import com.runemate.dailywoes.Bot;
import com.runemate.game.api.hybrid.Environment;
import com.runemate.game.api.hybrid.local.hud.interfaces.Bank;
import com.runemate.game.api.hybrid.location.navigation.Traversal;
import com.runemate.game.api.script.framework.AbstractBot;
import com.runemate.game.api.script.framework.listeners.EngineListener;
import com.runemate.game.api.script.framework.listeners.events.EngineEvent;
import lombok.extern.log4j.Log4j2;

import static com.runemate.dailywoes.aiobot.Utils.CombatUtils.getEnergyPotion;
import static com.runemate.dailywoes.aiobot.Utils.ItemUtils.drinkPotion;
import static com.runemate.dailywoes.aiobot.Utils.ItemUtils.havePotion;

@Log4j2
public class RunListener implements EngineListener {
    private final Bot bot;
    private boolean isActive = false;

    public RunListener(Bot bot) {
        this.bot = bot;
    }

    public void onEngineEvent(EngineEvent event) {
        if(event.getType() != EngineEvent.Type.SERVER_TICK) return;
        AbstractBot abstractBot = Environment.getBot();
        if (abstractBot != null && !abstractBot.isPaused()) {
            if (isActive) {
                //TODO run listener combined with other ? general ?
                if (!Traversal.isStaminaEnhanced() || Traversal.getRunEnergy() < 10) {
                    if(getEnergyPotion(bot).isEmpty()) return;
                    String p = ItemsData.getItem(getEnergyPotion(bot)).getFullName();
                    if (havePotion(p)) {
                        if (!Bank.isOpen()) {
                            //TODO change this to sip staminas when banking then deposit stamina?
                            drinkPotion(bot, p, p);
                        }
                    }
                }
//                if (!Traversal.isRunEnabled() && (Traversal.isStaminaEnhanced() || Traversal.getRunEnergy() > 50)) {
//                    log.info("Toggling run on.");
//                    Traversal.toggleRun();
//                }
//                if (Traversal.isRunEnabled() && !Traversal.isStaminaEnhanced() && Traversal.getRunEnergy() < 40) {
//                    Traversal.toggleRun();
//                }
            }
        }
    }

    public void setActive(boolean flag) {
        isActive = flag;
    }

    public boolean getActive() {
        return isActive;
    }
}
