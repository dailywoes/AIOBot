package com.runemate.dailywoes.aiobot.Data.GameData;

import com.fasterxml.jackson.core.type.TypeReference;
import com.runemate.game.api.hybrid.local.Varps;
import lombok.Getter;
import lombok.Setter;

import java.util.HashMap;
import java.util.Map;

import static com.runemate.dailywoes.aiobot.Utils.SlayerUtils.getAndMapContentsFromJson;

public class SlayerLocationData {
    public static Map<String, SlayerLocationData.SlayerLocation> slayerLocationMap;

    public static void loadLocations() {
        slayerLocationMap = new HashMap<>();
        TypeReference<HashMap<String, SlayerLocationData.SlayerLocation>> typeRef = new TypeReference<>() {};
        slayerLocationMap = getAndMapContentsFromJson("SlayerLocations.json", typeRef);
        for (Map.Entry<String, SlayerLocationData.SlayerLocation> entry : slayerLocationMap.entrySet()) {
            entry.getValue().setKey(entry.getKey());
        }
    }

    public static SlayerLocationData.SlayerLocation getLocation(String key) {
        if (slayerLocationMap == null) loadLocations();
        return slayerLocationMap.get(key);
    }

    public static SlayerLocationData.SlayerLocation loadLocation(){
        if (slayerLocationMap == null) loadLocations();
        for(Map.Entry<String, SlayerLocationData.SlayerLocation> slayerLocation : slayerLocationMap.entrySet()) {
            if (slayerLocation.getValue().getLocationId() == Varps.getAt(2096).getValue()) {
                return slayerLocation.getValue();
            }
        }
        return null;
    }

    @Getter
    @Setter
    public static class SlayerLocation {
        private String key;
        private String name;
        private int locationId;
    }
}
