package com.runemate.dailywoes.aiobot.Looting;

import com.runemate.dailywoes.aiobot.Combat.IsThereAvoidableAttack;
import com.runemate.dailywoes.aiobot.Data.Items;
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

@Log4j2
@AllArgsConstructor
public class IsInventoryFull extends BranchTask {
    private final Bot bot;
    private final Player player;
    private final GroundItem item;

    @Override
    public boolean validate() {
        return Inventory.isFull();
    }

    @Override
    public TreeTask successTask() {
        log.info("Inventory is full");
        //TODO if loot is food items, leave on floor
        ItemDefinition iDef = item.getDefinition();
        if (iDef != null) {
            if (Items.valueOf(convertName(iDef.getName())).isFood()) {
                log.info("Ignoring food on floor");
                return new IsThereAvoidableAttack(bot, player);
            } else {
                log.info("Checking if loot is replaceable");
                if (Items.valueOf(convertName(iDef.getName())).getValue()) {
                    return new CanWeMakeSpace(bot, player, item);
                } else if (!Items.valueOf(convertName(iDef.getName())).getValue() && iDef.isNoted()) {
                    return new CanWeMakeSpace(bot, player, item);
                } else {
                    log.info("Ignoring loot");
                    return new IsThereAvoidableAttack(bot, player);
                }
            }
        }
        return new DoNothing();
    }

    @Override
    public TreeTask failureTask() {
        log.info("Inventory is not full");
        ItemDefinition iDef = item.getDefinition();
        if (iDef == null) return new DoNothing();
        String name = iDef.getName();
        if (!Items.valueOf(convertName(name)).getValue() && iDef.isNoted()) {
            log.info("Picking up " + iDef.getName());
            return new PickupLoot(bot, item);
        } else if (!Items.valueOf(convertName(name)).getValue() && (Items.valueOf(convertName(name)).isRune() || Items.valueOf(convertName(name)).isAmmunition())) {
            log.info("Picking up " + iDef.getName());
            return new PickupLoot(bot, item);
        } else if (!Items.valueOf(convertName(name)).getValue() && Items.valueOf(convertName(name)).getAlchable()) {
            log.info("Picking up " + iDef.getName());
            return new PickupLoot(bot, item);
        } else if (Items.valueOf(convertName(name)).getValue()) {
            log.info("Picking up " + iDef.getName());
            return new PickupLoot(bot, item);
        }
        return new DoNothing();
    }
}
