package com.runemate.dailywoes.aiobot.Utils;

import com.runemate.dailywoes.aiobot.Data.GameData.ItemsData;
import com.runemate.dailywoes.Bot;
import com.runemate.dailywoes.aiobot.Data.SettingsData.AttackStyles.AttackStyles;
import com.runemate.game.api.hybrid.entities.definitions.ItemDefinition;
import com.runemate.game.api.hybrid.input.direct.DirectInput;
import com.runemate.game.api.hybrid.input.direct.MenuAction;
import com.runemate.game.api.hybrid.local.Skill;
import com.runemate.game.api.hybrid.local.hud.interfaces.Bank;
import com.runemate.game.api.hybrid.local.hud.interfaces.Equipment;
import com.runemate.game.api.hybrid.local.hud.interfaces.Inventory;
import com.runemate.game.api.hybrid.local.hud.interfaces.SpriteItem;
import lombok.extern.log4j.Log4j2;

import java.util.*;
import java.util.stream.Stream;

import static com.runemate.dailywoes.aiobot.Utils.SlayerUtils.bankTask;
import static com.runemate.dailywoes.aiobot.Utils.Utils.*;

@Log4j2
public class EquipmentUtils {

    public static void equipFairyRingStaff(Bot bot) {
        if (Equipment.contains(ItemsData.getItem("DRAMEN_STAFF").getName()) ||
                Equipment.contains(ItemsData.getItem("LUNAR_STAFF").getName())) {
            return;
        }

        String staffToEquip = Inventory.contains(ItemsData.getItem("DRAMEN_STAFF").getName())
                ? "DRAMEN_STAFF"
                : "LUNAR_STAFF";

        equipItem(bot, ItemsData.getItem(staffToEquip).getName(), true);
        Utils.delay(600, 600);
    }

    public static boolean doWeNeedToChangeEquipment(Bot bot, boolean singleItemEquip) {
        ArrayList<Integer> itemIndexesToChange = getMissingEquipment(bot, bot.getCombatVariables().getEquipment());
        if (itemIndexesToChange.isEmpty()) return true;

        return handleEquipmentChanges(bot, itemIndexesToChange, singleItemEquip);
    }

    private static boolean handleEquipmentChanges(Bot bot, ArrayList<Integer> indexes, boolean singleItemEquip) {
        for (int index : indexes) {
            if (bot.getCombatVariables().getDICounter() >= bot.getConfig().DI_COUNTER_THRESHOLD) return false;
            String itemToEquip = bot.getCombatVariables().getEquipment().get(index);

            if (!equipItemOrVariant(bot, itemToEquip)) return false;
            if (singleItemEquip) return true;
        }
        return true;
    }

    private static boolean isEquipmentMissing(String itemName) {
        ItemsData.Item item = ItemsData.getItem(itemName);
        log.info("Checking if we have item: {}", itemName);

        if (item.hasVariants()) {
            log.info("Item has variants");
            return !hasAnyVariantEquipped(item);
        }

        return !Equipment.contains(item.getName());
    }

    public static boolean equipItemOrVariant(Bot bot, String itemName) {
        ItemsData.Item item = ItemsData.getItem(itemName);
        log.info("Attempting to equip item: {}", itemName);

        if (item.hasVariants()) {
            log.info("Item has variants");
            return equipFirstAvailableVariant(bot, item);
        }

        return equipItem(bot, item.getName(), true);
    }


    private static boolean equipFirstAvailableVariant(Bot bot, ItemsData.Item item) {
        log.info("Item {} has versions", item);

        for (String variant : item.getVariantNames()) {
            if (Inventory.contains(variant)) return equipItem(bot, variant, true);
        }

        log.info("Couldn't find a variant for {}", item);
        return false;
    }

    public static boolean checkForIllegalEquipmentItems(Bot bot) throws NullPointerException {
        boolean[] equipmentSettings = bot.equipSettings();
        Map<Integer, ArrayList<String>> equipmentConfigs = createEquipmentConfigMap(bot);

        for (int index = 0; index < equipmentSettings.length; index++) {
            if (!equipmentSettings[index]) {
                continue;
            }

            ArrayList<String> equipment = equipmentConfigs.get(index);
            if (equipment != null && !checkIllegalEquipment(bot, equipment)) {
                return false;
            }
        }

        return true;
    }

    private static Map<Integer, ArrayList<String>> createEquipmentConfigMap(Bot bot) {
        Map<Integer, ArrayList<String>> configs = new HashMap<>();

        configs.put(0, new ArrayList<>(List.of(bot.getConfig().getMELEE_EQUIPMENT())));
        configs.put(1, new ArrayList<>(List.of(bot.getConfig().getRANGE_EQUIPMENT())));
        configs.put(2, new ArrayList<>(List.of(bot.getConfig().getMAGIC_EQUIPMENT())));

        configs.put(3, new ArrayList<>(List.of(bot.getConfig().getKALPHITE_EQUIPMENT())));
        configs.put(4, new ArrayList<>(List.of(bot.getConfig().getKALPHITE_QUEEN_P1_EQUIPMENT())));
        configs.put(5, new ArrayList<>(List.of(bot.getConfig().getKALPHITE_QUEEN_P2_EQUIPMENT())));

        configs.put(6, new ArrayList<>(List.of(bot.getConfig().getDRAGON_EQUIPMENT())));

        configs.put(7, new ArrayList<>(List.of(bot.getConfig().getDAGANNOTH_SUPREME_EQUIPMENT())));
        configs.put(8, new ArrayList<>(List.of(bot.getConfig().getDAGANNOTH_PRIME_EQUIPMENT())));
        configs.put(9, new ArrayList<>(List.of(bot.getConfig().getDAGANNOTH_REX_EQUIPMENT())));

        configs.put(10, new ArrayList<>(List.of(bot.getConfig().getDUSK_EQUIPMENT())));
        configs.put(11, new ArrayList<>(List.of(bot.getConfig().getDAWN_EQUIPMENT())));

        configs.put(12, new ArrayList<>(List.of(bot.getConfig().getVORKATH_EQUIPMENT())));
        configs.put(13, new ArrayList<>(List.of(bot.getConfig().getKRAKEN_EQUIPMENT())));
        configs.put(14, new ArrayList<>(List.of(bot.getConfig().getCERBERUS_EQUIPMENT())));
        configs.put(15, new ArrayList<>(List.of(bot.getConfig().getTHERMY_EQUIPMENT())));
        configs.put(16, new ArrayList<>(List.of(bot.getConfig().getHYDRA_EQUIPMENT())));

        configs.put(17, new ArrayList<>(List.of(bot.getConfig().getFIGHT_CAVES_EQUIPMENT())));

        configs.put(18, new ArrayList<>(List.of(bot.getConfig().getINFERNO_EQUIPMENT())));
        configs.put(19, new ArrayList<>(List.of(bot.getConfig().getNIBBLER_FREEZE_EQUIPMENT())));
        configs.put(21, new ArrayList<>(List.of(bot.getConfig().getTEKTON_EQUIPMENT())));

        return configs;
    }

    public static boolean checkIllegalEquipment(Bot bot, ArrayList<String> equipment) {
        for (String itemName : equipment) {
            if (itemName.isEmpty()) continue;

            try {
                if (isItemIllegal(itemName)) return false;
            } catch (IllegalArgumentException e) {
                logItemException(bot, e);
                return false;
            }
        }
        return true;
    }


    private static boolean hasAnyVariantEquipped(ItemsData.Item item) {
        return Stream.of(item.getVariantNames()).anyMatch(Equipment::contains);
    }

    private static boolean hasAnyVariantInInventory(ItemsData.Item item) {
        return Stream.of(item.getVariantNames()).anyMatch(Inventory::contains);
    }

    private static String getAnyVariantInInventory(ItemsData.Item item) {
        return Stream.of(item.getVariantNames()).filter(Inventory::contains).findFirst().orElse(null);
    }

    public static boolean checkIfWeHaveEquipment(Bot bot, ArrayList<String> equipment) {
        log.info("Check equipment items: {}", equipment);
        if (equipment.isEmpty()) return true;

        for (String itemName : equipment) {
            if (itemName.isEmpty()) continue;

            if (isEquipmentMissing(itemName)) {
                return false;
            }
        }

        return true;
    }

    public static ArrayList<Integer> getMissingEquipment(Bot bot, ArrayList<String> equipment) {
        log.info("Check equipment items: {}", equipment);
        ArrayList<Integer> missingIndexes = new ArrayList<>();
        if (equipment.isEmpty()) return missingIndexes;

        for (String itemName : equipment) {
            if (itemName.isEmpty()) continue;

            if (isEquipmentMissing(itemName)) {
                missingIndexes.add(equipment.indexOf(itemName));
            }
        }

        return missingIndexes;
    }

    private static boolean isItemIllegal(String itemName) {
        ItemsData.Item item = ItemsData.getItem(itemName);
        return item == null;
    }

    public static boolean equipItem(Bot bot, String itemName, boolean useDI) {
        if (Equipment.contains(itemName)) return true;

        SpriteItem item = Inventory.newQuery().names(itemName).results().first();
        if (item == null) {
            handleMissingItem(bot, itemName);
            return false;
        }

        if (!Bank.isOpen()) handleTwoHandedWeapon(bot, item);

        return attemptEquip(bot, item, itemName, useDI);
    }

    private static void handleMissingItem(Bot bot, String itemName) {
//        if (convertName(itemName).equals("DRAMEN_STAFF") ||
//                convertName(itemName).equals("LUNAR_STAFF")) {
//            bankTask(bot);
//        }
//        return false;
        log.info("Item not found: {}, banking.", itemName);
        if(!Bank.isOpen()) bankTask(bot);
    }

    private static void handleTwoHandedWeapon(Bot bot, SpriteItem item) {
        ItemDefinition itemDef = item.getDefinition();
        if (itemDef == null || itemDef.getEquipmentSlot() != Equipment.Slot.WEAPON) {
            return;
        }

        SpriteItem currentWeapon = Equipment.getItemIn(itemDef.getEquipmentSlot());
        if (currentWeapon == null || currentWeapon.getDefinition() == null ||
                currentWeapon.getDefinition().isTwoHanded()) {
            return;
        }

        if (itemDef.isTwoHanded() && Inventory.isFull()) {
            String foodName = ItemsData.getItem(bot.getBankVariables().getHealing()).getName();
            dropFood(bot, foodName, foodName);
        }
    }

    private static boolean attemptEquip(Bot bot, SpriteItem item, String itemName, boolean useDI) {
        for (int attempt = 0; attempt < 5; attempt++) {
            if (!Inventory.contains(itemName)) continue;

            if (useDI) {
                if (bot.getCombatVariables().getDICounter() >= bot.getConfig().DI_COUNTER_THRESHOLD) {
                    return false;
                }
                bot.getCombatVariables().setDICounter(bot.getCombatVariables().getDIEquipment() + 1);
                bot.getCombatVariables().setDICounter(bot.getCombatVariables().getDICounter() + 1);
                DirectInput.send(MenuAction.forSpriteItem(item, Inventory.EQUIP_ACTIONS));
            } else {
                if(Bank.isOpen()){
                    item.interact(Inventory.EQUIP_ACTIONS);
                }else{
                    item.click();
                }
            }

            if(Bank.isOpen()) delayWhileInInventory(150, 300, itemName);
            else delayWhileInInventory(25, 150, itemName);
        }
        return true;
    }

    public static boolean itemOrEquipment(String i) {
        if (Objects.equals(i, "Rock hammer")) return false;

        ItemDefinition item = ItemDefinition.get(getItemID(i));

        if (item != null) return item.getEquipmentSlot() != null;

        return false;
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
        String replacementItem = bot.getSlayerVariables().getTask().getItem();
        String[] equipment = getEquipmentByStyle(bot).clone();

        if (Arrays.asList(equipment).contains(replacementItem)) return;
        try {
            ItemDefinition replacementItemDef = ItemDefinition.get(getItemID(ItemsData.getItem(replacementItem).getName()));
            if (replacementItemDef == null) return;

            for (String equipmentItem : equipment) {
                ItemDefinition equipmentItemDef = ItemDefinition.get(getItemID(ItemsData.getItem(equipmentItem).getName()));
                if (equipmentItemDef == null) return;

                if (replacementItemDef.getEquipmentSlot() == equipmentItemDef.getEquipmentSlot()) {
                    String replacement = convertName(replacementItemDef.getName());
                    String current = convertName(equipmentItemDef.getName());
                    log.info("Replacement is: {}", replacement);
                    log.info("Current is: {}", current);

                    int index = Arrays.asList(equipment).indexOf(current);
                    if (index != -1) equipment[index] = replacement;

                    log.info("Equipment is now: {}", Arrays.toString(equipment));
                    break;
                }
            }
        } catch (IllegalArgumentException e) {
            log.info("Case 1");
            logItemException(bot, e);
        }
        bot.getCombatVariables().setEquipment(new ArrayList<>(List.of(equipment)));
        bot.getBankVariables().setEquipment(new ArrayList<>(List.of(equipment)));
    }

    public static boolean isAxeInInventory() {
        int woodcuttingLevel = Skill.WOODCUTTING.getBaseLevel();

        return checkAxeTier(woodcuttingLevel);
    }

    public static boolean isPickaxeInInventory() {
        int miningLevel = Skill.MINING.getBaseLevel();

        return checkPickaxeTier(miningLevel);
    }

    private static boolean checkAxeTier(int level) {
        if (level >= 71 && Inventory.contains("Crystal axe")) return true;
        if (level >= 61 && Inventory.contains("Dragon axe")) return true;
        if (level >= 41 && Inventory.contains("Rune axe")) return true;
        if (level >= 31 && Inventory.contains("Adamant axe")) return true;
        if (level >= 21 && Inventory.contains("Mithril axe")) return true;
        if (level >= 11 && Inventory.contains("Black axe")) return true;
        if (level >= 6  && Inventory.contains("Steel axe")) return true;
        if (level >= 1  && Inventory.contains("Iron axe")) return true;
        return level >= 1 && Inventory.contains("Bronze axe");
    }

    private static boolean checkPickaxeTier(int level) {
        if (level >= 71 && Inventory.contains("Crystal pickaxe")) return true;
        if (level >= 61 && Inventory.contains("Dragon pickaxe")) return true;
        if (level >= 41 && Inventory.contains("Rune pickaxe")) return true;
        if (level >= 31 && Inventory.contains("Adamant pickaxe")) return true;
        if (level >= 21 && Inventory.contains("Mithril pickaxe")) return true;
        if (level >= 11 && Inventory.contains("Black pickaxe")) return true;
        if (level >= 6  && Inventory.contains("Steel pickaxe")) return true;
        if (level >= 1  && Inventory.contains("Iron pickaxe")) return true;
        return level >= 1 && Inventory.contains("Bronze pickaxe");
    }

    public static String[] getEquipmentByStyle(Bot bot) {
        if (bot.getCombatVariables().getStyle() == null) {
            bot.getCombatVariables().setStyle(AttackStyles.MELEE);
        }

        return switch (bot.getCombatVariables().getStyle()) {
            case MELEE -> handleMeleeEquipment(bot);
            case RANGE -> handleRangeEquipment(bot);
            case MAGIC -> handleMagicEquipment(bot);
            case KALPHITE -> handleKalphiteEquipment(bot);
            case KALPHITE_QUEEN_P1 -> handleKalphiteQueenP1Equipment(bot);
            case KALPHITE_QUEEN_P2 -> handleKalphiteQueenP2Equipment(bot);
            case DRAGON -> handleDragonEquipment(bot);
            case DAGANNOTH_SUPREME -> handleDagannothSupremeEquipment(bot);
            case DAGANNOTH_PRIME -> handleDagannothPrimeEquipment(bot);
            case DAGANNOTH_REX -> handleDagannothRexEquipment(bot);
            case DUSK -> handleDuskEquipment(bot);
            case DAWN -> handleDawnEquipment(bot);
            case VORKATH -> handleVorkathEquipment(bot);
            case KRAKEN -> handleKrakenEquipment(bot);
            case CERBERUS -> handleCerberusEquipment(bot);
            case THERMY -> handleThermyEquipment(bot);
            case HYDRA -> handleHydraEquipment(bot);
            case FIGHT_CAVES -> handleFightCavesEquipment(bot);
            case INFERNO -> handleInfernoEquipment(bot);
            case NIBBLER_FREEZE -> handleNibblerFreezeEquipment(bot);
            case INFERNO_DEFENSIVE -> handleInfernoDefensiveEquipment(bot);
            case INFERNO_HYBRID -> handleInfernoHybridEquipment(bot);
            case TEKTON -> handleTektonEquipment(bot);
        };
    }

    private static String[] handleMeleeEquipment(Bot bot) {
        bot.getBankVariables().setMelee(true);
        return bot.getConfig().MELEE_EQUIPMENT;
    }

    private static String[] handleRangeEquipment(Bot bot) {
        bot.getBankVariables().setRange(true);
        return bot.getConfig().RANGE_EQUIPMENT;
    }

    private static String[] handleMagicEquipment(Bot bot) {
        bot.getBankVariables().setMagic(true);
        return bot.getConfig().MAGIC_EQUIPMENT;
    }

    private static String[] handleKalphiteEquipment(Bot bot) {
        bot.getBankVariables().setMelee(true);
        return bot.getConfig().KALPHITE_EQUIPMENT;
    }

    private static String[] handleKalphiteQueenP1Equipment(Bot bot) {
        bot.getBankVariables().setMelee(true);
        return bot.getConfig().KALPHITE_QUEEN_P1_EQUIPMENT;
    }

    private static String[] handleKalphiteQueenP2Equipment(Bot bot) {
        bot.getBankVariables().setRange(true);
        return bot.getConfig().KALPHITE_QUEEN_P2_EQUIPMENT;
    }

    private static String[] handleDragonEquipment(Bot bot) {
        if (bot.getConfig().DRAGON_STYLE.equals("MELEE")) {
            bot.getBankVariables().setMelee(true);
        } else {
            bot.getBankVariables().setRange(true);
        }
        return bot.getConfig().DRAGON_EQUIPMENT;
    }

    private static String[] handleDagannothSupremeEquipment(Bot bot) {
        bot.getBankVariables().setMelee(true);
        return bot.getConfig().DAGANNOTH_SUPREME_EQUIPMENT;
    }

    private static String[] handleDagannothPrimeEquipment(Bot bot) {
        bot.getBankVariables().setRange(true);
        return bot.getConfig().DAGANNOTH_PRIME_EQUIPMENT;
    }

    private static String[] handleDagannothRexEquipment(Bot bot) {
        bot.getBankVariables().setMagic(true);
        return bot.getConfig().DAGANNOTH_REX_EQUIPMENT;
    }

    private static String[] handleDuskEquipment(Bot bot) {
        bot.getBankVariables().setMelee(true);
        return bot.getConfig().DUSK_EQUIPMENT;
    }

    private static String[] handleDawnEquipment(Bot bot) {
        bot.getBankVariables().setRange(true);
        return bot.getConfig().DAWN_EQUIPMENT;
    }

    private static String[] handleVorkathEquipment(Bot bot) {
        if (bot.getConfig().DRAGON_STYLE.equals("MELEE")) {
            bot.getBankVariables().setMelee(true);
        } else {
            bot.getBankVariables().setRange(true);
        }
        return bot.getConfig().VORKATH_EQUIPMENT;
    }

    private static String[] handleKrakenEquipment(Bot bot) {
        bot.getBankVariables().setMagic(true);
        return bot.getConfig().KRAKEN_EQUIPMENT;
    }

    private static String[] handleCerberusEquipment(Bot bot) {
        bot.getBankVariables().setMelee(true);
        return bot.getConfig().CERBERUS_EQUIPMENT;
    }

    private static String[] handleThermyEquipment(Bot bot) {
        bot.getBankVariables().setMelee(true);
        return bot.getConfig().THERMY_EQUIPMENT;
    }

    private static String[] handleHydraEquipment(Bot bot) {
        bot.getBankVariables().setRange(true);
        return bot.getConfig().HYDRA_EQUIPMENT;
    }

    private static String[] handleFightCavesEquipment(Bot bot) {
        bot.getBankVariables().setRange(true);
        return bot.getConfig().FIGHT_CAVES_EQUIPMENT;
    }

    private static String[] handleInfernoEquipment(Bot bot) {
        bot.getBankVariables().setRange(true);
        return bot.getConfig().INFERNO_EQUIPMENT;
    }

    private static String[] handleNibblerFreezeEquipment(Bot bot) {
        bot.getBankVariables().setMagic(true);
        return bot.getConfig().NIBBLER_FREEZE_EQUIPMENT;
    }

    private static String[] handleInfernoDefensiveEquipment(Bot bot) {
        bot.getBankVariables().setMagic(true);
        return bot.getConfig().INFERNO_DEFENSIVE_EQUIPMENT;
    }

    private static String[] handleInfernoHybridEquipment(Bot bot) {
        bot.getBankVariables().setMagic(true);
        return bot.getConfig().INFERNO_HYBRID_EQUIPMENT;
    }

    private static String[] handleTektonEquipment(Bot bot) {
        bot.getBankVariables().setMelee(true);
        return bot.getConfig().TEKTON_EQUIPMENT;
    }
}
