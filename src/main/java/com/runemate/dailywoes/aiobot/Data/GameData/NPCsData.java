package com.runemate.dailywoes.aiobot.Data.GameData;

import com.fasterxml.jackson.core.type.TypeReference;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.log4j.Log4j2;

import java.util.HashMap;
import java.util.Map;

import static com.runemate.dailywoes.aiobot.Utils.SlayerUtils.getAndMapContentsFromJson;

@Getter
@Log4j2
public class NPCsData {

    public static Map<String, NPCsData.NPC> npcsMap;

    public static void loadNPCs() {
        npcsMap = new HashMap<>();
        TypeReference<HashMap<String, NPCsData.NPC>> typeRef = new TypeReference<>() {
        };
        npcsMap = getAndMapContentsFromJson("Npcs.json", typeRef);
        for (java.util.Map.Entry<String, NPCsData.NPC> entry : npcsMap.entrySet()) {
            entry.getValue().setName(entry.getKey());
        }
    }

    public static Map<String, NPCsData.NPC> getNpcsMap() {
        if (npcsMap == null) loadNPCs();
        return npcsMap;
    }

    public static NPCsData.NPC getNPC(String name) {
        if (npcsMap == null) loadNPCs();
        return npcsMap.get(name);
    }

    @Getter
    @Setter
    public static class NPC {

        private String name;
        private String fullName;

        private String coordinates;
        private String action;
        private boolean hasDialog;
        private String[] getDialog;

        public boolean hasDialog(){
            return this.hasDialog;
        }

        public String[] getDialog(){
            return this.getDialog;
        }
    }
}
