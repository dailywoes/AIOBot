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
        delay(1500, 2000);
        String npcName = NPCsData.getNPC(bot.getConfig().SLAYER_MASTER).getFullName();
        Npc npc = Npcs.newQuery().names(Pattern.compile(npcName)).results().first();
        if (npc != null) {
            if (npc.isVisible()) {
                if (npc.interact("Assignment")) {
                    log.info("Doing action " + "Assignment" + " on " + npcName);
                    delay(1500, 2000);
                    //here is where we check if boss task
                    bot.getSlayerVariables().setState(SlayerStates.SLAYING_SETUP);
                    return;
                }
            } else {
                Camera.turnTo(npc);
            }
        }
        log.info("Unable to find " + npcName);
        retry(bot, "Unable to find " + npcName);
    }
}

