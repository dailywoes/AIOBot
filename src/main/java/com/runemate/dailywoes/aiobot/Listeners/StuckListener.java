package com.runemate.dailywoes.aiobot.Listeners;

import com.runemate.dailywoes.Bot;
import com.runemate.game.api.client.ClientUI;
import com.runemate.game.api.hybrid.Scene;
import com.runemate.game.api.hybrid.entities.Player;
import com.runemate.game.api.hybrid.input.Keyboard;
import com.runemate.game.api.hybrid.location.Chunk;
import com.runemate.game.api.hybrid.location.Coordinate;
import com.runemate.game.api.hybrid.region.Players;
import com.runemate.game.api.script.framework.listeners.EngineListener;
import com.runemate.game.api.script.framework.listeners.SkillListener;
import com.runemate.game.api.script.framework.listeners.events.EngineEvent;
import com.runemate.game.api.script.framework.listeners.events.SkillEvent;
import javafx.scene.input.KeyCode;
import lombok.extern.log4j.Log4j2;

import static com.runemate.dailywoes.aiobot.Utils.Utils.delay;
import static com.runemate.dailywoes.aiobot.Utils.Utils.stop;

@Log4j2
public class StuckListener implements EngineListener, SkillListener {

    private final Bot bot;
    private Coordinate currChunkCenter;
    private Coordinate lastChunkCenter;
    private int movementTicks;
    private int experienceTicks;
    private int diLoggedTicks;

    public StuckListener(Bot bot) {
        this.bot = bot;
    }

    public void onExperienceGained(final SkillEvent event) {
        if (event.getChange() > 0) {
            experienceTicks = 0;
        }
    }

    public void onEngineEvent(EngineEvent event) {
        if(event.getType() != EngineEvent.Type.SERVER_TICK) return;
        if (bot != null && !bot.isPaused()) {
            Player player = Players.getLocal();

            if (player != null && player.getServerPosition() != null) {
                Chunk pChunk = Scene.getChunk(player.getServerPosition());
                if(pChunk != null) currChunkCenter = pChunk.getBase();
            }

            if (lastChunkCenter == null || !lastChunkCenter.equals(currChunkCenter)) {
                log.info("New chunk");
                //New chunk reset timer
                lastChunkCenter = currChunkCenter;
                movementTicks = 0;
            }

            if (diLoggedTicks > 180) {
                delay(0, 30000);
                diLoggedTicks = 0;
                Keyboard.pressKey(KeyCode.BACK_SPACE.getCode());
                log.info("Pressing space to prevent DI disconnect");
            }

            if ((experienceTicks > 2400) || (movementTicks > 1200 && experienceTicks > 1200)) {
                ClientUI.showAlert(ClientUI.AlertLevel.ERROR, "Bot seems to be stuck, stopping.");
                stop(bot, "Bot seems to be stuck, stopping.");
            }

            diLoggedTicks++;
            movementTicks++;
            experienceTicks++;
        }
    }
}
