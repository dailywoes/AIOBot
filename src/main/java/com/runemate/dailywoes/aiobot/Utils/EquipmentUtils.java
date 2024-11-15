package com.runemate.dailywoes.aiobot.Utils;

import com.runemate.dailywoes.aiobot.BotStates.SlayerStates.SlayerStates;
import com.runemate.dailywoes.aiobot.Data.GameData.ItemsData;
import com.runemate.dailywoes.Bot;
import com.runemate.game.api.client.ClientUI;
import com.runemate.game.api.hybrid.Environment;
import com.runemate.game.api.hybrid.entities.definitions.ItemDefinition;
import com.runemate.game.api.hybrid.input.direct.DirectInput;
import com.runemate.game.api.hybrid.input.direct.MenuAction;
import com.runemate.game.api.hybrid.local.Skill;
import com.runemate.game.api.hybrid.local.hud.interfaces.Bank;
import com.runemate.game.api.hybrid.local.hud.interfaces.Equipment;
import com.runemate.game.api.hybrid.local.hud.interfaces.Inventory;
import com.runemate.game.api.hybrid.local.hud.interfaces.SpriteItem;
import lombok.extern.log4j.Log4j2;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

import static com.runemate.dailywoes.aiobot.Utils.CombatUtils.getEquipmentByStyle;
import static com.runemate.dailywoes.aiobot.Utils.SlayerUtils.bankTask;
import static com.runemate.dailywoes.aiobot.Utils.Utils.*;

@Log4j2
public class EquipmentUtils {

    public static void equipFairyRingStaff(Bot bot) {
        if (Equipment.contains(ItemsData.getItem("DRAMEN_STAFF").getFullName()) ||
                Equipment.contains(ItemsData.getItem("LUNAR_STAFF").getFullName())) {
            return;
        }

        String staffToEquip = Inventory.contains(ItemsData.getItem("DRAMEN_STAFF").getFullName())
                ? "DRAMEN_STAFF"
                : "LUNAR_STAFF";

        equipItem(bot, ItemsData.getItem(staffToEquip).getFullName(), true);
        Utils.delay(600, 600);
    }

    public static boolean doWeNeedToChangeEquipment(Bot bot, boolean singleItemEquip) {
        ArrayList<Integer> indexes = checkEquipment(bot, bot.getCombatVariables().getEquipment());
        //log.info("Indexes to change are: " + indexes);
        if (indexes.size() != 0) {
            for (int index : indexes) {
                if(bot.getCombatVariables().getDICounter() >= bot.getConfig().DI_COUNTER_THRESHOLD) return false;
                //if (index != 0) delay(50, 50);
                //log.info("equipment is: " + bot.getCombatVariables().getEquipment());
                String item = bot.getCombatVariables().getEquipment().get(index);
                try {
                    if (ItemsData.getItem(item).hasVersions()) {
                        log.info("Item " + item + " has versions");
                        for (String i : ItemsData.getItem(item).getVersionNames()) {
                            if (checkInventory(i)) {
                                if(!equipItem(bot, i, true)){
                                    return false;
                                }
                                //equipItem(bot, i, DI);
                                break;
                            }
                        }
                    } else {
                        if (!equipItem(bot, ItemsData.getItem(item).getFullName(), true)) {
                        //if (!equipItem(bot, Items.valueOf(item).getFullName(), DI)) {
                            return false;
                        }
                    }
                } catch (IllegalArgumentException e) {
                    log.info("case 3");
                    logItemException(bot, e);
                }
                if(singleItemEquip) return true;
            }
        }
        return true;
    }

    public static boolean checkForIllegalEquipmentItems(Bot bot) throws NullPointerException {
        boolean[] es = bot.equipSettings();
        for(int x = 0; x < es.length; x++){
            if(x == 0 && es[0]) return checkIllegalEquipment(bot, new ArrayList<>(List.of(bot.getConfig().getMELEE_EQUIPMENT())));
            if(x == 1 && es[1]) return checkIllegalEquipment(bot, new ArrayList<>(List.of(bot.getConfig().getRANGE_EQUIPMENT())));
            if(x == 2 && es[2]) return checkIllegalEquipment(bot, new ArrayList<>(List.of(bot.getConfig().getMAGIC_EQUIPMENT())));

            if(x == 3 && es[3]) return checkIllegalEquipment(bot, new ArrayList<>(List.of(bot.getConfig().getKALPHITE_EQUIPMENT())));
            if(x == 4 && es[4]) return checkIllegalEquipment(bot, new ArrayList<>(List.of(bot.getConfig().getKALPHITE_QUEEN_P1_EQUIPMENT())));
            if(x == 5 && es[5]) return checkIllegalEquipment(bot, new ArrayList<>(List.of(bot.getConfig().getKALPHITE_QUEEN_P2_EQUIPMENT())));

            if(x == 6 && es[6]) return checkIllegalEquipment(bot, new ArrayList<>(List.of(bot.getConfig().getDRAGON_EQUIPMENT())));

            if(x == 7 && es[7]) return checkIllegalEquipment(bot, new ArrayList<>(List.of(bot.getConfig().getDAGANNOTH_SUPREME_EQUIPMENT())));
            if(x == 8 && es[8]) return checkIllegalEquipment(bot, new ArrayList<>(List.of(bot.getConfig().getDAGANNOTH_PRIME_EQUIPMENT())));
            if(x == 9 && es[9]) return checkIllegalEquipment(bot, new ArrayList<>(List.of(bot.getConfig().getDAGANNOTH_REX_EQUIPMENT())));

            if(x == 10 && es[10]) return checkIllegalEquipment(bot, new ArrayList<>(List.of(bot.getConfig().getDUSK_EQUIPMENT())));
            if(x == 11 && es[11]) return checkIllegalEquipment(bot, new ArrayList<>(List.of(bot.getConfig().getDAWN_EQUIPMENT())));

            if(x == 12 && es[12]) return checkIllegalEquipment(bot, new ArrayList<>(List.of(bot.getConfig().getVORKATH_EQUIPMENT())));
            if(x == 13 && es[13]) return checkIllegalEquipment(bot, new ArrayList<>(List.of(bot.getConfig().getKRAKEN_EQUIPMENT())));
            if(x == 14 && es[14]) return checkIllegalEquipment(bot, new ArrayList<>(List.of(bot.getConfig().getCERBERUS_EQUIPMENT())));
            if(x == 15 && es[15]) return checkIllegalEquipment(bot, new ArrayList<>(List.of(bot.getConfig().getTHERMY_EQUIPMENT())));
            if(x == 16 && es[16]) return checkIllegalEquipment(bot, new ArrayList<>(List.of(bot.getConfig().getHYDRA_EQUIPMENT())));

            if(x == 17 && es[17]) return checkIllegalEquipment(bot, new ArrayList<>(List.of(bot.getConfig().getFIGHT_CAVES_EQUIPMENT())));

            if(x == 18 && es[18]) return checkIllegalEquipment(bot, new ArrayList<>(List.of(bot.getConfig().getINFERNO_EQUIPMENT())));
            if(x == 19 && es[19]) return checkIllegalEquipment(bot, new ArrayList<>(List.of(bot.getConfig().getNIBBLER_FREEZE_EQUIPMENT())));
            if(x == 21 && es[21]) return checkIllegalEquipment(bot, new ArrayList<>(List.of(bot.getConfig().getTEKTON_EQUIPMENT())));
        }
        return true;
    }

    public static boolean checkIllegalEquipment(Bot bot, ArrayList<String> equipment) {
        //log.info("Check equipment items: " + equipment);
        ArrayList<Integer> indexes = new ArrayList<>();
        for (String i : equipment) {
            try {
                if (!i.equals("")) {
                    if (ItemsData.getItem(i).hasVersions()) {
                        boolean flag = false;
                        for (String s : ItemsData.getItem(i).getVersionNames()) {
                            if (Equipment.contains(s)) {
                                flag = true;
                                break;
                            }
                        }
                        if (!flag) {
                            //log.info("equipment missing is: " + i);
                            indexes.add(equipment.indexOf(i));
                        }
                    } else {
                        if (!Equipment.contains(ItemsData.getItem(i).getFullName())) {
                            //log.info("equipment missing is: " + i);
                            indexes.add(equipment.indexOf(i));
                        }
                    }
                }
            } catch (IllegalArgumentException e) {
                String[] invalidItemTrace = String.valueOf(e).split("\\.");
                log.info("Illegal item not supported: " + invalidItemTrace[invalidItemTrace.length - 1] + ", try using something different.");
                ClientUI.showAlert(ClientUI.AlertLevel.WARN, "Error: Illegal item not supported: " + invalidItemTrace[invalidItemTrace.length - 1] + ", try using something different.");
                bot.getSlayerVariables().setState(SlayerStates.SLAYING_SETUP);
                Objects.requireNonNull(Environment.getBot()).pause();
                return false;
            }
        }
        return true;
    }

    public static ArrayList<Integer> checkEquipment(Bot bot, ArrayList<String> equipment) {
        log.info("Check equipment items: " + equipment);
        ArrayList<Integer> indexes = new ArrayList<>();
        for (String i : equipment) {
            try {
                if (!i.equals("")) {
                    log.info("Item is: " + i);
                    if (ItemsData.getItem(i).hasVersions()) {
                        boolean flag = false;
                        for (String s : ItemsData.getItem(i).getVersionNames()) {
                            log.info("Item is: " + s);
                            if (Equipment.contains(s)) {
                                flag = true;
                                break;
                            }
                        }
                        if (!flag) {
                            //log.info("equipment missing is: " + i);
                            indexes.add(equipment.indexOf(i));
                        }
                    } else {
                        if (!Equipment.contains(ItemsData.getItem(i).getFullName())) {
                            //log.info("equipment missing is: " + i);
                            indexes.add(equipment.indexOf(i));
                        }
                    }
                }
            } catch (IllegalArgumentException e) {
                log.info("case 2");
                logItemException(bot, e);
            }
        }
        return indexes;
    }

    public static boolean equipItem(Bot bot, String i, boolean DI) {
        if(Equipment.contains(i)) return true;
        //log.info("Attempting to find: " + i);
        SpriteItem item = Inventory.newQuery().names(i).results().first();
        if (item != null) {
            if (!Bank.isOpen()) {
                //log.info("Attempting to equip: " + i);
                ItemDefinition iDef = item.getDefinition();
                if (iDef != null) {
                    if(iDef.getEquipmentSlot() == Equipment.Slot.WEAPON){
                        SpriteItem worn = Equipment.getItemIn(iDef.getEquipmentSlot());
                        if (worn != null && worn.getDefinition() != null && !worn.getDefinition().isTwoHanded()) {
                            if (iDef.isTwoHanded() && Inventory.isFull()) {
                                String p = ItemsData.getItem(bot.getBankVariables().getHealing()).getFullName();
                                dropFood(bot, p, p);
                            }
                        }
                    }
                }
            }
            for(int x = 0; x < 5; x++){
                if(Inventory.contains(i)){
                    if(DI){
                        if(bot.getCombatVariables().getDICounter() >= bot.getConfig().DI_COUNTER_THRESHOLD) return false;
                        bot.getCombatVariables().setDICounter(bot.getCombatVariables().getDIEquipment() + 1);
                        bot.getCombatVariables().setDICounter(bot.getCombatVariables().getDICounter() + 1);
                        DirectInput.send(MenuAction.forSpriteItem(item, Inventory.EQUIP_ACTIONS));
                    }else{
                        item.click();
                    }
                }
                delayWhileInInventory(25, 150, i);
            }
            return true;
        } else {
            if(convertName(i).equals("DRAMEN_STAFF")){
                bankTask(bot);
            }else if(convertName(i).equals("LUNAR_STAFF")){
                bankTask(bot);
            }
            return false;
        }
    }

    public static boolean itemOrEquipment(String i) {
        if (Objects.equals(i, "Rock hammer")) {
            return false;
        }
        ItemDefinition item = ItemDefinition.get(getItemID(i));
        if (item != null) {
            return item.isEquipable();
        } else {
            return false;
        }
    }

    public static String[] getEquipment(List<SpriteItem> equipmentLoadout) {
        int count = 0;
        String[] equipment = new String[11];
        for(SpriteItem item : equipmentLoadout){
            equipment[count] = convertName((Objects.requireNonNull(item.getDefinition()).getName()));
            //Case for dealing with charged jewellery
            if (equipment[count].contains("D_PLUS")) {
                equipment[count] = equipment[count].split("D_PLUS")[0];
            }
            count++;
        }
        for (int i = count; i < equipment.length; i++) {
            equipment[i] = "";
        }
        return equipment;
    }

    public static int[] getEquipmentIDs(List<SpriteItem> equipmentLoadout) {
        int count = 0;
        int[] equipmentIDs = new int[11];
        for(SpriteItem item : equipmentLoadout){
            equipmentIDs[count] = item.getId();
            count++;
        }
        for (int i = count; i < equipmentIDs.length; i++) {
            equipmentIDs[i] = -1;
        }
        return equipmentIDs;
    }

    public static void replaceEquipment(Bot bot) {
        String[] equipment = getEquipmentByStyle(bot).clone();
        String item = bot.getSlayerVariables().getTask().getItem();
        try {
            if (!Arrays.asList(equipment).contains(item)) {
                ItemDefinition itemDef = ItemDefinition.get(getItemID(ItemsData.getItem(item).getFullName()));
                //log.info("Equipment is: " + Arrays.toString(equipment));
                if (itemDef != null) {
                    for (String i : equipment) {
                        ItemDefinition iDef = ItemDefinition.get(getItemID(ItemsData.getItem(i).getFullName()));
                        if (iDef != null) {
                            if (itemDef.getEquipmentSlot() == iDef.getEquipmentSlot()) {
                                String current = convertName(iDef.getName());
                                log.info("Current is: " + current);
                                String replacement = convertName(itemDef.getName());
                                log.info("Replacement is: " + replacement);
                                int index = Arrays.asList(equipment).indexOf(current);
                                log.info("Index is: " + index);
                                if (index != -1) {
                                    equipment[index] = replacement;
                                }
                                log.info("Equipment is now: " + Arrays.toString(equipment));
                                break;
                            }
                        }
                    }
                }
            } else {
                log.info("Equipment doesn't need replacing");
            }
        } catch (IllegalArgumentException e) {
            log.info("Case 1");
            logItemException(bot, e);
        }
        bot.getCombatVariables().setEquipment(new ArrayList<>(List.of(equipment)));
        bot.getBankVariables().setEquipment(new ArrayList<>(List.of(equipment)));
    }

    public static boolean isAxeInInventory() {
        if ((Skill.WOODCUTTING.getBaseLevel() >= 71) && (Inventory.contains("Crystal axe"))) {
            return true;
        } else if ((Skill.WOODCUTTING.getBaseLevel() >= 61) && (Inventory.contains("Dragon axe"))) {
            return true;
        } else if ((Skill.WOODCUTTING.getBaseLevel() >= 41) && (Inventory.contains("Rune axe"))) {
            return true;
        } else if ((Skill.WOODCUTTING.getBaseLevel() >= 31) && (Inventory.contains("Adamant axe"))) {
            return true;
        } else if ((Skill.WOODCUTTING.getBaseLevel() >= 21) && (Inventory.contains("Mithril axe"))) {
            return true;
        } else if ((Skill.WOODCUTTING.getBaseLevel() >= 11) && (Inventory.contains("Black axe"))) {
            return true;
        } else if ((Skill.WOODCUTTING.getBaseLevel() >= 6) && (Inventory.contains("Steel axe"))) {
            return true;
        } else if ((Skill.WOODCUTTING.getBaseLevel() >= 1) && (Inventory.contains("Iron axe"))) {
            return true;
        } else return (Skill.WOODCUTTING.getBaseLevel() >= 1) && (Inventory.contains("Bronze axe"));
    }
}
