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
        return itemsMap.get(name);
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