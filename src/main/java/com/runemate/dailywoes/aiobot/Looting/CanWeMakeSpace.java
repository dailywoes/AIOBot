package com.runemate.dailywoes.aiobot.Looting;

import com.runemate.dailywoes.aiobot.Data.GameData.ItemsData;
import com.runemate.dailywoes.Bot;
import com.runemate.dailywoes.aiobot.Utility.DoNothing;
import com.runemate.game.api.hybrid.entities.GroundItem;
import com.runemate.game.api.hybrid.entities.Player;
import com.runemate.game.api.hybrid.entities.definitions.ItemDefinition;
import com.runemate.game.api.hybrid.input.direct.DirectInput;
import com.runemate.game.api.hybrid.input.direct.MenuAction;
import com.runemate.game.api.hybrid.local.hud.interfaces.Inventory;
import com.runemate.game.api.hybrid.local.hud.interfaces.SpriteItem;
import com.runemate.game.api.script.framework.tree.BranchTask;
import com.runemate.game.api.script.framework.tree.TreeTask;
import lombok.extern.log4j.Log4j2;

import static com.runemate.dailywoes.aiobot.Utils.SlayerUtils.bankTask;
import static com.runemate.dailywoes.aiobot.Utils.Utils.*;

@Log4j2
public class CanWeMakeSpace extends BranchTask {
    private final Bot bot;
    private final GroundItem item;

    public CanWeMakeSpace(Bot bot, Player player, GroundItem item) {
        this.item = item;
        this.bot = bot;
    }

    @Override
    public boolean validate() {
        log.info("Checking if we can make space for loot");
        for (SpriteItem i : Inventory.getItems()) {
            ItemDefinition iDef = i.getDefinition();
            if (iDef != null) {
                if (iDef.getName().equals("Vial")) {
                    if(bot.getCombatVariables().getDICounter() >= bot.getConfig().DI_COUNTER_THRESHOLD) return true;
                    DirectInput.send(MenuAction.forSpriteItem(i, "Drop"));
                    delay(200, 400);
                    return true;
                }
            }
        }
        String p = ItemsData.getItem(bot.getBankVariables().getHealing()).getFullName();
        return dropFood(bot, p, p);
    }

    @Override
    public TreeTask successTask() {
        log.info("We should have space for loot");
        return new PickupLoot(bot, item);
    }

    @Override
    public TreeTask failureTask() {
        log.info("No space for loot, banking");
        //TODO loot is very high value
        bankTask(bot);
        return new DoNothing();
    }
}
