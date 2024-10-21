package com.runemate.dailywoes.aiobot.Teleport;

import com.runemate.dailywoes.Bot;
import com.runemate.dailywoes.aiobot.Data.TeleportLocations;
import com.runemate.dailywoes.aiobot.Data.TeleportObjects;
import com.runemate.game.api.hybrid.entities.GameObject;
import com.runemate.game.api.hybrid.local.Camera;
import com.runemate.game.api.hybrid.region.GameObjects;
import com.runemate.game.api.script.framework.tree.LeafTask;
import lombok.extern.log4j.Log4j2;

import java.util.Arrays;
import java.util.regex.Pattern;

import static com.runemate.dailywoes.aiobot.Utils.Utils.*;

@Log4j2
public class UseTeleportObject extends LeafTask {
    private final Bot bot;
    private final TeleportLocations teleport;

    public UseTeleportObject(Bot bot, TeleportLocations teleport) {
        this.bot = bot;
        this.teleport = teleport;
    }

    @Override
    public void execute() {
        TeleportObjects teleportObject = TeleportObjects.valueOf(teleport.getTeleportObject(bot));
        GameObject worldObject;

        //TODO refactor so its in a function

        String action;
        if (teleportObject == TeleportObjects.FAIRY_RING) {
            worldObject = GameObjects.newQuery().names(Pattern.compile("Spiritual Fairy Tree"), Pattern.compile("Fairy ring")).results().first();
        } else if (teleportObject == TeleportObjects.SPIRIT_TREE) {
            worldObject = GameObjects.newQuery().names(Pattern.compile("Spiritual Fairy Tree"), Pattern.compile("Spirit tree")).results().first();
        } else if(teleportObject == TeleportObjects.PORTAL_NEXUS){
            worldObject = GameObjects.newQuery().names(Pattern.compile(TeleportObjects.valueOf(convertName(teleport.getTeleportPortalName(bot))).getText())).results().first();
            if(worldObject == null || worldObject.getPosition() == null){
                worldObject = GameObjects.newQuery().names(Pattern.compile(teleportObject.getText())).results().first();
            }
        } else {
            worldObject = GameObjects.newQuery().names(Pattern.compile(teleportObject.getText())).results().first();
        }

        if (worldObject != null && worldObject.getDefinition() != null) {
            String teleportObjectName = teleport.getTeleportPortalName(bot);
            if(teleportObjectName != null && worldObject.getDefinition().getName().equals(TeleportObjects.valueOf(convertName(teleportObjectName)).getText())){
                action = TeleportObjects.valueOf(convertName(teleport.getTeleportPortalName(bot))).getAction();
            }else{
                action = teleportObject.getAction();
            }
            if (worldObject.isVisible()) {
                if (action != null) {
                    if (Arrays.asList(worldObject.getActiveDefinition().getRawActions()).contains(action)) {
                        log.info("teleport action is: " + teleportObject.getAction());
                        if (worldObject.interact(action)) {
                            delay(250, 500);
                            delayWhileMoving(250, 500);
                            delayWhileNotIdle(250, 500);
                        }
                    } else {
                        if (worldObject.interact(teleportObject.getBackupAction())) {
                            log.info("teleport action is: " + worldObject.interact(teleportObject.getBackupAction()));
                            delay(250, 500);
                            delayWhileMoving(250, 500);
                            delayWhileNotIdle(250, 500);
                        }
                    }
                }
            } else {
                Camera.turnTo(worldObject);
            }
        } else {
            log.info(teleportObject.getText() + " is null.");
            retry(bot, teleportObject.getText() + " is null.");
        }
    }
}