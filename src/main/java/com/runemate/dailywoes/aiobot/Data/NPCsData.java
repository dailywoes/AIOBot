package com.runemate.dailywoes.aiobot.Data;

import com.fasterxml.jackson.core.type.TypeReference;
import lombok.Getter;

import java.util.HashMap;
import java.util.Map;

import static com.runemate.dailywoes.aiobot.Utils.SlayerUtils.getAndMapContentsFromJson;

@Getter
@SuppressWarnings("DuplicatedCode")
public class NPCsData {

    public static Map<String, NPC> npcsMap;

    public static void loadNPCs() {
        npcsMap = new HashMap<>();
        TypeReference<HashMap<String, NPC>> typeRef = new TypeReference<>() {
        };
        npcsMap = getAndMapContentsFromJson("Npcs.json", typeRef);
        for (java.util.Map.Entry<String, NPC> entry : npcsMap.entrySet()) {
            entry.getValue().setName(entry.getKey());
        }
    }

    public static Map<String, NPC> getNpcsMap() {
        if (npcsMap == null) loadNPCs();
        return npcsMap;
    }

    public static NPC getNPC(String name) {
        if (npcsMap == null) loadNPCs();
        return npcsMap.get(name);
    }
}
