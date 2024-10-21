package com.runemate.dailywoes.aiobot.Teleport;

import com.runemate.dailywoes.aiobot.Data.InputKeys;
import com.runemate.dailywoes.Bot;
import com.runemate.dailywoes.aiobot.Utility.DoNothing;

import com.runemate.dailywoes.aiobot.Data.TeleportLocations;
import com.runemate.dailywoes.aiobot.Data.TeleportObjects;
import com.runemate.game.api.hybrid.entities.GameObject;
import com.runemate.game.api.hybrid.input.Keyboard;
import com.runemate.game.api.hybrid.local.hud.interfaces.InterfaceComponent;
import com.runemate.game.api.hybrid.local.hud.interfaces.Interfaces;
import com.runemate.game.api.hybrid.region.GameObjects;
import com.runemate.game.api.script.framework.tree.BranchTask;
import com.runemate.game.api.script.framework.tree.TreeTask;
import lombok.extern.log4j.Log4j2;

import java.util.regex.Pattern;

import static com.runemate.dailywoes.aiobot.Utils.PathingUtils.setPathingStateAfterTeleport;
import static com.runemate.dailywoes.aiobot.Utils.Utils.*;

@Log4j2
public class UseTeleportSpiritTree extends BranchTask {

    private final TeleportLocations teleport;
    private final Bot bot;

    public UseTeleportSpiritTree(Bot bot, TeleportLocations teleport){
        this.teleport = teleport;
        this.bot = bot;
    }


    @Override
    public boolean validate() {
        String key = "KEY_";
        TeleportObjects teleportObject = TeleportObjects.valueOf(teleport.getTeleportObject(bot));
        GameObject spiritTree = GameObjects.newQuery().names(Pattern.compile(teleportObject.getText())).results().first();
        InterfaceComponent spiritTreeMenu = Interfaces.newQuery().containers(TeleportObjects.valueOf(teleport.getTeleportObject(bot)).getID())
                .texts(Pattern.compile(teleport.getText())).results()
                .first();
        if(spiritTree != null && spiritTreeMenu != null && spiritTreeMenu.getText() != null) {
            String value = spiritTreeMenu.getText().split(" ")[0].split(":")[0];
            if (Keyboard.pressKey(InputKeys.valueOf(key.concat(value)).getValue())) {
                log.info("Teleporting to " + teleport.getText());
                delay(450, 600);
                delayWhileTeleporting(1800, 2000);
                bot.getCache().remove("RegionBase");
                bot.getCache().remove("CurrentPlane");
                return true;
            } else {
                log.info("Unable to press the " + value + " key");
                retry(bot, "Unable to press the " + value + " key");
            }
        }
        return false;
    }

    @Override
    public TreeTask successTask() {
        setPathingStateAfterTeleport(bot);
        return new DoNothing();
    }

    @Override
    public TreeTask failureTask() {
        return null;
    }
}