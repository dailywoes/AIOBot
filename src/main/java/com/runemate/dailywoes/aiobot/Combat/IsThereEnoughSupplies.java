package com.runemate.dailywoes.aiobot.Combat;

import com.runemate.dailywoes.Bot;
import com.runemate.dailywoes.aiobot.Utility.DoNothing;

import com.runemate.dailywoes.aiobot.Utils.ItemUtils;
import com.runemate.game.api.hybrid.entities.Player;
import com.runemate.game.api.script.framework.tree.BranchTask;
import com.runemate.game.api.script.framework.tree.TreeTask;
import lombok.AllArgsConstructor;
import lombok.extern.log4j.Log4j2;

import static com.runemate.dailywoes.aiobot.Utils.SlayerUtils.bankTask;
import static com.runemate.dailywoes.aiobot.Utils.Utils.countFood;

@Log4j2
@AllArgsConstructor
public class IsThereEnoughSupplies extends BranchTask {
    private final Bot bot;
    private final Player player;

    @Override
    public boolean validate() {
        //TODO bug here
        if(!bot.getParams()[2].equals("0")) return true;
        if(bot.getCombatVariables().isBankSupplies()){
            bot.getCombatVariables().setBankSupplies(false);
            bankTask(bot);
        }
        if(bot.getBankVariables().getHealing() == null) return true;
        if(bot.getBankVariables().getHealing().equals("NONE")) return true;
        return (ItemUtils.isThereFoodOnGround(bot, player) ||
                (countFood() > bot.getBankVariables().getHealingEscapeQty()));
    }

    @Override
    public TreeTask successTask() {
        return new IsThereStartingAction(bot, player);
    }

    @Override
    public TreeTask failureTask() {
        bankTask(bot);
        return new DoNothing();
    }
}
