package com.runemate.dailywoes.aiobot.Data;

import com.runemate.game.api.osrs.local.hud.interfaces.Prayer;
import lombok.Data;

@Data
public class Config {

    //TODO
    /*
    Requirements:
    -5 Agility for falador wall.
    doors config open in house
    auto retaliate set to off
     */

    /** UNDECIDED WHERE THIS GOES **/
    public int LOOT_RADIUS = 10;
    public int DANGER_RADIUS = 10;
    public int DI_COUNTER_THRESHOLD = 8;
    public boolean USING_CANNON;
    public boolean SLAYER_BOSS_TASK;
    /** UNDECIDED WHERE THIS GOES **/

    /** GENERAL SETTINGS **/
    public String BANK;
    public boolean USING_HOUSE;
    public String BANK_TELEPORT;
    public String HOUSE_TELEPORT;
    public boolean USING_TELEPORT_TABS;

    public String SLAYER_MASTER;
    public String SLAYER_HELMET;

    public boolean USING_THRALLS = false;
    public boolean USING_FLICKING;
    public boolean EMPTY_POTIONS;
    public boolean USE_LOOT_BREWS;

    public boolean HOUSE_POOL;
    public boolean HOUSE_SPELLBOOK_ALTAR;

    public String RUNE_POUCH;
    //TODO
    public String BURSTING = "NONE";
    public String DRAGON_STYLE;

    public Prayer MELEE_PRAYER;
    public Prayer MAGIC_PRAYER;
    public Prayer RANGE_PRAYER;
    /** GENERAL SETTINGS **/

    /** CONSUMABLES **/
    public String FOOD;
    public int FOOD_QTY;
    public String BOSS_FOOD;
    public int BOSS_FOOD_QTY;
    public String RAID_FOOD;
    public int RAID_FOOD_QTY;
    public int FOOD_ESCAPE_QTY;
    public String MELEE_POTION;
    public String RANGE_POTION;
    public String MAGIC_POTION;
    public String ENERGY_POTION;
    public String RESTORE_POTION;
    public String ANTIFIRE_POTION;
    public String ANTIPOISON_POTION;
    public int MELEE_POTION_QTY;
    public int RANGE_POTION_QTY;
    public int ENERGY_POTION_QTY;
    public int RESTORE_POTION_QTY;
    public int ANTIFIRE_POTION_QTY;
    public int ANTIPOISON_POTION_QTY;
    /** CONSUMABLES **/

    /** TRAVERSAL **/
    public boolean HOUSE_GLORY;
    public boolean HOUSE_XERICS;
    public boolean HOUSE_DIGSITE;
    public boolean HOUSE_FAIRY_RING;
    public boolean HOUSE_SPIRIT_TREE;
    public String HOUSE_PORTAL_NEXUS;
    public String HOUSE_JEWELLERY_BOX;

    public boolean SLAYER_RING;

    public boolean DIARY_VARROCK_MEDIUM;
    public boolean DIARY_DESERT_HARD;
    public boolean DIARY_LUMBRIDGE_ELITE;
    public boolean DIARY_KARAMJA_ELITE;
    public boolean DIARY_KOUREND_ELITE;
    public boolean DIARY_FREMENNIK_ELITE;
    /** TRAVERSAL **/

    /** BOSS CONFIG **/
    public boolean KALPHITE_QUEEN;
    public boolean KING_BLACK_DRAGON;
    public boolean DAGANNOTH_KINGS;
    public boolean VORKATH;
    public boolean GROTESQUE_GUARDIANS;
    public boolean KRAKEN;
    public boolean CERBERUS;
    public boolean THERMONUCLEAR_SMOKE_DEVIL;
    public boolean ALCHEMICAL_HYDRA;
    /** BOSS CONFIG **/

    /** EQUIPMENT **/
    public String[] MELEE_EQUIPMENT;
    public String[] RANGE_EQUIPMENT;
    public String[] MAGIC_EQUIPMENT;
    public String[] KALPHITE_EQUIPMENT;
    public String[] KALPHITE_QUEEN_P1_EQUIPMENT;
    public String[] KALPHITE_QUEEN_P2_EQUIPMENT;
    public String[] DRAGON_EQUIPMENT;
    public String[] DAGANNOTH_SUPREME_EQUIPMENT;
    public String[] DAGANNOTH_PRIME_EQUIPMENT;
    public String[] DAGANNOTH_REX_EQUIPMENT;
    public String[] DUSK_EQUIPMENT;
    public String[] DAWN_EQUIPMENT;
    public String[] VORKATH_EQUIPMENT;
    public String[] KRAKEN_EQUIPMENT;
    public String[] CERBERUS_EQUIPMENT;
    public String[] THERMY_EQUIPMENT;
    public String[] HYDRA_EQUIPMENT;

    public String[] FIGHT_CAVES_EQUIPMENT;

    public String[] INFERNO_EQUIPMENT;
    public String[] NIBBLER_FREEZE_EQUIPMENT;
    public String[] INFERNO_DEFENSIVE_EQUIPMENT;
    public String[] INFERNO_HYBRID_EQUIPMENT;

    public String[] TEKTON_EQUIPMENT;
    /** EQUIPMENT **/
}
