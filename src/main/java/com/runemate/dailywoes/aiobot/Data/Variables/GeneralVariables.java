package com.runemate.dailywoes.aiobot.Data.Variables;

import com.runemate.dailywoes.aiobot.BotStates.MainStates.MainStates;
import com.runemate.dailywoes.aiobot.BotStates.PathingStates.PathingStates;
import lombok.Data;
import lombok.extern.log4j.Log4j2;

@Data
@Log4j2
public class GeneralVariables {
    MainStates state = MainStates.STARTUP;
    PathingStates pathingState = PathingStates.SLAY;
    String[] bankParameters;
    String[] teleportParameters;
    boolean paused = false;
    int retry;

    public void setPathingState(PathingStates pathingState) {
        log.info("Switching pathing step state to {}", pathingState);
        this.pathingState = pathingState;
    }

    public void setState(MainStates state) {
        log.info("Switching main bot state to {}", state);
        this.state = state;
    }
}
