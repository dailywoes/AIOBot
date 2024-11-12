package com.runemate.dailywoes.aiobot.Data;

import com.fasterxml.jackson.core.type.TypeReference;
import lombok.extern.log4j.Log4j2;

import java.util.*;

import static com.runemate.dailywoes.aiobot.Utils.SlayerUtils.getAndMapContentsFromJson;

@Log4j2
public class ItemsData {

    public static Map<String, Item> itemsMap;

    public static Map<String, Item> getItemsMap() {
        return itemsMap;
    }

    public static void loadItems() {
        itemsMap = new HashMap<>();
        TypeReference<HashMap<String,Item>> typeRef = new TypeReference<>() {};
        itemsMap = getAndMapContentsFromJson("Items.json", typeRef);
        for (Map.Entry<String, Item> entry : itemsMap.entrySet()) {
            entry.getValue().setName(entry.getKey());
        }
    }

    public static Item getItem(String name) {
        if (itemsMap == null) loadItems();
        return itemsMap.get(name);
    }



    public boolean IsJewellery(Item item) {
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

    public static boolean dontIgnoreIfBossLoot(Item item) {
        return switch (item.getName()) {
            case "COINS" -> true;
            default -> false;
        };
    }
}