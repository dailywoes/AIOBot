package com.runemate.dailywoes.aiobot.Listeners;

import com.runemate.dailywoes.Bot;
import com.runemate.dailywoes.aiobot.Data.GameData.MonstersData;
import com.runemate.dailywoes.aiobot.Data.Monster;
import com.runemate.dailywoes.aiobot.Utils.CombatUtils;
import com.runemate.game.api.hybrid.Environment;
import com.runemate.game.api.hybrid.entities.Player;
import com.runemate.game.api.hybrid.location.Area;
import com.runemate.game.api.hybrid.region.Players;
import com.runemate.game.api.osrs.local.hud.interfaces.Prayer;
import com.runemate.game.api.script.Execution;
import com.runemate.game.api.script.framework.AbstractBot;
import com.runemate.game.api.script.framework.listeners.EngineListener;
import com.runemate.game.api.script.framework.listeners.events.EngineEvent;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import static com.runemate.dailywoes.aiobot.Utils.CombatUtils.*;

public class DangerListener implements EngineListener {
    private final Bot bot;
    private boolean isActive = false;
    private ArrayList<Prayer> prayers = new ArrayList<>();

    public DangerListener(Bot bot) {
        this.bot = bot;
    }

    public void onEngineEvent(EngineEvent event) {
        if(event.getType() != EngineEvent.Type.SERVER_TICK) return;
        AbstractBot abstractBot = Environment.getBot();
        if (abstractBot != null && !abstractBot.isPaused()) {
            if (isActive) {
                activatePrayers(bot);
                Player player = Players.getLocal();
                if (player != null) {
                    Area dangerRadius = null;
                    if (player.getArea() != null) {
                        if (bot.getSlayerVariables().isBossTask()) {
                            dangerRadius = player.getArea().grow(bot.getConfig().DANGER_RADIUS + 6, bot.getConfig().DANGER_RADIUS + 6);
                        } else {
                            dangerRadius = player.getArea().grow(bot.getConfig().DANGER_RADIUS, bot.getConfig().DANGER_RADIUS);
                        }
                    }
                    if (dangerRadius != null) {
                        Monster monster;

                        List<Monster> monsters = CombatUtils.getAvailableMonstersTargetingNobody(bot);
                        monster = CombatUtils.findNearestMonster(player, monsters);

                        if (dangerRadius.contains(monster.getCurrentPos())) {
                            setPrayers(new ArrayList<>(Collections.singleton(monster.getMonster().getPrayerStyle(bot, 0))));
                            return;
                        }

//                        for(Monster moonster : monsters) {
//                            if (moonster.getMonster().isAggressive()) {
//                                if (dangerRadius.contains(moonster.getCurrentPos())) {
//                                    setPrayers(new ArrayList<>(Collections.singleton(moonster.getMonster().getPrayerStyle(bot, 0))));
//                                    return;
//                                }
//                            }
//                        }
//                        //TODO redo this
//                        for (MonstersData monster : MonstersData.values()) {
//                            int[] levels = IntStream.range((player.getCombatLevel() / 2), 500).toArray();
//                            if (Npcs.newQuery().names(Pattern.compile(monster.getFullName())).within(dangerRadius).levels(levels).results().size() != 0) {
//                                if (monster.getAggressive()) {
//                                    setPrayers(new ArrayList<>(Collections.singleton(monster.getPrayerStyle(bot, 0))));
//                                    return;
//                                }
//                            }else{
//                                setPrayers(new ArrayList<>());
//                            }
//                        }
                        setPrayers(new ArrayList<>());
                    }
                }
            }else{
                setPrayers(new ArrayList<>());
            }
        }
    }

    public void activatePrayers(Bot bot) {
        if (bot.getConfig().USING_FLICKING) {
            Execution.delay(25, 50);
            disablePrayers(bot);
            Execution.delay(25, 50);
            enablePrayers(bot, prayers);
        } else {
            Execution.delay(25, 50);
            enableNewPrayers(prayers);
        }
    }

    public void setPrayers(ArrayList<Prayer> prayers) {
        this.prayers = prayers;
    }

    public void setActive(boolean flag) {
        this.isActive = flag;
    }

    public boolean getActive() {
        return this.isActive;
    }
}
