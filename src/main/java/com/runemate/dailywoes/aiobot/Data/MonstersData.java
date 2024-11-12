package com.runemate.dailywoes.aiobot.Data;

import com.fasterxml.jackson.core.type.TypeReference;
import com.runemate.dailywoes.Bot;
import com.runemate.game.api.hybrid.entities.Npc;
import com.runemate.game.api.osrs.local.hud.interfaces.Prayer;
import lombok.extern.log4j.Log4j2;

import java.util.*;

import static com.runemate.dailywoes.aiobot.Utils.CombatUtils.dusk;
import static com.runemate.dailywoes.aiobot.Utils.SlayerUtils.getAndMapContentsFromJson;

@Log4j2
public class MonstersData {

    public static Map<String, Monster> monstersMap;

    public static void loadMonsters() {
        monstersMap = new HashMap<>();
        TypeReference<HashMap<String,Monster>> typeRef = new TypeReference<>() {};
        monstersMap = getAndMapContentsFromJson("Monsters.json", typeRef);
        for (Map.Entry<String, Monster> entry : monstersMap.entrySet()) {
            entry.getValue().setName(entry.getKey());
        }
    }

    public static Monster getMonster(String name) {
        if (monstersMap == null) loadMonsters();
        return monstersMap.get(name);
    }

//    public final static Set<String> names = new HashSet<>(MonstersData.values().length);
//
//    static{
//        for(MonstersData m: MonstersData.values())
//            names.add(m.getFullName());
//    }
}
