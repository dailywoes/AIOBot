package com.runemate.dailywoes.aiobot.Teleport;

import static com.runemate.dailywoes.aiobot.Utils.PathingUtils.setPathingStateAfterTeleport;
import static com.runemate.dailywoes.aiobot.Utils.Utils.*;

import com.runemate.dailywoes.Bot;
import com.runemate.dailywoes.aiobot.Utility.DoNothing;
import com.runemate.dailywoes.aiobot.Utils.Utils;
import com.runemate.dailywoes.aiobot.Data.TeleportLocations;
import com.runemate.dailywoes.aiobot.Data.TeleportObjects;
import com.runemate.game.api.hybrid.local.hud.interfaces.SpriteItem;

import com.runemate.game.api.script.framework.tree.BranchTask;
import com.runemate.game.api.hybrid.input.direct.DirectInput;
import com.runemate.game.api.hybrid.input.direct.MenuAction;
import com.runemate.game.api.script.framework.tree.TreeTask;
import lombok.extern.log4j.Log4j2;

@Log4j2
public class UseTeleportObjectItem extends BranchTask {

    private final TeleportLocations teleport;
    private final SpriteItem teleportItem;
    private final Bot bot;
    private final boolean step;

    public UseTeleportObjectItem(Bot bot, TeleportLocations teleport, SpriteItem teleportItem, boolean step) {
        this.teleportItem = teleportItem;
        this.teleport = teleport;
        this.step = step;
        this.bot = bot;
    }

    @Override
    public boolean validate() {
        String action = TeleportObjects.valueOf(teleport.getTeleportObject(bot)).getAction();
        DirectInput.send(MenuAction.forSpriteItem(teleportItem, action));
        log.info("teleport is: " + teleport);
        log.info("teleport action is: " + action);
        log.info("teleport has dialog: " + teleport.hasDialog());
        delay(250, 300);
        //DIALOGUE CHECK
        if (teleport.hasDialog()) {
            Utils.handleDialog(teleport.getDialog());
        }
        //TODO wait until user moves
        log.info("Teleporting to " + teleport.getText());
        delay(250, 300);
        delayWhileTeleporting(1800, 2000);
        bot.getCache().remove("RegionBase");
        bot.getCache().remove("CurrentPlane");
        return true;
    }

    @Override
    public TreeTask successTask() {
        if (!step) {
            setPathingStateAfterTeleport(bot);
        }
        return new DoNothing();
    }

    @Override
    public TreeTask failureTask() {
        if (teleportItem.getDefinition() != null) {
            log.info("Failed to use " + teleportItem.getDefinition().getName());
            retry(bot, "Failed to use " + teleportItem.getDefinition().getName());
        }
        return new DoNothing();
    }
}


