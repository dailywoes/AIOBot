package com.runemate.dailywoes.aiobot.Data;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.io.IOException;
import java.util.Map;

public class RemoveTag {

    public static void main(String[] args) {
        ObjectMapper objectMapper = new ObjectMapper();
        File file = new File("C:\\IntelliJ\\AIOBot\\src\\main\\resources\\Items.json");

        try {
            Map<String, Map<String, Object>> items = objectMapper.readValue(file, new TypeReference<>() {});
            for (Map.Entry<String, Map<String, Object>> entry : items.entrySet()) {
                Map<String, Object> itemDetails = entry.getValue();
                if(itemDetails.get("isWeapon") != null && itemDetails.get("isWeapon").equals(true)) {
                    continue;
                }else{
                    itemDetails.remove("isMeleeWeapon");
                    itemDetails.remove("isRangeWeapon");
                    itemDetails.remove("isMagicWeapon");
                    itemDetails.remove("specialAttackEnergy");
                    itemDetails.remove("hasSpecialAttack");
                    itemDetails.remove("attackRange");
                    itemDetails.remove("attackSpeed");
                }
            }
            objectMapper.writeValue(file, items);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}