package com.runemate.dailywoes.aiobot.Bank;

import com.runemate.dailywoes.aiobot.BotStates.PathingStates.PathingStates;
import com.runemate.dailywoes.aiobot.BotStates.SlayerStates.SlayerStates;
import com.runemate.dailywoes.Bot;
import com.runemate.dailywoes.aiobot.Data.GameData.ItemsData;
import com.runemate.dailywoes.aiobot.Utility.DoNothing;
import com.runemate.dailywoes.aiobot.Utils.BankUtils;
import com.runemate.game.api.hybrid.entities.GameObject;
import com.runemate.game.api.hybrid.entities.Npc;
import com.runemate.game.api.hybrid.util.collections.Pair;
import com.runemate.game.api.script.framework.tree.BranchTask;
import com.runemate.game.api.script.framework.tree.TreeTask;
import lombok.extern.log4j.Log4j2;

@Log4j2
public class AreWeAtBank extends BranchTask {
    private final Bot bot;
    private final ItemsData.Item item;
    private final int qty;

    public AreWeAtBank(Bot bot, ItemsData.Item item, int qty) {
        this.item = item;
        this.qty = qty;
        this.bot = bot;
    }

    @Override
    public boolean validate() {
        Pair<GameObject, Npc> bankOptions = BankUtils.getBankOptions();
        return bankOptions.getLeft() != null || bankOptions.getRight() != null;
//        if (Objects.requireNonNull(bot.getGeneralVariables().getState()) == MainStates.SLAYING) {
//            return createNewArea(bot.getGeneralVariables().getBankParameters()[1].split(", "), 10).contains(player);
//        }
    }

    @Override
    public TreeTask successTask() {
        log.info("We are at the bank.");
        return new IsBankVisible(bot, item, qty);
    }

    @Override
    public TreeTask failureTask() {
        log.info("We are NOT at the bank.");
        bot.getGeneralVariables().setPathingState(PathingStates.BANK);
        bot.getSlayerVariables().setState(SlayerStates.PATHING_SETUP);
        return new DoNothing();
    }
}
