package com.runemate.dailywoes.aiobot.Looting;

import com.runemate.dailywoes.aiobot.Data.GameData.ItemsData;
import com.runemate.dailywoes.Bot;
import com.runemate.game.api.hybrid.entities.GroundItem;
import com.runemate.game.api.hybrid.entities.Player;
import com.runemate.game.api.hybrid.entities.definitions.ItemDefinition;
import com.runemate.game.api.hybrid.input.direct.DirectInput;
import com.runemate.game.api.hybrid.local.hud.interfaces.Inventory;
import com.runemate.game.api.hybrid.local.hud.interfaces.SpriteItem;
import com.runemate.game.api.script.framework.tree.BranchTask;
import com.runemate.game.api.script.framework.tree.TreeTask;
import lombok.AllArgsConstructor;
import lombok.extern.log4j.Log4j2;

import java.util.Objects;

import static com.runemate.dailywoes.aiobot.Utils.Utils.*;


@Log4j2
@AllArgsConstructor
public class CanWeAlchAnything extends BranchTask {
    private final Bot bot;
    private final Player player;
    private final GroundItem groundItem;

    @Override
    public boolean validate() {
        log.info("Checking if we can alch any items");
        for (SpriteItem i : Inventory.getItems()) {
            ItemDefinition iDef = i.getDefinition();
            if (iDef != null) {
                if (ItemsData.getItem(convertName(iDef.getName())).isAlchable()) {
                    log.info("We can alch {}", iDef.getName());
                    if (Objects.equals(bot.getSlayerVariables().getTask().getSpell(), "HIGH_ALCHEMY")) {
                        if(bot.getCombatVariables().getDICounter() >= bot.getConfig().DI_COUNTER_THRESHOLD - 1) return false;
                        DirectInput.send(getAlchSpell());
                        delay(250, 300);
                        DirectInput.send(getAlchSpellOnItem(i));
                        delay(250, 300);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override
    public TreeTask successTask() {
        if (bot.getSlayerVariables().isBossTask()) {
            return new IsBossInventoryFull(bot, player, groundItem);
        } else {
            return new IsInventoryFull(bot, player, bot.getCombatVariables().getLoot());
        }
    }

    @Override
    public TreeTask failureTask() {
        if (bot.getSlayerVariables().isBossTask()) {
            return new IsBossInventoryFull(bot, player, groundItem);
        } else {
            return new IsInventoryFull(bot, player, bot.getCombatVariables().getLoot());
        }
    }
}