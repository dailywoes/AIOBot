package com.runemate.dailywoes.aiobot.Slayer;

import com.runemate.dailywoes.aiobot.BotStates.SlayerStates.SlayerStates;


import com.runemate.dailywoes.aiobot.Data.NPCsData;
import com.runemate.dailywoes.Bot;
import com.runemate.dailywoes.aiobot.Data.TeleportObjects;
import com.runemate.dailywoes.aiobot.Utils.SlayerUtils;
import com.runemate.game.api.hybrid.entities.Npc;
import com.runemate.game.api.hybrid.entities.Player;
import com.runemate.game.api.hybrid.input.direct.DirectInput;
import com.runemate.game.api.hybrid.input.direct.MenuAction;
import com.runemate.game.api.hybrid.local.Camera;
import com.runemate.game.api.hybrid.local.hud.interfaces.InterfaceComponent;
import com.runemate.game.api.hybrid.local.hud.interfaces.Interfaces;
import com.runemate.game.api.hybrid.region.Npcs;
import com.runemate.game.api.hybrid.region.Players;
import com.runemate.game.api.script.framework.tree.LeafTask;
import lombok.AllArgsConstructor;
import lombok.extern.log4j.Log4j2;

import java.util.regex.Pattern;

import static com.runemate.dailywoes.aiobot.Utils.Utils.*;

@Log4j2
@AllArgsConstructor
public class SkipSlayerTask extends LeafTask {
    private final Bot bot;

    @Override
    public void execute() {
        Player player = Players.getLocal();
        //TODO
        String npcName = NPCsData.valueOf(bot.getConfig().SLAYER_MASTER).getName();
        Npc npc = Npcs.newQuery().names(Pattern.compile(npcName)).results().first();
        if (player != null && npc != null) {
            if (npc.isVisible()) {
                if (npc.interact("Rewards")) {
                    log.info("Doing action " + "Rewards" + " on " + npcName);
                    delay(2000, 2500);
                    //(Task Tab)
                    DirectInput.send(MenuAction.builder().identifier(1).param0(6).param1(27918348).opcode(57).build());
                    delay(500, 1000);
                    //(Cancel Task Button)
                    DirectInput.send(MenuAction.builder().identifier(1).param0(0).param1(27918362).opcode(57).build());
                    delay(500, 1000);
                    //(Cancel Task Confirm)
                    InterfaceComponent confirm = Interfaces.newQuery()
                            .texts(Pattern.compile("Confirm")).results()
                            .first();
                    if(confirm != null) confirm.click();
                    //DirectInput.send(MenuAction.builder().identifier(1).param0(55).param1(27918344).opcode(57).build());
                    delay(2000, 2500);
                    //(Close Slayer Master Menu)
                    DirectInput.send(MenuAction.builder().identifier(1).param0(11).param1(27918337).opcode(57).build());
                    delay(500, 1000);
                    bot.getSlayerVariables().setState(SlayerStates.GET_TASK);
                    return;
                }
            } else {
                Camera.turnTo(npc);
            }
        }
        log.info("Unable to find " + npcName);
        retry(bot, "Unable to find " + npcName);
        SlayerUtils.completeTask(bot);
        delayWhileNotIdle(450, 500);
    }
}