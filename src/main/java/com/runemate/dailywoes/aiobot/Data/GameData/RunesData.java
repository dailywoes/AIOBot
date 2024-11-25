package com.runemate.dailywoes.aiobot.Data.GameData;

import com.fasterxml.jackson.core.type.TypeReference;
import lombok.Getter;
import lombok.Setter;

import java.util.HashMap;
import java.util.Map;

import static com.runemate.dailywoes.aiobot.Utils.SlayerUtils.getAndMapContentsFromJson;

public class RunesData {

    public static Map<String, RunesData.Rune> runesMap;

    public static void loadRunes() {
        runesMap = new HashMap<>();
        TypeReference<HashMap<String,RunesData.Rune>> typeRef = new TypeReference<>() {};
        runesMap = getAndMapContentsFromJson("Runes.json", typeRef);
        for (java.util.Map.Entry<String, RunesData.Rune> entry : runesMap.entrySet()) {
            entry.getValue().setKey(entry.getKey());
        }
    }

    public static java.util.Map<String, RunesData.Rune> getRunesMap() {
        if (runesMap == null) loadRunes();
        return runesMap;
    }

    public static RunesData.Rune getRune(String name) {
        if (runesMap == null) loadRunes();
        return runesMap.get(name);
    }

    @Getter
    @Setter
    public static class Rune {
        private String key;
        private String name;
        private int runepouchID;

    }
}
