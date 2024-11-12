package com.runemate.dailywoes.aiobot.Looting;

import com.runemate.dailywoes.aiobot.Combat.IsThereEnoughSupplies;
import com.runemate.dailywoes.aiobot.Data.Item;
import com.runemate.dailywoes.aiobot.Data.ItemsData;
import com.runemate.dailywoes.Bot;
import com.runemate.game.api.hybrid.entities.GroundItem;
import com.runemate.game.api.hybrid.entities.Player;
import com.runemate.game.api.hybrid.entities.definitions.ItemDefinition;
import com.runemate.game.api.hybrid.location.Area;
import com.runemate.game.api.hybrid.queries.results.LocatableEntityQueryResults;
import com.runemate.game.api.hybrid.region.GroundItems;
import com.runemate.game.api.script.framework.tree.BranchTask;
import com.runemate.game.api.script.framework.tree.TreeTask;
import lombok.extern.log4j.Log4j2;


import static com.runemate.dailywoes.aiobot.Utils.Utils.convertName;

@Log4j2
public class IsThereBossLoot extends BranchTask {
    private final Bot bot;
    private final Player player;
    private GroundItem groundItem;

    public IsThereBossLoot(Bot bot, Player player) {
        this.player = player;
        this.bot = bot;
    }

    @Override
    public boolean validate() {
        if (player.getArea() != null) {
            Area lootRadius = player.getArea().grow(bot.getConfig().LOOT_RADIUS, bot.getConfig().LOOT_RADIUS);
            LocatableEntityQueryResults<GroundItem> items = GroundItems.newQuery().reachable().within(lootRadius).results().sortByDistance();
            if (!items.isEmpty()) {
                for (GroundItem groundItem : items) {
                    ItemDefinition iDef = groundItem.getDefinition();
                    if (iDef != null) {
                        Item item = ItemsData.getItem(convertName(iDef.getName()));
                        if (ItemsData.dontIgnoreIfBossLoot(item) || !item.isIgnore()) {
                            this.groundItem = groundItem;
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override
    public TreeTask successTask() {
        log.info("There is loot on floor.");
        return new CanWeAlchAnything(bot, player, groundItem);
    }

    @Override
    public TreeTask failureTask() {
        log.info("Checking if there's enough supplies for a fight.");
        return new IsThereEnoughSupplies(bot, player);
    }
}
