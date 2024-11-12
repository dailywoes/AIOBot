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
            //DLS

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
