package com.runemate.dailywoes.aiobot.Data;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.runemate.dailywoes.Bot;
import com.runemate.dailywoes.aiobot.Data.GameData.ItemsData;

import java.io.File;
import java.io.IOException;
import java.util.Map;

import static com.runemate.dailywoes.aiobot.Utils.CombatUtils.dusk;

public class AddTag {

    public static void main(String[] args) {
        ObjectMapper objectMapper = new ObjectMapper();
        File file = new File("C:\\IntelliJ\\AIOBot\\src\\main\\resources\\GameObjects.json");

        try {
            // Read the JSON file into a Map
            Map<String, Map<String, Object>> itemsMap = objectMapper.readValue(file, new TypeReference<>() {});

            // Update each entry with the isAmmunition tag
            for (Map.Entry<String, Map<String, Object>> entry : itemsMap.entrySet()) {
                String itemName = entry.getKey();
                Map<String, Object> itemDetails = entry.getValue();
                boolean isTag = hasTag(itemName);
                itemDetails.put("hasItem", isTag);
//                String[] tagAmt = isTag(itemName);
//                if(entry.getValue().get("hasItem").equals(true)) {
//                    itemDetails.put("getItem", tagAmt);
//                } else {
//                    continue;
//                }
            }

            // Write the updated Map back to the JSON file
            objectMapper.writerWithDefaultPrettyPrinter().writeValue(file, itemsMap);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private static String[] isTag(String name) {
        switch (name) {
            case "ENTRANCE_BRIMHAVEN_DUNGEON", "CREVICE_KRAKEN", "LEVER_KBD", "CAVE_WYVERNS" -> {
                return new String[]{"KEY_1"};
            }
            default -> {
                return null;
            }
        }
    }

    private static boolean hasTag(String name) {
        return switch (name) {
            case "ENTRANCE_BRIMHAVEN_DUNGEON", "CREVICE_KRAKEN", "LEVER_KBD", "CAVE_WYVERNS" -> true;
            default -> false;
        };
    }
}