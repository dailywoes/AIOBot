package com.runemate.dailywoes.aiobot.Slayer;

import static com.runemate.dailywoes.aiobot.Utils.Utils.delay;
import static com.runemate.dailywoes.aiobot.Utils.Utils.retry;


import com.runemate.dailywoes.aiobot.BotStates.SlayerStates.SlayerStates;
import com.runemate.dailywoes.Bot;
import com.runemate.game.api.script.framework.tree.LeafTask;
import com.runemate.dailywoes.aiobot.Data.GameData.NPCsData;
import com.runemate.game.api.hybrid.entities.Npc;
import com.runemate.game.api.hybrid.local.Camera;
import com.runemate.game.api.hybrid.region.Npcs;
import lombok.AllArgsConstructor;
import lombok.extern.log4j.Log4j2;

import java.util.regex.Pattern;

@Log4j2
@AllArgsConstructor
public class GetSlayerTask extends LeafTask {
    private final Bot bot;


    @Override
    public void execute() {
        delay(600, 1200);

        Npc slayerMaster = findSlayerMaster();
        if (slayerMaster == null) {
            handleFailedInteraction();
            return;
        }

        interactWithSlayerMaster(slayerMaster);
    }

    private Npc findSlayerMaster() {
        String masterName = NPCsData.getNPC(bot.getConfig().SLAYER_MASTER).getFullName();
        return Npcs.newQuery()
                .names(Pattern.compile(masterName))
                .results()
                .first();
    }

    private void interactWithSlayerMaster(Npc master) {
        if (!master.isVisible()) Camera.turnTo(master);

        if (master.interact("Assignment")) {
            log.info("Doing action Assignment on {}", master.getName());
            bot.getSlayerVariables().setState(SlayerStates.SLAYING_SETUP);
            delay(600, 1200);
        }
    }

    private void handleFailedInteraction() {
        String masterName = NPCsData.getNPC(bot.getConfig().SLAYER_MASTER).getFullName();
        log.info("Unable to find {}", masterName);
        retry(bot, "Unable to find " + masterName);
    }
}

