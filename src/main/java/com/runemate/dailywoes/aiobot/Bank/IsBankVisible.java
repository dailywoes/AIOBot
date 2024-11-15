package com.runemate.dailywoes.aiobot.Bank;

import com.runemate.dailywoes.Bot;
import com.runemate.dailywoes.aiobot.Data.GameData.ItemsData;
import com.runemate.dailywoes.aiobot.Utils.BankUtils;
import com.runemate.game.api.hybrid.entities.GameObject;
import com.runemate.game.api.hybrid.entities.Npc;
import com.runemate.game.api.hybrid.util.collections.Pair;
import com.runemate.game.api.script.framework.tree.BranchTask;
import com.runemate.game.api.script.framework.tree.TreeTask;
import lombok.AllArgsConstructor;
import lombok.extern.log4j.Log4j2;

@Log4j2
@AllArgsConstructor
public class IsBankVisible extends BranchTask {
    private final Bot bot;
    private final ItemsData.Item item;
    private final int qty;

    @Override
    public boolean validate() {
        Pair<GameObject, Npc> bankOptions = BankUtils.getBankOptions();
        if (bankOptions.getLeft() != null && bankOptions.getLeft().isVisible()) {
            return true;
        } else if(bankOptions.getRight() != null && bankOptions.getRight().isVisible()){
            return true;
        }else{
            return false;
        }
    }

    @Override
    public TreeTask successTask() {
        log.info("Bank is visible.");
        return new IsBankOpen(bot, item, qty);
    }

    @Override
    public TreeTask failureTask() {
        log.info("Bank is not visible, checking if bank is nearby.");
        return new IsBankAccessible(bot);
    }
}
