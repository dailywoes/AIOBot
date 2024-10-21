package com.runemate.dailywoes.aiobot.Utility;

import com.runemate.dailywoes.aiobot.BotStates.SlayerStates.SlayerStates;
import com.runemate.dailywoes.Bot;
import com.runemate.dailywoes.aiobot.Utils.PathingUtils;
import com.runemate.game.api.script.framework.tree.LeafTask;
import lombok.AllArgsConstructor;

@AllArgsConstructor
public class handlePathingSetupState extends LeafTask {
    private final Bot bot;

    @Override
    public void execute() {
        switch (bot.getGeneralVariables().getPathingState()) {
            case DONE -> PathingUtils.setMasterPathing(bot);
            case BANK -> PathingUtils.setBankPathing(bot);
            case SLAY -> PathingUtils.setTaskPathing(bot);
            case TELEPORT_DONE, TELEPORT_BANK, TELEPORT_SLAY -> PathingUtils.setTeleportPathing(bot);
        }
        PathingUtils.setPathingListeners(bot);
        switch (bot.getGeneralVariables().getState()) {
            case SLAYING -> bot.getSlayerVariables().setState(SlayerStates.PATHING);
        }
    }
}
