package com.runemate.dailywoes.aiobot.Bank;

import com.runemate.dailywoes.Bot;
import com.runemate.dailywoes.aiobot.Utility.DoNothing;
import com.runemate.dailywoes.aiobot.Utils.EquipmentUtils;
import com.runemate.dailywoes.aiobot.Utils.Utils;
import com.runemate.game.api.client.ClientUI;
import com.runemate.game.api.script.framework.tree.BranchTask;
import com.runemate.game.api.script.framework.tree.TreeTask;
import com.runemate.dailywoes.aiobot.Data.GameData.ItemsData;
import lombok.extern.log4j.Log4j2;

import java.util.ArrayList;

@Log4j2
public class HaveEquipment extends BranchTask {

    private final Bot bot;

    public HaveEquipment(Bot bot){
        this.bot = bot;
    }

    @Override
    public boolean validate() {
        return EquipmentUtils.checkIfWeHaveEquipment(bot, bot.getBankVariables().getEquipment());
    }

    @Override
    public TreeTask successTask() {
        return new HaveItems(bot);
    }

    @Override
    public TreeTask failureTask(){
        ArrayList<Integer> indexes = EquipmentUtils.getMissingEquipment(bot, bot.getBankVariables().getEquipment());

        if(EquipmentUtils.equipItemOrVariant(bot, bot.getBankVariables().getEquipment().get(indexes.get(0)))){
            bot.getBankVariables().setDeposit(true);
            return new DoNothing();
        }

        log.info("We do not have all gear.");
        ItemsData.Item item = ItemsData.getItem(bot.getBankVariables().getEquipment().get(indexes.get(0)));
        return new AreWeAtBank(bot, item, 1);
    }
}
