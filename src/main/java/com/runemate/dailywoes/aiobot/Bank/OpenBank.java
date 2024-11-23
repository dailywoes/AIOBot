package com.runemate.dailywoes.aiobot.Bank;

import com.runemate.dailywoes.Bot;

import com.runemate.dailywoes.aiobot.Utils.BankUtils;
import com.runemate.game.api.hybrid.entities.GameObject;
import com.runemate.game.api.hybrid.entities.Npc;
import com.runemate.game.api.hybrid.util.collections.Pair;
import com.runemate.game.api.script.framework.tree.LeafTask;
import lombok.AllArgsConstructor;
import lombok.extern.log4j.Log4j2;

import static com.runemate.dailywoes.aiobot.Utils.BankUtils.interactBank;
import static com.runemate.dailywoes.aiobot.Utils.BankUtils.interactBanker;

@AllArgsConstructor
@Log4j2
public class OpenBank extends LeafTask {
    private final Bot bot;

    @Override
    public void execute() {
        Pair<GameObject, Npc> bankOptions = BankUtils.getBankOptions();
        if (bankOptions.getRight() != null) {
            log.info("Interacting with banker");
            interactBanker(bot, bankOptions.getRight());
        } else if (bankOptions.getLeft() != null) {
            log.info("Interacting with bank");
            interactBank(bot, bankOptions.getLeft());
        } else {
            log.info("Bank not found");
        }
        //TODO Error catch
    }
}
