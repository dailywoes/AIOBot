package com.runemate.dailywoes.aiobot.Data;

import com.runemate.dailywoes.Bot;
import com.runemate.dailywoes.aiobot.Utils.Utils;
import com.runemate.game.api.hybrid.location.Area;

public enum TeleportLocations {
    POH, VARROCK, GRAND_EXCHANGE, FALADOR, ARDOUGNE, LUMBRIDGE, CAMELOT,
    SEERS_VILLAGE, SENNTISTEN, WEISS, DRAYNOR_MANOR, CARRALLANGER, MARIM,
    FENKEN_CASTLE, ARCEUUS_LIBRARY, TROLL_STRONGHOLD, KOUREND_CASTLE, SALVE_GRAVEYARD,
    WATCHTOWER, YANILLE, KHARYRLL, ANNAKARL, LUNAR_ISLE, WEST_ARDOUGNE,
    CEMETARY, CATHERBY, MIND_ALTAR, BARROWS, GHORROCK, HARMONY_ISLAND,
    BATTLEFRONT, WATERBIRTH_ISLAND, FISHING_GUILD, APE_ATOLL_DUNGEON,
    TREE_TREE_GNOME_VILLAGE, TREE_GNOME_STRONGHOLD, TREE_BATTLEFIELD_OF_KHAZARD, TREE_GRAND_EXCHANGE, TREE_FELDIP_HILLS,
    TREE_PRIFDDINAS, TREE_PORT_SARIM, TREE_ETCETERIA, TREE_BRIMHAVEN, TREE_HOSIDIUS, TREE_FARMING_GUILD,
    TREE_POISON_WASTE,
    FAIRY_MUDSKIPPER_POINT, FAIRY_ISLANDS_ARDOUGNE, FAIRY_DORGESHUUN_CAVE, FAIRY_SLAYER_CAVE,
    FAIRY_ISLANDS_PENGUINS, FAIRY_NECROPOLIS, FAIRY_PISCATORIS_HUNTER_AREA, FAIRY_HOSIDIUS,
    FAIRY_FELDIP_HILLS_HUNTER_AREA, FAIRY_ISLANDS_LIGHTHOUSE, FAIRY_HAUNTED_WOODS, FAIRY_ABYSSAL_AREA,
    FAIRY_MCGRUBORS_WOOD, FAIRY_ISLANDS_MORT_MYRE, FAIRY_KALPHITE_CAVE, FAIRY_ARDOUGNE_ZOO, FAIRY_ISLANDS_SOUL_WARS,
    FAIRY_FISHER_REALM, FAIRY_ISLANDS_ZUL_ANDRA, FAIRY_FELDIP_HILLS_CWARS, FAIRY_ENCHANTED_VALLEY,
    FAIRY_MORT_MYRE_SWAMP, FAIRY_ZANARIS, FAIRY_TZHAAR, FAIRY_LEGENDS_GUILD, FAIRY_YUBIUSK, FAIRY_MOUNT_QUIDAMORTEM,
    FAIRY_ISLANDS_MISCELLANIA, FAIRY_YANILLE, FAIRY_MOUNT_KARUULM, FAIRY_ARCEUUS_LIBRARY, FAIRY_SINCLAIR_MANSION,
    FAIRY_COSMIC_ENTITY, FAIRY_TAI_BWO_WANNAI, FAIRY_CANIFIS, FAIRY_ISLANDS_DRAYNOR_VILLAGE, FAIRY_ISLANDS_APE_ATOLL,
    FAIRY_ISLANDS_HAZELMERE, FAIRY_ABYSSAL_NEXUS, FAIRY_GORAKS_PLANE, FAIRY_WIZARDS_TOWER, FAIRY_TOWER_OF_LIFE,
    FAIRY_CHASM_OF_FIRE, FAIRY_GNOME_GLIDER, FAIRY_EDGEVILLE, FAIRY_POLAR_HUNTER_AREA, FAIRY_NARDAH,
    FAIRY_ISLANDS_POISON_WASTE, FAIRY_MYREQUE,
    JEWEL_PVP_ARENA, JEWEL_CASTLE_WARS, JEWEL_FEROX_ENCLAVE, JEWEL_BURTHORPE,
    JEWEL_BARBARIAN_OUTPOST, JEWEL_CORPOREAL_BEAST, JEWEL_TEARS_OF_GUTHIX, JEWEL_WINTERTODT_CAMP,
    JEWEL_WARRIORS_GUILD, JEWEL_CHAMPIONS_GUILD, JEWEL_MONASTERY, JEWEL_RANGING_GUILD,
    JEWEL_FISHING_GUILD, JEWEL_MINING_GUILD, JEWEL_CRAFTING_GUILD, JEWEL_COOKING_GUILD,
    JEWEL_WOODCUTTING_GUILD, JEWEL_FARMING_GUILD, JEWEL_MISCELLANIA, JEWEL_GRAND_EXCHANGE,
    JEWEL_FALADOR_PARK, JEWEL_DONDAKANS_ROCK, JEWEL_EDGEVILLE, JEWEL_KARAMJA,
    JEWEL_DRAYNOR_VILLAGE, JEWEL_AL_KHARID,
    DIARY_DURADEL, DIARY_KONAR, DIARY_RELLEKA,
    ETERNAL_GNOME_STRONGHOLD,
    ETERNAL_SLAYER_TOWER,
    ETERNAL_SLAYER_DUNGEON,
    ETERNAL_TARNS_LAIR,
    ETERNAL_DARK_BEASTS,
    ECTO_PORT_PHASMATYS,
    DEFAULT;

    public Area getTeleportArea() {
        return switch (this) {
            case VARROCK -> Utils.createNewArea("3212, 3425, 0".split(", "), 100);
            case FALADOR -> Utils.createNewArea("2966, 3377, 0".split(", "), 100);
            case ARDOUGNE -> Utils.createNewArea("2662, 3302, 0".split(", "), 100);
            case LUMBRIDGE -> Utils.createNewArea("3221, 3217, 0".split(", "), 100);
            case KOUREND_CASTLE -> Utils.createNewArea("1640, 3674, 0".split(", "), 100);
            case WATERBIRTH_ISLAND, GHORROCK -> Utils.createNewArea("2546, 3755, 0".split(", "), 100);
            //TODO update ghorrock
            case LUNAR_ISLE -> Utils.createNewArea("2109, 3915, 0".split(", "), 100);
            case TREE_GNOME_STRONGHOLD -> Utils.createNewArea("2461, 3444, 0".split(", "), 100);
            case TREE_FELDIP_HILLS -> Utils.createNewArea("2488, 2850, 0".split(", "), 100);
            case TREE_PRIFDDINAS -> Utils.createNewArea("3274, 6123, 0".split(", "), 100);

            case FAIRY_MUDSKIPPER_POINT -> Utils.createNewArea("2996, 3114, 0".split(", "), 100);           //AIQ
            //AIR
            //AJP
            //AJQ
            case FAIRY_SLAYER_CAVE -> Utils.createNewArea("2780, 3613, 0".split(", "), 100);                //AJR
            //AJS
            //AKP
            case FAIRY_PISCATORIS_HUNTER_AREA -> Utils.createNewArea("2319, 3619, 0".split(", "), 100);     //AKQ
            case FAIRY_FELDIP_HILLS_HUNTER_AREA -> Utils.createNewArea("2571, 2956, 0".split(", "), 100);   //AKS
            case FAIRY_ISLANDS_LIGHTHOUSE -> Utils.createNewArea("2503, 3636, 0".split(", "), 100);         //ALP
            case FAIRY_HAUNTED_WOODS -> Utils.createNewArea("3597, 3495, 0".split(", "), 100);              //ALQ
            case FAIRY_ABYSSAL_AREA -> Utils.createNewArea("3059, 4875, 0".split(", "), 100);               //ALR
            case FAIRY_MCGRUBORS_WOOD -> Utils.createNewArea("2644, 3495, 0".split(", "), 100);             //ALS

            case FAIRY_ISLANDS_MORT_MYRE -> Utils.createNewArea("3410, 3324, 0".split(", "), 100);          //BIP
            case FAIRY_KALPHITE_CAVE -> Utils.createNewArea("3251, 3095, 0".split(", "), 100);              //BIQ
            case FAIRY_ARDOUGNE_ZOO -> Utils.createNewArea("2635, 3266, 0".split(", "), 100);               //BIS
            case FAIRY_ISLANDS_SOUL_WARS -> Utils.createNewArea("2267, 2976, 0".split(", "), 100);          //BJP
            case FAIRY_FISHER_REALM -> Utils.createNewArea("2650, 4730, 0".split(", "), 100);               //BJR
            case FAIRY_ISLANDS_ZUL_ANDRA -> Utils.createNewArea("2150, 3070, 0".split(", "), 100);          //BJS
            case FAIRY_FELDIP_HILLS_CWARS -> Utils.createNewArea("2385, 3035, 0".split(", "), 100);         //BKP
            case FAIRY_ENCHANTED_VALLEY -> Utils.createNewArea("3041, 4532, 0".split(", "), 100);           //BKQ
            case FAIRY_MORT_MYRE_SWAMP -> Utils.createNewArea("3469, 3431, 0".split(", "), 100);            //BKR
            case FAIRY_ZANARIS -> Utils.createNewArea("2412, 4434, 0".split(", "), 100);                    //BKS
            case FAIRY_TZHAAR -> Utils.createNewArea("2437, 5126, 0".split(", "), 200);                     //BLP
            //BLQ
            case FAIRY_LEGENDS_GUILD -> Utils.createNewArea("2740, 3351, 0".split(", "), 100);              //BLR
            case FAIRY_MOUNT_QUIDAMORTEM -> Utils.createNewArea("1295, 3493, 0".split(", "), 100);          //BLS

            //CIP
            case FAIRY_YANILLE -> Utils.createNewArea("2528, 3127, 0".split(", "), 100);                    //CIQ
            case FAIRY_MOUNT_KARUULM -> Utils.createNewArea("1302, 3762, 0".split(", "), 100);              //CIR
            case FAIRY_ARCEUUS_LIBRARY -> Utils.createNewArea("1639, 3868, 0".split(", "), 100);            //CIS
            case FAIRY_SINCLAIR_MANSION -> Utils.createNewArea("2705, 3576, 0".split(", "), 100);           //CJR
            case FAIRY_COSMIC_ENTITY -> Utils.createNewArea("2075, 4848, 0".split(", "), 100);              //CKP
            //case FAIRY_ALDARIN -> Utils.createNewArea("3447, 3470, 0".split(", "), 100);                    //CKQ
            case FAIRY_TAI_BWO_WANNAI -> Utils.createNewArea("2801, 3003, 0".split(", "), 100);             //CKR
            case FAIRY_CANIFIS -> Utils.createNewArea("3447, 3470, 0".split(", "), 100);                    //CKS
            case FAIRY_ISLANDS_DRAYNOR_VILLAGE -> Utils.createNewArea("3082, 3206, 0".split(", "), 100);    //CLP
            case FAIRY_ISLANDS_APE_ATOLL -> Utils.createNewArea("2740, 2738, 0".split(", "), 100);          //CLR
            case FAIRY_ISLANDS_HAZELMERE -> Utils.createNewArea("2682, 3081, 0".split(", "), 100);          //CLS

            case FAIRY_ABYSSAL_NEXUS -> Utils.createNewArea("3037, 4763, 0".split(", "), 100);              //DIP
            //DIQ
            case FAIRY_GORAKS_PLANE -> Utils.createNewArea("1455, 3658, 0".split(", "), 100);               //DIR
            case FAIRY_WIZARDS_TOWER -> Utils.createNewArea("3108, 3149, 0".split(", "), 100);              //DIS
            case FAIRY_TOWER_OF_LIFE -> Utils.createNewArea("2658, 3230, 0".split(", "), 100);              //DJP
            case FAIRY_CHASM_OF_FIRE -> Utils.createNewArea("1455, 3658, 0".split(", "), 100);              //DJR
            case FAIRY_GNOME_GLIDER -> Utils.createNewArea("2900, 3111, 0".split(", "), 100);               //DKP
            case FAIRY_EDGEVILLE -> Utils.createNewArea("3129, 3496, 0".split(", "), 100);                  //DKR
            case FAIRY_POLAR_HUNTER_AREA -> Utils.createNewArea("2744, 3719, 0".split(", "), 100);          //DKS
            case FAIRY_NARDAH -> Utils.createNewArea("3423, 3016, 0".split(", "), 100);                     //DLQ
            case FAIRY_ISLANDS_POISON_WASTE -> Utils.createNewArea("2213, 3099, 0".split(", "), 100);       //DLR
            case FAIRY_MYREQUE -> Utils.createNewArea("3447, 9824, 0".split(", "), 100);                    //DLS

            case DIARY_DURADEL -> Utils.createNewArea("2869, 2979, 1".split(", "), 100);
            case DIARY_KONAR -> Utils.createNewArea("1311, 3799, 0".split(", "), 100);
            case ETERNAL_GNOME_STRONGHOLD -> Utils.createNewArea("2430, 3424, 0".split(", "), 100);
            case ETERNAL_SLAYER_TOWER -> Utils.createNewArea("3422, 3536, 0".split(", "), 100);
            case ETERNAL_SLAYER_DUNGEON -> Utils.createNewArea("2801, 9999, 0".split(", "), 100);
            case ETERNAL_TARNS_LAIR -> Utils.createNewArea("3185, 4599, 0".split(", "), 100);
            case ETERNAL_DARK_BEASTS -> Utils.createNewArea("2026, 4638, 0".split(", "), 100);
            case ECTO_PORT_PHASMATYS -> Utils.createNewArea("3661, 3522, 0".split(", "), 100);
            default -> Utils.createNewArea("3213, 3423, 0".split(", "), 100);
        };
    }

    public String getText() {
        return switch (this) {
            case POH -> "Player Owned House";
            case VARROCK -> "Varrock";
            case GRAND_EXCHANGE -> "Grand Exchange";
            case FALADOR -> "Falador";
            case ARDOUGNE -> "Ardougne";
            case LUMBRIDGE -> "Lumbridge";
            case CAMELOT -> "Camelot";
            case SEERS_VILLAGE -> "Seers' Village";
            case SENNTISTEN -> "Senntisten";
            case WEISS -> "Weiss";
            case DRAYNOR_MANOR -> "Draynor Manor";
            case CARRALLANGER -> "Carrallanger";
            case MARIM -> "Marim";
            case FENKEN_CASTLE -> "Fenken' Castle";
            case ARCEUUS_LIBRARY -> "Arceuus Library";
            case TROLL_STRONGHOLD -> "Troll Stronghold";
            case KOUREND_CASTLE -> "Kourend Castle";
            case SALVE_GRAVEYARD -> "Salve Graveyard";
            case WATCHTOWER -> "Watchtower";
            case YANILLE -> "Yanille";
            case KHARYRLL -> "Kharyrll";
            case ANNAKARL -> "Annakarl";
            case LUNAR_ISLE -> "Lunar Isle";
            case WEST_ARDOUGNE -> "West Ardougne";
            case CEMETARY -> "Cemetary";
            case CATHERBY -> "Catherby";
            case MIND_ALTAR -> "Mind Altar";
            case BARROWS -> "Barrows";
            case GHORROCK -> "Ghorrock";
            case HARMONY_ISLAND -> "Harmony Island";
            case BATTLEFRONT -> "Battlefront";
            case WATERBIRTH_ISLAND -> "Waterbirth Island";
            case FISHING_GUILD -> "Fishing Guild";
            case APE_ATOLL_DUNGEON -> "Ape Atoll Dungeon";
            case TREE_TREE_GNOME_VILLAGE -> "Tree Gnome Village";
            case TREE_GNOME_STRONGHOLD -> "Gnome Stronghold";
            case TREE_BATTLEFIELD_OF_KHAZARD -> "Battlefield of Khazard";
            case TREE_GRAND_EXCHANGE -> "Grand Exchange";
            case TREE_FELDIP_HILLS -> "Feldip Hills";
            case TREE_PRIFDDINAS -> "Prifddinas";
            case TREE_PORT_SARIM -> "Port Sarim";
            case TREE_ETCETERIA -> "Etceteria";
            case TREE_BRIMHAVEN -> "Brimhaven";
            case TREE_HOSIDIUS -> "Hosidius";
            case TREE_FARMING_GUILD -> "Farming Guild";
            case TREE_POISON_WASTE -> "Poison Waste";
            case FAIRY_MUDSKIPPER_POINT -> "A I Q";
            case FAIRY_ISLANDS_ARDOUGNE -> "A I R";
            case FAIRY_DORGESHUUN_CAVE -> "A J Q";
            case FAIRY_SLAYER_CAVE -> "A J R";
            case FAIRY_ISLANDS_PENGUINS -> "A J S";
            case FAIRY_NECROPOLIS -> "A K P";
            case FAIRY_PISCATORIS_HUNTER_AREA -> "A K Q";
            case FAIRY_HOSIDIUS -> "A K R";
            case FAIRY_FELDIP_HILLS_HUNTER_AREA -> "A K S";
            case FAIRY_ISLANDS_LIGHTHOUSE -> "A L P";
            case FAIRY_HAUNTED_WOODS -> "A L Q";
            case FAIRY_ABYSSAL_AREA -> "A L R";
            case FAIRY_MCGRUBORS_WOOD -> "A L S";
            case FAIRY_ISLANDS_MORT_MYRE -> "B I P";
            case FAIRY_KALPHITE_CAVE -> "B I Q";
            case FAIRY_ARDOUGNE_ZOO -> "B I S";
            case FAIRY_ISLANDS_SOUL_WARS -> "B J P";
            case FAIRY_FISHER_REALM -> "B J R";
            case FAIRY_ISLANDS_ZUL_ANDRA -> "B J S";
            case FAIRY_FELDIP_HILLS_CWARS -> "B K P";
            case FAIRY_ENCHANTED_VALLEY -> "B K Q";
            case FAIRY_MORT_MYRE_SWAMP -> "B K R";
            case FAIRY_ZANARIS -> "B K S";
            case FAIRY_TZHAAR -> "B L P";
            case FAIRY_LEGENDS_GUILD -> "B L R";
            case FAIRY_YUBIUSK -> "B L Q";
            case FAIRY_MOUNT_QUIDAMORTEM -> "B L S";
            case FAIRY_ISLANDS_MISCELLANIA -> "C I P";
            case FAIRY_YANILLE -> "C I Q";
            case FAIRY_MOUNT_KARUULM -> "C I R";
            case FAIRY_ARCEUUS_LIBRARY -> "C I S";
            case FAIRY_SINCLAIR_MANSION -> "C J R";
            case FAIRY_COSMIC_ENTITY -> "C K P";
            case FAIRY_TAI_BWO_WANNAI -> "C K R";
            case FAIRY_CANIFIS -> "C K S";
            case FAIRY_ISLANDS_DRAYNOR_VILLAGE -> "C L P";
            case FAIRY_ISLANDS_APE_ATOLL -> "C L R";
            case FAIRY_ISLANDS_HAZELMERE -> "C L S";
            case FAIRY_ABYSSAL_NEXUS -> "D I P";
            case FAIRY_GORAKS_PLANE -> "D I R";
            case FAIRY_WIZARDS_TOWER -> "D I S";
            case FAIRY_TOWER_OF_LIFE -> "D I S";
            case FAIRY_CHASM_OF_FIRE -> "D J R";
            case FAIRY_GNOME_GLIDER -> "D K P";
            case FAIRY_EDGEVILLE -> "D K R";
            case FAIRY_POLAR_HUNTER_AREA -> "D K S";
            case FAIRY_NARDAH -> "D L Q";
            case FAIRY_ISLANDS_POISON_WASTE -> "D L R";
            case FAIRY_MYREQUE -> "D L S";
            case JEWEL_PVP_ARENA -> "PvP Arena";
            case JEWEL_CASTLE_WARS -> "Castle Wars";
            case JEWEL_FEROX_ENCLAVE -> "Ferox Enclave";
            case JEWEL_BURTHORPE -> "Burthorpe";
            case JEWEL_BARBARIAN_OUTPOST -> "Barbarian Outpost";
            case JEWEL_CORPOREAL_BEAST -> "Corporeal Beast";
            case JEWEL_TEARS_OF_GUTHIX -> "Tears of Guthix";
            case JEWEL_WINTERTODT_CAMP -> "Wintertodt Camp";
            case JEWEL_WARRIORS_GUILD -> "Warriors' Guild";
            case JEWEL_CHAMPIONS_GUILD -> "Champions' Guild";
            case JEWEL_MONASTERY -> "Monastery";
            case JEWEL_RANGING_GUILD -> "Ranging Guild";
            case JEWEL_FISHING_GUILD -> "Fishing Guild";
            case JEWEL_MINING_GUILD -> "Mining Guild";
            case JEWEL_CRAFTING_GUILD -> "Crafting Guild";
            case JEWEL_COOKING_GUILD -> "Cooking Guild";
            case JEWEL_WOODCUTTING_GUILD -> "Woodcutting Guild";
            case JEWEL_FARMING_GUILD -> "Farming Guild";
            case JEWEL_MISCELLANIA -> "Miscellania";
            case JEWEL_GRAND_EXCHANGE -> "Grand Exchange";
            case JEWEL_FALADOR_PARK -> "Falador Park";
            case JEWEL_DONDAKANS_ROCK -> "Dondakan's Rock";
            case JEWEL_EDGEVILLE -> "Edgeville";
            case JEWEL_KARAMJA -> "Karamja";
            case JEWEL_DRAYNOR_VILLAGE -> "Draynor Village";
            case JEWEL_AL_KHARID -> "Al Kharid";
            case DIARY_DURADEL -> "Duradel";
            case DIARY_KONAR -> "Konar";
            case DIARY_RELLEKA -> "Relleka";
            case ETERNAL_GNOME_STRONGHOLD -> "Stronghold Slayer Cave";
            case ETERNAL_SLAYER_TOWER -> "Morytania Slayer Tower";
            case ETERNAL_SLAYER_DUNGEON -> "Fremennik Slayer Dungeon";
            case ETERNAL_TARNS_LAIR -> "Tarn's Lair";
            case ETERNAL_DARK_BEASTS -> "Dark Beasts";
            case ECTO_PORT_PHASMATYS -> "Port Phasmaty's";
            case DEFAULT -> "Varrock";
        };
    }

    public String getTeleportObject(Bot bot) {
        return switch (this) {
            case SENNTISTEN, WEISS, DRAYNOR_MANOR, CARRALLANGER, MARIM, FENKEN_CASTLE,
                    ARCEUUS_LIBRARY, TROLL_STRONGHOLD, SALVE_GRAVEYARD, KHARYRLL, ANNAKARL, LUNAR_ISLE, WEST_ARDOUGNE,
                    CEMETARY, CATHERBY, MIND_ALTAR, BARROWS, HARMONY_ISLAND, BATTLEFRONT, FISHING_GUILD, APE_ATOLL_DUNGEON ->
                    "PORTAL_NEXUS";
            case VARROCK, GRAND_EXCHANGE, DEFAULT -> bot.getConfig().USING_HOUSE ? "PORTAL_NEXUS" : "VARROCK_TELEPORT";
            case LUMBRIDGE -> bot.getConfig().USING_HOUSE ? "PORTAL_NEXUS" : "LUMBRIDGE_TELEPORT";
            case FALADOR -> bot.getConfig().USING_HOUSE ? "PORTAL_NEXUS" : "FALADOR_TELEPORT";
            case POH -> bot.getConfig().HOUSE_TELEPORT;
            case CAMELOT, SEERS_VILLAGE -> bot.getConfig().USING_HOUSE ? "PORTAL_NEXUS" : "CAMELOT_TELEPORT";
            case KOUREND_CASTLE -> bot.getConfig().USING_HOUSE ? "PORTAL_NEXUS" : "KOUREND_CASTLE_TELEPORT";
            case ARDOUGNE -> bot.getConfig().USING_HOUSE ? "PORTAL_NEXUS" : "ARDOUGNE_TELEPORT";
            case WATCHTOWER, YANILLE -> bot.getConfig().USING_HOUSE ? "PORTAL_NEXUS" : "WATCHTOWER_TELEPORT";
            case GHORROCK -> bot.getConfig().USING_HOUSE ? "PORTAL_NEXUS" : "GHORROCK_TELEPORT";
            case WATERBIRTH_ISLAND -> bot.getConfig().USING_HOUSE ? "PORTAL_NEXUS" : "WATERBIRTH_TELEPORT";
            case TREE_TREE_GNOME_VILLAGE, TREE_GNOME_STRONGHOLD, TREE_BATTLEFIELD_OF_KHAZARD, TREE_GRAND_EXCHANGE, TREE_FELDIP_HILLS,
                    TREE_PRIFDDINAS, TREE_PORT_SARIM, TREE_ETCETERIA, TREE_BRIMHAVEN, TREE_HOSIDIUS, TREE_FARMING_GUILD, TREE_POISON_WASTE ->
                    "SPIRIT_TREE";
            case FAIRY_MUDSKIPPER_POINT, FAIRY_ISLANDS_ARDOUGNE, FAIRY_DORGESHUUN_CAVE, FAIRY_SLAYER_CAVE, FAIRY_ISLANDS_PENGUINS,
                    FAIRY_NECROPOLIS, FAIRY_PISCATORIS_HUNTER_AREA, FAIRY_HOSIDIUS, FAIRY_FELDIP_HILLS_HUNTER_AREA, FAIRY_ISLANDS_LIGHTHOUSE,
                    FAIRY_HAUNTED_WOODS, FAIRY_ABYSSAL_AREA, FAIRY_MCGRUBORS_WOOD, FAIRY_ISLANDS_MORT_MYRE, FAIRY_KALPHITE_CAVE, FAIRY_ARDOUGNE_ZOO,
                    FAIRY_ISLANDS_SOUL_WARS, FAIRY_FISHER_REALM, FAIRY_ISLANDS_ZUL_ANDRA, FAIRY_FELDIP_HILLS_CWARS, FAIRY_ENCHANTED_VALLEY,
                    FAIRY_MORT_MYRE_SWAMP, FAIRY_ZANARIS, FAIRY_TZHAAR, FAIRY_LEGENDS_GUILD, FAIRY_YUBIUSK, FAIRY_MOUNT_QUIDAMORTEM,
                    FAIRY_ISLANDS_MISCELLANIA, FAIRY_YANILLE, FAIRY_MOUNT_KARUULM, FAIRY_ARCEUUS_LIBRARY, FAIRY_SINCLAIR_MANSION, FAIRY_COSMIC_ENTITY,
                    FAIRY_TAI_BWO_WANNAI, FAIRY_CANIFIS, FAIRY_ISLANDS_DRAYNOR_VILLAGE, FAIRY_ISLANDS_APE_ATOLL, FAIRY_ISLANDS_HAZELMERE,
                    FAIRY_ABYSSAL_NEXUS, FAIRY_GORAKS_PLANE, FAIRY_WIZARDS_TOWER, FAIRY_TOWER_OF_LIFE, FAIRY_CHASM_OF_FIRE, FAIRY_GNOME_GLIDER,
                    FAIRY_EDGEVILLE, FAIRY_POLAR_HUNTER_AREA, FAIRY_NARDAH, FAIRY_ISLANDS_POISON_WASTE, FAIRY_MYREQUE ->
                    "FAIRY_RING";
            case JEWEL_PVP_ARENA, JEWEL_CASTLE_WARS, JEWEL_FEROX_ENCLAVE -> "ORNATE_JEWELLERY_BOX";
                    //bot.getConfig().HOUSE_JEWELLERY_BOX ? "ORNATE_JEWELLERY_BOX" : "RING_OF_DUELING";
            case JEWEL_BURTHORPE, JEWEL_BARBARIAN_OUTPOST, JEWEL_CORPOREAL_BEAST, JEWEL_TEARS_OF_GUTHIX, JEWEL_WINTERTODT_CAMP ->
                    "GAMES_NECKLACE";
            case JEWEL_WARRIORS_GUILD, JEWEL_CHAMPIONS_GUILD, JEWEL_MONASTERY, JEWEL_RANGING_GUILD -> "COMBAT_BRACELET";
            case JEWEL_FISHING_GUILD, JEWEL_MINING_GUILD, JEWEL_CRAFTING_GUILD, JEWEL_COOKING_GUILD, JEWEL_WOODCUTTING_GUILD, JEWEL_FARMING_GUILD ->
                    "SKILLS_NECKLACE";
            case JEWEL_MISCELLANIA, JEWEL_GRAND_EXCHANGE, JEWEL_FALADOR_PARK, JEWEL_DONDAKANS_ROCK ->
                    "ORNATE_JEWELLERY_BOX";
            case JEWEL_EDGEVILLE, JEWEL_KARAMJA, JEWEL_DRAYNOR_VILLAGE, JEWEL_AL_KHARID -> "AMULET_OF_GLORY";
            case DIARY_KONAR -> "RADAS_BLESSING_4";
            case DIARY_DURADEL -> "KARAMJA_GLOVES_4";
            case DIARY_RELLEKA -> "FREMENNIK_SEA_BOOTS_4";
            case ETERNAL_GNOME_STRONGHOLD, ETERNAL_SLAYER_TOWER, ETERNAL_SLAYER_DUNGEON, ETERNAL_TARNS_LAIR, ETERNAL_DARK_BEASTS ->
                    "SLAYER_RING";
            case ECTO_PORT_PHASMATYS -> "ECTOPHIAL";
        };
    }

    public String getTeleportPortalName(Bot bot) {
        return switch (this) {
            case VARROCK, GRAND_EXCHANGE -> "Varrock Portal";
            case LUMBRIDGE -> "Lumbridge Portal";
            case FALADOR -> "Falador Portal";
            case CAMELOT, SEERS_VILLAGE -> "Camelot Portal";
            case KOUREND_CASTLE -> "Kourend Portal";
            case ARDOUGNE -> "Ardougne Portal";
            case WATCHTOWER, YANILLE -> "Yanille Portal";
            case WATERBIRTH_ISLAND -> "Waterbirth Portal";
            default -> null;
        };
    }

    public boolean hasDialog() {
        return switch (this) {
            case ETERNAL_GNOME_STRONGHOLD, ETERNAL_SLAYER_TOWER, ETERNAL_SLAYER_DUNGEON, ETERNAL_TARNS_LAIR, ETERNAL_DARK_BEASTS -> true;
            default -> false;
        };
    }

    public String[] getDialog() {
        switch (this) {
            case ETERNAL_GNOME_STRONGHOLD -> {
                return new String[]{"KEY_1", "KEY_1"};
            }
            case ETERNAL_SLAYER_TOWER -> {
                return new String[]{"KEY_1", "KEY_2"};
            }
            case ETERNAL_SLAYER_DUNGEON -> {
                return new String[]{"KEY_1", "KEY_3"};
            }
            case ETERNAL_TARNS_LAIR -> {
                return new String[]{"KEY_1", "KEY_4"};
            }
            case ETERNAL_DARK_BEASTS -> {
                return new String[]{"KEY_1", "KEY_5"};
            }
            default -> {
                return null;
            }
        }
    }
}
