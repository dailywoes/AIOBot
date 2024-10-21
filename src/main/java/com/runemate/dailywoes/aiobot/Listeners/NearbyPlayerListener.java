package com.runemate.dailywoes.aiobot.Listeners;

import com.runemate.dailywoes.aiobot.BotStates.PathingStates.PathingStates;
import com.runemate.dailywoes.aiobot.BotStates.SlayerStates.SlayerStates;
import com.runemate.dailywoes.Bot;
import com.runemate.dailywoes.aiobot.Utils.PathingUtils;
import com.runemate.dailywoes.aiobot.Utils.SlayerUtils;
import com.runemate.game.api.hybrid.Environment;
import com.runemate.game.api.hybrid.GameEvents;
import com.runemate.game.api.hybrid.RuneScape;
import com.runemate.game.api.hybrid.entities.Player;
import com.runemate.game.api.hybrid.queries.results.LocatableEntityQueryResults;
import com.runemate.game.api.hybrid.region.Players;
import com.runemate.game.api.hybrid.util.calculations.Distance;
import com.runemate.game.api.script.framework.AbstractBot;
import com.runemate.game.api.script.framework.listeners.EngineListener;
import com.runemate.game.api.script.framework.listeners.events.EngineEvent;
import lombok.extern.log4j.Log4j2;

import static com.runemate.dailywoes.aiobot.Utils.Utils.*;

@Log4j2
public class NearbyPlayerListener implements EngineListener {
    private final Bot bot;

    public NearbyPlayerListener(Bot bot) {
        this.bot = bot;
    }

    private boolean isActive = false;
    private boolean logout = false;
    private boolean logoutInProgress = false;
    //TODO CONFIGURABLE
    private final int logoutRadius = 15;

    public void prepareLogout(Player player) {
        bot.getCombatVariables().setIdle(true);
        if (player != null && player.getTarget() != null) {
            log.info("Waiting to kill target.");
            while (player.getTarget() != null) {
                delay(100, 200);
            }
        }
        if (logout) {
            log.info("Preparing logout.");
            SlayerUtils.deactivateSlayerListeners(bot);
            logout(player, false);
        }
    }

    public void onEngineEvent(EngineEvent event) {
        if(event.getType() != EngineEvent.Type.SERVER_TICK) return;
        AbstractBot abstractBot = Environment.getBot();
        Player player = Players.getLocal();
        if (abstractBot != null && !abstractBot.isPaused()) {
            if (isActive) {
                if (bot.getSlayerVariables().getLogoutLocation() != null) {
                    if (Players.getLoaded().size() > 1) {
                        LocatableEntityQueryResults<Player> p = Players.getLoaded().sortByDistance();
                        if (player != null) {
                            for (int i = 0; i < p.size(); i++) {
                                //we are the first player.
                                if (i == 0) {
                                    continue;
                                }
                                if (Distance.between(player.getServerPosition(), p.get(i).getServerPosition()) < logoutRadius) {
                                    /*
                                    if(wilderness){
                                        //TODO GET THE FUCK OUT
                                    }else{

                                    }
                                     */
                                    if (!logout) {
                                        log.info("Players nearby, attempting log out.");
                                        setLogout(true);
                                    }
                                } else {
                                    if (logout) {
                                        log.info("Players no longer nearby, cancelling log out.");
                                        setLogoutInProgress(false);
                                        setLogout(false);
                                        resume();
                                    }
                                }
                            }
                        }
                    }
                }
            }
            if (logout) {
                if (!logoutInProgress) {
                    setLogoutInProgress(true);
                    prepareLogout(player);
                }
            }
        }
    }

    public void resume() {
    }

    public void logout(Player player, boolean hiding) {
        log.info("Attempting to logout.");
        if (hiding && !RuneScape.logout()) {
            log.info("Failed logout when hiding.");
            bot.getGeneralVariables().setPathingState(PathingStates.SLAY);
            bot.getSlayerVariables().setState(SlayerStates.TELEPORT);
        } else if (!hiding && !RuneScape.logout()) {
            log.info("Failed logout, time to hide.");
            hide(player);
        } else {
            setActive(false);
            handleLogout();
            setActive(true);
        }
    }

    public void hide(Player player) {
        log.info("Cant log out for some reason.");
        if (player != null) {
            if (player.getServerPosition() != bot.getSlayerVariables().getLogoutLocation()) {
                log.info("In combat, run.");
                do {
                    PathingUtils.walkToCoordinate(bot, bot.getSlayerVariables().getLogoutLocation());
                } while (player.getServerPosition() != bot.getSlayerVariables().getLogoutLocation());
                logout(player, true);
            }
        }
    }

    public void handleLogout() {
        log.info("Logging out and switching worlds.");
        GameEvents.Universal.LOGIN_HANDLER.disable();
        delay(1000, 1250);
        worldHop(bot);
        setLogout(false);
        resume();
    }

    public void setActive(boolean flag) {
        this.isActive = flag;
        bot.getSlayerVariables().setLogoutLocation(createNewCoordinate(bot.getSlayerVariables().getTaskParameters()[bot.getSlayerVariables().getDestinationIndex()].split(", ")));
    }

    public boolean getActive() {
        return this.isActive;
    }

    public void setLogout(boolean flag) {
        this.logout = flag;
    }

    public void setLogoutInProgress(boolean flag) {
        this.logoutInProgress = flag;
    }
}
