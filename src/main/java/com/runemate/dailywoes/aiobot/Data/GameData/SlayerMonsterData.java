package com.runemate.dailywoes.aiobot.Data.GameData;

import com.fasterxml.jackson.core.type.TypeReference;
import com.runemate.game.api.hybrid.local.Varps;
import lombok.Getter;
import lombok.Setter;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

import static com.runemate.dailywoes.aiobot.Utils.SlayerUtils.getAndMapContentsFromJson;

public class SlayerMonsterData {
    public static Map<String, SlayerMonster> slayerMonsterMap;

    public static void loadMonsters() {
        slayerMonsterMap = new HashMap<>();
        TypeReference<HashMap<String, SlayerMonster>> typeRef = new TypeReference<>() {};
        slayerMonsterMap = getAndMapContentsFromJson("SlayerMonsters.json", typeRef);
        for (Map.Entry<String, SlayerMonster> entry : slayerMonsterMap.entrySet()) {
            entry.getValue().setKey(entry.getKey());
        }
    }

    public static SlayerMonster getMonster(String key) {
        if (slayerMonsterMap == null) loadMonsters();
        return slayerMonsterMap.get(key);
    }

    public static SlayerMonster loadMonster() {
        if (slayerMonsterMap == null) loadMonsters();
        if(Varps.getAt(395).getValue() == 98){
            return slayerMonsterMap.get("BOSSES");
        }
        for(Map.Entry<String, SlayerMonster> slayerMonster : slayerMonsterMap.entrySet()) {
            if (Objects.equals(slayerMonster.getValue().getTaskId(), Varps.getAt(395).getValue())) {
                return slayerMonster.getValue();
            }
        }
        return null;
    }

    @Getter
    @Setter
    public static class SlayerMonster {
        private String key;
        private String name;
        private int taskId;
        private String superiorName;

        public String getName(String location){
            if(Objects.equals(location, "CATACOMBS_OF_KOUREND") ||
                    Objects.equals(location, "IORWERTH_DUNGEON")
            ){
                if(Objects.equals(this.getKey(), "BLUE_DRAGON")){
                    return "Brutal blue dragon";
                }
                if(Objects.equals(this.getKey(), "RED_DRAGON")){
                    return "Brutal red dragon";
                }
                if(Objects.equals(this.getKey(), "BLACK_DRAGON")){
                    return "Brutal black dragon";
                }
                if(Objects.equals(this.getKey(), "ABERRANT_SPECTRE")){
                    return "Deviant spectre";
                }
                if(Objects.equals(this.getKey(), "BLOODVELD")){
                    return "Mutated Bloodveld";
                }
                if(Objects.equals(this.getKey(), "JELLY")){
                    return "Warped Jelly";
                }
            }
            if(Objects.equals(this.getKey(), "NECHRYAEL")){
                if(!Objects.equals(location, "SLAYER_TOWER")){
                    return "Greater Nechryael";
                }
            }
            return name;
        }

        public String getSuperiorName(String location){
            if(Objects.equals(location, "CATACOMBS_OF_KOUREND") ||
                    Objects.equals(location, "IORWERTH_DUNGEON")
            ){
                if(Objects.equals(this.getKey(), "ABERRANT_SPECTRE")){
                    return "Repugnant spectre";
                }
                if(Objects.equals(this.getKey(), "BLOODVELD")){
                    return "Insatiable mutated Bloodveld";
                }
                if(Objects.equals(this.getKey(), "JELLY")){
                    return "Vitreous warped Jelly";
                }
            }
            return superiorName;
        }
    }
}
