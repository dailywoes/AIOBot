package com.runemate.dailywoes.aiobot.Teleport;

import com.runemate.dailywoes.aiobot.Data.TeleportLocations;
import com.runemate.dailywoes.aiobot.Data.TeleportObjects;
import com.runemate.dailywoes.Bot;
import com.runemate.game.api.script.framework.tree.BranchTask;
import com.runemate.game.api.script.framework.tree.TreeTask;
import lombok.extern.log4j.Log4j2;

import java.util.Objects;

@Log4j2
public class IsTeleportObjectItem extends BranchTask {

    private final TeleportLocations teleport;
    private final Bot bot;
    private final boolean step;

    public IsTeleportObjectItem(Bot bot, TeleportLocations teleport, boolean step){
        this.teleport = teleport;
        this.step = step;
        this.bot = bot;
    }

    @Override
    public boolean validate() {
        String type = TeleportObjects.valueOf(teleport.getTeleportObject(bot)).getType(bot);
        if(Objects.equals(type, "Item")){
            log.info("Teleport object is item");
            return true;
        }else{
            log.info("Teleport object is NOT item");
            return false;
        }
    }

    @Override
    public TreeTask successTask() {
        return new IsTeleportObjectInInventory(bot, teleport, step);
    }

    @Override
    public TreeTask failureTask() {
        return new IsTeleportObjectNearby(bot, teleport, step);
    }
}
