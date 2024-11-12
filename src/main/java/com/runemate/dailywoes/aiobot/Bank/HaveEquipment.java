package com.runemate.dailywoes.aiobot.Bank;

import com.runemate.dailywoes.Bot;
import com.runemate.dailywoes.aiobot.Data.Item;
import com.runemate.dailywoes.aiobot.Utility.DoNothing;
import com.runemate.dailywoes.aiobot.Utils.EquipmentUtils;
import com.runemate.dailywoes.aiobot.Utils.Utils;
import com.runemate.game.api.client.ClientUI;
import com.runemate.game.api.script.framework.tree.BranchTask;
import com.runemate.game.api.script.framework.tree.TreeTask;
import com.runemate.dailywoes.aiobot.Data.ItemsData;
import lombok.extern.log4j.Log4j2;

import java.util.ArrayList;

@Log4j2
public class HaveEquipment extends BranchTask {

    private final Bot bot;
    private ArrayList<Integer> indexes;

    public HaveEquipment(Bot bot){
        this.bot = bot;
    }

    @Override
    public boolean validate() {
        indexes = EquipmentUtils.checkEquipment(bot, bot.getBankVariables().getEquipment());
        return indexes.isEmpty();
    }

    @Override
    public TreeTask successTask() {
        return new HaveItems(bot);
    }

    @Override
    public TreeTask failureTask(){
        Item item = ItemsData.getItem(bot.getBankVariables().getEquipment().get(indexes.get(0)));
        try{
            if(item.hasVersions()){
                for(String i : item.getVersionNames()){
                    if(Utils.checkInventory(i)){
                        return new EquipEquipment(bot, item);
                    }
                }
                log.info("We do not have all gear.");
                return new AreWeAtBank(bot, item, 1);
            }else{
                if(!Utils.checkInventory(item.getFullName())){
                    log.info("We do not have all gear.");
                    return new AreWeAtBank(bot, item, 1);
                }else{
                    return new EquipEquipment(bot, item);
                }
            }
        }catch(IllegalArgumentException e){
            String[] invalidItemTrace = String.valueOf(e).split("\\.");
            log.info("Illegal item not supported: " + invalidItemTrace[invalidItemTrace.length - 1]);
            ClientUI.showAlert(ClientUI.AlertLevel.ERROR, "Error: Illegal item not supported: " + invalidItemTrace[invalidItemTrace.length - 1]);
            Utils.stop(bot, "Illegal item not supported: " + invalidItemTrace[invalidItemTrace.length - 1]);
        }
        return new DoNothing();
    }
}
