package com.runemate.dailywoes.aiobot.Utils;

import com.runemate.dailywoes.Bot;
import com.runemate.dailywoes.aiobot.Data.GameData.ItemsData;
import com.runemate.game.api.hybrid.entities.GroundItem;
import com.runemate.game.api.hybrid.entities.Player;
import com.runemate.game.api.hybrid.entities.definitions.ItemDefinition;
import com.runemate.game.api.hybrid.input.direct.DirectInput;
import com.runemate.game.api.hybrid.input.direct.MenuAction;
import com.runemate.game.api.hybrid.local.Skill;
import com.runemate.game.api.hybrid.local.hud.interfaces.Inventory;
import com.runemate.game.api.hybrid.local.hud.interfaces.SpriteItem;
import com.runemate.game.api.hybrid.location.Area;
import com.runemate.game.api.hybrid.net.GrandExchange;
import com.runemate.game.api.hybrid.queries.results.LocatableEntityQueryResults;
import com.runemate.game.api.hybrid.region.GroundItems;
import lombok.extern.log4j.Log4j2;

import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.function.BooleanSupplier;
import java.util.regex.Pattern;

import static com.runemate.dailywoes.aiobot.Utils.BankUtils.*;
import static com.runemate.dailywoes.aiobot.Utils.SlayerUtils.bankTask;

@Log4j2
public class ItemUtils {

    public static boolean isThereFoodOnGround(Bot bot, Player player) {
        if(player.getArea() == null) return false;

        Area searchArea = player.getArea().grow(bot.getConfig().LOOT_RADIUS, bot.getConfig().LOOT_RADIUS);
        LocatableEntityQueryResults<GroundItem> items = getReachableGroundItems(searchArea);

        return findFoodItem(items);
    }

    private static LocatableEntityQueryResults<GroundItem> getReachableGroundItems(Area searchArea) {
        return GroundItems.newQuery()
                .reachable()
                .within(searchArea)
                .results()
                .sortByDistance();
    }

    private static boolean findFoodItem(LocatableEntityQueryResults<GroundItem> items) {
        if (items.isEmpty()) return false;

        return items.stream()
                .filter(item -> item.getDefinition() != null)
                .anyMatch(item -> ItemsData.getItemsMap().values().stream()
                .anyMatch(itemData -> itemData.isFood() &&
                          Objects.equals(
                                  itemData.getFullName(),
                                  item.getDefinition().getName()
                          )));
    }

    public static boolean isThereLootOnGround(Bot bot, Player player) {
        Area lootRadius = player.getArea().grow(bot.getConfig().LOOT_RADIUS, bot.getConfig().LOOT_RADIUS);
        List<GroundItem> groundItems = GroundItems.newQuery().mine().reachable().within(lootRadius).results().stream().sorted(
                Comparator.comparingInt(i -> {
                    GroundItem item = (GroundItem) i;
                    GrandExchange.Item geItem = null;
                    //TODO Special case for coins
                    //TODO Special case list that are weird, 13474 (big bones?), 995 (coins?),
                    if(item.getId() == 13501) log.info("Weird item: " + item.getDefinition().getName());
                    try{
                        if(item.getId() != 995 && item.getId() != 13474) geItem = GrandExchange.lookup(item.getId());
                    }catch(Exception e){
                        log.info("Weird item: " + item.getDefinition().getName());
                        return 0;
                    }
                    if (geItem == null) {
                        return Integer.MAX_VALUE; //this is for untradables you can instead grab the itemdefinition and use alch price
                    }
                    return geItem.getPrice() * item.getQuantity();
                }).reversed()).toList();
        log.info("Ground items are: {}", groundItems);
        if (!groundItems.isEmpty()) {
            for (GroundItem groundItem : groundItems) {
                if(isItemWorthPickingUp(bot, groundItem)) return true;
            }
        }
        return false;
    }

    public static boolean isItemWorthPickingUp(Bot bot, GroundItem groundItem) {
        ItemDefinition iDef = groundItem.getDefinition();
        if (iDef == null) return false;
        try{
            ItemsData.Item item = ItemsData.getItem(Utils.convertName(iDef.getName()));

            if (item.isIgnore())    return false;
            if (item.isValue())     return ItemIsWorthPickingUp(bot, groundItem);
            if (item.isRune())      return ItemIsWorthPickingUp(bot, groundItem);
            if (iDef.isNoted())     return ItemIsWorthPickingUp(bot, groundItem);
            if (item.isAlchable())  return ItemIsWorthPickingUp(bot, groundItem);
            if (item.isAmmunition())return ItemIsWorthPickingUp(bot, groundItem);

        }catch (NullPointerException ignored) {}
        return false;
    }

    public static boolean ItemIsWorthPickingUp(Bot bot, GroundItem item) {
        bot.getCombatVariables().setLoot(item);
        return true;
    }

    public static void setMasterEquipmentAndInventoryParameters(Bot bot) {
        log.info("Setting slayer master banking parameters");
        checkForSpecialTeleport(bot);
        checkForHouse(bot);
    }

    public static void setTaskEquipmentAndInventoryParameters(Bot bot) {
        log.info("Setting slayer task banking parameters");
        setTaskEquipment(bot);
        checkForAdditionalItems(bot);
        checkForBossItems(bot);

        checkForSpecialTeleport(bot);
        checkForMultipleStyles(bot);
        checkForRunePouch(bot);
        checkForThralls(bot);
        checkForPotions(bot);
        checkForHealing(bot);
        checkForCannon(bot);
        checkForHouse(bot);
        checkForSpell(bot);
    }

    public static boolean checkPotion(Bot bot, BooleanSupplier condition, boolean required, boolean necessary, String p, String action) {
        if (p.isEmpty()) return false;
        String name = ItemsData.getItem(p).getFullName();
        if(name.contains("Divine") && Skill.CONSTITUTION.getCurrentLevel() + 30 <= Skill.CONSTITUTION.getBaseLevel()) return false;
        log.info("Checking if we have {}.", name);
        if (bot.getBankVariables().getPotions().contains(p)) {
            if (condition.getAsBoolean()) {
                if (!havePotion(name) && required) {
                    log.info("Run out of {}, banking immediately.", name);
                    bankTask(bot);
                } if (!havePotion(name) && necessary) {
                    log.info("Run out of {}, banking on next kill.", name);
                    bot.getCombatVariables().setBankSupplies(true);
                } else {
                    log.info("Drinking " + name + ".");
                    bot.getCombatVariables().setDIConsumable(2);
                    useItem(bot, name, name, action);
                }
                return true;
            }
        }
        return false;
    }

    public static boolean havePotion(String p) {
        return Inventory.contains(Pattern.compile(p.substring(0, p.length() - 3)));
    }

    public static void drinkPotion(Bot bot, String p, String name) {
        String substring = p.substring(0, p.length() - 3);
        if (Inventory.contains(Pattern.compile(substring))) {
            log.info("Drinking " + name + ".");
            SpriteItem potion = Inventory.getItems(Pattern.compile(substring)).first();
            if (potion != null) {
                //potion.click();
                if(bot.getCombatVariables().getDICounter() >= bot.getConfig().DI_COUNTER_THRESHOLD) return;
                DirectInput.send(MenuAction.forSpriteItem(potion, "Drink"));
                //Execution.delay(250, 500);
            }
        }
    }

    public static void useItem(Bot bot, String p, String var1, String var2) {
        String substring = p.substring(0, p.length() - 3);
        if (Inventory.contains(Pattern.compile(substring))) {
            log.info("Using " + var1);
            SpriteItem item = Inventory.getItems(Pattern.compile(substring)).first();
            if (item != null) {
                //item.click();
                if(bot.getCombatVariables().getDICounter() >= bot.getConfig().DI_COUNTER_THRESHOLD) return;
                int doses = 0;
                if(p.contains("Divine")){
                    int dose_1 = Inventory.getQuantity(substring + "(1)");
                    int dose_2 = Inventory.getQuantity(substring + "(2)");
                    int dose_3 = Inventory.getQuantity(substring + "(3)");
                    int dose_4 = Inventory.getQuantity(substring + "(4)");
                    doses = (dose_4 * 4) + (dose_3 * 3) + (dose_2 * 2) + dose_1;
                }
                DirectInput.send(MenuAction.forSpriteItem(item, var2));
                if(p.contains("Divine")){
                    Utils.delay(600, 600);
                    int dose_1 = Inventory.getQuantity(substring + "(1)");
                    int dose_2 = Inventory.getQuantity(substring + "(2)");
                    int dose_3 = Inventory.getQuantity(substring + "(3)");
                    int dose_4 = Inventory.getQuantity(substring + "(4)");
                    int dosesAfter = (dose_4 * 4) + (dose_3 * 3) + (dose_2 * 2) + dose_1;
                    if(doses > dosesAfter){
                        if(p.contains("Divine super")) bot.getCombatVariables().setMeleeDivineCooldown(300);
                        if(p.contains("Divine ranging") || p.contains("Divine bastion")) bot.getCombatVariables().setRangeDivineCooldown(300);
                    }
                }
            }
        }
    }
}
