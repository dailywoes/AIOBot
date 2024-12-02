package com.runemate.dailywoes.aiobot.Listeners.Combat;

import com.runemate.dailywoes.Bot;
import com.runemate.dailywoes.aiobot.Utils.Utils;
import com.runemate.game.api.hybrid.entities.GameObject;
import com.runemate.game.api.hybrid.entities.SpotAnimation;
import com.runemate.game.api.script.framework.listeners.GameObjectListener;
import com.runemate.game.api.script.framework.listeners.events.GameObjectDespawnEvent;
import com.runemate.game.api.script.framework.listeners.events.GameObjectSpawnEvent;

import java.util.ArrayList;

public class GameObjectManager implements GameObjectListener {
    private final Bot bot;

    public GameObjectManager(Bot bot) {
        this.bot = bot;
    }

    @Override
    public void onGameObjectSpawned(GameObjectSpawnEvent event) {
        GameObject object = event.getEventObject();
        if (object == null) return;

        int spotType = getGameObjectType(object.getId());
        if (spotType == 0) return;

        handleGameObjectType(object, spotType, true);
    }

    @Override
    public void onGameObjectDespawned(GameObjectDespawnEvent event) {
        GameObject object = event.getEventObject();
        if (object == null) return;

        int spotType = getGameObjectType(object.getId());
        if (spotType == 0) return;

        handleGameObjectType(object, spotType, false);
    }

    private int getGameObjectType(int id) {
        return switch(id) {
            case 31686, 31687, 31688  -> 3;  // Dawn Energy Sphere Attack
            case 32000 -> 1;  // Vorkath Acid Attack
            default -> 0;
        };
    }

    private void handleGameObjectType(GameObject gameObject, int type, boolean add) {
        switch (type) {
            case 1, 2 -> handleDangerousGameObject(gameObject, add);
            case 3 -> handleEventGameObject(gameObject, add);
        }
    }

    private void handleDangerousGameObject(GameObject gameObject, boolean add) {
        if(add) bot.getCombatVariables().getDangerousGameObjects().add(gameObject);
        else bot.getCombatVariables().getDangerousGameObjects().remove(gameObject);
    }

    private void handleEventGameObject(GameObject gameObject, boolean add) {
        if(add){
            bot.getCombatVariables().getEventObjects().add(gameObject);
            bot.getCombatVariables().setEventStep(1);
        }
        else bot.getCombatVariables().getEventObjects().remove(gameObject);
    }

    public void clearOldGameObjects() {
        ArrayList<GameObject> dangerousGameObjects = new ArrayList<>(bot.getCombatVariables().getDangerousGameObjects());
        for(GameObject o : dangerousGameObjects){
            if(!o.isValid()){
                bot.getCombatVariables().getDangerousGameObjects().remove(dangerousGameObjects.indexOf(o));
            }
        }
    }

    public void addGameObjectCollisionFlags() {
        ArrayList<GameObject> dangerousGameObjects = new ArrayList<>(bot.getCombatVariables().getDangerousGameObjects());
        for(GameObject o : dangerousGameObjects){
            handleGameObject(o, true);
        }
    }

    private void handleGameObject(GameObject object, boolean add) {
        int gameObjectType = getGameObjectType(object.getId());
        if (gameObjectType == 0 || gameObjectType == 3) return;

        Utils.handleSpotAnimOrObjectFlags(bot, object.getPosition(), gameObjectType, add);
    }
}