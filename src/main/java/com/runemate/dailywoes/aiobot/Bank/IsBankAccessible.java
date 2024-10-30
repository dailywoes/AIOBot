package com.runemate.dailywoes.aiobot.Bank;

import com.runemate.dailywoes.Bot;
import com.runemate.dailywoes.aiobot.Utility.DoNothing;
import com.runemate.dailywoes.aiobot.Utils.BankUtils;
import com.runemate.dailywoes.aiobot.Utils.SlayerUtils;
import com.runemate.game.api.hybrid.entities.GameObject;
import com.runemate.game.api.hybrid.entities.Npc;
import com.runemate.game.api.hybrid.util.collections.Pair;
import com.runemate.game.api.script.framework.tree.BranchTask;
import com.runemate.game.api.script.framework.tree.TreeTask;
import lombok.AllArgsConstructor;
import lombok.extern.log4j.Log4j2;

@Log4j2
@AllArgsConstructor
public class IsBankAccessible extends BranchTask {
    private final Bot bot;

    @Override
    public boolean validate() {
        Pair<GameObject, Npc> bankOptions = BankUtils.getBankOptions();
        return bankOptions.getLeft() == null && bankOptions.getRight() == null;
    }

    @Override
    public TreeTask successTask() {
        log.info("Bank is not nearby.");
        SlayerUtils.bankTask(bot);
        return new DoNothing();
    }

    @Override
    public TreeTask failureTask() {
        log.info("Bank is nearby but not visible.");
        return new PathBank(bot);
    }
}