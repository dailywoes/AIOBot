package com.runemate.dailywoes.aiobot.Teleport;

import com.runemate.dailywoes.Bot;
import com.runemate.dailywoes.aiobot.Utility.EquipItems;
import com.runemate.dailywoes.aiobot.Data.TeleportLocations;
import com.runemate.dailywoes.aiobot.Data.TeleportObjects;
import com.runemate.game.api.hybrid.local.hud.interfaces.Equipment;
import com.runemate.game.api.hybrid.local.hud.interfaces.Inventory;
import com.runemate.game.api.script.framework.tree.BranchTask;
import com.runemate.game.api.script.framework.tree.TreeTask;
import com.runemate.dailywoes.aiobot.Data.Items;

public class IsTeleportObjectFairyRing extends BranchTask {

    private final TeleportLocations teleport;
    private final Bot bot;

    public IsTeleportObjectFairyRing(Bot bot, TeleportLocations teleport) {
        this.teleport = teleport;
        this.bot = bot;
    }

    @Override
    public boolean validate() {
        TeleportObjects teleportObject = TeleportObjects.valueOf(teleport.getTeleportObject(bot));
        return teleportObject == TeleportObjects.FAIRY_RING;
    }

    @Override
    public TreeTask successTask() {
        if (bot.getConfig().DIARY_LUMBRIDGE_ELITE) {
            return new UseTeleportObject(bot, teleport);
        } else {
            if (Equipment.contains(Items.valueOf("DRAMEN_STAFF").getFullName()) || Equipment.contains(Items.valueOf("LUNAR_STAFF").getFullName())) {
                return new UseTeleportObject(bot, teleport);
            } else {
                if(Inventory.contains(Items.valueOf("DRAMEN_STAFF").getFullName())){
                    return new EquipItems(bot, Items.valueOf("DRAMEN_STAFF").getFullName());
                }else{
                    return new EquipItems(bot, Items.valueOf("LUNAR_STAFF").getFullName());
                }
            }
        }
    }

    @Override
    public TreeTask failureTask() {
        return new UseTeleportObject(bot, teleport);
    }
}
