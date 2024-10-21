package com.runemate.dailywoes.aiobot.Data;

import com.runemate.dailywoes.Bot;
import com.runemate.game.api.hybrid.entities.Npc;
import com.runemate.game.api.osrs.local.hud.interfaces.Prayer;
import lombok.extern.log4j.Log4j2;

import java.util.*;

import static com.runemate.dailywoes.aiobot.Utils.CombatUtils.dusk;

@Log4j2
public enum MonstersData {
    POISON_SPIDER          ("Poison spider",        true, false, 4, new ArrayList<>(List.of()), null, null, Prayer.PROTECT_FROM_MELEE, null),
    CHAOS_DWARF            ("Chaos dwarf",          true, false, 4, new ArrayList<>(List.of()), null, null, Prayer.PROTECT_FROM_MELEE, null),
    GIANT_ROCK_CRAB        ("Giant Rock Crab",      true, false, 4, new ArrayList<>(List.of()), null, null, Prayer.PROTECT_FROM_MELEE, null),
    WALLASALKIS            ("Wallasalki",           true, false, 4, new ArrayList<>(List.of()), null, null, Prayer.PROTECT_FROM_MAGIC, null),
    ROCK_LOBSTER           ("Rock lobster",         true, false, 4, new ArrayList<>(List.of()), null, null, Prayer.PROTECT_FROM_MELEE, null),
    FIRE_GIANT             ("Fire giant",           true, false, 4, new ArrayList<>(List.of()), null, null, Prayer.PROTECT_FROM_MELEE, null),
    MOSS_GIANT             ("Moss giant",           true, false, 4, new ArrayList<>(List.of()), null, null, Prayer.PROTECT_FROM_MELEE, null),
    TROLL                  ("Mountain troll",       true, false, 4, new ArrayList<>(List.of()), null, null, Prayer.PROTECT_FROM_MELEE, null),
    MOUNTAIN_TROLL         ("Mountain troll",       true, false, 4, new ArrayList<>(List.of()), null, null, Prayer.PROTECT_FROM_MELEE, null),
    BABY_GREEN_DRAGON      ("Baby green dragon",    true, false, 4, new ArrayList<>(List.of()), null, null, Prayer.PROTECT_FROM_MELEE, null),
    BABY_BLUE_DRAGON       ("Baby blue dragon",     true, false, 4, new ArrayList<>(List.of()), null, null, Prayer.PROTECT_FROM_MELEE, null),
    BABY_RED_DRAGON        ("Baby red dragon",      true, false, 4, new ArrayList<>(List.of()), null, null, Prayer.PROTECT_FROM_MELEE, null),
    BABY_BLACK_DRAGON      ("Baby black dragon",    true, false, 4, new ArrayList<>(List.of()), null, null, Prayer.PROTECT_FROM_MELEE, null),
    GREEN_DRAGON           ("Green dragon",         true, false, 4, new ArrayList<>(List.of()), null, null, Prayer.PROTECT_FROM_MAGIC, null),
    BLUE_DRAGON            ("Blue dragon",          true, false, 4, new ArrayList<>(List.of()), null, null, Prayer.PROTECT_FROM_MAGIC, null),
    RED_DRAGON             ("Red dragon",           true, false, 4, new ArrayList<>(List.of()), null, null, Prayer.PROTECT_FROM_MAGIC, null),
    BLACK_DRAGON           ("Black dragon",         true, false, 4, new ArrayList<>(List.of()), null, null, Prayer.PROTECT_FROM_MAGIC, null),
    BRUTAL_GREEN_DRAGON    ("Brutal green dragon",  true, false, 4, new ArrayList<>(List.of()), null, null, Prayer.PROTECT_FROM_MAGIC, null),
    BRUTAL_BLUE_DRAGON     ("Brutal blue dragon",   true, false, 4, new ArrayList<>(List.of()), null, null, Prayer.PROTECT_FROM_MAGIC, null),
    BRUTAL_RED_DRAGON      ("Brutal red dragon",    true, false, 4, new ArrayList<>(List.of()), null, null, Prayer.PROTECT_FROM_MAGIC, null),
    BRUTAL_BLACK_DRAGON    ("Brutal black dragon",  true, false, 4, new ArrayList<>(List.of()), null, null, Prayer.PROTECT_FROM_MAGIC, null),
    LESSER_DEMON           ("Lesser demon",         true, false, 4, new ArrayList<>(List.of()), null, null, Prayer.PROTECT_FROM_MELEE, null),
    GREATER_DEMON          ("Greater demon",        true, false, 4, new ArrayList<>(List.of()), null, null, Prayer.PROTECT_FROM_MELEE, null),
    BLACK_DEMON            ("Black demon",          true, false, 4, new ArrayList<>(List.of()), null, null, Prayer.PROTECT_FROM_MELEE, null),
    HELLHOUND              ("Hellhound",            true, false, 4, new ArrayList<>(List.of()), null, null, Prayer.PROTECT_FROM_MELEE, null),
    DAGANNOTH              ("Dagannoth",            true, false, 4, new ArrayList<>(List.of()), null, null, Prayer.PROTECT_FROM_MISSILES, null),
    TUROTH                 ("Turoth",               false, false, 4, new ArrayList<>(List.of()), null, null, Prayer.PROTECT_FROM_MELEE, null),
    ABERRANT_SPECTRE       ("Aberrant spectre",     true, false, 4, new ArrayList<>(List.of()), null, null, Prayer.PROTECT_FROM_MAGIC, null),
    ABHORRENT_SPECTRE      ("Abhorrent spectre",    true, false, 4, new ArrayList<>(List.of()), null, null, Prayer.PROTECT_FROM_MAGIC, null),
    DEVIANT_SPECTRE        ("Deviant spectre",      true, false, 4, new ArrayList<>(List.of()), null, null, Prayer.PROTECT_FROM_MAGIC, null),
    REPUGNANT_SPECTRE      ("Repugnant spectre",    true, false, 4, new ArrayList<>(List.of()), null, null, Prayer.PROTECT_FROM_MAGIC, null),
    ABYSSAL_DEMON          ("Abyssal demon",        true, false, 4, new ArrayList<>(List.of()), null, null, Prayer.PROTECT_FROM_MELEE, null),
    KURASK                 ("Kurask",               true, false, 4, new ArrayList<>(List.of()), null, null, Prayer.PROTECT_FROM_MELEE, null),
    GARGOYLE               ("Gargoyle",             true, false, 4, new ArrayList<>(List.of()), null, null, Prayer.PROTECT_FROM_MELEE, null),
    MARBLE_GARGOYLE        ("Marble gargoyle",      true, false, 4, new ArrayList<>(List.of()), null, null, Prayer.PROTECT_FROM_MELEE, null),
    BLOODVELD              ("Bloodveld",            false, false, 4, new ArrayList<>(List.of()), null, null, Prayer.PROTECT_FROM_MELEE, null),
    INSATIABLE_BLOODVELD   ("Insatiable Bloodveld", false, false, 4, new ArrayList<>(List.of()), null, null, Prayer.PROTECT_FROM_MELEE, null),
    MUTATED_BLOODVELD      ("Mutated Bloodveld",    false, false, 4, new ArrayList<>(List.of()), null, null, Prayer.PROTECT_FROM_MELEE, null),
    INSATIABLE_MUTATED_BLOODVELD ("Insatiable mutated Bloodveld",
                                                            false, false, 4, new ArrayList<>(List.of()), null, null, Prayer.PROTECT_FROM_MELEE, null),
    DUST_DEVIL             ("Dust devil",           false, false, 4, new ArrayList<>(List.of()), null, null, Prayer.PROTECT_FROM_MELEE, null),
    CHOKE_DEVIL            ("Choke devil",          false, false, 4, new ArrayList<>(List.of()), null, null, Prayer.PROTECT_FROM_MELEE, null),
    JELLY                  ("Jelly",                false, false, 4, new ArrayList<>(List.of()), null, null, Prayer.PROTECT_FROM_MELEE, null),
    VITREOUS_JELLY         ("Vitreous Jelly",       false, false, 4, new ArrayList<>(List.of()), null, null, Prayer.PROTECT_FROM_MELEE, null),
    WARPED_JELLY           ("Warped Jelly",         false, false, 4, new ArrayList<>(List.of()), null, null, Prayer.PROTECT_FROM_MELEE, null),
    VITREOUS_WARPED_JELLY  ("Vitreous warped Jelly",false, false, 4, new ArrayList<>(List.of()), null, null, Prayer.PROTECT_FROM_MELEE, null),
    NECHRYAEL              ("Nechryael",            false, false, 4, new ArrayList<>(List.of()), null, null, Prayer.PROTECT_FROM_MELEE, null),
    NECHRYARCH             ("Nechryarch",           false, false, 4, new ArrayList<>(List.of()), null, null, Prayer.PROTECT_FROM_MELEE, null),
    GREATER_NECHRYAEL      ("Greater Nechryael",    false, false, 4, new ArrayList<>(List.of()), null, null, Prayer.PROTECT_FROM_MELEE, null),
    //DEATH_SPAWN            ("Death spawn",          true, false, 4, new ArrayList<>(List.of()), null, null, Prayer.PROTECT_FROM_MELEE, null),
    KALPHITE               ("Kalphite Worker",      false, false, 4, new ArrayList<>(List.of()), null, null, Prayer.PROTECT_FROM_MELEE, null),
    KALPHITE_SOLDIER       ("Kalphite Soldier",     true, false, 4, new ArrayList<>(List.of()), null, null, Prayer.PROTECT_FROM_MELEE, null),
    KALPHITE_GUARDIAN      ("Kalphite Guardian",    true, false, 4, new ArrayList<>(List.of()), null, null, Prayer.PROTECT_FROM_MELEE, null),
    BRONZE_DRAGON          ("Bronze dragon",        true, false, 4, new ArrayList<>(List.of()), null, null, Prayer.PROTECT_FROM_MAGIC, null),
    IRON_DRAGON            ("Iron dragon",          true, false, 4, new ArrayList<>(List.of()), null, null, Prayer.PROTECT_FROM_MAGIC, null),
    STEEL_DRAGON           ("Steel dragon",         true, false, 4, new ArrayList<>(List.of()), null, null, Prayer.PROTECT_FROM_MAGIC, null),
    SPITTING_WYVERN        ("Spitting Wyvern",      true, false, 4, new ArrayList<>(List.of()), null, null, Prayer.PROTECT_FROM_MISSILES, null),
    TALONED_WYVERN         ("Taloned Wyvern",       true, false, 4, new ArrayList<>(List.of()), null, null, Prayer.PROTECT_FROM_MISSILES, null),
    LONG_TAILED_WYVERN     ("Long-tailed Wyvern",   true, false, 4, new ArrayList<>(List.of()), null, null, Prayer.PROTECT_FROM_MISSILES, null),
    ANCIENT_WYVERN         ("Ancient Wyvern",       true, false, 4, new ArrayList<>(List.of()), null, null, Prayer.PROTECT_FROM_MISSILES, null),
    SKELETAL_WYVERN        ("Skeletal Wyvern",      true, false, 4, new ArrayList<>(List.of()), null, null, Prayer.PROTECT_FROM_MISSILES, null),
    MUTATED_ZYGOMITES      ("Mutated zygomyte",     true, false, 4, new ArrayList<>(List.of()), null, null, Prayer.PROTECT_FROM_MISSILES, null),
    FEVER_SPIDER           ("Fever spider",         false, false, 4, new ArrayList<>(List.of()), null, null, Prayer.PROTECT_FROM_MELEE, null),
    ANKOU                  ("Ankou",                true, false, 4, new ArrayList<>(List.of()), null, null, Prayer.PROTECT_FROM_MELEE, null),
    SUQAH                  ("Suqah",                true, false, 4, new ArrayList<>(List.of()), null, null, Prayer.PROTECT_FROM_MAGIC, null),
    CAVE_KRAKEN            ("Cave kraken",          false, false, 4, new ArrayList<>(List.of()), null, null, Prayer.PROTECT_FROM_MAGIC, null),
    SMOKE_DEVIL            ("Smoke devil",          false, false, 4, new ArrayList<>(List.of()), null, null, Prayer.PROTECT_FROM_MISSILES, null),
    ADAMANT_DRAGON         ("Adamant dragon",       true, false, 4, new ArrayList<>(List.of()), null, null, null, null),
    RUNE_DRAGON            ("Rune dragon",          true, false, 4, new ArrayList<>(List.of()), null, null, null, null),
    WYRM                   ("Wyrm",                 false, false, 4, new ArrayList<>(List.of()), null, null, Prayer.PROTECT_FROM_MAGIC, null),
    WYRMLING               ("Wyrmling",             false, false, 4, new ArrayList<>(List.of()), null, null, Prayer.PROTECT_FROM_MELEE, null),
    DRAKE                  ("Drake",                true, false, 4, new ArrayList<>(List.of()), null, null, Prayer.PROTECT_FROM_MISSILES, null),
    HYDRA                  ("Hydra",                true, false, 4, new ArrayList<>(List.of()), null, null, Prayer.PROTECT_FROM_MAGIC, null),
    IORWERTH_WARRIOR       ("Iorwerth Warrior",     false, false, 4, new ArrayList<>(List.of()), null, null, Prayer.PROTECT_FROM_MELEE, null),
    ALCHEMICAL_HYDRA       ("Alchemical Hydra",     true, true, 6, new ArrayList<>(List.of(8235, 8236, 9111, 8242, 8243, 9112, 8248, 8249, 8250, 9113, 8255, 8256)), null, null, Prayer.PROTECT_FROM_MISSILES, AttackStyles.HYDRA),
    CALVARION              ("Calvar'ion",           true, true, 4, new ArrayList<>(List.of()), null, null, Prayer.PROTECT_FROM_MELEE, null),
    CERBERUS               ("Cerberus",             true, true, 6, new ArrayList<>(List.of(4489, 4490, 4491, 4494)), null, null, Prayer.PROTECT_FROM_MAGIC, AttackStyles.CERBERUS),
    CHAOS_ELEMENTAL        ("Chaos Elemental",      true, true, 4, new ArrayList<>(List.of()), null, null, Prayer.PROTECT_FROM_MAGIC, null),
    GENERAL_GRAARDOR       ("General Graardor",     true, true, 4, new ArrayList<>(List.of()), null, null, Prayer.PROTECT_FROM_MELEE, null),
    DAGANNOTH_SUPREME      ("Dagannoth Supreme",    true, true, 4, new ArrayList<>(List.of()), null, null, Prayer.PROTECT_FROM_MISSILES, AttackStyles.DAGANNOTH_SUPREME),
    DAGANNOTH_PRIME        ("Dagannoth Prime",      true, true, 4, new ArrayList<>(List.of()), null, null, Prayer.PROTECT_FROM_MAGIC, AttackStyles.DAGANNOTH_PRIME),
    DAGANNOTH_REX          ("Dagannoth Rex",        true, true, 4, new ArrayList<>(List.of()), null, null, Prayer.PROTECT_FROM_MELEE, AttackStyles.DAGANNOTH_REX),
    DAWN                   ("Dawn",                 true, true, 6, new ArrayList<>(List.of(7775)), null, null, Prayer.PROTECT_FROM_MISSILES, AttackStyles.DAWN),
    DUSK                   ("Dusk",                 true, true, 6, new ArrayList<>(List.of(7792, 7797, 7801, 7785, 7786, 7802, 7801)), 7800, 7774, Prayer.PROTECT_FROM_MELEE, AttackStyles.DUSK),
                                                                                                        //TODO MELEE ANIM?
    KALPHITE_QUEEN         ("Kalphite Queen",       true, true, 4, new ArrayList<>(List.of(6240, 1172)), null, null, Prayer.PROTECT_FROM_MAGIC, null),
    KING_BLACK_DRAGON      ("King Black Dragon",    true, true, 4, new ArrayList<>(List.of()), null, null, Prayer.PROTECT_FROM_MAGIC, null),
    KRAKEN                 ("Kraken",               true, true, 4, new ArrayList<>(List.of()), null, null, null, AttackStyles.KRAKEN),
    THERMONUCLEAR_SMOKE_DEVIL ("Thermonuclear smoke devil",
                                                            true, true, 2, new ArrayList<>(List.of(3847)), null, null, null, AttackStyles.THERMY),
    TZ_KIH                 ("Tz-Kih",               true, true, 4, new ArrayList<>(List.of(2621)), null, 2620, Prayer.PROTECT_FROM_MELEE, null),
    TZ_KEK                 ("Tz-Kek",               true, true, 4, new ArrayList<>(List.of(2625)), 2626, 2627, Prayer.PROTECT_FROM_MELEE, null),
    TOK_XIL                ("Tok-Xil",              true, true, 4, new ArrayList<>(List.of(2633)), null, 2630, Prayer.PROTECT_FROM_MISSILES, null),
    YT_MEJKOT              ("Yt-MejKot",            true, true, 4, new ArrayList<>(List.of(2637, 2639)), 2635, 2638, Prayer.PROTECT_FROM_MELEE, null),
    KET_ZEK                ("Ket-Zek",              true, true, 4, new ArrayList<>(List.of(2647)), null, 2646, Prayer.PROTECT_FROM_MAGIC, null),
    TZTOK_JAD              ("TzTok-Jad",            true, true, 8, new ArrayList<>(List.of(2652, 2655, 2656)), null, null, Prayer.PROTECT_FROM_MELEE, null),
    JALTOK_JAD             ("JalTok-Jad",           true, true, 8, new ArrayList<>(List.of(7590, 7592, 7593)), 7591, null, Prayer.PROTECT_FROM_MELEE, null),
    YT_HURKOT              ("Yt-HurKot",            true, true, 4, new ArrayList<>(List.of(2637, 2639)), 2635, 2638, Prayer.PROTECT_FROM_MELEE, null),
    JAL_NIB                 ("Jal-Nib",             true, true, 4, new ArrayList<>(List.of(7574)), 7575, 7576, Prayer.PROTECT_FROM_MELEE, AttackStyles.INFERNO),
    JAL_MEJRAH              ("Jal-MejRah",          true, true, 3, new ArrayList<>(List.of(7578)), 7579, 7580, Prayer.PROTECT_FROM_MISSILES, AttackStyles.INFERNO),
    JAL_AK                  ("Jal-Ak",              true, true, 6, new ArrayList<>(List.of(7581, 7582, 7583)), 7585, 7584, Prayer.PROTECT_FROM_MAGIC, AttackStyles.INFERNO),
    JAL_AKREK_MEJ           ("Jal-AkRek-Mej",       true, true, 4, new ArrayList<>(List.of(7581)), 7585, 7584, Prayer.PROTECT_FROM_MAGIC, AttackStyles.INFERNO),
    JAL_AKREK_XIL           ("Jal-AkRek-Xil",       true, true, 4, new ArrayList<>(List.of(7583)), 7585, 7584, Prayer.PROTECT_FROM_MISSILES, AttackStyles.INFERNO),
    JAL_AKREK_KET           ("Jal-AkRek-Ket",       true, true, 4, new ArrayList<>(List.of(7582)), 7585, 7584, Prayer.PROTECT_FROM_MELEE, AttackStyles.INFERNO),
    JAL_IMKOT               ("Jal-ImKot",           true, true, 4, new ArrayList<>(List.of(7597, 7601)), 7598, 7599, Prayer.PROTECT_FROM_MELEE, AttackStyles.INFERNO),
    JAL_XIL                 ("Jal-Xil",             true, true, 4, new ArrayList<>(List.of(7604, 7605)), 7607, null, Prayer.PROTECT_FROM_MISSILES, AttackStyles.INFERNO),
    JAL_ZEK                 ("Jal-Zek",             true, true, 4, new ArrayList<>(List.of(7612, 7610, 7611)), 7609, 7613, Prayer.PROTECT_FROM_MAGIC, AttackStyles.INFERNO),
    TZKAL_ZUK              ("TzKal-Zuk",            true, true, 4, new ArrayList<>(List.of()), null, null, null, null),
    SPAWN_OF_SARACHNIS     ("Spawn of Sarachnis",   true, true, 4, new ArrayList<>(List.of(8147, 4410)), null, null, null, null),
                                                                                                        //TODO animation for specials?
    SARACHNIS              ("Sarachnis",            true, true, 4, new ArrayList<>(List.of(4410)), null, null, Prayer.PROTECT_FROM_MISSILES, null),
    KRIL_TSUTSAROTH        ("K'ril Tsutsaroth",     true, true, 4, new ArrayList<>(List.of()), null, null, Prayer.PROTECT_FROM_MAGIC, null),
    SPINDEL                ("Spindel",              true, true, 4, new ArrayList<>(List.of()), null, null, Prayer.PROTECT_FROM_MISSILES, null),
    VENENATIS              ("Venenatis",            true, true, 4, new ArrayList<>(List.of()), null, null, Prayer.PROTECT_FROM_MISSILES, null),
    VETION                 ("Vet'ion",              true, true, 4, new ArrayList<>(List.of()), null, null, Prayer.PROTECT_FROM_MELEE, null),
    ZOMBIFIED_SPAWN        ("Zombified Spawn",      true, true, 4, new ArrayList<>(List.of()), null, null, null, null),
    VORKATH                ("Vorkath",              true, true, 5, new ArrayList<>(List.of(7950, 7952, 7960, 7948, 7957)), null, null, null, AttackStyles.VORKATH),
    FREMENNIK_WARBAND_ARCHER("Fremennik warband archer",
                                                            true, true, 6, new ArrayList<>(List.of()), null, null, Prayer.PROTECT_FROM_MISSILES, null),
    FREMENNIK_WARBAND_SEER("Fremennik warband seer",true, true, 6, new ArrayList<>(List.of()), null, null, Prayer.PROTECT_FROM_MAGIC, null),
    FREMENNIK_WARBAND_BERSERKER("Fremennik warband berserker",
                                                            true, true, 6, new ArrayList<>(List.of()), null, null, Prayer.PROTECT_FROM_MELEE, null),
    SERPENT_SHAMAN("Serpent shaman",                true, true, 5, new ArrayList<>(List.of()), null, null, Prayer.PROTECT_FROM_MAGIC, null),
    JAGUAR_WARRIOR("Jaguar warrior",                true, true, 5, new ArrayList<>(List.of()), null, null, Prayer.PROTECT_FROM_MELEE, null),
    JAVELIN_COLOSSUS("Javelin Colossus",            true, true, 5, new ArrayList<>(List.of()), null, null, Prayer.PROTECT_FROM_MISSILES, null),
    MANTICORE("Manticore",                          true, true, 10, new ArrayList<>(List.of()), null, null, Prayer.PROTECT_FROM_MAGIC, null),
    SHOCKWAVE_COLOSSUS("Shockwave Colossus",        true, true, 5, new ArrayList<>(List.of()), null, null, Prayer.PROTECT_FROM_MAGIC, null),
    MINOTAUR("Minotaur",                            true, true, 5, new ArrayList<>(List.of()), null, null, Prayer.PROTECT_FROM_MELEE, null),
    


    TEKTON                 ("Tekton",               true, true, 3, new ArrayList<>(List.of(7544, 7545, 7543, 7542, 7541, 7540)), null, null, Prayer.PROTECT_FROM_MELEE, AttackStyles.TEKTON),
    TEKTON_ENRAGED         ("Tekton (enraged)",     true, true, 3, new ArrayList<>(List.of(7544, 7545, 7543, 7542, 7541, 7540)), null, null, Prayer.PROTECT_FROM_MELEE, AttackStyles.TEKTON),

    ;

    private final String fullName;
    private final boolean dangerous;
    private final boolean aggressive;
    private final int attackSpeed;
    private final ArrayList<Integer> attackIds;
    private final Integer flinchId;
    private final Integer deathId;
    private final Prayer prayerStyle;
    private final AttackStyles weakness;

    MonstersData(String fullName, boolean aggressive, boolean dangerous, int attackSpeed, ArrayList<Integer> attackIds, Integer flinchId, Integer deathId, Prayer prayerStyle, AttackStyles weakness) {
        this.fullName = fullName;
        this.aggressive = aggressive;
        this.dangerous = dangerous;
        this.attackSpeed = attackSpeed;
        this.attackIds = attackIds;
        this.flinchId = flinchId;
        this.deathId = deathId;
        this.prayerStyle = prayerStyle;
        this.weakness = weakness;
    }

    public final static Set<String> names = new HashSet<>(MonstersData.values().length);

    static{
        for(MonstersData m: MonstersData.values())
            names.add(m.getFullName());
    }

    public String getFullName(){
        return fullName;
    }

    public boolean getAggressive(){
        return aggressive;
    }

    public boolean getDangerous(){
        return dangerous;
    }

    public int getAttackSpeed(){
        return attackSpeed;
    }

    public ArrayList<Integer> getAttackIds(){
        return attackIds;
    }

    public Integer getFlinchId(){
        return flinchId;
    }
    public Integer getDeathId(){
        return deathId;
    }

    public Prayer getPrayerStyle(Bot bot, int id){
        if(this == SPAWN_OF_SARACHNIS && id == 8715){
            return Prayer.PROTECT_FROM_MAGIC;
        }else if(this == SPAWN_OF_SARACHNIS){
            return Prayer.PROTECT_FROM_MELEE;
        }else if(this == ADAMANT_DRAGON){
            return bot.getConfig().DRAGON_STYLE.equals("MELEE") ? Prayer.PROTECT_FROM_MAGIC : Prayer.PROTECT_FROM_MISSILES;
        }else if(this == RUNE_DRAGON){
            return bot.getConfig().DRAGON_STYLE.equals("MELEE") ? Prayer.PROTECT_FROM_MAGIC : Prayer.PROTECT_FROM_MISSILES;
        }else if(this == VORKATH){
            return bot.getConfig().DRAGON_STYLE.equals("MELEE") ? Prayer.PROTECT_FROM_MAGIC : Prayer.PROTECT_FROM_MISSILES;
        }else{
            return this.prayerStyle;
        }
    }

    public Prayer getAlternatePrayerStyle(boolean alternate) {
        return switch (this) {
            case DUSK, CERBERUS
                                    -> alternate ? Prayer.PROTECT_FROM_MELEE : Prayer.PROTECT_FROM_MISSILES;
            case ALCHEMICAL_HYDRA, TZTOK_JAD, JALTOK_JAD, JAL_AK
                                    -> alternate ? Prayer.PROTECT_FROM_MAGIC : Prayer.PROTECT_FROM_MISSILES;
            default                 -> this.prayerStyle;
        };
    }

    public AttackStyles getWeakness(Bot bot, int id) {
        return switch (this) {
            case KALPHITE_QUEEN             -> id == 963 ? AttackStyles.KALPHITE_QUEEN_P1 : AttackStyles.KALPHITE_QUEEN_P2;
            case KING_BLACK_DRAGON          -> AttackStyles.DRAGON;
            case VORKATH                    -> AttackStyles.VORKATH;
            default                         -> weakness;
        };
    }

    public boolean getFreeze(){
        return switch(this){
            case JAL_NIB                    -> true;
            case JAL_IMKOT                  -> false;
            default                         -> false;
        };
    }

    public int getFlinchingSpeed(){
        return switch(this){
            case KALPHITE_QUEEN             -> (getAttackSpeed() / 2) + 8;
            case THERMONUCLEAR_SMOKE_DEVIL  -> 4;
            default                         -> 0;
        };
    }

    public boolean getFlinch(){
        return switch(this){
            case KALPHITE_QUEEN             -> true;
            case THERMONUCLEAR_SMOKE_DEVIL  -> true;
            case SARACHNIS                  -> true;
            default                         -> false;
        };
    }

    public boolean getTag(){
        return switch(this){
            case YT_HURKOT          -> true;
            default                 -> false;
        };
    }

    public int getAttackRange(Monster m){
        return switch(this){
            case TZ_KIH             -> 1;
            case TZ_KEK             -> 1;
            case YT_MEJKOT          -> 1;
            case YT_HURKOT          -> 1;
            case JAL_MEJRAH         -> 4;
            case JAL_AKREK_KET      -> 1;
            case JAL_IMKOT          -> 1;
            case JAL_NIB            -> 1;
            case DUSK -> dusk.test(m) ? 15 : 1;
            //default                 -> 15;
            default                 -> 16;
        };
    }

    public boolean getIgnore(int id){
        return switch(this){
            case DUSK                    -> id == 7855;
            case TEKTON, TEKTON_ENRAGED  -> id == 7545;
            default                      -> false;
        };
    }

    public boolean getRiskyMelee(Bot bot){
        return switch(this){
            //TODO FIGHTCAVE MELEE
            case TOK_XIL        -> true;
            case KET_ZEK        -> true;
            case JAL_AK         -> false;
            case JAL_IMKOT      -> false;
            case JAL_XIL        -> true;
            case JAL_ZEK        -> true;
            case TZTOK_JAD      -> true;
            case JALTOK_JAD     -> true;
            case VORKATH        -> Objects.equals(bot.getConfig().DRAGON_STYLE, "RANGE");
            //case SARACHNIS      -> true;
            default -> false;
        };
    }

    public boolean getTrample(Npc m){
        return switch(this){
            case DUSK           -> m.getId() == 7882 || m.getId() == 7887 || m.getId() == 7888 || m.getId() == 7889;
            case CALVARION      -> true;
            case TEKTON         -> true;
            case TEKTON_ENRAGED -> true;
            case KET_ZEK        -> true;
            case TZTOK_JAD      -> true;
            case JAL_ZEK        -> true;
            case JALTOK_JAD     -> true;
            //case VET_ION        -> true;
            //case SARACHNIS      -> true;
            default -> false;
        };
    }


}
