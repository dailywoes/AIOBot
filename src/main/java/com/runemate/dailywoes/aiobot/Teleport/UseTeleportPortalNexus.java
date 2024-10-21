package com.runemate.dailywoes.aiobot.Teleport;

import com.runemate.dailywoes.aiobot.Data.InputKeys;
import com.runemate.dailywoes.Bot;
import com.runemate.dailywoes.aiobot.Data.TeleportLocations;
import com.runemate.dailywoes.aiobot.Data.TeleportObjects;
import com.runemate.game.api.hybrid.local.hud.interfaces.InterfaceComponent;
import com.runemate.game.api.hybrid.local.hud.interfaces.Interfaces;
import com.runemate.game.api.script.framework.tree.LeafTask;
import com.runemate.game.api.hybrid.input.Keyboard;
import com.runemate.game.api.hybrid.Environment;
import lombok.extern.log4j.Log4j2;

import java.util.regex.Pattern;
import java.util.Objects;

import static com.runemate.dailywoes.aiobot.Utils.Utils.delay;
import static com.runemate.dailywoes.aiobot.Utils.Utils.delayWhileTeleporting;

@Log4j2
public class UseTeleportPortalNexus extends LeafTask {
    private final Bot bot;
    private final TeleportLocations teleport;

    public UseTeleportPortalNexus(Bot bot, TeleportLocations teleport, boolean step) {
        this.bot = bot;
        this.teleport = teleport;
    }

    @Override
    public void execute() {
        log.info("Attempting to teleport to " + teleport.getText());
        delay(450, 600);
        String key = "KEY_";
        InterfaceComponent portalNexus = Interfaces.newQuery().containers(TeleportObjects.valueOf(teleport.getTeleportObject(bot)).getID())
                .texts(Pattern.compile(teleport.getText())).results()
                .first();
        if (portalNexus != null && portalNexus.getText() != null) {
            String value = portalNexus.getText().split(" ")[0].split(":")[0];
            if (Keyboard.pressKey(InputKeys.valueOf(key.concat(value)).getValue())) {
                delay(450, 600);
                if (Objects.equals(teleport.getText(), "Ghorrock")) {
                    InterfaceComponent confirm = Interfaces.newQuery().containers(475).texts("Enter Wilderness").results().first();
                    if (confirm != null) {
                        confirm.click();
                    }
                }
                delay(450, 600);
                delayWhileTeleporting(1800, 2000);
            } else {
                log.info("Unable to press the " + value + " key");
                Objects.requireNonNull(Environment.getBot()).stop("Error: Unable to press the " + value + " key.");
            }
        }
    }
}