package com.runemate.dailywoes.aiobot.Bank;

import com.runemate.dailywoes.aiobot.BotStates.PathingStates.PathingStates;
import com.runemate.dailywoes.aiobot.BotStates.SlayerStates.SlayerStates;
import com.runemate.dailywoes.Bot;
import com.runemate.dailywoes.aiobot.Utility.DoNothing;
import com.runemate.dailywoes.aiobot.Utils.BankUtils;
import com.runemate.dailywoes.aiobot.Utils.SlayerUtils;

import com.runemate.game.api.script.framework.tree.BranchTask;
import com.runemate.game.api.hybrid.local.hud.interfaces.Bank;
import com.runemate.game.api.script.framework.tree.TreeTask;
import lombok.AllArgsConstructor;
import lombok.extern.log4j.Log4j2;

import static com.runemate.dailywoes.aiobot.Utils.Utils.delay;

@Log4j2
@AllArgsConstructor
public class HaveItems extends BranchTask {

    private final Bot bot;

    @Override
    public boolean validate() {
        return BankUtils.checkIfWeHaveItems(bot);
    }

    @Override
    public TreeTask successTask() {
        log.info("We have all items.");
        Bank.close();
        delay(1200, 1500);
        if (SlayerUtils.checkTask(bot)) {
            bot.getGeneralVariables().setPathingState(PathingStates.DONE);
        } else {
            bot.getGeneralVariables().setPathingState(PathingStates.SLAY);
        }
        bot.getSlayerVariables().setState(SlayerStates.PATHING_SETUP);
        return new DoNothing();
    }

    @Override
    public TreeTask failureTask() {
        log.info("We do not have all items and gear.");
        return new AreWeAtBank(bot, bot.getBankVariables().getCurItem(), bot.getBankVariables().getCurQty());
    }
}
