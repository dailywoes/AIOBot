package com.runemate.dailywoes.aiobot.Teleport;

import com.runemate.dailywoes.aiobot.Data.Items;
import com.runemate.dailywoes.Bot;
import com.runemate.dailywoes.aiobot.Utility.DoNothing;
import com.runemate.dailywoes.aiobot.Utils.BankUtils;
import com.runemate.dailywoes.aiobot.Utils.SlayerUtils;
import com.runemate.dailywoes.aiobot.Data.TeleportLocations;
import com.runemate.dailywoes.aiobot.Data.TeleportObjects;
import com.runemate.game.api.client.ClientUI;
import com.runemate.game.api.hybrid.entities.GameObject;
import com.runemate.game.api.hybrid.entities.Npc;
import com.runemate.game.api.hybrid.local.hud.interfaces.SpriteItem;
import com.runemate.game.api.hybrid.local.hud.interfaces.Inventory;
import com.runemate.game.api.hybrid.util.collections.Pair;
import com.runemate.game.api.script.framework.tree.BranchTask;
import com.runemate.game.api.script.framework.tree.TreeTask;
import lombok.extern.log4j.Log4j2;

import static com.runemate.dailywoes.aiobot.Utils.BankUtils.interactBank;
import static com.runemate.dailywoes.aiobot.Utils.BankUtils.interactBanker;
import static com.runemate.dailywoes.aiobot.Utils.Utils.*;

@Log4j2
public class IsTeleportObjectInInventory extends BranchTask {

    private final TeleportLocations teleport;
    private final Bot bot;
    private final boolean step;

    private String teleportItemName;
    private SpriteItem teleportItem;

    public IsTeleportObjectInInventory(Bot bot, TeleportLocations teleport, boolean step){
        this.teleport = teleport;
        this.step = step;
        this.bot = bot;
    }

    @Override
    public boolean validate() {
        teleportItemName = TeleportObjects.valueOf(teleport.getTeleportObject(bot)).getText();
        log.info("Looking for " + teleportItemName + " in Inventory");
        if(Items.valueOf(convertName(teleportItemName)).hasVersions()){
            for(String i : Items.valueOf(convertName(teleportItemName)).getVersions()){
                teleportItem = Inventory.getItems(i).first();
                if(teleportItem != null) break;
            }
        }else{
            teleportItem = Inventory.getItems(teleportItemName).first();
        }
        return (teleportItem != null);
    }

    @Override
    public TreeTask successTask() {
        return new UseTeleportObjectItem(bot, teleport, teleportItem, step);
    }

    @Override
    public TreeTask failureTask() {
        //TODO this needs cleaning
        if(teleportItemName.equals("Varrock teleport") || teleportItemName.equals("Teleport to house")){
            String action = "Bank";
            Pair<GameObject, Npc> bankOptions = BankUtils.getBankOptions();
            if (bankOptions.getLeft() == null && bankOptions.getRight() == null) {
                ClientUI.showAlert(ClientUI.AlertLevel.ERROR, "Did not find " + teleportItemName + " in inventory.");
                stop(bot, "Did not find " + teleportItemName + " in inventory.");
            }else{
                if (bankOptions.getLeft() != null) {
                    interactBank(bot, bankOptions.getLeft(), action);
                } else if (bankOptions.getRight() != null) {
                    interactBanker(bot, bankOptions.getRight(), action);
                }else{
                    //TODO Error catch
                }
                delay(1200, 1200);
                SlayerUtils.bankTask(bot);
            }
        }else{
            SlayerUtils.bankTask(bot);
        }
        return new DoNothing();
    }
}
