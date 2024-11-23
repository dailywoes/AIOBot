package com.runemate.dailywoes.aiobot.Listeners;

import com.runemate.dailywoes.Bot;
import com.runemate.dailywoes.aiobot.Utils.SlayerUtils;
import com.runemate.game.api.hybrid.Environment;
import com.runemate.game.api.script.framework.AbstractBot;
import com.runemate.game.api.script.framework.listeners.EngineListener;
import com.runemate.game.api.script.framework.listeners.events.EngineEvent;

import static com.runemate.dailywoes.aiobot.Utils.Utils.delay;

public class SlayerListener implements EngineListener {
    private final Bot bot;

    public SlayerListener(Bot bot) {
        this.bot = bot;
    }

    private boolean isActive = false;

    public void onEngineEvent(EngineEvent event) {
        if(event.getType() != EngineEvent.Type.SERVER_TICK) return;
        AbstractBot abstractBot = Environment.getBot();
        if (abstractBot != null && !abstractBot.isPaused()) {
            if (isActive) {
                if (SlayerUtils.checkTask(bot)) {
                    //Delay to check for last round of loot.
                    delay(2000, 4000);
                    SlayerUtils.bankTask(bot);
                    //SlayerUtils.completeTask(bot);
                }
            }
        }
    }

    public void setActive(boolean flag) {

        if (!isActive) {
//            bot.getCombatVariables().setEquipment(new ArrayList<>(List.of(CombatUtils.getEquipmentByStyle(bot))));
//            BankUtils.setBankingParameters(bot);
//            SlayerUtils.lookupSlayerParameters(bot);
        }
        isActive = flag;
    }

    public boolean getActive() {
        return isActive;
    }
}
