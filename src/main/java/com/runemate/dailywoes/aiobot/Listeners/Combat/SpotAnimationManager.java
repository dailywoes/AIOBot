package com.runemate.dailywoes.aiobot.Listeners.Combat;

import com.runemate.dailywoes.Bot;
import com.runemate.dailywoes.aiobot.Utils.Utils;
import com.runemate.game.api.hybrid.entities.SpotAnimation;
import com.runemate.game.api.script.framework.listeners.SpotAnimationListener;
import com.runemate.game.api.script.framework.listeners.events.SpotAnimationSpawnEvent;
import lombok.extern.log4j.Log4j2;

import java.util.ArrayList;

@Log4j2
public class SpotAnimationManager implements SpotAnimationListener {
    private final Bot bot;

    public SpotAnimationManager(Bot bot) {
        this.bot = bot;
    }

    @Override
    public void onSpotAnimationSpawned(SpotAnimationSpawnEvent event) {
        log.info("event spot animation: " + event + ", id: " + event.getSpotAnimation().getId());
        SpotAnimation animation = event.getSpotAnimation();
        if (animation == null) return;

        int spotType = getSpotAnimationType(animation.getId());
        if (spotType == 0) return;

        handleSpotAnimationType(animation, spotType);
    }

    private int getSpotAnimationType(int id) {
        return switch (id) {
            case 1246 -> 2;  // Cerberus Fire Attack
            case 1416, 1424 -> 2;  // Grotesque Guardians P3 Attack
            case 1434 -> {
                bot.getCombatVariables().setEventStep(1);
                yield 1; // Dusk P4 Ring Attack
            }
            case 1436, 1449, 1889, 1890, 1938 -> 2;  // Dusk P2 Rock Attack
            case 1446, 1447, 1448 -> 2;  // Dawn Marble Attack
            case 1645 -> 2;  // Hydra Poison Attack
            case 1666 -> 1;  // Hydra Lightning Attack
            case 1668 -> 1;  // Hydra Flame Attack
            default -> 0;
        };
    }

    private void handleSpotAnimationType(SpotAnimation animation, int type) {
        switch (type) {
            case 1, 2 -> handleDangerousSpotAnimation(animation);
            case 3 -> {}
        }
    }

    private void handleDangerousSpotAnimation(SpotAnimation animation) {
        bot.getCombatVariables().getDangerousSpotAnimations().add(animation);
    }

    public void clearOldSpotAnimations() {
        ArrayList<SpotAnimation> dangerousSpotAnimations = new ArrayList<>(bot.getCombatVariables().getDangerousSpotAnimations());
        for(SpotAnimation s : dangerousSpotAnimations){
            if(!s.isValid() || s.isFinishedAnimating()){
                bot.getCombatVariables().getDangerousSpotAnimations().remove(dangerousSpotAnimations.indexOf(s));
            }
        }
    }

    public void addSpotAnimationCollisionFlags() {
        ArrayList<SpotAnimation> dangerousSpotAnimations = new ArrayList<>(bot.getCombatVariables().getDangerousSpotAnimations());
        for(SpotAnimation s : dangerousSpotAnimations){
            handleSpotAnimation(s);
        }
    }

    private void handleSpotAnimation(SpotAnimation animation) {
        int spotType = getSpotAnimationType(animation.getId());
        if (spotType == 0) return;

        Utils.handleSpotAnimOrObjectFlags(bot, animation.getPosition(), spotType, true);
    }
}
