package com.runemate.dailywoes.aiobot.Looting;

import com.runemate.dailywoes.aiobot.Combat.IsThereEnoughSupplies;
import com.runemate.dailywoes.aiobot.Data.GameData.ItemsData;
import com.runemate.dailywoes.Bot;
import com.runemate.dailywoes.aiobot.Utility.DoNothing;
import com.runemate.game.api.hybrid.entities.GroundItem;
import com.runemate.game.api.hybrid.entities.Player;
import com.runemate.game.api.hybrid.entities.definitions.ItemDefinition;
import com.runemate.game.api.hybrid.local.hud.interfaces.Inventory;
import com.runemate.game.api.script.framework.tree.BranchTask;
import com.runemate.game.api.script.framework.tree.TreeTask;
import lombok.AllArgsConstructor;
import lombok.extern.log4j.Log4j2;

import static com.runemate.dailywoes.aiobot.Utils.Utils.convertName;
import static com.runemate.dailywoes.aiobot.Utils.Utils.haveFood;

@Log4j2
@AllArgsConstructor
public class IsBossInventoryFull extends BranchTask {
    private final Bot bot;
    private final Player player;
    private final GroundItem groundItem;

    @Override
    public boolean validate() {
        return Inventory.isFull();
    }

    @Override
    public TreeTask successTask() {
        //TODO if loot is food items, leave on floor
        ItemDefinition iDef = groundItem.getDefinition();
        if (iDef != null) {
            if (ItemsData.getItem(convertName(iDef.getName())).isFood()) {
                if (!haveFood(ItemsData.getItem(bot.getBankVariables().getHealing()).getFullName())) {
                    log.info("Do we have room for food on floor.");
                    return new CanWeMakeSpace(bot, player, groundItem);
                } else {
                    log.info("Ignoring food on floor.");
                    return new IsThereEnoughSupplies(bot, player);
                }
            } else {
                log.info("Checking if loot is replaceable.");
                if (ItemsData.getItem(convertName(iDef.getName())).isValue()) {
                    return new CanWeMakeSpace(bot, player, groundItem);
                } else if (!ItemsData.getItem(convertName(iDef.getName())).isValue() && iDef.isNoted()) {
                    return new CanWeMakeSpace(bot, player, groundItem);
                } else {
                    log.info("Ignoring loot.");
                    return new IsThereEnoughSupplies(bot, player);
                }
            }
        }
        return new DoNothing();
    }

    @Override
    public TreeTask failureTask() {
        ItemDefinition iDef = groundItem.getDefinition();
        if (iDef != null) {
            log.info("Picking up " + iDef.getName());
        }
        return new PickupLoot(bot, groundItem);
    }
}
