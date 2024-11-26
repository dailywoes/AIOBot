package com.runemate.dailywoes.aiobot.Looting;

import com.runemate.dailywoes.Bot;
import com.runemate.dailywoes.aiobot.Utils.SlayerUtils;
import com.runemate.game.api.hybrid.entities.GroundItem;
import com.runemate.game.api.hybrid.entities.definitions.ItemDefinition;
import com.runemate.game.api.hybrid.input.direct.DirectInput;
import com.runemate.game.api.hybrid.input.direct.MenuAction;
import com.runemate.game.api.hybrid.local.hud.interfaces.Inventory;
import com.runemate.game.api.script.framework.tree.LeafTask;
import lombok.AllArgsConstructor;
import lombok.extern.log4j.Log4j2;

import static com.runemate.dailywoes.aiobot.Utils.Utils.*;

@Log4j2
@AllArgsConstructor
public class PickupLoot extends LeafTask {
    private final Bot bot;
    private final GroundItem groundItem;

    @Override
    public void execute() {
        if (groundItem != null) {
            ItemDefinition iDef = groundItem.getDefinition();
            if (iDef != null) {
                log.info("Picking up {} on the floor", groundItem.getDefinition().getName());
                DirectInput.send(MenuAction.forGroundItem(groundItem, "Take"));
                //groundItem.take();
                delay(150, 200);
                delayWhileMoving(600, 600);
                delay(600, 600);
            }
        }
        int foodThreshold = 0;
        if (bot.getConfig().USING_CANNON && !bot.getSlayerVariables().getTask().getCannon().isEmpty()) {
            foodThreshold = 5;
        }
        if (Inventory.isFull() && countFood() <= foodThreshold) {
            SlayerUtils.bankTask(bot);
        }
    }
}