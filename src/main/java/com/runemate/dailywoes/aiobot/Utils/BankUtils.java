package com.runemate.dailywoes.aiobot.Utils;

import com.runemate.dailywoes.aiobot.BotStates.MainStates.MainStates;
import com.runemate.dailywoes.aiobot.BotStates.SlayerStates.SlayerStates;
import com.runemate.dailywoes.aiobot.Data.*;
import com.runemate.dailywoes.Bot;
import com.runemate.dailywoes.aiobot.Data.GameData.ItemsData;
import com.runemate.dailywoes.aiobot.Data.GameData.RunesData;
import com.runemate.dailywoes.aiobot.Data.GameData.SpellsData;
import com.runemate.dailywoes.aiobot.Data.SettingsData.AttackStyles.AttackStyles;
import com.runemate.game.api.client.ClientUI;
import com.runemate.game.api.hybrid.entities.GameObject;
import com.runemate.game.api.hybrid.entities.Npc;
import com.runemate.game.api.hybrid.local.*;
import com.runemate.game.api.hybrid.local.hud.interfaces.Bank;
import com.runemate.game.api.hybrid.local.hud.interfaces.Inventory;
import com.runemate.game.api.hybrid.local.hud.interfaces.SpriteItem;
import com.runemate.game.api.hybrid.region.GameObjects;
import com.runemate.game.api.hybrid.region.Npcs;
import com.runemate.game.api.hybrid.util.collections.Pair;
import lombok.extern.log4j.Log4j2;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.regex.Pattern;

import static com.runemate.dailywoes.aiobot.Data.SettingsData.Potions.MeleePotions.SUPER_SET;
import static com.runemate.dailywoes.aiobot.Utils.CombatUtils.getEquipmentByStyle;
import static com.runemate.dailywoes.aiobot.Utils.EquipmentUtils.*;
import static com.runemate.dailywoes.aiobot.Utils.ItemUtils.setMasterEquipmentAndInventoryParameters;
import static com.runemate.dailywoes.aiobot.Utils.ItemUtils.setTaskEquipmentAndInventoryParameters;
import static com.runemate.dailywoes.aiobot.Utils.SlayerUtils.checkTask;
import static com.runemate.dailywoes.aiobot.Utils.Utils.*;

@Log4j2
public class BankUtils {

    public static void withdrawItemWithVersions(Bot bot, ItemsData.Item item, int qty){
        boolean exists = false;
        for (String i : item.getVariantNames()) {
            log.info("Looking for: {}", i);
            if (Bank.contains(i)) {
                if(BankUtils.withdraw(bot, i, qty)) return;
            }
        }
        if (!exists) {
            BankUtils.outOfItem(bot, item.getFullName());
        }
    }

    public static void resetStyles(Bot bot) {
        bot.getBankVariables().setMelee(false);
        bot.getBankVariables().setRange(false);
        bot.getBankVariables().setMagic(false);
    }

    public static Pair<GameObject, Npc> getBankOptions() {
        String action = "Bank";
        String backupAction = "Use";
        Npc banker = Npcs.newQuery().actions(action).results().nearest();
        GameObject bank = GameObjects.newQuery().names(Pattern.compile("Bank")).actions(action, backupAction).results().nearest();
        return new Pair<>(bank, banker);
    }

    public static void setBankingParameters(Bot bot) {
        bot.getBankVariables().setDeposit(true);
        log.info("Equipment is now set to: {}", bot.getCombatVariables().getEquipment());
        if (bot.getGeneralVariables().getState() == MainStates.SLAYING) {
            setSlayerBankingParameters(bot);
        }
    }

    public static void setSlayerBankingParameters(Bot bot) {
        log.info("Setting slayer banking parameters");
        log.info("State is: {}", bot.getSlayerVariables().getState());
        if(SlayerUtils.checkTask(bot)) {
            setMasterEquipmentAndInventoryParameters(bot);
        }else{
            setTaskEquipmentAndInventoryParameters(bot);
        }
    }

    public static void setTaskEquipment(Bot bot) {
        BankUtils.resetStyles(bot);
        log.info("Equipment for style {} is: {}",
                bot.getCombatVariables().getStyle(), Arrays.toString(getEquipmentByStyle(bot)));
        bot.getCombatVariables().setEquipment(new ArrayList<>(List.of(getEquipmentByStyle(bot))));
        bot.getBankVariables().setEquipment(new ArrayList<>(List.of(getEquipmentByStyle(bot))));
    }

    public static void checkForSpecialTeleport(Bot bot) {
        String teleport;
        if (checkTask(bot)) {
            teleport = bot.getSlayerVariables().getMaster().getTeleport();
        } else {
            teleport = bot.getSlayerVariables().getTask().getTeleport();
        }

        if(teleport.equals("FAIRY")){
            addSpecialTeleportItem(bot, "FAIRY_RING");
        }else if(teleport.equals("TREE")){
            addSpecialTeleportItem(bot, "SPIRIT_TREE");
        }else{
            addSpecialTeleportItem(bot, TeleportLocations.valueOf(teleport).getTeleportObject(bot));
        }
    }

    public static void checkForMultipleStyles(Bot bot) {
        if (!bot.getSlayerVariables().isBossTask()) return;

        ArrayList<AttackStyles> additionalStyles = bot.getSlayerVariables().getBoss().getAdditionalStyles();
        if (additionalStyles == null || additionalStyles.isEmpty()) return;

        log.info("This task has additional styles");
        handleAdditionalStyle(bot, additionalStyles.get(0));
    }

    private static void handleAdditionalStyle(Bot bot, AttackStyles style) {
        switch (style) {
            case MELEE -> setStyleAdditionalItems(bot, bot.getConfig().MELEE_EQUIPMENT, "MELEE");
            case RANGE -> setStyleAdditionalItems(bot, bot.getConfig().RANGE_EQUIPMENT, "RANGE");
            case MAGIC -> setStyleAdditionalItems(bot, bot.getConfig().MAGIC_EQUIPMENT, "MAGIC");

            case KALPHITE -> setStyleAdditionalItems(bot, bot.getConfig().KALPHITE_EQUIPMENT, "MELEE");
            case KALPHITE_QUEEN_P1 -> setStyleAdditionalItems(bot, bot.getConfig().KALPHITE_QUEEN_P1_EQUIPMENT, "MELEE");
            case KALPHITE_QUEEN_P2 -> setStyleAdditionalItems(bot, bot.getConfig().KALPHITE_QUEEN_P2_EQUIPMENT, "RANGE");

            case DRAGON -> setStyleAdditionalItems(bot, bot.getConfig().DRAGON_EQUIPMENT,
                    bot.getConfig().DRAGON_STYLE.equals("MELEE") ? "MELEE" : "RANGE");

            case DAGANNOTH_SUPREME -> setStyleAdditionalItems(bot, bot.getConfig().DAGANNOTH_SUPREME_EQUIPMENT, "MELEE");
            case DAGANNOTH_PRIME -> setStyleAdditionalItems(bot, bot.getConfig().DAGANNOTH_PRIME_EQUIPMENT, "RANGE");
            case DAGANNOTH_REX -> setStyleAdditionalItems(bot, bot.getConfig().DAGANNOTH_REX_EQUIPMENT, "MAGIC");

            case DUSK -> setStyleAdditionalItems(bot, bot.getConfig().DUSK_EQUIPMENT, "MELEE");
            case DAWN -> setStyleAdditionalItems(bot, bot.getConfig().DAWN_EQUIPMENT, "RANGE");

            case VORKATH -> setStyleAdditionalItems(bot, bot.getConfig().VORKATH_EQUIPMENT,
                    bot.getConfig().DRAGON_STYLE.equals("MELEE") ? "MELEE" : "RANGE");

            case KRAKEN -> setStyleAdditionalItems(bot, bot.getConfig().KRAKEN_EQUIPMENT, "MAGIC");
            case CERBERUS -> setStyleAdditionalItems(bot, bot.getConfig().CERBERUS_EQUIPMENT, "MELEE");
            case THERMY -> setStyleAdditionalItems(bot, bot.getConfig().THERMY_EQUIPMENT, "MELEE");
            case HYDRA -> setStyleAdditionalItems(bot, bot.getConfig().HYDRA_EQUIPMENT, "RANGE");

            case FIGHT_CAVES -> setStyleAdditionalItems(bot, bot.getConfig().FIGHT_CAVES_EQUIPMENT, "RANGE");
            case INFERNO -> setStyleAdditionalItems(bot, bot.getConfig().INFERNO_EQUIPMENT, "RANGE");
            case NIBBLER_FREEZE -> setStyleAdditionalItems(bot, bot.getConfig().NIBBLER_FREEZE_EQUIPMENT, "MAGIC");
            case INFERNO_DEFENSIVE -> setStyleAdditionalItems(bot, bot.getConfig().INFERNO_DEFENSIVE_EQUIPMENT, "MAGIC");
            case INFERNO_HYBRID -> setStyleAdditionalItems(bot, bot.getConfig().INFERNO_HYBRID_EQUIPMENT, "MAGIC");
        }
    }

    private static void setStyleAdditionalItems(Bot bot, String[] equipment, String style) {
        log.info("Adding {} to inventory items", Arrays.toString(equipment));
        switch (style) {
            case "MELEE" -> bot.getBankVariables().setMelee(true);
            case "RANGE" -> bot.getBankVariables().setRange(true);
            case "MAGIC" -> bot.getBankVariables().setMagic(true);
        }
        for (String item : equipment) {
            if (!item.isEmpty()) {
                bot.getBankVariables().addAdditionalItems(new ArrayList<>(List.of(item)));
                bot.getBankVariables().addAdditionalItemsQtys(new ArrayList<>(List.of(1)));
            }
        }
    }

    public static void interactBanker(Bot bot, Npc bank) {
        if (bank != null) {
            if (bank.isVisible()) {
                bank.interact("Bank");
                Utils.delay(150, 200);
                delayWhileMoving(450, 600);
            } else {
                Camera.turnTo(bank);
            }
        } else {
            bot.getSlayerVariables().setState(SlayerStates.PATHING_SETUP);
            log.info("Problem finding Banker.");
            retry(bot, "Problem finding Banker.");
        }

    }

    public static void interactBank(Bot bot, GameObject bank) {
        if (bank == null || bank.getDefinition() == null) {
            bot.getSlayerVariables().setState(SlayerStates.PATHING_SETUP);
            log.info("Problem finding Bank.");
            retry(bot, "Problem finding Bank.");
            return;
        }

        if (!bank.isVisible()) Camera.turnTo(bank);

        if(bank.getDefinition().getActions().contains("Bank")){
            bank.interact("Bank");
        }else{
            bank.interact("Use");
        }
        Utils.delay(150, 200);
        delayWhileMoving(450, 600);
    }

    public static void checkForHouse(Bot bot) {
        String teleport = bot.getConfig().USING_HOUSE ? bot.getConfig().HOUSE_TELEPORT : bot.getConfig().BANK_TELEPORT;
        handleTeleportTabsAndRunes(bot, teleport);
    }

    public static void checkForSpell(Bot bot) {
        String spell = bot.getSlayerVariables().getTask().getSpell();
        handleSpellRunes(bot, SpellsData.getSpell(spell), 2000);
    }



    public static void checkForCannon(Bot bot) {
        bot.getBankVariables().addAdditionalItems(new ArrayList<>(List.of((bot.getConfig().USING_CANNON && !Objects.equals(bot.getSlayerVariables().getTask().getCannon(), "")) ? new String[]{"CANNONBALL", "CANNON_BASE", "CANNON_STAND", "CANNON_FURNACE", "CANNON_BARRELS"} : new String[]{})));
        bot.getBankVariables().addAdditionalItemsQtys(new ArrayList<>(List.of((bot.getConfig().USING_CANNON && !Objects.equals(bot.getSlayerVariables().getTask().getCannon(), "")) ? new Integer[]{1000, 1, 1, 1, 1} : new Integer[]{})));
    }

    public static void checkForRunePouch(Bot bot) {
        log.info("Rune pouch is: {}", bot.getConfig().RUNE_POUCH);
        bot.getBankVariables().addAdditionalItems(new ArrayList<>(List.of(bot.getConfig().RUNE_POUCH != null ? new String[]{bot.getConfig().RUNE_POUCH} : new String[]{})));
        bot.getBankVariables().addAdditionalItemsQtys(new ArrayList<>(List.of(bot.getConfig().RUNE_POUCH != null ? new Integer[]{1} : new Integer[]{})));
    }

    public static void checkForThralls(Bot bot) {
        bot.getBankVariables().addAdditionalItems(new ArrayList<>(List.of((bot.getConfig().USING_THRALLS && Objects.equals(bot.getSlayerVariables().getTask().getSpell(), "THRALL")) ? new String[]{"BOOK_OF_THE_DEAD"} : new String[]{})));
        bot.getBankVariables().addAdditionalItemsQtys(new ArrayList<>(List.of((bot.getConfig().USING_THRALLS && Objects.equals(bot.getSlayerVariables().getTask().getSpell(), "THRALL")) ? new Integer[]{1} : new Integer[]{})));
    }

    public static void checkForPotions(Bot bot) {
        if(Objects.equals(bot.getConfig().MELEE_POTION, SUPER_SET.toString())){
            bot.getBankVariables().setPotions(new ArrayList<>(List.of(new String[]{
                    "SUPER_ATTACK",
                    "SUPER_STRENGTH",
                    "SUPER_DEFENCE",
                    bot.getConfig().RANGE_POTION,
                    bot.getConfig().MAGIC_POTION,
                    bot.getConfig().ENERGY_POTION,
                    bot.getConfig().RESTORE_POTION,
                    bot.getConfig().ANTIFIRE_POTION,
                    bot.getConfig().ANTIPOISON_POTION
            })));
            bot.getBankVariables().setPotionQtys(new ArrayList<>(List.of(new Integer[]{
                    bot.getConfig().MELEE_POTION_QTY,
                    bot.getConfig().MELEE_POTION_QTY,
                    bot.getConfig().MELEE_POTION_QTY,
                    bot.getConfig().RANGE_POTION_QTY,
                    1,
                    bot.getConfig().ENERGY_POTION_QTY,
                    bot.getConfig().RESTORE_POTION_QTY,
                    bot.getConfig().ANTIFIRE_POTION_QTY,
                    bot.getConfig().ANTIPOISON_POTION_QTY,
            })));
        }else{
            bot.getBankVariables().setPotions(new ArrayList<>(List.of(new String[]{
                    bot.getConfig().MELEE_POTION,
                    bot.getConfig().RANGE_POTION,
                    bot.getConfig().MAGIC_POTION,
                    bot.getConfig().ENERGY_POTION,
                    bot.getConfig().RESTORE_POTION,
                    bot.getConfig().ANTIFIRE_POTION,
                    bot.getConfig().ANTIPOISON_POTION
            })));
            bot.getBankVariables().setPotionQtys(new ArrayList<>(List.of(new Integer[]{
                    bot.getConfig().MELEE_POTION_QTY,
                    bot.getConfig().RANGE_POTION_QTY,
                    1,
                    bot.getConfig().ENERGY_POTION_QTY,
                    bot.getConfig().RESTORE_POTION_QTY,
                    bot.getConfig().ANTIFIRE_POTION_QTY,
                    bot.getConfig().ANTIPOISON_POTION_QTY,
            })));
        }
        log.info("Potion list is: {}", bot.getBankVariables().getPotions());
        log.info("Potion qty list is: {}", bot.getBankVariables().getPotionQtys());
    }

    public static void checkForHealing(Bot bot) {
        if (bot.getSlayerVariables().isBossTask()) {
            bot.getBankVariables().setHealing(bot.getConfig().BOSS_FOOD);
            bot.getBankVariables().setHealingQty(bot.getConfig().BOSS_FOOD_QTY);
        } else {
            bot.getBankVariables().setHealing(bot.getConfig().FOOD);
            bot.getBankVariables().setHealingQty(bot.getConfig().FOOD_QTY);
        }
        bot.getBankVariables().setHealingEscapeQty(bot.getConfig().FOOD_ESCAPE_QTY);
    }

    public static void addSpecialTeleportItem(Bot bot, String teleport) {
        //TODO jewellery case, spirit tree case?
        if (!bot.getBankVariables().getAdditionalItems().contains("CONSTRUCTION_CAPE") && Objects.equals(teleport, "CONSTRUCTION_CAPE")) {
            bot.getBankVariables().addAdditionalItems(new ArrayList<>(List.of(bot.getConfig().DIARY_KOUREND_ELITE ? new String[]{} : new String[]{"CONSTRUCTION_CAPE"})));
            bot.getBankVariables().addAdditionalItemsQtys(new ArrayList<>(List.of(bot.getConfig().DIARY_KOUREND_ELITE ? new Integer[]{} : new Integer[]{1})));
        } else if (!bot.getBankVariables().getAdditionalItems().contains("RADAS_BLESSING_4") && Objects.equals(teleport, "RADAS_BLESSING_4")) {
            bot.getBankVariables().addAdditionalItems(new ArrayList<>(List.of(bot.getConfig().DIARY_KOUREND_ELITE ? new String[]{} : new String[]{"RADAS_BLESSING_4"})));
            bot.getBankVariables().addAdditionalItemsQtys(new ArrayList<>(List.of(bot.getConfig().DIARY_KOUREND_ELITE ? new Integer[]{} : new Integer[]{1})));
        } else if (!bot.getBankVariables().getAdditionalItems().contains("KARAMJA_GLOVES_4") && Objects.equals(teleport, "KARAMJA_GLOVES_4")) {
            bot.getBankVariables().addAdditionalItems(new ArrayList<>(List.of(bot.getConfig().DIARY_KARAMJA_ELITE ? new String[]{} : new String[]{"KARAMJA_GLOVES_4"})));
            bot.getBankVariables().addAdditionalItemsQtys(new ArrayList<>(List.of(bot.getConfig().DIARY_KARAMJA_ELITE ? new Integer[]{} : new Integer[]{1})));
        } else if (!bot.getBankVariables().getAdditionalItems().contains("FREMENNIK_SEA_BOOTS_4") && Objects.equals(teleport, "FREMENNIK_SEA_BOOTS_4")) {
            bot.getBankVariables().addAdditionalItems(new ArrayList<>(List.of(bot.getConfig().DIARY_FREMENNIK_ELITE ? new String[]{} : new String[]{"FREMENNIK_SEA_BOOTS_4"})));
            bot.getBankVariables().addAdditionalItemsQtys(new ArrayList<>(List.of(bot.getConfig().DIARY_FREMENNIK_ELITE ? new Integer[]{} : new Integer[]{1})));
        }
        else if (!bot.getBankVariables().getAdditionalItems().contains("DRAMEN_STAFF") && Objects.equals(teleport, "FAIRY_RING")) {
            bot.getBankVariables().addAdditionalItems(new ArrayList<>(List.of(bot.getConfig().DIARY_LUMBRIDGE_ELITE ? new String[]{} : new String[]{"DRAMEN_STAFF"})));
            bot.getBankVariables().addAdditionalItemsQtys(new ArrayList<>(List.of(bot.getConfig().DIARY_LUMBRIDGE_ELITE ? new Integer[]{} : new Integer[]{1})));
        }
        else if (!Objects.equals(teleport, "PORTAL_NEXUS") && !Objects.equals(teleport, "SPIRIT_TREE") && !Objects.equals(teleport, "FAIRY_RING")) {
            handleTeleportTabsAndRunes(bot, teleport);
        }
    }

    public static void handleTeleportTabsAndRunes(Bot bot, String teleport){
        log.info("Teleport is: {}", teleport);
        log.info("Using teleport tabs is: {}", bot.getConfig().isUSING_TELEPORT_TABS());
        if(teleport.contains("TELEPORT") && bot.getConfig().isUSING_TELEPORT_TABS()){
            bot.getBankVariables().addAdditionalItems(new ArrayList<>(List.of(teleport)));
            bot.getBankVariables().addAdditionalItemsQtys(new ArrayList<>(List.of(10)));
        }else if(teleport.contains("TELEPORT")){
            handleSpellRunes(bot, SpellsData.getSpell(teleport), 10);
        }else{
            bot.getBankVariables().addAdditionalItems(new ArrayList<>(List.of(teleport)));
            bot.getBankVariables().addAdditionalItemsQtys(new ArrayList<>(List.of(1)));
        }
    }

    public static void handleSpellRunes(Bot bot, SpellsData.Spell spell, int multiplier){
        ArrayList<String> runes = new ArrayList<>(List.of(spell.getRunesNeeded()));
        ArrayList<Integer> qtys = new ArrayList<>(List.of(spell.getRunesQuantity()));
        for (String rune : runes) {
            int index = bot.getBankVariables().getSpellRunes().indexOf(rune);
            if(index == -1){
                for(Integer qty : qtys){
                    qtys.set(qtys.indexOf(qty), multiplier * qty);
                }
                bot.getBankVariables().addSpellRunes(runes);
                bot.getBankVariables().addSpellRunesQtys(qtys);
            }else{
                bot.getBankVariables().getSpellRunesQtys().set(
                        index,
                        bot.getBankVariables().getSpellRunesQtys().get(index) + qtys.get(runes.indexOf(rune))
                );
            }
        }
        log.info("Spell runes are: " + bot.getBankVariables().getSpellRunes());
        log.info("Spell runes qtys are: " + bot.getBankVariables().getSpellRunesQtys());
    }

    private static String tool = "";

    public static void withdrawTools() {
        Bank.withdraw(tool, 1);
    }

    public static String getBankUsableAxe(Bot bot) {
        if ((Skill.WOODCUTTING.getBaseLevel() >= 71) && (Bank.contains("Crystal axe"))) {
            return "Crystal axe";
        } else if ((Skill.WOODCUTTING.getBaseLevel() >= 61) && (Bank.contains("Dragon axe"))) {
            return "Dragon axe";
        } else if ((Skill.WOODCUTTING.getBaseLevel() >= 41) && (Bank.contains("Rune axe"))) {
            return "Rune axe";
        } else if ((Skill.WOODCUTTING.getBaseLevel() >= 31) && (Bank.contains("Adamant axe"))) {
            return "Adamant axe";
        } else if ((Skill.WOODCUTTING.getBaseLevel() >= 21) && (Bank.contains("Mithril axe"))) {
            return "Mithril axe";
        } else if ((Skill.WOODCUTTING.getBaseLevel() >= 11) && (Bank.contains("Black axe"))) {
            return "Black axe";
        } else if ((Skill.WOODCUTTING.getBaseLevel() >= 6) && (Bank.contains("Steel axe"))) {
            return "Steel axe";
        } else if ((Skill.WOODCUTTING.getBaseLevel() >= 1) && (Bank.contains("Iron axe"))) {
            return "Iron axe";
        } else if ((Skill.WOODCUTTING.getBaseLevel() >= 1) && (Bank.contains("Bronze axe"))) {
            return "Bronze axe";
        } else {
            log.info("are we here?");
            outOfItem(bot, "Usable axes");
            return "";
        }
    }

    public static String getBankUsablePickaxe(Bot bot) {
        if ((Skill.WOODCUTTING.getBaseLevel() >= 71) && (Bank.contains("Crystal pickaxe"))) {
            return "Crystal pickaxe";
        } else if ((Skill.WOODCUTTING.getBaseLevel() >= 61) && (Bank.contains("Dragon pickaxe"))) {
            return "Dragon pickaxe";
        } else if ((Skill.WOODCUTTING.getBaseLevel() >= 41) && (Bank.contains("Rune pickaxe"))) {
            return "Rune pickaxe";
        } else if ((Skill.WOODCUTTING.getBaseLevel() >= 31) && (Bank.contains("Adamant pickaxe"))) {
            return "Adamant pickaxe";
        } else if ((Skill.WOODCUTTING.getBaseLevel() >= 21) && (Bank.contains("Mithril pickaxe"))) {
            return "Mithril pickaxe";
        } else if ((Skill.WOODCUTTING.getBaseLevel() >= 11) && (Bank.contains("Black pickaxe"))) {
            return "Black pickaxe";
        } else if ((Skill.WOODCUTTING.getBaseLevel() >= 6) && (Bank.contains("Steel pickaxe"))) {
            return "Steel pickaxe";
        } else if ((Skill.WOODCUTTING.getBaseLevel() >= 1) && (Bank.contains("Iron pickaxe"))) {
            return "Iron pickaxe";
        } else if ((Skill.WOODCUTTING.getBaseLevel() >= 1) && (Bank.contains("Bronze pickaxe"))) {
            return "Bronze pickaxe";
        } else {
            outOfItem(bot, "Usable pickaxes");
            return "";
        }
    }

    public static boolean checkIfItemIsTools(Bot bot, boolean bank, ItemsData.Item item) {
        if (item.getFullName().equals("axe")) {
            if(bank && Bank.contains("axe")) {
                tool = getBankUsableAxe(bot);
                BankUtils.withdrawTools();
                return true;
            }else{
                return isAxeInInventory();
            }

        } else if (item.getFullName().equals("pickaxe")) {
            if(bank && Bank.contains("pickaxe")) {
                tool = getBankUsablePickaxe(bot);
                BankUtils.withdrawTools();
                return true;
            }else{
                return isPickaxeInInventory();
            }
        }
        return false;
    }

    public static boolean checkIfItemIsCoins(Bot bot, ItemsData.Item item) {
        if (item.getFullName().equals("Coins")) {
            if (Bank.withdraw(item.getFullName(), 10000)) {
                return true;
            } else {
                ClientUI.showAlert(ClientUI.AlertLevel.ERROR, "Not enough coins in bank.");
                stop(bot, "Not enough coins in bank");
            }
        }
        return false;
    }

    public static boolean checkIfItemIsFood(Bot bot, ItemsData.Item item, int qty) {
        if (item.isFood()) {
            while (Skill.CONSTITUTION.getCurrentLevel() + 5 < Skill.CONSTITUTION.getBaseLevel()) {
                if (item.getFullName().equals("Saradomin brew(4)")) {
                    break;
                    //TODO BREW CASE
//                    for (int i = 0; i < 3; i++) {
//                        Utils.drinkPotion(item, "Saradomin brew");
//                        Utils.delay(600, 750);
//                    }
                } else {
                    withdraw(bot, item.getFullName(), 1);
                    delayWhileNotIdle(600, 600);
                    eatFood(item.getFullName());
                    delayWhileNotIdle(600, 600);
                }
            }
            return withdraw(bot, item.getFullName(), qty);
        }
        return false;
    }

    public static boolean withdraw(Bot bot, String i, int qty) {
        if (Bank.contains(i)) {
            if (!Inventory.isFull()) {
                log.info("quantity: " + qty);
                return Bank.withdraw(i, qty);
            } else {
                log.info("Inventory is somehow full, resetting banking.");
                retry(bot, "Inventory is somehow full, resetting banking.");
                bot.getBankVariables().setDeposit(true);
            }
        } else {
            log.info("case 4");
            outOfItem(bot, i);
        }
        return false;
    }

    public static void outOfItem(Bot bot, String i) {
        Bank.close();
        ClientUI.showAlert(ClientUI.AlertLevel.ERROR, "Run out of " + i + ".");
        stop(bot, "Run out of " + i);
    }

    public static boolean checkIfItemIsAmmunition(Bot bot, ItemsData.Item item) {
        if(item.isAmmunition()){
            withdraw(bot, item.getFullName(), 2000);
            return true;
        }else{
            return false;
        }
    }

    //TODO rework non boss items to accept multiple inputs
    public static void checkForAdditionalItems(Bot bot) {
        String item = bot.getSlayerVariables().getTask().getItem();
        if(item == null) return;
        if (!item.isEmpty()) {
            bot.getBankVariables().setAntifire(item.equals("ANTI_FIRE"));
            bot.getBankVariables().setAntipoison(item.equals("ANTI_POISON"));
            addAdditionalItems(bot, item);
        }
    }

    public static void checkForBossItems(Bot bot) {
        if (bot.getSlayerVariables().isBossTask()) {
            ArrayList<String> bossItems = bot.getSlayerVariables().getBoss().getAdditionalItems();
            if (bossItems != null) {
                bot.getBankVariables().setAntifire(bossItems.contains("ANTI_FIRE"));
                bot.getBankVariables().setAntipoison(bossItems.contains("ANTI_POISON"));
                for (String item : bossItems) {
                    if(item == null) continue;
                    addAdditionalItems(bot, item);
                }
            }
        }
    }

    public static void addAdditionalItems(Bot bot, String item) {
        log.info("Task specific item is: " + item);
        if (!item.equals("ANTI_FIRE") && !item.equals("ANTI_POISON")) {
            if (itemOrEquipment(ItemsData.getItem(item).getFullName())) {
                replaceEquipment(bot);
            } else {
                bot.getBankVariables().addAdditionalItems(new ArrayList<>(List.of(item)));
                bot.getBankVariables().addAdditionalItemsQtys(new ArrayList<>(List.of(1)));
            }
        }
    }

    public static boolean checkIfWeHaveItem(Bot bot, ItemsData.Item item, int qty) {
        log.info("checking if we have: " + item.getFullName() + ".");
        boolean flag;

        if (item.hasVariants()) {
            flag = checkVariantNames(item);
        } else {
            flag = Inventory.contains(item.getFullName());
        }

        if (!flag) {
            setMissingItem(bot, item, qty);
            return false;
        }
        return true;
    }

    public static boolean checkIfWeHaveItems(Bot bot) {
        if (!checkIfWeHaveAdditionalItems(bot)) return false;
        if (!checkIfWeHavePotions(bot)) return false;
        if (!checkIfWeHaveRunes(bot)) return false;
        return checkIfWeHaveHealing(bot);
    }

    public static boolean checkIfWeHavePotions(Bot bot) {
        if (bot.getBankVariables().getPotions().isEmpty()) return true;

        int offset = handleSuperSetOffset(bot);
        return validateAllPotions(bot, offset);
    }

    private static int handleSuperSetOffset(Bot bot) {
        if (!Objects.equals(bot.getConfig().getMELEE_POTION(), SUPER_SET.toString()))
            return 0;

        return validateSuperSetPotions(bot) ? 3 : 0;
    }

    private static boolean validateSuperSetPotions(Bot bot) {
        if (!bot.getBankVariables().isMelee()) return true;

        return validatePotion(bot, "SUPER_ATTACK", 0) &&
                validatePotion(bot, "SUPER_STRENGTH", 1) &&
                validatePotion(bot, "SUPER_DEFENCE", 2);
    }

    private static boolean validateAllPotions(Bot bot, int offset) {
        return validateCombatPotions(bot, offset) &&
                validateUtilityPotions(bot, offset);
    }

    private static boolean validateCombatPotions(Bot bot, int offset) {
        if (!validateMeleePotions(bot, offset)) return false;
        if (!validateRangePotions(bot, offset)) return false;
        if (!validateMagicPotions(bot, offset)) return false;
        return true;
    }

    private static boolean validateUtilityPotions(Bot bot, int offset) {
        if (!validatePotion(bot, bot.getConfig().ENERGY_POTION, 3 + offset)) return false;
        if (!validatePotion(bot, bot.getConfig().RESTORE_POTION, 4 + offset)) return false;
        if (!validateAntifirePotions(bot, offset)) return false;
        if (!validateAntipoisonPotions(bot, offset)) return false;
        return true;
    }

    private static boolean validateMeleePotions(Bot bot, int offset) {
        return !bot.getBankVariables().isMelee() ||
                validatePotion(bot, bot.getConfig().MELEE_POTION, offset);
    }

    private static boolean validateRangePotions(Bot bot, int offset) {
        return !bot.getBankVariables().isRange() ||
                validatePotion(bot, bot.getConfig().RANGE_POTION, 1 + offset);
    }

    private static boolean validateMagicPotions(Bot bot, int offset) {
        return !bot.getBankVariables().isMagic() ||
                validatePotion(bot, bot.getConfig().MAGIC_POTION, 2 + offset);
    }

    private static boolean validateAntifirePotions(Bot bot, int offset) {
        return !bot.getBankVariables().isAntifire() ||
                validatePotion(bot, bot.getConfig().ANTIFIRE_POTION, 5 + offset);
    }

    private static boolean validateAntipoisonPotions(Bot bot, int offset) {
        return !bot.getBankVariables().isAntipoison() ||
                validatePotion(bot, bot.getConfig().ANTIPOISON_POTION, 6 + offset);
    }

    private static boolean validatePotion(Bot bot, String potion, int index) {
        return Objects.equals(bot.getBankVariables().getPotions().get(index), "") ||
                checkPotion(bot, potion);
    }

    public static boolean checkIfWeHaveHealing(Bot bot) {
        if (bot.getBankVariables().getHealing() == null) return true;
        if (bot.getBankVariables().getHealing().isEmpty()) return true;
        if (bot.getBankVariables().getHealing().equals("NONE")) return true;
        log.info("bot healing qty: {}", bot.getBankVariables().getHealingQty());

        return checkIfWeHaveItem(bot, ItemsData.getItem(bot.getBankVariables().getHealing()), bot.getBankVariables().getHealingQty());
    }


    public static void setMissingItem(Bot bot, ItemsData.Item item, int qty) {
        bot.getBankVariables().setCurItem(item);
        bot.getBankVariables().setCurQty(qty);
    }

    public static boolean checkPotion(Bot bot, String potion) {
        int qty = bot.getBankVariables().getPotionQtys().get(bot.getBankVariables().getPotions().indexOf(potion));
        if (qty != 0) {
            return checkIfWeHaveItem(bot, ItemsData.getItem(potion), qty);
        }
        return true;
    }

    public static boolean checkVariantNames(ItemsData.Item item) {
        for (String itemNameVersion : item.getVariantNames()) {
            if (Inventory.contains(itemNameVersion)) {
                log.info("we do have {}.", itemNameVersion);
                return true;
            }
        }

        log.info("we could not find {}.", item.getFullName());
        return false;
    }

    public static boolean checkIfWeHaveAdditionalItems(Bot bot) {
        log.info("Checking if we have additional items.");
        log.info("Additional items are: {}", bot.getBankVariables().getAdditionalItems());

        ArrayList<Integer> missingIndexes = getMissingEquipment(bot, bot.getBankVariables().getAdditionalItems());
        return validateMissingItems(bot, missingIndexes);
    }

    private static boolean validateMissingItems(Bot bot, ArrayList<Integer> missingIndexes) {
        for (int index : missingIndexes) {
            ItemsData.Item item = getItemAtIndex(bot, index);
            if (item == null) continue;

            if (!validateItem(bot, item, index)) return false;
        }
        return true;
    }

    private static ItemsData.Item getItemAtIndex(Bot bot, int index) {
        String itemName = bot.getBankVariables().getAdditionalItems().get(index);
        return ItemsData.getItem(itemName);
    }

    private static boolean validateItem(Bot bot, ItemsData.Item item, int index) {
        if (checkIfItemIsTools(bot, false, item)) {
            return validateToolItem(bot, item);
        }
        return checkIfWeHaveItem(bot, item, bot.getBankVariables().getAdditionalItemsQtys().get(index));
    }

    private static boolean validateToolItem(Bot bot, ItemsData.Item item) {
        if (checkInventoryPattern(item.getFullName())) return true;

        setMissingItem(bot, item, 1);
        return false;
    }

    //BELOW HERE NEEDS CLEANING

    public static boolean checkIfWeHaveRunes(Bot bot) {
        if (bot.getConfig().RUNE_POUCH != null) {
            SpriteItem runePouch = Inventory.getItems(ItemsData.getItem(bot.getConfig().RUNE_POUCH).getFullName()).first();
            if (runePouch != null) {
                Varbit RUNE_POUCH_RUNE1 = Varbits.load(29);
                Varbit RUNE_POUCH_RUNE2 = Varbits.load(1622);
                Varbit RUNE_POUCH_RUNE3 = Varbits.load(1623);
                //public static final int RUNE_POUCH_RUNE4 = 14285;
                for (String rune : bot.getBankVariables().getSpellRunes()) {
                    log.info("checking if we have: " + ItemsData.getItem(rune).getFullName() + ".");
                    if(bot.getBankVariables().getSpellRunes().indexOf(rune) > 2){
                        if (!checkIfWeHaveItem(bot, ItemsData.getItem(rune), bot.getBankVariables().getSpellRunesQtys().get(bot.getBankVariables().getSpellRunes().indexOf(rune)))) return false;
                    }else{
                        if (!(RunesData.getRune(rune).getRunepouchID() == RUNE_POUCH_RUNE1.getValue() ||
                                RunesData.getRune(rune).getRunepouchID() == RUNE_POUCH_RUNE2.getValue() ||
                                RunesData.getRune(rune).getRunepouchID() == RUNE_POUCH_RUNE3.getValue())) {
                            setMissingItem(bot, ItemsData.getItem(rune), bot.getBankVariables().getSpellRunesQtys().get(bot.getBankVariables().getSpellRunes().indexOf(rune)));
                            bot.getBankVariables().setRunepouch(true);
                            return false;
                        }
                    }
                }
            } else {
                //TODO ERROR HANDLING
            }
            //configure rune pouch
        } else {
            for (String rune : bot.getBankVariables().getSpellRunes()) {
                if (!checkIfWeHaveItem(bot, ItemsData.getItem(rune), bot.getBankVariables().getSpellRunesQtys().get(bot.getBankVariables().getSpellRunes().indexOf(rune)))) return false;
            }
        }
        return true;
    }

    public static boolean checkIfRunePouchIsFull(Bot bot){
        Varbit RUNE_POUCH_RUNE1 = Varbits.load(29);
        Varbit RUNE_POUCH_RUNE2 = Varbits.load(1622);
        Varbit RUNE_POUCH_RUNE3 = Varbits.load(1623);
        //public static final int RUNE_POUCH_RUNE4 = 14285;
        //TODO case for divine rune pouch
        if(bot.getBankVariables().getSpellRunes().size() > 3){
            for (String rune : bot.getBankVariables().getSpellRunes().subList(0, 3)) {
                log.info("Rune id is: " + RunesData.getRune(rune).getRunepouchID());
                log.info("Rune id is: " + RUNE_POUCH_RUNE1.getValue());
                log.info("Rune id is: " + RUNE_POUCH_RUNE2.getValue());
                log.info("Rune id is: " + RUNE_POUCH_RUNE3.getValue());
                if(!(
                        RunesData.getRune(rune).getRunepouchID() == RUNE_POUCH_RUNE1.getValue() ||
                                RunesData.getRune(rune).getRunepouchID() == RUNE_POUCH_RUNE2.getValue() ||
                                RunesData.getRune(rune).getRunepouchID() == RUNE_POUCH_RUNE3.getValue()
                )){
                    log.info("Rune pouch is not full");
                    return false;
                }
            }
        }else{
            log.info("Rune pouch is not full");
            return false;
        }
        log.info("Rune pouch is full");
        return true;
    }
}
