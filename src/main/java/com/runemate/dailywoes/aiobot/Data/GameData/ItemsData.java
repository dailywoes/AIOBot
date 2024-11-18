package com.runemate.dailywoes.aiobot.Data.GameData;

import com.fasterxml.jackson.core.type.TypeReference;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.log4j.Log4j2;

import java.util.*;

import static com.runemate.dailywoes.aiobot.Utils.SlayerUtils.getAndMapContentsFromJson;

@Log4j2
public class ItemsData {

    public static Map<String, ItemsData.Item> itemsMap;

    public static void loadItems() {
        itemsMap = new HashMap<>();
        TypeReference<HashMap<String, ItemsData.Item>> typeRef = new TypeReference<>() {};
        itemsMap = getAndMapContentsFromJson("Items.json", typeRef);
        for (Map.Entry<String, ItemsData.Item> entry : itemsMap.entrySet()) {
            entry.getValue().setName(entry.getKey());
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
        return itemsMap.get(name);
    }



    public boolean IsJewellery(ItemsData.Item item) {
        return switch (item.getName()) {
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
        return switch (item.getName()) {
            case "COINS" -> true;
            default -> false;
        };
    }

    @Getter
    @Setter
    public static class Item {

        private String name;
        private String fullName;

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



//
//    public Item(String name, String[] contents) {
//        this.name = name;
//        this.fullName = contents[0];
//        this.versions = Boolean.parseBoolean(contents[1]);
//        this.value = Boolean.parseBoolean(contents[2]);
//        this.alchable = Boolean.parseBoolean(contents[3]);
//        this.ignore = Boolean.parseBoolean(contents[4]);
//    }

    }
}