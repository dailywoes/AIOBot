package com.runemate.dailywoes.aiobot.Data.GameData;

import com.fasterxml.jackson.core.type.TypeReference;
import com.runemate.dailywoes.Bot;
import com.runemate.dailywoes.aiobot.Data.SettingsData.AttackStyles.AttackStyles;
import com.runemate.game.api.osrs.local.hud.interfaces.Prayer;
import lombok.Getter;
import lombok.Setter;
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

    @Getter
    @Setter
    public static class Monster {

        private String name;
        private String fullName;

        private boolean aggressive;
        private boolean dangerous;
        private boolean trample;
        private boolean freeze;

        private int attackRange;
        private int attackSpeed;

        private ArrayList<Integer> attackIds;
        private Integer flinchId;
        private Integer deathId;

        private Prayer prayerStyle;
        private AttackStyles weakness;

        public AttackStyles getWeakness(Bot bot, int id) {
            if(this.getName().equals("SPAWN_OF_SARACHNIS")) {
                return id == 963 ? AttackStyles.KALPHITE_QUEEN_P1 : AttackStyles.KALPHITE_QUEEN_P2;
            }else{
                return weakness;
            }
        }

        public Prayer getPrayerStyle(Bot bot, int id){
            log.info("Prayer style is: " + this.prayerStyle);
            if(this.getName().equals("SPAWN_OF_SARACHNIS") && id == 8715){
                return Prayer.PROTECT_FROM_MAGIC;
            }else if(this.getName().equals("SPAWN_OF_SARACHNIS")){
                return Prayer.PROTECT_FROM_MELEE;
            }else if(this.getName().equals("ADAMANT_DRAGON")){
                return bot.getConfig().DRAGON_STYLE.equals("MELEE") ? Prayer.PROTECT_FROM_MAGIC : Prayer.PROTECT_FROM_MISSILES;
            }else if(this.getName().equals("RUNE_DRAGON")){
                return bot.getConfig().DRAGON_STYLE.equals("MELEE") ? Prayer.PROTECT_FROM_MAGIC : Prayer.PROTECT_FROM_MISSILES;
            }else if(this.getName().equals("VORKATH")){
                return bot.getConfig().DRAGON_STYLE.equals("MELEE") ? Prayer.PROTECT_FROM_MAGIC : Prayer.PROTECT_FROM_MISSILES;
            }else{
                return this.prayerStyle;
            }
        }

        public Prayer getAlternatePrayerStyle(boolean alternate) {
            if(
                    this.getName().equals("DUSK") ||
                            this.getName().equals("CERBERUS")
            ) {
                return alternate ? Prayer.PROTECT_FROM_MELEE : Prayer.PROTECT_FROM_MISSILES;
            }else if(
                    this.getName().equals("ALCHEMICAL_HYDRA") ||
                            this.getName().equals("TZTOK_JAD") ||
                            this.getName().equals("JALTOK_JAD") ||
                            this.getName().equals("JAL_AK")
            ) {
                return alternate ? Prayer.PROTECT_FROM_MAGIC : Prayer.PROTECT_FROM_MISSILES;
            }else{
                return this.prayerStyle;
            }
        }
    }
}
