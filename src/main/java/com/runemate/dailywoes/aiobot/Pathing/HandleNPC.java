package com.runemate.dailywoes.aiobot.Pathing;

import com.runemate.dailywoes.aiobot.BotStates.SlayerStates.SlayerStates;

import com.runemate.dailywoes.Bot;
import com.runemate.game.api.script.framework.tree.LeafTask;
import com.runemate.dailywoes.aiobot.Data.GameData.NPCsData;
import com.runemate.game.api.hybrid.entities.Npc;
import com.runemate.game.api.hybrid.local.Camera;
import com.runemate.game.api.hybrid.region.Npcs;
import lombok.extern.log4j.Log4j2;

import java.util.regex.Pattern;

import static com.runemate.dailywoes.aiobot.Utils.Utils.*;

@Log4j2
public class HandleNPC extends LeafTask {
    private final Bot bot;
    private final String npcAction;
    private final String npcName;

    public HandleNPC(Bot bot) {
        this.bot = bot;
        npcAction = NPCsData.getNPC(bot.getPathingVariables().getObstacles().get(0)).getAction();
        npcName = NPCsData.getNPC(bot.getPathingVariables().getObstacles().get(0)).getFullName();
    }

    @Override
    public void execute() {
        Npc npc = Npcs.newQuery().names(Pattern.compile(npcName)).results().first();
        if (npc != null) {
            if (npc.isVisible()) {
                handleNPCRetries(npc, 0);
            } else {
                Camera.turnTo(npc);
            }
        } else {
            bot.getSlayerVariables().setState(SlayerStates.PATHING_SETUP);
            log.info("Unable to find " + npcName);
            retry(bot, "Unable to find " + npcName);
        }
    }

    public void handleNPCRetries(Npc npc, int retry){
        if (retry >= 3) return;
        if (npc.interact(npcAction)) {
            delay(450, 500);
            delayWhileMoving(2500, 3000);
            if(!processAction(bot, "Doing action", npcAction, npcName)){
                handleNPCRetries(npc, retry + 1);
            }
        }
    }
}

