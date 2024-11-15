package com.runemate.dailywoes.aiobot.Data.GameData;

import com.fasterxml.jackson.core.type.TypeReference;
import com.runemate.game.api.osrs.local.hud.interfaces.Magic;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.log4j.Log4j2;

import java.util.*;

import static com.runemate.dailywoes.aiobot.Utils.SlayerUtils.getAndMapContentsFromJson;

@Getter
@Log4j2
public class SpellsData {

    public static Map<String, SpellsData.Spell> spellsMap;

    public static void loadSpells() {
        spellsMap = new HashMap<>();
        TypeReference<HashMap<String, SpellsData.Spell>> typeRef = new TypeReference<>() {};
        spellsMap = getAndMapContentsFromJson("Spells.json", typeRef);
        for (Map.Entry<String, SpellsData.Spell> entry : spellsMap.entrySet()) {
            entry.getValue().setName(entry.getKey());
        }
    }

    public static SpellsData.Spell getSpell(String name) {
        if (spellsMap == null) loadSpells();
        return spellsMap.get(name);
    }


    @Getter
    @Setter
    public static class Spell {

        private String name;
        private String fullName;

        private Magic.Book book;
        private com.runemate.game.api.hybrid.local.Spell spell;
        private int skillReq;
        private double baseXp;
        private String[] runesNeeded;
        private Integer[] runesQuantity;
    }
}
