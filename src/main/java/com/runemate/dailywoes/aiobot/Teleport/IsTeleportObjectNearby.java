package com.runemate.dailywoes.aiobot.Teleport;

import com.runemate.dailywoes.aiobot.Data.TeleportLocations;
import com.runemate.dailywoes.aiobot.Data.TeleportObjects;
import com.runemate.dailywoes.Bot;
import com.runemate.game.api.hybrid.location.Coordinate;
import com.runemate.game.api.hybrid.util.calculations.Distance;
import com.runemate.game.api.script.framework.tree.BranchTask;

import com.runemate.game.api.script.framework.tree.TreeTask;
import com.runemate.game.api.hybrid.entities.GameObject;
import com.runemate.game.api.hybrid.region.GameObjects;
import com.runemate.game.api.hybrid.entities.Player;
import com.runemate.game.api.hybrid.region.Players;
import lombok.extern.log4j.Log4j2;

import java.util.regex.Pattern;

@Log4j2
public class IsTeleportObjectNearby extends BranchTask {

    private final TeleportLocations teleport;
    private final Bot bot;
    private final boolean step;

    public IsTeleportObjectNearby(Bot bot, TeleportLocations teleport, boolean step){
        this.teleport = teleport;
        this.step = step;
        this.bot = bot;
    }

    @Override
    public boolean validate() {
        Player player = Players.getLocal();
        TeleportObjects teleportObject = TeleportObjects.valueOf(teleport.getTeleportObject(bot));

        GameObject worldObject;

        //REFACTOR TODO

        if(teleportObject == TeleportObjects.FAIRY_RING) {
            worldObject = GameObjects.newQuery().names(Pattern.compile("Spiritual Fairy Tree"), Pattern.compile("Fairy ring")).results().first();
        }else if(teleportObject == TeleportObjects.SPIRIT_TREE){
            worldObject = GameObjects.newQuery().names(Pattern.compile("Spiritual Fairy Tree"), Pattern.compile("Spirit tree")).results().first();
        }else{
            if(teleportObject.getText().equals("Portal Nexus")){
                log.info("Object is: " + teleportObject.getText());
                worldObject = GameObjects.newQuery().names(Pattern.compile(teleportObject.getText())).results().first();
                if(worldObject == null || worldObject.getPosition() == null){
                    worldObject = GameObjects.newQuery().names(Pattern.compile(teleport.getTeleportPortalName(bot))).results().first();
                }
            }else{
                worldObject = GameObjects.newQuery().names(Pattern.compile(teleportObject.getText())).results().first();
            }
        }
        if(player != null && worldObject != null && worldObject.getPosition() != null){
            Coordinate pPos = player.getServerPosition();
            Coordinate oPos = new Coordinate(worldObject.getPosition().getX(), worldObject.getPosition().getY(), pPos.getPlane());
            return (Distance.between(pPos, oPos) < 30);
        }else{
            return false;
        }
    }

    @Override
    public TreeTask successTask() {
        log.info("Teleport object is nearby");
        //TODO POOL CONFIG
        if(true){
            return new DoWeUseRejuvenationPool(bot, teleport);
        }else{
            return new IsTeleportObjectFairyRing(bot, teleport);
        }
    }

    @Override
    public TreeTask failureTask() {
        log.info("Teleport object is not nearby");
        return new IsTeleportObjectInPOH(bot, teleport, step);
    }
}
