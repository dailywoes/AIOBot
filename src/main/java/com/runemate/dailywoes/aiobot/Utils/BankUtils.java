package com.runemate.dailywoes.aiobot.Utils;

import com.runemate.dailywoes.aiobot.BotStates.MainStates.MainStates;
import com.runemate.dailywoes.aiobot.BotStates.SlayerStates.SlayerStates;
import com.runemate.dailywoes.aiobot.Data.*;
import com.runemate.dailywoes.Bot;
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

import static com.runemate.dailywoes.aiobot.Data.Potions.MeleePotions.SUPER_SET;
import static com.runemate.dailywoes.aiobot.Utils.CombatUtils.getEquipmentByStyle;
import static com.runemate.dailywoes.aiobot.Utils.EquipmentUtils.*;
import static com.runemate.dailywoes.aiobot.Utils.SlayerUtils.checkTask;
import static com.runemate.dailywoes.aiobot.Utils.Utils.*;

@Log4j2
public class BankUtils {

    public static void resetStyles(Bot bot) {
        bot.getBankVariables().setMelee(false);
        bot.getBankVariables().setRange(false);
        bot.getBankVariables().setMagic(false);
    }

    public static Pair<GameObject, Npc> getBankOptions() {
        String action = "Bank";
        Npc banker = Npcs.newQuery().actions(action).results().nearest();
        GameObject bank = GameObjects.newQuery().actions(action).results().nearest();
        return new Pair<>(bank, banker);
    }

    public static void setBankingParameters(Bot bot) {
        BankUtils.resetStyles(bot);
        bot.getBankVariables().setDeposit(true);
        log.info("Equipment for style " +
                bot.getCombatVariables().getStyle() + " is: " + Arrays.toString(getEquipmentByStyle(bot)));
        bot.getCombatVariables().setEquipment(new ArrayList<>(List.of(getEquipmentByStyle(bot))));
        bot.getBankVariables().setEquipment(new ArrayList<>(List.of(getEquipmentByStyle(bot))));
        if (bot.getGeneralVariables().getState() == MainStates.SLAYING) {
            setSlayerBankingParameters(bot);
            BankUtils.checkForAdditionalItems(bot);
            if (bot.getSlayerVariables().isBossTask()) {
                BankUtils.checkForBossItems(bot);
            }
        }
    }

    public static void setSlayerBankingParameters(Bot bot) {
        if (checkTask(bot)) {
            isUsingSpecialTeleport(bot, TeleportLocations.valueOf(bot.getSlayerVariables().getMasterParameters()[0]).getTeleportObject(bot));
        } else {
            isUsingSpecialTeleport(bot, TeleportLocations.valueOf(bot.getSlayerVariables().getTaskParameters()[bot.getSlayerVariables().getTeleportIndex()]).getTeleportObject(bot));
        }
        isUsingMultipleStyles(bot);
        isUsingRunePouch(bot);
        isUsingThralls(bot);
        isUsingPotions(bot);
        isUsingHealing(bot);
        isUsingCannon(bot);
        isUsingHouse(bot);
        isUsingSpell(bot);
    }

    public static void isUsingMultipleStyles(Bot bot) {
        if (bot.getSlayerVariables().isBossTask()) {
            //TODO more than 1 additional style (DKS, raids).
            ArrayList<AttackStyles> additionalStyles = bot.getSlayerVariables().getBoss().getAdditionalStyles();
            if (additionalStyles != null) {
                log.info("This task has additional styles");
                switch (additionalStyles.get(0)) {
                    case MELEE -> setStyleAdditionalItems(bot, bot.getConfig().MELEE_EQUIPMENT, "MELEE");
                    case RANGE -> setStyleAdditionalItems(bot, bot.getConfig().RANGE_EQUIPMENT, "RANGE");
                    case MAGIC -> setStyleAdditionalItems(bot, bot.getConfig().MAGIC_EQUIPMENT, "MAGIC");
                    case KALPHITE ->
                            setStyleAdditionalItems(bot, bot.getConfig().KALPHITE_EQUIPMENT, "MELEE");
                    case KALPHITE_QUEEN_P1 ->
                            setStyleAdditionalItems(bot, bot.getConfig().KALPHITE_QUEEN_P1_EQUIPMENT, "MELEE");
                    case KALPHITE_QUEEN_P2 ->
                            setStyleAdditionalItems(bot, bot.getConfig().KALPHITE_QUEEN_P2_EQUIPMENT, "RANGE");

                    case DRAGON -> setStyleAdditionalItems(bot, bot.getConfig().DRAGON_EQUIPMENT, bot.getConfig().DRAGON_STYLE.equals("MELEE") ? "MELEE" : "RANGE");

                    case DAGANNOTH_SUPREME ->
                            setStyleAdditionalItems(bot, bot.getConfig().DAGANNOTH_SUPREME_EQUIPMENT, "MELEE");
                    case DAGANNOTH_PRIME ->
                            setStyleAdditionalItems(bot, bot.getConfig().DAGANNOTH_PRIME_EQUIPMENT, "RANGE");
                    case DAGANNOTH_REX ->
                            setStyleAdditionalItems(bot, bot.getConfig().DAGANNOTH_REX_EQUIPMENT, "MAGIC");

                    case DUSK -> setStyleAdditionalItems(bot, bot.getConfig().DUSK_EQUIPMENT, "MELEE");
                    case DAWN -> setStyleAdditionalItems(bot, bot.getConfig().DAWN_EQUIPMENT, "RANGE");

                    case VORKATH -> setStyleAdditionalItems(bot, bot.getConfig().VORKATH_EQUIPMENT, bot.getConfig().DRAGON_STYLE.equals("MELEE") ? "MELEE" : "RANGE");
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
        }
    }

    private static void setStyleAdditionalItems(Bot bot, String[] equipment, String style) {
        log.info("Adding " + Arrays.toString(equipment) + " to inventory items");
        switch (style) {
            case "MELEE" -> bot.getBankVariables().setMelee(true);
            case "RANGE" -> bot.getBankVariables().setRange(true);
            case "MAGIC" -> bot.getBankVariables().setMagic(true);
        }
        for (String item : equipment) {
            if (!item.equals("")) {
                bot.getBankVariables().addAdditionalItems(new ArrayList<>(List.of(item)));
                bot.getBankVariables().addAdditionalItemsQtys(new ArrayList<>(List.of(1)));
            }
        }
    }

    public static void interactBanker(Bot bot, Npc bank, String action) {
        if (bank != null) {
            if (bank.isVisible()) {
                bank.interact(action);
                delayWhileMoving(450, 600);
            } else {
                Camera.turnTo(bank);
            }
        } else {
            bot.getSlayerVariables().setState(SlayerStates.TELEPORT);
            log.info("Problem finding Banker.");
            retry(bot, "Problem finding Banker.");
        }

    }

    public static void interactBank(Bot bot, GameObject bank, String action) {
        if (bank != null) {
            if (bank.isVisible()) {
                bank.interact(action);
                delayWhileMoving(450, 600);
            } else {
                Camera.turnTo(bank);
            }
        } else {
            bot.getSlayerVariables().setState(SlayerStates.TELEPORT);
            log.info("Problem finding Bank.");
            retry(bot, "Problem finding Bank.");
        }
    }

    public static void isUsingHouse(Bot bot) {
        String teleport = bot.getConfig().USING_HOUSE ? bot.getConfig().HOUSE_TELEPORT : bot.getConfig().BANK_TELEPORT;
        handleTeleportTabsAndRunes(bot, teleport);
    }

    public static void isUsingSpell(Bot bot) {
        String spell = bot.getSlayerVariables().getTaskParameters()[bot.getSlayerVariables().getSpellIndex()];
        handleSpellRunes(bot, SpellsData.valueOf(spell), 2000);
    }



    public static void isUsingCannon(Bot bot) {
        bot.getBankVariables().addAdditionalItems(new ArrayList<>(List.of((bot.getConfig().USING_CANNON && !Objects.equals(bot.getSlayerVariables().getTaskParameters()[bot.getSlayerVariables().getCannonIndex()], "")) ? new String[]{"CANNONBALL", "CANNON_BASE", "CANNON_STAND", "CANNON_FURNACE", "CANNON_BARRELS"} : new String[]{})));
        bot.getBankVariables().addAdditionalItemsQtys(new ArrayList<>(List.of((bot.getConfig().USING_CANNON && !Objects.equals(bot.getSlayerVariables().getTaskParameters()[bot.getSlayerVariables().getCannonIndex()], "")) ? new Integer[]{1000, 1, 1, 1, 1} : new Integer[]{})));
    }

    public static void isUsingRunePouch(Bot bot) {
        log.info("Rune pouch is: " + bot.getConfig().RUNE_POUCH);
        bot.getBankVariables().addAdditionalItems(new ArrayList<>(List.of(bot.getConfig().RUNE_POUCH != null ? new String[]{bot.getConfig().RUNE_POUCH} : new String[]{})));
        bot.getBankVariables().addAdditionalItemsQtys(new ArrayList<>(List.of(bot.getConfig().RUNE_POUCH != null ? new Integer[]{1} : new Integer[]{})));
    }

    public static void isUsingThralls(Bot bot) {
        bot.getBankVariables().addAdditionalItems(new ArrayList<>(List.of((bot.getConfig().USING_THRALLS && Objects.equals(bot.getSlayerVariables().getTaskParameters()[bot.getSlayerVariables().getSpellIndex()], "THRALL")) ? new String[]{"BOOK_OF_THE_DEAD"} : new String[]{})));
        bot.getBankVariables().addAdditionalItemsQtys(new ArrayList<>(List.of((bot.getConfig().USING_THRALLS && Objects.equals(bot.getSlayerVariables().getTaskParameters()[bot.getSlayerVariables().getSpellIndex()], "THRALL")) ? new Integer[]{1} : new Integer[]{})));
    }

    public static void isUsingPotions(Bot bot) {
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
        log.info("Potion list is: " + bot.getBankVariables().getPotions());
        log.info("Potion qty list is: " + bot.getBankVariables().getPotionQtys());
    }

    public static void isUsingHealing(Bot bot) {
        if (bot.getSlayerVariables().isBossTask()) {
            bot.getBankVariables().setHealing(bot.getConfig().BOSS_FOOD);
            bot.getBankVariables().setHealingQty(bot.getConfig().BOSS_FOOD_QTY);
        } else {
            bot.getBankVariables().setHealing(bot.getConfig().FOOD);
            bot.getBankVariables().setHealingQty(bot.getConfig().FOOD_QTY);
        }
        bot.getBankVariables().setHealingEscapeQty(bot.getConfig().FOOD_ESCAPE_QTY);
    }

    public static void isUsingSpecialTeleport(Bot bot, String teleport) {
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
        log.info("Teleport is: " + teleport);
        log.info("Using teleport tabs is: " + bot.getConfig().isUSING_TELEPORT_TABS());
        if(teleport.contains("TELEPORT") && bot.getConfig().isUSING_TELEPORT_TABS()){
            bot.getBankVariables().addAdditionalItems(new ArrayList<>(List.of(teleport)));
            bot.getBankVariables().addAdditionalItemsQtys(new ArrayList<>(List.of(10)));
        }else if(teleport.contains("TELEPORT")){
            handleSpellRunes(bot, SpellsData.valueOf(teleport), 10);
        }else{
            bot.getBankVariables().addAdditionalItems(new ArrayList<>(List.of(teleport)));
            bot.getBankVariables().addAdditionalItemsQtys(new ArrayList<>(List.of(1)));
        }
    }

    public static void handleSpellRunes(Bot bot, SpellsData spell, int qty){
        List<Pair<Runes, Integer>> runes = spell.getRunesNeeded();
        for (Pair<Runes, Integer> rune : runes) {
            int index = bot.getBankVariables().getSpellRunes().indexOf(rune.getLeft().toString());
            if(index == -1){
                bot.getBankVariables().addSpellRunes(new ArrayList<>(List.of(rune.getLeft().toString())));
                bot.getBankVariables().addSpellRunesQtys(new ArrayList<>(List.of(qty * rune.getRight())));
            }else{
                bot.getBankVariables().getSpellRunesQtys().set(index, bot.getBankVariables().getSpellRunesQtys().get(index) + qty * rune.getRight());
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

    public static boolean checkIfItemIsTools(Bot bot, boolean bank, String item) {
        if (bank) {
            if (item.equals("axe")) {
                tool = getBankUsableAxe(bot);
                BankUtils.withdrawTools();
                return true;
            } else if (item.equals("pickaxe")) {
                tool = getBankUsablePickaxe(bot);
                BankUtils.withdrawTools();
                return true;
            }
        } else {
            if (item.equals("axe")) {
                return isAxeInInventory();
            } else if (item.equals("pickaxe")) {
                //TODO
                //Utils.tool = getInvUsablePickaxe();
                //return true;
            }
        }
        return false;
    }

    public static boolean checkIfItemIsCoins(Bot bot, String item) {
        if (item.equals("Coins")) {
            if (Bank.withdraw(item, 10000)) {
                return true;
            } else {
                ClientUI.showAlert(ClientUI.AlertLevel.ERROR, "Not enough coins in bank.");
                stop(bot, "Not enough coins in bank");
            }
        }
        return false;
    }

    public static boolean checkIfItemIsFood(Bot bot, String item, int qty) {
        if (Items.valueOf(convertName(item)).isFood()) {
            while (Skill.CONSTITUTION.getCurrentLevel() + 5 < Skill.CONSTITUTION.getBaseLevel()) {
                if (item.equals("Saradomin brew(4)")) {
                    break;
                    //TODO BREW CASE
//                    for (int i = 0; i < 3; i++) {
//                        Utils.drinkPotion(item, "Saradomin brew");
//                        Utils.delay(600, 750);
//                    }
                } else {
                    withdraw(bot, item, 1);
                    delayWhileNotIdle(600, 600);
                    eatFood(item, item);
                    delayWhileNotIdle(600, 600);
                }
            }
            return withdraw(bot, item, qty);
        }
        return false;
    }

    public static boolean withdrawAmmunition(Bot bot, String item) {
        if (Items.valueOf(convertName(item)).isAmmunition()) {
            return withdraw(bot, item, 2000);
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

    public static boolean checkIfItemIsRune(Bot bot, String item) {
        return Items.valueOf(convertName(item)).isRune();
    }

    public static boolean checkIfItemIsAmmunition(Bot bot, String item) {
        if(Items.valueOf(convertName(item)).isAmmunition()){
            BankUtils.withdrawAmmunition(bot, item);
            return true;
        }else{
            return false;
        }
    }

    //TODO rework non boss items to accept multiple inputs
    public static void checkForAdditionalItems(Bot bot) {
        String item = bot.getSlayerVariables().getTaskParameters()[bot.getSlayerVariables().getItemIndex()];
        if(item == null) return;
        if (!item.equals("")) {
            bot.getBankVariables().setAntifire(item.equals("ANTI_FIRE"));
            bot.getBankVariables().setAntipoison(item.equals("ANTI_POISON"));
            addAdditionalItems(bot, item);
        }
    }

    public static void checkForBossItems(Bot bot) {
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

    public static void addAdditionalItems(Bot bot, String item) {
        log.info("Task specific item is: " + item);
        if (!item.equals("ANTI_FIRE") && !item.equals("ANTI_POISON")) {
            if (itemOrEquipment(Items.valueOf(item).getFullName())) {
                replaceEquipment(bot);
            } else {
                bot.getBankVariables().addAdditionalItems(new ArrayList<>(List.of(item)));
                bot.getBankVariables().addAdditionalItemsQtys(new ArrayList<>(List.of(1)));
            }
        }
    }

    public static boolean checkIfWeHaveItem(Bot bot, String itemName, int qty) {
        if (Items.valueOf(convertName(itemName)).hasVersions()) {
            boolean flag = false;
            for (String s : Items.valueOf(convertName(itemName)).getVersions()) {
                log.info("Checking if we have: " + s + ".");
                if (checkInventory(s)) {
                    flag = true;
                }
            }
            if (!flag) {
                setMissingItem(bot, Items.valueOf(convertName(itemName)).getFullName(), qty);
                return false;
            }
        } else {
            log.info("checking if we have: " + Items.valueOf(itemName).getFullName() + ".");
            if (!checkInventory(Items.valueOf(itemName).getFullName())) {
                setMissingItem(bot, Items.valueOf(itemName).getFullName(), qty);
                return false;
            }
        }
        return true;
    }

    public static boolean checkIfWeHaveItems(Bot bot) {
        if (!checkIfWeHaveAdditionalItems(bot)) return false;
        //if (!checkIfWeHaveTeleportItems(bot)) return false;
        if (!checkIfWeHaveRunes(bot)) return false;
        if (!checkIfWeHavePotions(bot)) return false;
        return checkIfWeHaveHealing(bot);
    }

//
//    public static boolean checkIfWeHaveTeleportItems(CombatBot bot) {
//        for (String item : bot.getBankVariables().getTeleportItems()) {
//            log.info("Looking for " + item);
//            try {
//                if (item.equals("")) continue;
//                if (item.equals("NONE")) continue;
//                if (Items.valueOf(convertName(item)).IsJewellery()){
//                    if (!checkIfWeHaveItem(bot, item, 1)) return false;
//                }else{
//                    if (!checkIfWeHaveItem(bot, item, 10)) return false;
//                }
//            } catch (IllegalArgumentException e) {
//                logItemException(bot, e);
//            }
//        }
//        return true;
//    }

    public static boolean checkIfWeHaveAdditionalItems(Bot bot) {
        ArrayList<Integer> indexes = checkEquipment(bot, bot.getBankVariables().getAdditionalItems());
        for (int i = 0; i < bot.getBankVariables().getAdditionalItems().size(); i++) {
            if (indexes.contains(i)) {
                String itemName = bot.getBankVariables().getAdditionalItems().get(i);
                log.info("itemName is: " + itemName);
                try {
                    if (!BankUtils.checkIfItemIsTools(bot, false, Items.valueOf(itemName).getFullName())) {
                        if (Items.valueOf(itemName).hasVersions()) {
                            boolean exists = false;
                            log.info("Item has versions.");
                            for (String itemNameVersion : Items.valueOf(itemName).getVersions()) {
                                log.info("checking if we have: " + itemNameVersion + ".");
                                if (checkInventory(itemNameVersion)) {
                                    log.info("we do have " + itemNameVersion + ".");
                                    exists = true;
                                    break;
                                }else{
                                    log.info("we could not find " + itemNameVersion + ".");
                                }
                            }
                            if (exists) {
                                continue;
                            }
                            log.info("we do not have " + itemName + ".");
                            setMissingItem(bot, Items.valueOf(itemName).getFullName(), bot.getBankVariables().getAdditionalItemsQtys().get(i));
                            return false;
                        }
                        if (!checkIfWeHaveItem(bot, itemName, bot.getBankVariables().getAdditionalItemsQtys().get(i)))
                            return false;
                    } else {
                        log.info("checking if we have: " + Items.valueOf(itemName).getFullName() + ".");
                        if (!checkInventoryPattern(Items.valueOf(itemName).getFullName())) {
                            setMissingItem(bot, Items.valueOf(itemName).getFullName(), bot.getBankVariables().getAdditionalItemsQtys().get(i));
                            return false;
                        }
                    }
                } catch (IllegalArgumentException e) {
                    String[] invalidItemTrace = String.valueOf(e).split("\\.");
                    log.info("Illegal item not supported: " + invalidItemTrace[invalidItemTrace.length - 1]);
                    ClientUI.showAlert(ClientUI.AlertLevel.ERROR, "Illegal item not supported: " + invalidItemTrace[invalidItemTrace.length - 1]);
                    stop(bot, "Illegal item not supported: " + invalidItemTrace[invalidItemTrace.length - 1]);
                }
            }
        }
        return true;
    }

    public static boolean checkIfWeHaveRunes(Bot bot) {
        if (bot.getConfig().RUNE_POUCH != null) {
            SpriteItem runePouch = Inventory.getItems(Items.valueOf(bot.getConfig().RUNE_POUCH).getFullName()).first();
            if (runePouch != null) {
                Varbit RUNE_POUCH_RUNE1 = Varbits.load(29);
                Varbit RUNE_POUCH_RUNE2 = Varbits.load(1622);
                Varbit RUNE_POUCH_RUNE3 = Varbits.load(1623);
                //public static final int RUNE_POUCH_RUNE4 = 14285;
                for (String rune : bot.getBankVariables().getSpellRunes()) {
                    log.info("checking if we have: " + Items.valueOf(rune).getFullName() + ".");
                    if(bot.getBankVariables().getSpellRunes().indexOf(rune) > 2){
                        if (!checkIfWeHaveItem(bot, rune, bot.getBankVariables().getSpellRunesQtys().get(bot.getBankVariables().getSpellRunes().indexOf(rune)))) return false;
                    }else{
                        if (!(Runes.valueOf(rune).getRunepouchID() == RUNE_POUCH_RUNE1.getValue() ||
                                Runes.valueOf(rune).getRunepouchID() == RUNE_POUCH_RUNE2.getValue() ||
                                Runes.valueOf(rune).getRunepouchID() == RUNE_POUCH_RUNE3.getValue())) {
                            setMissingItem(bot, Items.valueOf(rune).getFullName(), bot.getBankVariables().getSpellRunesQtys().get(bot.getBankVariables().getSpellRunes().indexOf(rune)));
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
                if (!checkIfWeHaveItem(bot, rune, bot.getBankVariables().getSpellRunesQtys().get(bot.getBankVariables().getSpellRunes().indexOf(rune)))) return false;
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
                log.info("Rune id is: " + Runes.valueOf(rune).getRunepouchID());
                log.info("Rune id is: " + RUNE_POUCH_RUNE1.getValue());
                log.info("Rune id is: " + RUNE_POUCH_RUNE2.getValue());
                log.info("Rune id is: " + RUNE_POUCH_RUNE3.getValue());
                if(!(
                        Runes.valueOf(rune).getRunepouchID() == RUNE_POUCH_RUNE1.getValue() ||
                                Runes.valueOf(rune).getRunepouchID() == RUNE_POUCH_RUNE2.getValue() ||
                                Runes.valueOf(rune).getRunepouchID() == RUNE_POUCH_RUNE3.getValue()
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

    public static boolean checkIfWeHavePotions(Bot bot) {
        int offset = 0;
        if(Objects.equals(bot.getConfig().getMELEE_POTION(), SUPER_SET.toString())){
            offset = 3;
            if (bot.getBankVariables().isMelee() && !Objects.equals(bot.getBankVariables().getPotions().get(0), "")) {
                if (!checkPotion(bot, "SUPER_ATTACK")) return false;
            }
            if (bot.getBankVariables().isMelee() && !Objects.equals(bot.getBankVariables().getPotions().get(1), "")) {
                if (!checkPotion(bot, "SUPER_STRENGTH")) return false;
            }
            if (bot.getBankVariables().isMelee() && !Objects.equals(bot.getBankVariables().getPotions().get(2), "")) {
                if (!checkPotion(bot, "SUPER_DEFENCE")) return false;
            }
        }else{
            if (bot.getBankVariables().isMelee() && !Objects.equals(bot.getBankVariables().getPotions().get(0), "")) {
                if (!checkPotion(bot, bot.getConfig().MELEE_POTION)) return false;
            }
        }
        if (bot.getBankVariables().isRange() && !Objects.equals(bot.getBankVariables().getPotions().get(1 + offset), "")) {
            if (!checkPotion(bot, bot.getConfig().RANGE_POTION)) return false;
        }
        if (bot.getBankVariables().isMagic() && !Objects.equals(bot.getBankVariables().getPotions().get(2 + offset), "")) {
            if (!checkPotion(bot, bot.getConfig().MAGIC_POTION)) return false;
        }
        if (!Objects.equals(bot.getBankVariables().getPotions().get(3 + offset), "")) {
            if (!checkPotion(bot, bot.getConfig().ENERGY_POTION)) return false;
        }
        if (!Objects.equals(bot.getBankVariables().getPotions().get(4 + offset), "")) {
            if (!checkPotion(bot, bot.getConfig().RESTORE_POTION)) return false;
        }
        if (bot.getBankVariables().isAntifire() && !Objects.equals(bot.getBankVariables().getPotions().get(5 + offset), "")) {
            if (!checkPotion(bot, bot.getConfig().ANTIFIRE_POTION)) return false;
        }
        if (bot.getBankVariables().isAntipoison() && !Objects.equals(bot.getBankVariables().getPotions().get(6 + offset), "")) {
            if (!checkPotion(bot, bot.getConfig().ANTIPOISON_POTION)) return false;
        }
        return true;
    }

    public static boolean checkIfWeHaveHealing(Bot bot) {
        if (bot.getBankVariables().getHealing().equals("")) return true;
        if (bot.getBankVariables().getHealing().equals("NONE")) return true;
        log.info("bot healing qty: " + bot.getBankVariables().getHealingQty());

        return checkIfWeHaveItem(bot, bot.getBankVariables().getHealing(), bot.getBankVariables().getHealingQty());
    }


    public static void setMissingItem(Bot bot, String item, int qty) {
        bot.getBankVariables().setCurItem(item);
        bot.getBankVariables().setCurQty(qty);
    }

    public static boolean checkPotion(Bot bot, String potion) {
        int qty = bot.getBankVariables().getPotionQtys().get(bot.getBankVariables().getPotions().indexOf(potion));
        if (qty != 0) {
            return checkIfWeHaveItem(bot, potion, qty);
        }
        return true;
    }
}
