package com.runemate.dailywoes.aiobot.Teleport;

import com.runemate.dailywoes.Bot;
import com.runemate.dailywoes.aiobot.Utility.DoNothing;
import com.runemate.dailywoes.aiobot.Utils.SlayerUtils;
import com.runemate.game.api.hybrid.local.hud.interfaces.Equipment;
import com.runemate.game.api.hybrid.local.hud.interfaces.InterfaceComponent;
import com.runemate.dailywoes.aiobot.Data.TeleportLocations;
import com.runemate.dailywoes.aiobot.Data.TeleportObjects;
import com.runemate.game.api.hybrid.local.hud.interfaces.Interfaces;
import com.runemate.game.api.hybrid.local.hud.interfaces.Inventory;
import com.runemate.game.api.script.framework.tree.BranchTask;
import com.runemate.game.api.script.framework.tree.TreeTask;
import lombok.extern.log4j.Log4j2;

import static com.runemate.dailywoes.aiobot.Utils.Utils.retry;

@Log4j2
public class IsTeleportObjectMenuOpen extends BranchTask {
    private final TeleportLocations teleport;
    private final Bot bot;
    private final boolean step;

    public IsTeleportObjectMenuOpen(Bot bot, TeleportLocations teleport, boolean step){
        this.teleport = teleport;
        this.step = step;
        this.bot = bot;
    }

    @Override
    public boolean validate() {
        TeleportObjects teleportObject = TeleportObjects.valueOf(teleport.getTeleportObject(bot));
        log.info("TeleportObject is " + teleportObject);
        if(teleportObject.getItem(bot) != null && teleportObject.getItem(bot).equals("DRAMEN_STAFF") &&
                !(Inventory.contains("Dramen staff") || Equipment.contains("Dramen staff") || Inventory.contains("Lunar staff") || Equipment.contains("Lunar staff"))
        ){
            SlayerUtils.bankTask(bot);
        }
        InterfaceComponent Interface_TeleportMenu = Interfaces.newQuery().containers(teleportObject.getID()).results().first();
        return Interface_TeleportMenu != null;
    }

    @Override
    public TreeTask successTask() {
        log.info("Teleport Menu is open");
        switch(TeleportObjects.valueOf(teleport.getTeleportObject(bot))){
            case PORTAL_NEXUS -> {
                log.info("Looking at Portal Nexus menu");
                return new UseTeleportPortalNexus(bot, teleport, step);
            }
            case ORNATE_JEWELLERY_BOX -> {
                log.info("Looking at Ornate Jewellery Box menu");
                return new DoNothing();
                //return new TeleportOrnateJewelleryBox();
            }
            case SPIRIT_TREE -> {
                log.info("Looking at Spirit Tree menu");
                return new UseTeleportSpiritTree(bot, teleport);
            }
            case FAIRY_RING -> {
                log.info("Looking at Fairy Ring menu");
                return new UseTeleportFairyRing(bot, teleport);
            }
//            case SKILLS_NECKLACE -> {
//                LogManager.getLogger(Environment.getBot()).info("Info: Looking at Skills Necklace menu.");
//            }
//            case AMULET_OF_GLORY -> {
//                LogManager.getLogger(Environment.getBot()).info("Info: Looking at Amulet of Glory menu.");
//            }
            default -> {
                log.info("Exception in teleport menu switch case.");
                retry(bot, "Exception in teleport menu switch case.");
                return new DoNothing();
            }
        }
    }

    @Override
    public TreeTask failureTask() {
        log.info("Teleport Menu is NOT open");
        //TODO INCLUDE SIPPING FROM ORNATE POOL
        return new IsTeleportObjectItem(bot, teleport, step);
    }
}