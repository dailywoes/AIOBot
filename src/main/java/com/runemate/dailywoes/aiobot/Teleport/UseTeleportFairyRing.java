package com.runemate.dailywoes.aiobot.Teleport;

import static com.runemate.dailywoes.aiobot.Utils.PathingUtils.setPathingStateAfterTeleport;
import static com.runemate.dailywoes.aiobot.Utils.Utils.*;

import com.runemate.dailywoes.Bot;
import com.runemate.dailywoes.aiobot.Utility.DoNothing;
import com.runemate.dailywoes.aiobot.Utils.SlayerUtils;

import com.runemate.game.api.client.ClientUI;
import com.runemate.game.api.hybrid.entities.Player;
import com.runemate.game.api.hybrid.local.hud.interfaces.InterfaceComponent;
import com.runemate.dailywoes.aiobot.Data.TeleportLocations;
import com.runemate.game.api.hybrid.local.hud.interfaces.Interfaces;
import com.runemate.game.api.script.framework.tree.BranchTask;
import com.runemate.game.api.script.framework.tree.TreeTask;
import com.runemate.game.api.hybrid.entities.GameObject;
import com.runemate.game.api.hybrid.region.GameObjects;
import com.runemate.game.api.hybrid.region.Players;
import lombok.extern.log4j.Log4j2;

import java.util.regex.Pattern;

@Log4j2
public class UseTeleportFairyRing extends BranchTask {

    private final TeleportLocations teleport;
    private final Bot bot;

    public UseTeleportFairyRing(Bot bot, TeleportLocations teleport) {
        this.teleport = teleport;
        this.bot = bot;
    }


    @Override
    public boolean validate() {
        Player player = Players.getLocal();
        delayWhileNotIdle(2000, 3000);
        GameObject worldObject = GameObjects.newQuery().names(Pattern.compile("Spiritual Fairy Tree"), Pattern.compile("Fairy ring")).results().first();
        InterfaceComponent fairyInterface = Interfaces.newQuery().actions(Pattern.compile("Confirm")).results().first();
        try {
            if (player != null) {
                if (worldObject != null && fairyInterface != null) {
                    useFairyRing();
                    if (fairyInterface.interact("Confirm")) {
                        log.info("Teleporting to " + teleport.getText());
                        delay(450, 600);
                        delayWhileTeleporting(1800, 2000);
                        bot.getCache().remove("RegionBase");
                        bot.getCache().remove("CurrentPlane");
                        return true;
                    }
                } else {
                    log.info("Unable to find the " + teleport + " option.");
                    retry(bot, "Unable to find the " + teleport + " option.");
                    return false;
                }
            } else {
                log.info("Unable to find the " + teleport + " option.");
                retry(bot, "Unable to find the " + teleport + " option.");
                return false;
            }
        } catch (NullPointerException e) {
            ClientUI.showAlert(ClientUI.AlertLevel.INFO, "Issue entering fairy ring code, resetting task.");
            log.info("Issue entering fairy ring code, resetting task.");
            retry(bot, "Issue entering fairy ring code, resetting task.");
            SlayerUtils.bankTask(bot);
            return false;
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
        return new DoNothing();
    }

    public void useFairyRing() throws NullPointerException {
        InterfaceComponent abcd = Interfaces.newQuery().ids(26083348).results().first();
        InterfaceComponent ijkl = Interfaces.newQuery().ids(26083350).results().first();
        InterfaceComponent pqrs = Interfaces.newQuery().ids(26083352).results().first();
        String[] code = teleport.getText().split(" ");
        int i = 0;
        switch (code[0]) {
            case "A" -> i = 0;
            case "B" -> i = 1;
            case "C" -> i = 2;
            case "D" -> i = 3;
        }
        useTurnFairyRing(abcd, i);
        switch (code[1]) {
            case "I" -> i = 0;
            case "J" -> i = 1;
            case "K" -> i = 2;
            case "L" -> i = 3;
        }
        useTurnFairyRing(ijkl, i);
        switch (code[2]) {
            case "P" -> i = 0;
            case "Q" -> i = 1;
            case "R" -> i = 2;
            case "S" -> i = 3;
        }
        useTurnFairyRing(pqrs, i);
    }

    public void useTurnFairyRing(InterfaceComponent ring, int turns) throws NullPointerException {
        while (turns > 0) {
            ring.interact("Rotate counter-clockwise");
            delayWhileNotIdle(250, 500);
            turns--;
        }
    }
}