package com.runemate.dailywoes.aiobot.Data.GameData;

import com.fasterxml.jackson.core.type.TypeReference;
import com.runemate.dailywoes.Bot;
import com.runemate.dailywoes.aiobot.Data.SettingsData.AttackStyles.AttackStyles;
import com.runemate.game.api.osrs.local.hud.interfaces.Prayer;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.log4j.Log4j2;

import java.util.*;

import static com.runemate.dailywoes.aiobot.Utils.SlayerUtils.getAndMapContentsFromJson;

@Log4j2
public class MonstersData {

    public static Map<String, Monster> monstersMap;

    public static void loadMonsters() {
        monstersMap = new HashMap<>();
        TypeReference<HashMap<String,Monster>> typeRef = new TypeReference<>() {};
        monstersMap = getAndMapContentsFromJson("Monsters.json", typeRef);
        for (Map.Entry<String, Monster> entry : monstersMap.entrySet()) {
            entry.getValue().setKey(entry.getKey());
        }
    }

    public static Monster getMonster(String name) {
        if (monstersMap == null) loadMonsters();
        return monstersMap.get(name);
    }

    @Getter
    @Setter
    public static class Monster {
        private String key;
        private String name;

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
            if(this.getKey().equals("SPAWN_OF_SARACHNIS")) {
                return id == 963 ? AttackStyles.KALPHITE_QUEEN_P1 : AttackStyles.KALPHITE_QUEEN_P2;
            }else{
                return weakness;
            }
        }

        public Prayer getPrayerStyle(Bot bot, int id){
            log.info("Prayer style is: {}", this.prayerStyle);
            if(this.getKey().equals("SPAWN_OF_SARACHNIS") && id == 8715){
                return Prayer.PROTECT_FROM_MAGIC;
            }else if(this.getKey().equals("SPAWN_OF_SARACHNIS")){
                return Prayer.PROTECT_FROM_MELEE;
            }else if(this.getKey().equals("ADAMANT_DRAGON")){
                return bot.getConfig().DRAGON_STYLE.equals("MELEE") ? Prayer.PROTECT_FROM_MAGIC : Prayer.PROTECT_FROM_MISSILES;
            }else if(this.getKey().equals("RUNE_DRAGON")){
                return bot.getConfig().DRAGON_STYLE.equals("MELEE") ? Prayer.PROTECT_FROM_MAGIC : Prayer.PROTECT_FROM_MISSILES;
            }else if(this.getKey().equals("VORKATH")){
                return bot.getConfig().DRAGON_STYLE.equals("MELEE") ? Prayer.PROTECT_FROM_MAGIC : Prayer.PROTECT_FROM_MISSILES;
            }else{
                return this.prayerStyle;
            }
        }

        public Prayer getMonsterAlternatePrayer(Bot bot, MonstersData.Monster monster, int id, int alternate) {
            return switch (alternate) {
                case 1 -> monster.getAlternatePrayerStyle(true);
                case 2 -> monster.getAlternatePrayerStyle(false);
                default -> monster.getPrayerStyle(bot, id);
            };
        }

        public Prayer getAlternatePrayerStyle(boolean alternate) {
            if(
                    this.getKey().equals("DUSK") ||
                            this.getKey().equals("CERBERUS")
            ) {
                return alternate ? Prayer.PROTECT_FROM_MELEE : Prayer.PROTECT_FROM_MISSILES;
            }else if(
                    this.getKey().equals("ALCHEMICAL_HYDRA") ||
                            this.getKey().equals("TZTOK_JAD") ||
                            this.getKey().equals("JALTOK_JAD") ||
                            this.getKey().equals("JAL_AK")
            ) {
                return alternate ? Prayer.PROTECT_FROM_MAGIC : Prayer.PROTECT_FROM_MISSILES;
            }else{
                return this.prayerStyle;
            }
        }
    }
}
