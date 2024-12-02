package com.runemate.dailywoes.aiobot.Data.GameData;

import com.fasterxml.jackson.core.type.TypeReference;
import com.runemate.dailywoes.aiobot.Utils.Utils;
import com.runemate.game.api.hybrid.entities.definitions.ItemDefinition;
import com.runemate.game.api.hybrid.local.hud.interfaces.Equipment;
import com.runemate.game.api.hybrid.queries.SpriteItemQueryBuilder;
import com.runemate.game.api.hybrid.queries.results.SpriteItemQueryResults;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.log4j.Log4j2;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.text.similarity.LevenshteinDistance;

import java.util.*;
import java.util.regex.Pattern;

import static com.runemate.dailywoes.aiobot.Utils.SlayerUtils.getAndMapContentsFromJson;

@Log4j2
public class ItemsData {

    public static Map<String, ItemsData.Item> itemsMap;

    public static void loadItems() {
        itemsMap = new HashMap<>();
        TypeReference<HashMap<String, ItemsData.Item>> typeRef = new TypeReference<>() {};
        itemsMap = getAndMapContentsFromJson("Items.json", typeRef);
        for (Map.Entry<String, ItemsData.Item> entry : itemsMap.entrySet()) {
            entry.getValue().setKey(entry.getKey());
        }
    }

    public static Map<String, ItemsData.Item> getItemsMap() {
        if (itemsMap == null) loadItems();
        return itemsMap;
    }

    public static ItemsData.Item getItem(String name) {
        //log.info("Getting item: " + name);
        if (itemsMap == null) loadItems();
        //log.info("Item in itemMap: " + itemsMap.get(name));
        if (itemsMap.get(name) == null) {
            log.info("Item not found: {}", name);
            log.info("Attempting to create a new item: {}", name);
            //This is a failsafe that will create most items on occurrence that are not in the json data file.
            createNewItem(name);
        }
        return itemsMap.get(name);
    }

    public static void createNewItem(String key) {
        ItemsData.Item item = new ItemsData.Item();
        item.setKey(key);

        String searchTerm = key.substring(0, 3);

        List<ItemDefinition> results = ItemDefinition
                .loadAll((itemDefinition) -> itemDefinition.getName().toUpperCase().contains(searchTerm));

        ArrayList<ItemDefinition> refinedResults = new ArrayList<>();

        for(ItemDefinition result : results){
            String resultKey = Utils.convertName(result.getName());
            if(resultKey.equals(key) && !result.isNoted()){
                refinedResults.add(result);
            }
        }

        ItemDefinition itemDefinition = refinedResults.get(0);

        item.setKey(key);
        item.setName(itemDefinition.getName());
        item.setVariants(false);
        item.setValue(true);
        item.setAlchable(false);
        item.setIgnore(false);
        item.setFood(false);
        item.setPotion(false);
        item.setRune(false);
        item.setAmmunition(false);
        item.setWeapon(
                itemDefinition.isEquipable() &&
                itemDefinition.getEquipmentSlot() != null &&
                itemDefinition.getEquipmentSlot().equals(Equipment.Slot.WEAPON)
        );

        itemsMap.put(key, item);

//        log.info("results size after eliminating non matches: " + refinedResults.size());
//        for(ItemDefinition result : refinedResults){
//            log.info("result: " + result.getName());
//            log.info("result id: " + result.getId());
//            log.info("result id: " + result.g());
//            log.info("result noted: " + result.isNoted());
//            log.info("result equippable: " + result.isEquipable());
//            log.info("result equipment slot: " + result.getEquipmentSlot());
//        }
    }

    public boolean IsJewellery(ItemsData.Item item) {
        return switch (item.getKey()) {
            case "BURNING_AMULET" -> true;
            case "RING_OF_DUELING" -> true;
            case "DIGSITE_PENDANT" -> true;
            case "RING_OF_WEALTH" -> true;
            case "SKILLS_NECKLACE" -> true;
            case "COMBAT_BRACELET" -> true;
            case "AMULET_OF_GLORY" -> true;
            case "AMULET_OF_GLORY_T" -> true;
            case "SLAYER_RING" -> true;
            default -> false;
        };
    }

    public static boolean dontIgnoreIfBossLoot(ItemsData.Item item) {
        return switch (item.getKey()) {
            case "COINS" -> true;
            default -> false;
        };
    }

    @Getter
    @Setter
    public static class Item {

        private String key;
        private String name;

        private boolean variants;
        private String[] variantNames;

        private boolean value;
        private boolean alchable;
        private boolean ignore;
        private boolean food;
        private boolean potion;
        private boolean rune;
        private boolean ammunition;

        private boolean weapon;
        private boolean meleeWeapon;
        private boolean rangeWeapon;
        private boolean magicWeapon;
        private int attackSpeed;
        private int attackRange;

        private boolean specialAttack;
        private int specialEnergy;

        public boolean hasVariants() {
            return variants;
        }

        public boolean hasSpecialAttack() {
            return specialAttack;
        }

        public int getAttackRange() {
            if(this.attackRange != 0) return this.attackRange;

            if(this.isMeleeWeapon()) return 1;
            if(this.isRangeWeapon()) return 6;
            if(this.isMagicWeapon()) return 6;
            return 1;
        }

        public int getAttackSpeed() {
            if(this.attackSpeed != 0) return this.attackSpeed;

            if(this.isMeleeWeapon()) return 6;
            if(this.isRangeWeapon()) return 6;
            if(this.isMagicWeapon()) return 6;
            return 6;
        }
    }
}