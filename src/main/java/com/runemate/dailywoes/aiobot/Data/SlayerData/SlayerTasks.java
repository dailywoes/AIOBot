package com.runemate.dailywoes.aiobot.Data.SlayerData;

import com.runemate.dailywoes.aiobot.Data.SlayerLocations;
import com.runemate.dailywoes.aiobot.Data.SlayerMonsters;
import com.runemate.dailywoes.Bot;
import com.runemate.game.api.hybrid.local.Skill;

public class SlayerTasks {

    public static String lookupTaskIndex(SlayerMonsters monster, SlayerLocations location) {
        String idMonster;
        String idLocation;
        idMonster = String.format("%03d", monster.getTaskID());
        if (location != null) {
            idLocation = String.format("%02d", location.getLocationID());
        } else {
            idLocation = "00";
        }
        return idLocation + idMonster;
    }

    public static String[] getTaskParameters(Bot bot, String index) {
        return switch (index) {
            //                           |TELEPORT                      |LOCATION                       |STYLE                  |MONSTER                |ITEMS                              |CANNON             |SPELL          |SKIP   |DESTINATION        |OBSTACLES ->
            case "00001" -> new String[]{"DEFAULT", "", "MELEE", "MONKEY", "", "", "HIGH_ALCHEMY", "Y", "", ""};
            case "00002" -> new String[]{"DEFAULT", "", "MELEE", "GOBLIN", "", "", "HIGH_ALCHEMY", "Y", "", ""};
            case "00003" -> new String[]{"DEFAULT", "", "MELEE", "RAT", "", "", "HIGH_ALCHEMY", "Y", "", ""};
            case "00004" -> new String[]{"DEFAULT", "", "MELEE", "SPIDER", "", "", "HIGH_ALCHEMY", "Y", "", ""};
            case "00005" -> new String[]{"DEFAULT", "", "MELEE", "BIRD", "", "", "HIGH_ALCHEMY", "Y", "", ""};
            case "00006" -> new String[]{"DEFAULT", "", "MELEE", "COW", "", "", "HIGH_ALCHEMY", "Y", "", ""};
            case "00007" -> new String[]{"DEFAULT", "", "MELEE", "SCORPION", "", "", "HIGH_ALCHEMY", "Y", "", ""};
            case "00008" -> new String[]{"DEFAULT", "", "MELEE", "BAT", "", "", "HIGH_ALCHEMY", "Y", "", ""};
            case "00009" -> new String[]{"DEFAULT", "", "MELEE", "WOLF", "", "", "HIGH_ALCHEMY", "Y", "", ""};
            case "00010" -> new String[]{"DEFAULT", "", "MELEE", "ZOMBIE", "", "", "HIGH_ALCHEMY", "Y", "", ""};
            case "00011" -> new String[]{"DEFAULT", "", "MELEE", "SKELETON", "", "", "HIGH_ALCHEMY", "Y", "", ""};
            case "00012" -> new String[]{"DEFAULT", "", "MELEE", "GHOST", "", "", "HIGH_ALCHEMY", "Y", "", ""};
            case "00013" -> new String[]{"DEFAULT", "", "MELEE", "BEAR", "", "", "HIGH_ALCHEMY", "Y", "", ""};
            case "00014" -> new String[]{"DEFAULT", "", "MELEE", "HILL_GIANT", "", "", "HIGH_ALCHEMY", "Y", "", ""};
            case "00015" -> new String[]{"DEFAULT", "", "MELEE", "ICE_GIANT", "", "", "HIGH_ALCHEMY", "Y", "", ""};
            case "00016" ->
                    new String[]{"KOUREND_CASTLE", "CATACOMBS_OF_KOUREND", "MELEE", "FIRE_GIANT", "", "", "HIGH_ALCHEMY", "N", "1627, 10042, 0", "KOUREND_STATUE", "1663, 10024, 0", "1650, 10023, 0", "1635, 10018, 0", "1627, 10035, 0"};
            case "00017" -> new String[]{"DEFAULT", "", "MELEE", "MOSS_GIANT", "", "", "HIGH_ALCHEMY", "Y", "", ""};
            //case "00018" -> new String[]{"FAIRY_MOUNT_QUIDAMORTEM", "SOUTH_OF_MOUNT_QUIDAMORTEM", "MELEE", "TROLL", "", "", "HIGH_ALCHEMY", "N", "1217, 3492, 0", "1217, 3492, 0"};
            case "00018" -> new String[]{"FAIRY_MOUNT_QUIDAMORTEM", "SOUTH_OF_MOUNT_QUIDAMORTEM", "MELEE", "TROLL", "", "", "HIGH_ALCHEMY", "N", "1217, 3492, 0"};
            case "00019" -> new String[]{"DEFAULT", "", "MELEE", "ICE_WARRIOR", "", "", "HIGH_ALCHEMY", "Y", "", ""};
            case "00020" -> new String[]{"DEFAULT", "", "MELEE", "OGRE", "", "", "HIGH_ALCHEMY", "Y", "", ""};
            case "00021" -> new String[]{"DEFAULT", "", "MELEE", "HOBGOBLIN", "", "", "HIGH_ALCHEMY", "Y", "", ""};
            case "00022" -> new String[]{"DEFAULT", "", "MELEE", "DOG", "", "", "HIGH_ALCHEMY", "Y", "", ""};
            case "00023" -> new String[]{"DEFAULT", "", "MELEE", "GHOUL", "", "", "HIGH_ALCHEMY", "Y", "", ""};
            case "00024" -> new String[]{"DEFAULT", "", "MELEE", "GREEN_DRAGON", "", "", "HIGH_ALCHEMY", "Y", "", ""};
            case "00025" -> bot.getConfig().VORKATH ?
                    new String[]{"WATERBIRTH_ISLAND", "", "VORKATH", "VORKATH", "", "", "CRUMBLE_UNDEAD", "N", "EXIT_VORKATH", "JARVALD", "2626, 3679, 0", "2636, 3682, 0", "TORFINN", "ICE_CHUNKS_UNGAEL"} :
                    new String[]{"KOUREND_CASTLE", "CATACOMBS_OF_KOUREND", "DRAGON", "BLUE_DRAGON", "ANTI_FIRE", "", "HIGH_ALCHEMY", "N", "1627, 10087, 0", "KOUREND_STATUE", "1641, 10047, 0", "1645, 10064, 0", "1641, 10075, 0"};
            case "00026" ->
                    new String[]{"KOUREND_CASTLE", "CATACOMBS_OF_KOUREND", "DRAGON", "RED_DRAGON", "ANTI_FIRE", "", "HIGH_ALCHEMY", "N", "1619, 10080, 0", "KOUREND_STATUE", "1641, 10047, 0", "1645, 10064, 0", "1641, 10075, 0", "1627, 10087, 0"};
            case "00027" -> bot.getConfig().KING_BLACK_DRAGON ?
                    new String[]{"GHORROCK", "", "DRAGON", "KING_BLACK_DRAGON", "", "", "HIGH_ALCHEMY", "N", "EXIT_KBD", "GATE_KBD", "LADDER_KBD", "LEVER_KBD"} :
                    new String[]{"KOUREND_CASTLE", "CATACOMBS_OF_KOUREND", "DRAGON", "BLACK_DRAGON", "ANTI_FIRE", "", "HIGH_ALCHEMY", "N", "1617, 10103, 0", "KOUREND_STATUE", "1641, 10047, 0", "1645, 10064, 0", "1641, 10075, 0", "1627, 10087, 0", "1619, 10080, 0", "1613, 10087, 0"};
            case "00028" -> new String[]{"DEFAULT", "", "MELEE", "LESSER_DEMON", "", "", "HIGH_ALCHEMY", "Y", "", ""};
            case "00029" ->
                    new String[]{"KOUREND_CASTLE", "CATACOMBS_OF_KOUREND", "MELEE", "GREATER_DEMON", "", "", "HIGH_ALCHEMY", "N", "1702, 10100, 0", "KOUREND_STATUE", "1664, 10071, 0", "1679, 10075, 0", "1693, 10081, 0", "1691, 10098, 0"};
            case "00030" ->
                    new String[]{"KOUREND_CASTLE", "CATACOMBS_OF_KOUREND", "MELEE", "BLACK_DEMON", "", "", "HIGH_ALCHEMY", "N", "1725, 10095, 0", "KOUREND_STATUE", "1664, 10071, 0", "1679, 10075, 0", "1693, 10081, 0", "1691, 10098, 0", "1711, 10099, 0"};
            case "00031" -> checkCerberus(bot);
            case "00032" -> new String[]{"DEFAULT", "", "MELEE", "SHADOW_WARRIOR", "", "", "HIGH_ALCHEMY", "Y", "", ""};
            case "00033" -> new String[]{"DEFAULT", "", "MELEE", "WEREWOLF", "", "", "HIGH_ALCHEMY", "Y", "", ""};
            case "00034" -> new String[]{"DEFAULT", "", "MELEE", "VAMPYRE", "", "", "HIGH_ALCHEMY", "Y", "", ""};
            case "00035" -> bot.getConfig().DAGANNOTH_KINGS ?
                    new String[]{"WATERBIRTH_ISLAND", "WATERBIRTH_ISLAND", "DAGANNOTH_SUPREME", "DAGANNOTH_KINGS", "", "", thralls(bot), "N", "", "CAVE_WATERBIRTH", "2490, 10164, 0", "rock event", "WALK TO 2490, 10162, 0 event", "DOOR_WATERBIRTH_CAVE", "Take rock", "2545, 10146, 0", "thrownaxe event", "DOOR_SUPPORT_WATERBIRTH", "LADDER_WATERBIRTH_1", "LADDER_WATERBIRTH_2", "LADDER_WATERBIRTH_3", "LADDER_WATERBIRTH_4", "LADDER_WATERBIRTH_5", "LADDER_WATERBIRTH_6", "LADDER_WATERBIRTH_7", "LADDER_WATERBIRTH_8", "LADDER_WATERBIRTH_9", "LADDER_WATERBIRTH_10", "LADDER_WATERBIRTH_11", "LADDER_WATERBIRTH_12", "LADDER_DAGANNOTH_KINGS"} :
                    new String[]{"KOUREND_CASTLE", "CATACOMBS_OF_KOUREND", "MELEE", "DAGANNOTH", "", "", "HIGH_ALCHEMY", "N", "1684, 10000, 0", "KOUREND_STATUE", "1687, 10047, 0", "1688, 10034, 0", "1691, 10016, 0"};
            case "00036", "26036" -> bot.getConfig().SLAYER_RING ?
                    new String[]{"ETERNAL_SLAYER_DUNGEON", "SLAYER_CAVE", "MELEE", "TUROTH", "LEAF_BLADED_BATTLEAXE", "", "HIGH_ALCHEMY", "N", "2723, 10005, 0", "2781, 9999, 0", "2786, 10018, 0", "2785, 10035, 0", "2768, 10033, 0", "2762, 10036, 0", "2762, 10021, 0", "2760, 9999, 0", "2745, 9999, 0", "2744, 10017, 0", "2730, 10022, 0", "2720, 10028, 0",  "2705, 10026, 0"} :
                    new String[]{"FAIRY_SLAYER_CAVE", "SLAYER_CAVE", "MELEE", "TUROTH", "LEAF_BLADED_BATTLEAXE", "", "HIGH_ALCHEMY", "N", "2723, 10005, 0", "CAVE_SLAYER_CAVE", "2781, 9999, 0", "2786, 10018, 0", "2785, 10035, 0", "2768, 10033, 0", "2762, 10036, 0", "2762, 10021, 0", "2760, 9999, 0", "2745, 9999, 0", "2744, 10017, 0", "2730, 10022, 0", "2720, 10028, 0", "2705, 10026, 0"};
            case "00037" -> new String[]{"DEFAULT", "", "MELEE", "CAVE_CRAWLER", "", "", "HIGH_ALCHEMY", "Y", "", ""};
            case "00038" -> new String[]{"DEFAULT", "", "MELEE", "CRAWLING_HAND", "", "", "HIGH_ALCHEMY", "Y", "", ""};
            case "00039" -> new String[]{"DEFAULT", "", "MELEE", "BANSHEE", "", "", "HIGH_ALCHEMY", "Y", "", ""};
            case "00040" -> new String[]{"DEFAULT", "", "MELEE", "INFERNAL_MAGE", "", "", "HIGH_ALCHEMY", "Y", "", ""};
            case "00041" ->
                    new String[]{"KOUREND_CASTLE", "CATACOMBS_OF_KOUREND", "MELEE", "ABERRANT_SPECTRE", getSlayerItem(bot, "NOSE_PEG"), "", "HIGH_ALCHEMY", "N", "1608, 10004, 0", "KOUREND_STATUE", "1687, 10047, 0", "1688, 10034, 0", "1691, 10016, 0", "1688, 9998, 0", "1668, 9997, 0", "1626, 9994, 0", "1616, 9997, 0", "1608, 10004, 0"};
            case "00042" ->
                    new String[]{"KOUREND_CASTLE", "CATACOMBS_OF_KOUREND", bStyle(bot), "ABYSSAL_DEMON", "", "", bSpell(bot), "N", "1684, 10062, 0", "KOUREND_STATUE", "1687, 10047, 0"};
            case "00043" -> new String[]{"DEFAULT", "", "MELEE", "BASILISK", "", "", "HIGH_ALCHEMY", "Y", "", ""};
            case "00044" -> new String[]{"DEFAULT", "", "MELEE", "COCKATRICE", "", "", "HIGH_ALCHEMY", "Y", "", ""};
            case "00045", "26045" -> bot.getConfig().SLAYER_RING ?
                    new String[]{"ETERNAL_SLAYER_DUNGEON", "SLAYER_CAVE", "MELEE", "KURASK", "LEAF_BLADED_BATTLEAXE", "", "HIGH_ALCHEMY", "N", "2718, 9974, 0", "2781, 9999, 0", "2786, 10018, 0", "2785, 10035, 0", "2768, 10033, 0", "2762, 10036, 0", "2762, 10021, 0", "2760, 9999, 0", "2745, 9999, 0", "2744, 10017, 0", "2730, 10022, 0", "2720, 10028, 0",  "STEPS_SLAYER_CAVE"} :
                    new String[]{"FAIRY_SLAYER_CAVE", "SLAYER_CAVE", "MELEE", "KURASK", "LEAF_BLADED_BATTLEAXE", "", "HIGH_ALCHEMY", "N", "2718, 9974, 0", "CAVE_SLAYER_CAVE", "2781, 9999, 0", "2786, 10018, 0", "2785, 10035, 0", "2768, 10033, 0", "2762, 10036, 0", "2762, 10021, 0", "2760, 9999, 0", "2745, 9999, 0", "2744, 10017, 0", "2730, 10022, 0", "2720, 10028, 0", "STEPS_SLAYER_CAVE"};
            case "00046", "09046" -> checkGrotesqueGuardians(bot);
            //                           |TELEPORT                      |LOCATION                       |STYLE                  |MONSTER                |ITEMS                              |CANNON             |SPELL          |SKIP   |DESTINATION        |OBSTACLES  ->
            case "00048" ->
                    new String[]{"KOUREND_CASTLE", "CATACOMBS_OF_KOUREND", "MELEE", "BLOODVELD", "", "", "HIGH_ALCHEMY", "N", "1690, 10027, 0", "KOUREND_STATUE", "1687, 10047, 0", "1688, 10034, 0"};
            case "00049" ->
                    new String[]{"KOUREND_CASTLE", "CATACOMBS_OF_KOUREND", bStyle(bot), "DUST_DEVIL", getSlayerItem(bot, "FACE_MASK"), "", bSpell(bot), "N", "1705, 10035, 0", "KOUREND_STATUE", "1687, 10047, 0", "1688, 10034, 0", "1702, 10035, 0"};
            case "00050" ->
                    new String[]{"KOUREND_CASTLE", "CATACOMBS_OF_KOUREND", bStyle(bot), "JELLY", "", "", bSpell(bot), "N", "1692, 10011, 0", "KOUREND_STATUE", "1687, 10047, 0", "1688, 10034, 0", "1691, 10016, 0"};
            case "00051" -> new String[]{"DEFAULT", "", "MELEE", "ROCKSLUG", "", "", "HIGH_ALCHEMY", "Y", "", ""};
            case "00052" ->
                    new String[]{"KOUREND_CASTLE", "CATACOMBS_OF_KOUREND", bStyle(bot), "NECHRYAEL", "", "", bSpell(bot), "N", "1710, 10081, 0", "KOUREND_STATUE", "1664, 10071, 0", "1679, 10075, 0", "1693, 10081, 0"};
            case "00053" -> bot.getConfig().KALPHITE_QUEEN ?
                    new String[]{"FAIRY_KALPHITE_CAVE", "KALPHITE_LAIR", "KALPHITE_MELEE", "KALPHITE_QUEEN", "", "", thralls(bot), "N", "3508, 9493, 0", "TUNNEL_KALPHITE_LAIR", "TUNNEL_KALPHITE_QUEEN"} :
                    new String[]{"FAIRY_KALPHITE_CAVE", "KALPHITE_CAVE", "KALPHITE", "KALPHITE", "ANTI_POISON", "3307, 9528, 0", "HIGH_ALCHEMY", "N", "3307, 9528, 0", "CAVE_KALPHITE_CAVE"};
            case "00054" -> new String[]{"DEFAULT", "", "MELEE", "EARTH_WARRIOR", "", "", "HIGH_ALCHEMY", "Y", "", ""};
            case "00055" -> new String[]{"DEFAULT", "", "MELEE", "OTHERWORLDLY_BEING", "", "", "HIGH_ALCHEMY", "Y", "", ""};
            case "00056" -> new String[]{"DEFAULT", "", "MELEE", "ELF", "", "", "HIGH_ALCHEMY", "Y", "", ""};
            case "00057" -> new String[]{"DEFAULT", "", "MELEE", "DWARF", "", "", "HIGH_ALCHEMY", "Y", "", ""};
            case "00058" ->
                    new String[]{"KOUREND_CASTLE", "CATACOMBS_OF_KOUREND", "DRAGON", "BRONZE_DRAGON", "ANTI_FIRE", "", "HIGH_ALCHEMY", "N", "1656, 10096, 0", "KOUREND_STATUE", "1664, 10063, 0", "1663, 10075, 0", "1656, 10088, 0"};
            case "00059" ->
                    new String[]{"KOUREND_CASTLE", "CATACOMBS_OF_KOUREND", "DRAGON", "IRON_DRAGON", "ANTI_FIRE", "", "HIGH_ALCHEMY", "N", "1661, 10081, 0", "KOUREND_STATUE", "1664, 10063, 0", "1663, 10075, 0"};
            case "00060" ->
                    new String[]{"KOUREND_CASTLE", "CATACOMBS_OF_KOUREND", "DRAGON", "STEEL_DRAGON", "ANTI_FIRE", "", "HIGH_ALCHEMY", "N", "1607, 10046, 0", "KOUREND_STATUE", "1687, 10047, 0", "1688, 10034, 0", "1691, 10016, 0", "1688, 9998, 0", "1668, 9997, 0", "1623, 9994, 0", "1619, 10015, 0", "1607, 10027, 0"};
            case "00061" -> new String[]{"DEFAULT", "", "MELEE", "WALL_BEAST", "", "", "HIGH_ALCHEMY", "Y", "", ""};
            case "00062" -> new String[]{"DEFAULT", "", "MELEE", "CAVE_SLIME", "", "", "HIGH_ALCHEMY", "Y", "", ""};
            case "00063" -> new String[]{"DEFAULT", "", "MELEE", "CAVE_BUG", "", "", "HIGH_ALCHEMY", "Y", "", ""};
            case "00064" -> new String[]{"DEFAULT", "", "MELEE", "SHADE", "", "", "HIGH_ALCHEMY", "Y", "", ""};
            case "00065" -> new String[]{"DEFAULT", "", "MELEE", "CROCODILE", "", "", "HIGH_ALCHEMY", "Y", "", ""};
            case "00066" ->
                    new String[]{"TREE_PRIFDDINAS", "IORWERTH_DUNGEON", "MELEE", "DARK_BEAST", "", "", "HIGH_ALCHEMY", "N", "3176, 12421, 0", "3226, 6046, 0", "CAVE_IORWERTH", "3228, 12436, 0", "3247, 12439, 0", "3251, 12443, 0", "3251, 12454, 0", "3249, 12466, 0", "3240, 12473, 0", "3222, 12467, 0", "3209, 12466, 0", "3204, 12455, 0", "3211, 12443, 0", "3208, 12434, 0", "3199, 12437, 0", "3188, 12426, 0"};
            case "00067" -> new String[]{"DEFAULT", "", "MELEE", "MOGRE", "", "", "HIGH_ALCHEMY", "Y", "", ""};
            case "00068" -> new String[]{"DEFAULT", "", "MELEE", "LIZARD", "", "", "HIGH_ALCHEMY", "Y", "", ""};
            case "00069" ->
                    new String[]{"ECTO_PORT_PHASMATYS", "", "MELEE", "FEVER_SPIDER", "SLAYER_GLOVES", "", "HIGH_ALCHEMY", "N", "2138, 5105, 0", "PIRATE_PETE", "LADDER_BRAINDEATH_ISLAND"};
            case "00070" -> new String[]{"DEFAULT", "", "MELEE", "HARPIE_BUG_SWARM", "", "", "HIGH_ALCHEMY", "Y", "", ""};
            case "00071" -> new String[]{"DEFAULT", "", "MELEE", "SEA_SNAKE", "", "", "HIGH_ALCHEMY", "Y", "", ""};
            case "00072" ->
                    new String[]{"FAIRY_MUDSKIPPER_POINT", "ASGARNIAN_ICE_DUNGEON", "MELEE", "SKELETAL_WYVERN", "ELEMENTAL_SHIELD", "", "HIGH_ALCHEMY", "N", "3079, 9576, 0", "3009, 3150, 0", "TRAPDOOR_ICE_DUNGEON", "3037, 9576, 0", "CAVE_WYVERNS", "STEPS_WYVERNS"};
            case "00073" -> new String[]{"DEFAULT", "", "MELEE", "KILLERWATT", "", "", "HIGH_ALCHEMY", "Y", "", ""};
            case "00074" ->
                    new String[]{"VARROCK", "FOSSIL_ISLAND", "MELEE", "MUTATED_ZYGOMYTE", "", "", "HIGH_ALCHEMY", "Y", "", ""};
            case "00075" -> new String[]{"DEFAULT", "", "MELEE", "ICEFIEND", "", "", "HIGH_ALCHEMY", "Y", "", ""};
            case "00076" -> new String[]{"DEFAULT", "", "MELEE", "MINOTAUR", "", "", "HIGH_ALCHEMY", "Y", "", ""};
            case "00077" -> new String[]{"DEFAULT", "", "MELEE", "FLESHCRAWLER", "", "", "HIGH_ALCHEMY", "Y", "", ""};
            case "00078" -> new String[]{"DEFAULT", "", "MELEE", "CATABLEPON", "", "", "HIGH_ALCHEMY", "Y", "", ""};
            case "00079" ->
                    new String[]{"KOUREND_CASTLE", "CATACOMBS_OF_KOUREND", bStyle(bot), "ANKOU", "", "", bSpell(bot), "N", "1640, 9994, 0", "KOUREND_STATUE", "1687, 10047, 0", "1688, 10034, 0", "1691, 10016, 0", "1688, 9998, 0", "1668, 9997, 0"};
            case "00080" -> new String[]{"DEFAULT", "", "MELEE", "CAVE_HORROR", "", "", "HIGH_ALCHEMY", "Y", "", ""};//TODO
            case "00081" -> new String[]{"DEFAULT", "", "MELEE", "JUNGLE_HORROR", "", "", "HIGH_ALCHEMY", "Y", "", ""};
            case "00082" -> new String[]{"DEFAULT", "", "MELEE", "GORAK", "", "", "HIGH_ALCHEMY", "Y", "", ""};
            case "00083" ->
                    new String[]{"LUNAR_ISLE", "", "MELEE", "SUQAH", "", "", "HIGH_ALCHEMY", "N", "2114, 3943, 0", "2109, 3915, 0", "2113, 3923, 0", "2113, 3934, 0", "2114, 3943, 0"};
            case "00084" -> new String[]{"DEFAULT", "", "MELEE", "BRINE_RAT", "", "", "HIGH_ALCHEMY", "Y", "", ""};
            case "00085" -> new String[]{"DEFAULT", "", "MELEE", "MINION_OF_SCABARAS", "", "", "HIGH_ALCHEMY", "Y", "", ""};
            case "00086" -> new String[]{"DEFAULT", "", "MELEE", "TERROR_DOG", "", "", "HIGH_ALCHEMY", "Y", "", ""};
            case "00087" -> new String[]{"DEFAULT", "", "MELEE", "MOLANISK", "", "", "HIGH_ALCHEMY", "Y", "", ""};
            case "00088" ->
                    new String[]{"TREE_PRIFDDINAS", "IORWERTH_DUNGEON", "MELEE", "WATERFIEND", "", "", "HIGH_ALCHEMY", "Y", "", ""};
            case "00089" ->
                    new String[]{"DEFAULT", "GOD_WARS_DUNGEON", "MELEE", "SPIRITUAL_CREATURE", "", "", "HIGH_ALCHEMY", "Y", "", ""};
            case "00090" -> new String[]{"DEFAULT", "", "MELEE", "LIZARDMAN", "", "", "HIGH_ALCHEMY", "Y", "", ""};
            case "00091" -> new String[]{"DEFAULT", "", "MELEE", "MAGIC_AXE", "", "", "HIGH_ALCHEMY", "Y", "", ""};
            case "00092", "13092" -> checkKraken(bot);
            case "00093" ->
                    new String[]{"DEFAULT", "ANCIENT_CAVERN", "DRAGON", "MITHRIL_DRAGON", "", "", "HIGH_ALCHEMY", "Y", "", ""};
            case "00094" ->
                    new String[]{"DEFAULT", "GOD_WARS_DUNGEON", "RANGE", "AVIANSIE", "", "", "HIGH_ALCHEMY", "Y", "", ""};
            case "00095", "19095" -> checkThermy(bot);
            case "00096" -> new String[]{"DEFAULT", "", "MELEE", "TZHAAR", "", "", "HIGH_ALCHEMY", "Y", "", ""};
            case "00097" -> new String[]{"DEFAULT", "", "MELEE", "TZTOK_JAD", "", "", "HIGH_ALCHEMY", "Y", "", ""};
            case "00098" -> new String[]{"DEFAULT", "", "MELEE", "BOSSES", "", "", "HIGH_ALCHEMY", "Y", "", ""};
            case "00099" -> new String[]{"DEFAULT", "", "MELEE", "MAMMOTH", "", "", "HIGH_ALCHEMY", "Y", "", ""};
            case "00100" -> new String[]{"DEFAULT", "", "MELEE", "ROGUE", "", "", "HIGH_ALCHEMY", "Y", "", ""};
            case "00101" -> new String[]{"DEFAULT", "", "MELEE", "ENT", "", "", "HIGH_ALCHEMY", "Y", "", ""};
            case "00102" -> new String[]{"DEFAULT", "", "MELEE", "BANDIT", "", "", "HIGH_ALCHEMY", "Y", "", ""};
            case "00103" -> new String[]{"DEFAULT", "", "MELEE", "DARK_WARRIOR", "", "", "HIGH_ALCHEMY", "Y", "", ""};
            case "00104" -> new String[]{"DEFAULT", "", "MELEE", "LAVA_DRAGON", "", "", "HIGH_ALCHEMY", "Y", "", ""};
            case "00105" -> new String[]{"DEFAULT", "", "MELEE", "TZKAL_ZUK", "", "", "HIGH_ALCHEMY", "Y", "", ""};
            case "00106" ->
                    new String[]{"VARROCK", "FOSSIL_ISLAND", "MELEE", "FOSSIL_ISLAND_WYVERN", "ELEMENTAL_SHIELD", "", "HIGH_ALCHEMY", "N", "3599, 10252, 0", "3273, 3428, 0", "3286, 3439, 0", "3287, 3460, 0", "3287, 3462, 0", "3293, 3462, 0", "3300, 3462, 0", "3307, 3462, 0", "GATE_VARROCK_EAST", "BARGE_GUARD", "TRAPDOOR_FOSSIL_ISLAND", "STAIRS_FOSSIL_ISLAND_WYVERNS"};
            case "00108" ->
                    new String[]{"VARROCK", "LITHKREN_VAULT", "DRAGON", "ADAMANT_DRAGON", "ANTI_FIRE", "", "HIGH_ALCHEMY", "Y", "BARRIER_ADAMANT", "3273, 3428, 0", "3286, 3439, 0", "3287, 3460, 0", "3287, 3462, 0", "3293, 3462, 0", "3300, 3462, 0", "3307, 3462, 0", "GATE_VARROCK_EAST", "BARGE_GUARD", "3663, 3849, 0", "JARDRIC", "3581, 3988, 0", "3572, 3997, 0", "3561, 4003, 0", "LITHKREN_STAIRS_1", "LITHKREN_TRAPDOOR", "LITHKREN_STAIRS_2", "3549, 10458, 0", "3549, 10468, 0", "LITHKREN_VAULT_STAIRS", "3549, 10481, 0", "LITHKREN_VAULT_DOORS", "1565, 5072, 0", "BARRIER_ADAMANT"};
            case "00109" ->
                    new String[]{"VARROCK", "LITHKREN_VAULT", "DRAGON", "RUNE_DRAGON", "ANTI_FIRE", "", "HIGH_ALCHEMY", "Y", "BARRIER_RUNE", "3273, 3428, 0", "3286, 3439, 0", "3287, 3460, 0", "3287, 3462, 0", "3293, 3462, 0", "3300, 3462, 0", "3307, 3462, 0", "GATE_VARROCK_EAST", "BARGE_GUARD", "3663, 3849, 0", "JARDRIC", "3581, 3988, 0", "3572, 3997, 0", "3561, 4003, 0", "LITHKREN_STAIRS_1", "LITHKREN_TRAPDOOR", "LITHKREN_STAIRS_2", "3549, 10458, 0", "3549, 10468, 0", "LITHKREN_VAULT_STAIRS", "3549, 10481, 0", "LITHKREN_VAULT_DOORS", "1584, 5076, 0", "BARRIER_RUNE"};
            case "00110" -> new String[]{"DEFAULT", "", "MELEE", "CHAOS_DRUID", "", "", "HIGH_ALCHEMY", "Y", "", ""};
            case "00111" ->
                    new String[]{"FAIRY_MOUNT_KARUULM", "KARUULM_SLAYER_DUNGEON", "MELEE", "WYRM", "BOOTS_OF_STONE", "", "HIGH_ALCHEMY", "N", "1287, 10196, 0", "1317, 3762, 0", "MOUNT_KARUULM_ROCKS_1", "MOUNT_KARUULM_ROCKS_2", "ELEVATOR_KARUULM", "ROCK_KARUULM_BOTTOM_WEST"};
            case "00112" ->
                    new String[]{"FAIRY_MOUNT_KARUULM", "KARUULM_SLAYER_DUNGEON", "DRAGON", "DRAKE", "BOOTS_OF_STONE", "", "HIGH_ALCHEMY", "N", "1348, 10239, 1", "1317, 3762, 0", "MOUNT_KARUULM_ROCKS_1", "MOUNT_KARUULM_ROCKS_2", "ELEVATOR_KARUULM", "ROCK_KARUULM_BOTTOM_EAST", "1329, 10205, 0", "STEPS_KARUULM_BOTTOM", "TUNNEL_KARUULM_MIDDLE"};
            case "00113", "03113" -> checkHydra(bot);
            case "00114" -> new String[]{"DEFAULT", "", "MELEE", "TEMPLE_SPIDER", "", "", "HIGH_ALCHEMY", "Y", "", ""};
            case "00115" -> new String[]{"DEFAULT", "", "MELEE", "UNDEAD_DRUID", "", "", "HIGH_ALCHEMY", "Y", "", ""};
            case "00116" ->
                    new String[]{"FAIRY_MOUNT_KARUULM", "KARUULM_SLAYER_DUNGEON", "MELEE", "SULPHUR_LIZARD", "BOOTS_OF_STONE", "", "HIGH_ALCHEMY", "N", "1331, 10194, 1", "1317, 3762, 0", "MOUNT_KARUULM_ROCKS_1", "MOUNT_KARUULM_ROCKS_2", "ELEVATOR_KARUULM", "ROCK_KARUULM_BOTTOM_EAST", "1329, 10205, 0", "STEPS_KARUULM_BOTTOM"};
            case "00117" -> new String[]{"DEFAULT", "", "MELEE", "BRUTAL_BLACK_DRAGON", "", "", "HIGH_ALCHEMY", "Y", "", ""};
            case "00118" -> new String[]{"DEFAULT", "", "MELEE", "SAND_CRAB", "", "", "HIGH_ALCHEMY", "Y", "", ""};
            case "00119" -> new String[]{"DEFAULT", "", "MELEE", "BLACK_KNIGHT", "", "", "HIGH_ALCHEMY", "Y", "", ""};
            case "00120" -> new String[]{"DEFAULT", "", "MELEE", "PIRATE", "", "", "HIGH_ALCHEMY", "Y", "", ""};
            case "00121" -> new String[]{"DEFAULT", "", "MELEE", "SOURHOG", "", "", "HIGH_ALCHEMY", "Y", "", ""};
            case "00122" -> new String[]{"DEFAULT", "", "MELEE", "WARPED_CREATURE", "", "", "HIGH_ALCHEMY", "Y", "", ""};
            case "00123" -> new String[]{"DEFAULT", "", "MELEE", "LESSER_NAGUA", "", "", "HIGH_ALCHEMY", "Y", "", ""};
            case "01016" ->
                    new String[]{"KOUREND_CASTLE", "CATACOMBS_OF_KOUREND", "MELEE", "FIRE_GIANT", "", "", "HIGH_ALCHEMY", "N", "1627, 10042, 0", "KOUREND_STATUE", "1663, 10024, 0", "1650, 10023, 0", "1635, 10018, 0", "1627, 10035, 0"};
            case "01025" ->
                    new String[]{"KOUREND_CASTLE", "CATACOMBS_OF_KOUREND", "DRAGON", "BLUE_DRAGON", "ANTI_FIRE", "", "HIGH_ALCHEMY", "N", "1627, 10087, 0", "KOUREND_STATUE", "1641, 10047, 0", "1645, 10064, 0", "1641, 10075, 0"};
            //                           |TELEPORT                      |LOCATION                       |STYLE                  |MONSTER                |ITEMS                              |CANNON             |SPELL          |SKIP   |DESTINATION        |OBSTACLES  ->
            case "01026" ->
                    new String[]{"KOUREND_CASTLE", "CATACOMBS_OF_KOUREND", "DRAGON", "RED_DRAGON", "ANTI_FIRE", "", "HIGH_ALCHEMY", "N", "1619, 10080, 0", "KOUREND_STATUE", "1641, 10047, 0", "1645, 10064, 0", "1641, 10075, 0", "1627, 10087, 0"};
            case "01027" ->
                    new String[]{"KOUREND_CASTLE", "CATACOMBS_OF_KOUREND", "DRAGON", "BLACK_DRAGON", "ANTI_FIRE", "", "HIGH_ALCHEMY", "N", "1617, 10103, 0", "KOUREND_STATUE", "1641, 10047, 0", "1645, 10064, 0", "1641, 10075, 0", "1627, 10087, 0", "1619, 10080, 0", "1613, 10087, 0"};
            case "01029" ->
                    new String[]{"KOUREND_CASTLE", "CATACOMBS_OF_KOUREND", "MELEE", "GREATER_DEMON", "", "", "HIGH_ALCHEMY", "N", "1702, 10100, 0", "KOUREND_STATUE", "1664, 10071, 0", "1679, 10075, 0", "1693, 10081, 0", "1691, 10098, 0"};
            case "01030" ->
                    new String[]{"KOUREND_CASTLE", "CATACOMBS_OF_KOUREND", "MELEE", "BLACK_DEMON", "", "", "HIGH_ALCHEMY", "N", "1725, 10095, 0", "KOUREND_STATUE", "1664, 10071, 0", "1679, 10075, 0", "1693, 10081, 0", "1691, 10098, 0", "1711, 10099, 0"};
            case "01031" ->
                    new String[]{"KOUREND_CASTLE", "CATACOMBS_OF_KOUREND", "MELEE", "HELLHOUND", "", "", "HIGH_ALCHEMY", "N", "1641, 10057, 0", "KOUREND_STATUE", "1641, 10047, 0"};
            case "01035" ->
                    new String[]{"KOUREND_CASTLE", "CATACOMBS_OF_KOUREND", "MELEE", "DAGANNOTH", "", "", "HIGH_ALCHEMY", "N", "1684, 10000, 0", "KOUREND_STATUE", "1687, 10047, 0", "1688, 10034, 0", "1691, 10016, 0"};
            case "01041" ->
                    new String[]{"KOUREND_CASTLE", "CATACOMBS_OF_KOUREND", "MELEE", "ABERRANT_SPECTRE", getSlayerItem(bot, "NOSE_PEG"), "", "HIGH_ALCHEMY", "N", "1608, 10004, 0", "KOUREND_STATUE", "1687, 10047, 0", "1688, 10034, 0", "1691, 10016, 0", "1688, 9998, 0", "1668, 9997, 0", "1626, 9994, 0", "1616, 9997, 0", "1608, 10004, 0"};
            case "01042" ->
                    new String[]{"KOUREND_CASTLE", "CATACOMBS_OF_KOUREND", bStyle(bot), "ABYSSAL_DEMON", "", "", bSpell(bot), "N", "1684, 10062, 0", "KOUREND_STATUE", "1687, 10047, 0"};
            case "01048" ->
                    new String[]{"KOUREND_CASTLE", "CATACOMBS_OF_KOUREND", "MELEE", "BLOODVELD", "", "", "HIGH_ALCHEMY", "N", "1690, 10027, 0", "KOUREND_STATUE", "1687, 10047, 0", "1688, 10034, 0"};
            case "01049" ->
                    new String[]{"KOUREND_CASTLE", "CATACOMBS_OF_KOUREND", bStyle(bot), "DUST_DEVIL", getSlayerItem(bot, "FACE_MASK"), "", bSpell(bot), "N", "1705, 10035, 0", "KOUREND_STATUE", "1687, 10047, 0", "1688, 10034, 0", "1702, 10035, 0"};
            //                           |TELEPORT                      |LOCATION                       |STYLE                  |MONSTER                |ITEMS                              |CANNON             |SPELL          |SKIP   |DESTINATION        |OBSTACLES  ->
            case "01050" ->
                    new String[]{"KOUREND_CASTLE", "CATACOMBS_OF_KOUREND", bStyle(bot), "JELLY", "", "", bSpell(bot), "N", "1692, 10011, 0", "KOUREND_STATUE", "1687, 10047, 0", "1688, 10034, 0", "1691, 10016, 0"};
            case "01052" ->
                    new String[]{"KOUREND_CASTLE", "CATACOMBS_OF_KOUREND", bStyle(bot), "NECHRYAEL", "", "", bSpell(bot), "N", "1710, 10081, 0", "KOUREND_STATUE", "1664, 10071, 0", "1679, 10075, 0", "1693, 10081, 0"};
            case "01058" ->
                    new String[]{"KOUREND_CASTLE", "CATACOMBS_OF_KOUREND", "DRAGON", "BRONZE_DRAGON", "ANTI_FIRE", "", "HIGH_ALCHEMY", "N", "1656, 10096, 0", "KOUREND_STATUE", "1664, 10063, 0", "1663, 10075, 0", "1656, 10088, 0"};
            case "01059" ->
                    new String[]{"KOUREND_CASTLE", "CATACOMBS_OF_KOUREND", "DRAGON", "IRON_DRAGON", "ANTI_FIRE", "", "HIGH_ALCHEMY", "N", "1661, 10081, 0", "KOUREND_STATUE", "1664, 10063, 0", "1663, 10075, 0"};
            case "01060" ->
                    new String[]{"KOUREND_CASTLE", "CATACOMBS_OF_KOUREND", "DRAGON", "STEEL_DRAGON", "ANTI_FIRE", "", "HIGH_ALCHEMY", "N", "1607, 10046, 0", "KOUREND_STATUE", "1687, 10047, 0", "1688, 10034, 0", "1691, 10016, 0", "1688, 9998, 0", "1668, 9997, 0", "1623, 9994, 0", "1619, 10015, 0", "1607, 10027, 0"};
            case "01079" ->
                    new String[]{"KOUREND_CASTLE", "CATACOMBS_OF_KOUREND", bStyle(bot), "ANKOU", "", "", bSpell(bot), "N", "1640, 9994, 0", "KOUREND_STATUE", "1687, 10047, 0", "1688, 10034, 0", "1691, 10016, 0", "1688, 9998, 0", "1668, 9997, 0"};
            case "02016" ->
                    new String[]{slayerRing1(bot), "STRONGHOLD_CAVE", "MELEE", "FIRE_GIANT", "", "", "HIGH_ALCHEMY", "N", "2412, 9776, 0", "CAVE_GNOME_STRONGHOLD"};
            case "02031" ->
                    new String[]{slayerRing1(bot), "STRONGHOLD_CAVE", "MELEE", "HELLHOUND", "", "", "HIGH_ALCHEMY", "N", "2431, 9776, 0", "CAVE_GNOME_STRONGHOLD"};
            case "02041" ->
                    new String[]{slayerRing1(bot), "STRONGHOLD_CAVE", "MELEE", "ABERRANT_SPECTRE", getSlayerItem(bot, "NOSE_PEG"), "", "HIGH_ALCHEMY", "N", "2471, 9798, 0", "CAVE_GNOME_STRONGHOLD", "2475, 9806, 0"};
            case "02048" ->
                    new String[]{slayerRing1(bot), "STRONGHOLD_CAVE", "MELEE", "BLOODVELD", "", "", "HIGH_ALCHEMY", "N", "2472, 9832, 0", "CAVE_GNOME_STRONGHOLD"};
            //                          |TELEPORT                       |LOCATION                       |STYLE                  |MONSTER                |ITEMS                              |CANNON             |SPELL          |SKIP   |DESTINATION        |OBSTACLES  ->
            case "02079" ->
                    new String[]{slayerRing1(bot), "STRONGHOLD_CAVE", "MELEE", "ANKOU", "", "", "HIGH_ALCHEMY", "N", "2480, 9800, 0", "CAVE_GNOME_STRONGHOLD"};
            case "03016" ->
                    new String[]{"FAIRY_MOUNT_KARUULM", "KARUULM_SLAYER_DUNGEON", "MELEE", "FIRE_GIANT", "BOOTS_OF_STONE", "", "HIGH_ALCHEMY", "N", "1293, 10208, 2", "1317, 3762, 0", "MOUNT_KARUULM_ROCKS_1", "MOUNT_KARUULM_ROCKS_2", "ELEVATOR_KARUULM", "ROCK_KARUULM_BOTTOM_EAST", "1329, 10205, 0", "STEPS_KARUULM_BOTTOM", "STEPS_KARUULM_MID"};
            case "03029" ->
                    new String[]{"FAIRY_MOUNT_KARUULM", "KARUULM_SLAYER_DUNGEON", "MELEE", "GREATER_DEMON", "BOOTS_OF_STONE", "", "HIGH_ALCHEMY", "N", "1293, 10206, 1", "1317, 3762, 0", "MOUNT_KARUULM_ROCKS_1", "MOUNT_KARUULM_ROCKS_2", "ELEVATOR_KARUULM", "ROCK_KARUULM_BOTTOM_EAST", "1329, 10205, 0", "STEPS_KARUULM_BOTTOM"};
            case "03031" ->
                    new String[]{"FAIRY_MOUNT_KARUULM", "KARUULM_SLAYER_DUNGEON", "MELEE", "HELLHOUND", "BOOTS_OF_STONE", "", "HIGH_ALCHEMY", "N", "1330, 10207, 2", "1317, 3762, 0", "MOUNT_KARUULM_ROCKS_1", "MOUNT_KARUULM_ROCKS_2", "ELEVATOR_KARUULM", "ROCK_KARUULM_BOTTOM_EAST", "1329, 10205, 0", "STEPS_KARUULM_BOTTOM", "STEPS_KARUULM_MID"};
            case "03111" ->
                    new String[]{"FAIRY_MOUNT_KARUULM", "KARUULM_SLAYER_DUNGEON", "MELEE", "WYRM", "BOOTS_OF_STONE", "", "HIGH_ALCHEMY", "N", "1287, 10196, 0", "1317, 3762, 0", "MOUNT_KARUULM_ROCKS_1", "MOUNT_KARUULM_ROCKS_2", "ELEVATOR_KARUULM", "ROCK_KARUULM_BOTTOM_WEST"};
            case "03112" ->
                    new String[]{"FAIRY_MOUNT_KARUULM", "KARUULM_SLAYER_DUNGEON", "DRAGON", "DRAKE", "BOOTS_OF_STONE", "", "HIGH_ALCHEMY", "N", "1348, 10239, 1", "1317, 3762, 0", "MOUNT_KARUULM_ROCKS_1", "MOUNT_KARUULM_ROCKS_2", "ELEVATOR_KARUULM", "ROCK_KARUULM_BOTTOM_EAST", "1329, 10205, 0", "STEPS_KARUULM_BOTTOM", "TUNNEL_KARUULM_MIDDLE"};
            case "03116" ->
                    new String[]{"FAIRY_MOUNT_KARUULM", "KARUULM_SLAYER_DUNGEON", "MELEE", "SULPHUR_LIZARD", "BOOTS_OF_STONE", "", "HIGH_ALCHEMY", "N", "1331, 10194, 1", "1317, 3762, 0", "MOUNT_KARUULM_ROCKS_1", "MOUNT_KARUULM_ROCKS_2", "ELEVATOR_KARUULM", "ROCK_KARUULM_BOTTOM_EAST", "1329, 10205, 0", "STEPS_KARUULM_BOTTOM"};
            case "04029" ->
                    new String[]{"FAIRY_CHASM_OF_FIRE", "CHASM_OF_FIRE", "MELEE", "GREATER_DEMON", "", "1435, 10086, 2", "HIGH_ALCHEMY", "N", "1435, 10086, 2", "ROPE_CHASM_OF_FIRE", "LIFT_CHASM_OF_FIRE"};
            case "04030" ->
                    new String[]{"FAIRY_CHASM_OF_FIRE", "CHASM_OF_FIRE", "MELEE", "BLACK_DEMON", "", "1421, 10089, 1", "HIGH_ALCHEMY", "N", "1421, 10089, 1", "ROPE_CHASM_OF_FIRE", "LIFT_CHASM_OF_FIRE", "LIFT_CHASM_OF_FIRE_2"};
            case "05016" ->
                    new String[]{"ARDOUGNE", "BRIMHAVEN_DUNGEON", "MELEE", "FIRE_GIANT", "", "", "HIGH_ALCHEMY", "N", "2671, 9480, 0", "CAPTAIN_BARNABY", "PLANK_BRIMHAVEN_SHIP", "ENTRANCE_BRIMHAVEN_DUNGEON", "ROOTS_BRIMHAVEN_DUNGEON", "STEPPING_STONE_BRIMHAVEN_DUNGEON"};
            case "05026" ->
                    new String[]{"DEFAULT", "BRIMHAVEN_DUNGEON", "MELEE", "RED_DRAGON", "", "", "HIGH_ALCHEMY", "Y", "", ""};
            case "05058" ->
                    new String[]{"ARDOUGNE", "BRIMHAVEN_DUNGEON", "DRAGON", "BRONZE_DRAGON", "ANTI_FIRE", "", "HIGH_ALCHEMY", "N", "2647, 9450, 0", "CAPTAIN_BARNABY", "PLANK_BRIMHAVEN_SHIP", "ENTRANCE_BRIMHAVEN_DUNGEON", "ROOTS_BRIMHAVEN_DUNGEON", "STEPPING_STONE_BRIMHAVEN_DUNGEON", "ROOTS_BRIMHAVEN_DUNGEON_2", "ROOTS_BRIMHAVEN_DUNGEON_3", "2709, 9471, 0", "2705, 9456, 0", "2705, 9444, 0", "CREVICE_BRIMHAVEN_METAL_DRAGONS", "2672, 9428, 0", "2660, 9434, 0", "2652, 9435, 0", "2646, 9437, 0"};
            case "05059" ->
                    new String[]{"ARDOUGNE", "BRIMHAVEN_DUNGEON", "DRAGON", "IRON_DRAGON", "ANTI_FIRE", "", "HIGH_ALCHEMY", "N", "2674, 9437, 0", "CAPTAIN_BARNABY", "PLANK_BRIMHAVEN_SHIP", "ENTRANCE_BRIMHAVEN_DUNGEON", "ROOTS_BRIMHAVEN_DUNGEON", "STEPPING_STONE_BRIMHAVEN_DUNGEON", "ROOTS_BRIMHAVEN_DUNGEON_2", "ROOTS_BRIMHAVEN_DUNGEON_3", "2709, 9471, 0", "2705, 9456, 0", "2705, 9444, 0", "CREVICE_BRIMHAVEN_METAL_DRAGONS"};
            case "05060" ->
                    new String[]{"ARDOUGNE", "BRIMHAVEN_DUNGEON", "DRAGON", "STEEL_DRAGON", "ANTI_FIRE", "", "HIGH_ALCHEMY", "N", "2660, 9434, 0", "CAPTAIN_BARNABY", "PLANK_BRIMHAVEN_SHIP", "ENTRANCE_BRIMHAVEN_DUNGEON", "ROOTS_BRIMHAVEN_DUNGEON", "STEPPING_STONE_BRIMHAVEN_DUNGEON", "ROOTS_BRIMHAVEN_DUNGEON_2", "ROOTS_BRIMHAVEN_DUNGEON_3", "2709, 9471, 0", "2705, 9456, 0", "2705, 9444, 0", "CREVICE_BRIMHAVEN_METAL_DRAGONS", "2672, 9428, 0"};
            //                          |TELEPORT                       |LOCATION                       |STYLE                  |MONSTER                |ITEMS                              |CANNON             |SPELL          |SKIP   |DESTINATION        |OBSTACLES  ->
            case "05029" ->
                    new String[]{"ARDOUGNE", "BRIMHAVEN_DUNGEON", "MELEE", "GREATER_DEMON", "", "", "HIGH_ALCHEMY", "N", "2628, 9515, 2", "CAPTAIN_BARNABY", "PLANK_BRIMHAVEN_SHIP", "ENTRANCE_BRIMHAVEN_DUNGEON", "ROOTS_BRIMHAVEN_DUNGEON", "STEPPING_STONE_BRIMHAVEN_DUNGEON", "STAIRS_BRIMHAVEN_DUNGEON"};
            case "05030" ->
                    new String[]{"ARDOUGNE", "BRIMHAVEN_DUNGEON", "MELEE", "BLACK_DEMON", "", "", "HIGH_ALCHEMY", "N", "2692, 9482, 2", "CAPTAIN_BARNABY", "PLANK_BRIMHAVEN_SHIP", "ENTRANCE_BRIMHAVEN_DUNGEON", "ROOTS_BRIMHAVEN_DUNGEON", "STEPPING_STONE_BRIMHAVEN_DUNGEON", "ROOTS_BRIMHAVEN_DUNGEON_2", "ROOTS_BRIMHAVEN_DUNGEON_3"};
            case "06025" -> check_taverley_blue_dragon_shortcuts();
            case "06027" ->
                    new String[]{"FALADOR", "TAVERLEY_DUNGEON", "DRAGON", "BLACK_DRAGON", "ANTI_FIRE", "", "HIGH_ALCHEMY", "N", "2813, 9815, 1", "WALL_FALADOR", "LADDER_TAVERLEY", "STEPS_TAVERLY_BLACK"};
            case "06030" -> check_taverley_black_demon_shortcuts();
            case "06031" -> (Skill.SLAYER.getBaseLevel() >= 91 && bot.getConfig().CERBERUS) ?
                    checkCerberusShortcuts(bot) :
                    checkTaverleyHellhoundsShortcuts();
            case "07031" ->
                    new String[]{"ARDOUGNE", "WITCHAVEN_DUNGEON", "MELEE", "HELLHOUND", "", "", "HIGH_ALCHEMY", "Y", "", ""};
            case "08016" ->
                    new String[]{"JEWEL_BARBARIAN_OUTPOST", "WATERFALL_DUNGEON", "MELEE", "FIRE_GIANT", "", "", "HIGH_ALCHEMY", "Y", "", ""};
            case "09041" -> bot.getConfig().SLAYER_RING ?
                    new String[]{"ETERNAL_SLAYER_TOWER", "SLAYER_TOWER", "MELEE", "ABERRANT_SPECTRE", getSlayerItem(bot, "NOSE_PEG"), "", "HIGH_ALCHEMY", "N", "3420, 3547, 1", "CHAIN_SLAYER_TOWER_GROUND", "STEPS_SLAYER_TOWER_MID"} :
                    new String[]{"FAIRY_CANIFIS", "SLAYER_TOWER", "MELEE", "ABERRANT_SPECTRE", getSlayerItem(bot, "NOSE_PEG"), "", "HIGH_ALCHEMY", "N", "3420, 3547, 1", "3446, 3491, 0", "3444, 3495, 0", "3443, 3502, 0", "3436, 3512, 0", "3431, 3520, 0", "DOOR_SLAYER_TOWER_GROUND", "CHAIN_SLAYER_TOWER_GROUND", "STEPS_SLAYER_TOWER_MID"};
            case "09042" -> bot.getConfig().SLAYER_RING ?
                    new String[]{"ETERNAL_SLAYER_TOWER", "SLAYER_TOWER", "MELEE", "ABYSSAL_DEMON", "", "", "HIGH_ALCHEMY", "N", "3437, 9957, 3", "LADDER_SLAYER_TOWER_GROUND"} :
                    new String[]{"FAIRY_CANIFIS", "SLAYER_TOWER", "MELEE", "ABYSSAL_DEMON", "", "", "HIGH_ALCHEMY", "N", "3437, 9957, 3", "3446, 3491, 0", "3444, 3495, 0", "3443, 3502, 0", "3436, 3512, 0", "3431, 3520, 0", "DOOR_SLAYER_TOWER_GROUND", "LADDER_SLAYER_TOWER_GROUND"};
            case "09048" -> bot.getConfig().SLAYER_RING ?
                    new String[]{"ETERNAL_SLAYER_TOWER", "SLAYER_TOWER", "MELEE", "BLOODVELD", "", "", "HIGH_ALCHEMY", "N", "3422, 9945, 3", "LADDER_SLAYER_TOWER_GROUND"} :
                    new String[]{"FAIRY_CANIFIS", "SLAYER_TOWER", "MELEE", "BLOODVELD", "", "", "HIGH_ALCHEMY", "N", "3422, 9945, 3", "3446, 3491, 0", "3444, 3495, 0", "3443, 3502, 0", "3436, 3512, 0", "3431, 3520, 0", "DOOR_SLAYER_TOWER_GROUND", "LADDER_SLAYER_TOWER_GROUND"};
            //                          |TELEPORT                       |LOCATION                       |STYLE                  |MONSTER                |ITEMS                              |CANNON             |SPELL          |SKIP   |DESTINATION        |OBSTACLES ->
            case "09052" -> bot.getConfig().SLAYER_RING ?
                    new String[]{"ETERNAL_SLAYER_TOWER", "SLAYER_TOWER", "MELEE", "NECHRYAEL", "", "", "HIGH_ALCHEMY", "N", "3416, 9947, 3", "LADDER_SLAYER_TOWER_GROUND"} :
                    new String[]{"FAIRY_CANIFIS", "SLAYER_TOWER", "MELEE", "NECHRYAEL", "", "", "HIGH_ALCHEMY", "N", "3416, 9947, 3", "3446, 3491, 0", "3444, 3495, 0", "3443, 3502, 0", "3436, 3512, 0", "3431, 3520, 0", "DOOR_SLAYER_TOWER_GROUND", "LADDER_SLAYER_TOWER_GROUND"};
            case "10048" ->
                    new String[]{"KOUREND_CASTLE", "GOD_WARS_DUNGEON", "MELEE", "BLOODVELD", "", "", "HIGH_ALCHEMY", "Y", "", ""};
            case "10094" ->
                    new String[]{"DEFAULT", "GOD_WARS_DUNGEON", "RANGE", "AVIANSIE", "", "", "HIGH_ALCHEMY", "Y", "", ""};
            case "11053" -> checkKalphiteQueen(bot);
            case "12053" ->
                    new String[]{"FAIRY_KALPHITE_CAVE", "KALPHITE_CAVE", "KALPHITE", "KALPHITE", "ANTI_POISON", "3307, 9528, 0", "HIGH_ALCHEMY", "N", "3307, 9528, 0", "CAVE_KALPHITE_CAVE"};
            case "13088" ->
                    new String[]{"FAIRY_PISCATORIS_HUNTER_AREA", "KRAKEN_COVE", "MELEE", "WATERFIEND", "", "", "HIGH_ALCHEMY", "Y", "", ""};
            case "14035" ->
                    new String[]{"FAIRY_ISLANDS_LIGHTHOUSE", "IN_THE_LIGHTHOUSE", "MELEE", "DAGANNOTH", "", "2524, 10020, 0", "HIGH_ALCHEMY", "N", "2524, 10020, 0", "DOOR_LIGHTHOUSE", "LADDER_LIGHTHOUSE", "WALL_LIGHTHOUSE", "LADDER_LIGHTHOUSE_2"};
            case "15035" -> bot.getConfig().DAGANNOTH_KINGS ?
                    new String[]{"WATERBIRTH_ISLAND", "WATERBIRTH_ISLAND", "DAGANNOTH_SUPREME", "DAGANNOTH_KINGS", "", "", thralls(bot), "N", "", "CAVE_WATERBIRTH", "2490, 10164, 0", "rock event", "WALK TO 2490, 10162, 0 event", "DOOR_WATERBIRTH_CAVE", "Take rock", "2545, 10146, 0", "thrownaxe event", "DOOR_SUPPORT_WATERBIRTH", "LADDER_WATERBIRTH_1", "LADDER_WATERBIRTH_2", "LADDER_WATERBIRTH_3", "LADDER_WATERBIRTH_4", "LADDER_WATERBIRTH_5", "LADDER_WATERBIRTH_6", "LADDER_WATERBIRTH_7", "LADDER_WATERBIRTH_8", "LADDER_WATERBIRTH_9", "LADDER_WATERBIRTH_10", "LADDER_WATERBIRTH_11", "LADDER_WATERBIRTH_12", "LADDER_DAGANNOTH_KINGS"} :
                    new String[]{"WATERBIRTH_ISLAND", "WATERBIRTH_ISLAND", "MELEE", "DAGANNOTH", "", "", "HIGH_ALCHEMY", "Y", "", ""};
            case "16090" -> new String[]{"DEFAULT", "", "MELEE", "LIZARDMAN", "", "", "HIGH_ALCHEMY", "Y", "", ""};
            case "17090" -> new String[]{"DEFAULT", "", "MELEE", "LIZARDMAN", "", "", "HIGH_ALCHEMY", "Y", "", ""};
            case "18090" -> new String[]{"DEFAULT", "", "MELEE", "LIZARDMAN", "", "", "HIGH_ALCHEMY", "Y", "", ""};
            case "20095" ->
                    new String[]{"FAIRY_NARDAH", "SMOKE_DUNGEON", "MELEE", "DUST_DEVIL", getSlayerItem(bot, "FACE_MASK"), "", "HIGH_ALCHEMY", "Y", "", ""};
            case "21018" ->
                    new String[]{"JEWEL_BURTHORPE", "DEATH_PLATEAU", "MELEE", "TROLL", "", "", "HIGH_ALCHEMY", "Y", "", ""};
            case "22018" ->
                    new String[]{"JEWEL_BURTHORPE", "TROLL_STRONGHOLD", "MELEE", "TROLL", "CLIMBING_BOOTS", "", "HIGH_ALCHEMY", "Y", "", ""};
            //                          |TELEPORT                       |LOCATION                       |STYLE                  |MONSTER                |ITEMS                              |CANNON             |SPELL          |SKIP   |DESTINATION        |OBSTACLES  ->
            case "23018" ->
                    new String[]{"FAIRY_POLAR_HUNTER_AREA", "KELDAGRIM", "MELEE", "TROLL", "", "", "HIGH_ALCHEMY", "N", "2775, 10155, 0", "TUNNEL_KELDAGRIM"};
            case "24018" ->
                    new String[]{"FAIRY_MOUNT_QUIDAMORTEM", "SOUTH_OF_MOUNT_QUIDAMORTEM", "MELEE", "TROLL", "", "", "HIGH_ALCHEMY", "N", "1217, 3492, 0", "1217, 3492, 0"};
            case "26043" -> new String[]{"DEFAULT", "", "MELEE", "BASILISK", "", "", "HIGH_ALCHEMY", "Y", "", ""};
            case "26050" -> bot.getConfig().SLAYER_RING ?
                    new String[]{"ETERNAL_SLAYER_DUNGEON", "SLAYER_CAVE", "MELEE", "JELLY", "", "", "HIGH_ALCHEMY", "N", "2705, 10026, 0", "2781, 9999, 0", "2786, 10018, 0", "2785, 10035, 0", "2768, 10033, 0", "2762, 10036, 0", "2762, 10021, 0", "2760, 9999, 0", "2745, 9999, 0", "2744, 10017, 0", "2730, 10022, 0", "2720, 10028, 0"} :
                    new String[]{"FAIRY_SLAYER_CAVE", "SLAYER_CAVE", "MELEE", "JELLY", "", "", "HIGH_ALCHEMY", "N", "2705, 10026, 0", "CAVE_SLAYER_CAVE", "2781, 9999, 0", "2786, 10018, 0", "2785, 10035, 0", "2768, 10033, 0", "2762, 10036, 0", "2762, 10021, 0", "2760, 9999, 0", "2745, 9999, 0", "2744, 10017, 0", "2730, 10022, 0", "2720, 10028, 0"};
            case "27025" ->
                    new String[]{"TREE_FELDIP_HILLS", "MYTHS_GUILD_DUNGEON", "DRAGON", "BLUE_DRAGON", "ANTI_FIRE", "", "HIGH_ALCHEMY", "N", "1927, 8997, 1", "MAGICAL_BARRIER_MYTHS", "STATUE_MYTHS", "1923, 9009, 1"};
            case "27026" ->
                    new String[]{"TREE_FELDIP_HILLS", "MYTHS_GUILD_DUNGEON", "DRAGON", "RED_DRAGON", "ANTI_FIRE", "", "HIGH_ALCHEMY", "N", "1923, 9009, 1", "MAGICAL_BARRIER_MYTHS", "STATUE_MYTHS"};
            case "27027" ->
                    new String[]{"TREE_FELDIP_HILLS", "MYTHS_GUILD_DUNGEON", "DRAGON", "BLACK_DRAGON", "ANTI_FIRE", "", "HIGH_ALCHEMY", "N", "1944, 8974, 1", "MAGICAL_BARRIER_MYTHS", "STATUE_MYTHS", "1923, 9009, 1", "1927, 8997, 1", "1931, 8979, 1", "1938, 8972, 1"};
            case "28066" ->
                    new String[]{"ARDOUGNE", "MOURNER_TUNNELS", "MELEE", "DARK_BEAST", "", "", "HIGH_ALCHEMY", "N", "2028, 4651, 0", "2559, 3299, 0", "WEST_ARDOUGNE_DOORS", "2551, 3320, 0", "DOOR_MOURNER_1", "DOOR_MOURNER_2", "TRAPDOOR_MOURNER", "2043, 4638, 0", "DOOR_MOURNER_3", "2024, 4641, 0", "2028, 4649, 0"};
            case "29108" ->
                    new String[]{"VARROCK", "LITHKREN_VAULT", "DRAGON", "ADAMANT_DRAGON", "ANTI_FIRE", "", "HIGH_ALCHEMY", "Y", "BARRIER_ADAMANT", "3273, 3428, 0", "3286, 3439, 0", "3287, 3460, 0", "3287, 3462, 0", "3293, 3462, 0", "3300, 3462, 0", "3307, 3462, 0", "GATE_VARROCK_EAST", "BARGE_GUARD", "3663, 3849, 0", "JARDRIC", "3581, 3988, 0", "3572, 3997, 0", "3561, 4003, 0", "LITHKREN_STAIRS_1", "LITHKREN_TRAPDOOR", "LITHKREN_STAIRS_2", "3549, 10458, 0", "3549, 10468, 0", "LITHKREN_VAULT_STAIRS", "LITHKREN_VAULT_DOORS", "1568, 5067, 0", "1565, 5072, 0", "BARRIER_ADAMANT"};
            case "29109" ->
                    new String[]{"VARROCK", "LITHKREN_VAULT", "DRAGON", "RUNE_DRAGON", "ANTI_FIRE", "", "HIGH_ALCHEMY", "Y", "BARRIER_RUNE", "3273, 3428, 0", "3286, 3439, 0", "3287, 3460, 0", "3287, 3462, 0", "3293, 3462, 0", "3300, 3462, 0", "3307, 3462, 0", "GATE_VARROCK_EAST", "BARGE_GUARD", "3663, 3849, 0", "JARDRIC", "3581, 3988, 0", "3572, 3997, 0", "3561, 4003, 0", "LITHKREN_STAIRS_1", "LITHKREN_TRAPDOOR", "LITHKREN_STAIRS_2", "3549, 10458, 0", "3549, 10468, 0", "LITHKREN_VAULT_STAIRS", "LITHKREN_VAULT_DOORS", "1568, 5067, 0", "1584, 5076, 0", "BARRIER_RUNE"};
            case "30088" ->
                    new String[]{"JEWEL_BARBARIAN_OUTPOST", "ANCIENT_CAVERN", "MELEE", "WATERFIEND", "", "", "HIGH_ALCHEMY", "Y", "", ""};
            case "30093" ->
                    new String[]{"DEFAULT", "ANCIENT_CAVERN", "DRAGON", "MITHRIL_DRAGON", "", "", "HIGH_ALCHEMY", "Y", "", ""};
            case "31079" ->
                    new String[]{"VARROCK", "STRONGHOLD_OF_SECURITY", "MELEE", "ANKOU", "", "", "HIGH_ALCHEMY", "Y", "", ""};
            case "32074" ->
                    new String[]{"VARROCK", "FOSSIL_ISLAND", "MELEE", "MUTATED_ZYGOMYTE", "", "", "HIGH_ALCHEMY", "Y", "", ""};
            case "32106" ->
                    new String[]{"VARROCK", "FOSSIL_ISLAND", "MELEE", "FOSSIL_ISLAND_WYVERN", "ELEMENTAL_SHIELD", "", "HIGH_ALCHEMY", "N", "3599, 10252, 0", "3273, 3428, 0", "3286, 3439, 0", "3287, 3460, 0", "3287, 3462, 0", "3293, 3462, 0", "3300, 3462, 0", "3307, 3462, 0", "GATE_VARROCK_EAST", "BARGE_GUARD", "TRAPDOOR_FOSSIL_ISLAND", "STAIRS_FOSSIL_ISLAND_WYVERNS"};
            case "33072" ->
                    new String[]{"FAIRY_MUDSKIPPER_POINT", "ASGARNIAN_ICE_DUNGEON", "MELEE", "SKELETAL_WYVERN", "ELEMENTAL_SHIELD", "", "HIGH_ALCHEMY", "N", "3079, 9576, 0", "3009, 3150, 0", "TRAPDOOR_ICE_DUNGEON", "3037, 9576, 0", "CAVE_WYVERNS", "STEPS_WYVERNS"};
            case "34025" ->
                    new String[]{"JEWEL_CASTLE_WARS", "OGRE_ENCLAVE", "DRAGON", "BLUE_DRAGON", "ANTI_FIRE", "", "HIGH_ALCHEMY", "Y", "", ""};
            case "35084" -> new String[]{"DEFAULT", "", "MELEE", "BRINE_RAT", "", "", "HIGH_ALCHEMY", "Y", "", ""};
            case "36074" ->
                    new String[]{"FAIRY_ZANARIS", "ZANARIS", "MELEE", "MUTATED_ZYGOMYTE", "", "", "HIGH_ALCHEMY", "Y", "", ""};
            case "37027" ->
                    new String[]{"FAIRY_ZANARIS", "EVIL_CHICKENS_LAIR", "MELEE", "BLACK_DRAGON", "ANTI_FIRE", "", "HIGH_ALCHEMY", "Y", "", ""};
            case "38042" -> new String[]{"DEFAULT", "ABYSS", "MELEE", "ABYSSAL_DEMON", "", "", "HIGH_ALCHEMY", "Y", "", ""};
            case "39090" -> new String[]{"DEFAULT", "", "MELEE", "LIZARDMAN", "", "", "HIGH_ALCHEMY", "Y", "", ""};
            case "40090" -> new String[]{"DEFAULT", "", "MELEE", "LIZARDMAN", "", "", "HIGH_ALCHEMY", "Y", "", ""};
            case "41026" ->
                    new String[]{"DEFAULT", "FORTHOS_DUNGEON", "MELEE", "RED_DRAGON", "", "", "HIGH_ALCHEMY", "Y", "", ""};
            case "42045" ->
                    new String[]{"TREE_PRIFDDINAS", "IORWERTH_DUNGEON", "MELEE", "KURASK", "LEAF_BLADED_BATTLEAXE", "", "HIGH_ALCHEMY", "N", "3255, 12394, 0", "3226, 6046, 0", "CAVE_IORWERTH", "3228, 12436, 0", "3245, 12432, 0", "3248, 12422, 0", "3248, 12417, 0", "3255, 12402, 0"};
            case "42048" ->
                    new String[]{"TREE_PRIFDDINAS", "IORWERTH_DUNGEON", "MELEE", "BLOODVELD", "", "", "HIGH_ALCHEMY", "N", "3228, 12436, 0", "3226, 6046, 0", "CAVE_IORWERTH"};
            case "42052" ->
                    new String[]{"TREE_PRIFDDINAS", "IORWERTH_DUNGEON", "MELEE", "NECHRYAEL", "", "", "HIGH_ALCHEMY", "N", "3230, 12465, 0", "3226, 6046, 0", "CAVE_IORWERTH", "3228, 12436, 0", "3247, 12439, 0", "3251, 12443, 0", "3251, 12454, 0", "3249, 12466, 0", "3240, 12473, 0"};
            case "42056" ->
                    new String[]{"TREE_PRIFDDINAS", "IORWERTH_DUNGEON", "MELEE", "ELF", "", "", "HIGH_ALCHEMY", "N", "3198, 12411, 0", "3226, 6046, 0", "CAVE_IORWERTH", "3228, 12436, 0", "3247, 12439, 0", "3251, 12443, 0", "3251, 12454, 0", "3249, 12466, 0", "3240, 12473, 0", "3222, 12467, 0", "3209, 12466, 0", "3204, 12455, 0", "3211, 12443, 0", "3208, 12434, 0", "3199, 12427, 0", "3201, 12416, 0"};
            case "42066" ->
                    new String[]{"TREE_PRIFDDINAS", "IORWERTH_DUNGEON", "MELEE", "DARK_BEAST", "", "", "HIGH_ALCHEMY", "N", "3176, 12421, 0", "3226, 6046, 0", "CAVE_IORWERTH", "3228, 12436, 0", "3247, 12439, 0", "3251, 12443, 0", "3251, 12454, 0", "3249, 12466, 0", "3240, 12473, 0", "3222, 12467, 0", "3209, 12466, 0", "3204, 12455, 0", "3211, 12443, 0", "3208, 12434, 0", "3199, 12427, 0", "3188, 12426, 0"};
            case "42088" ->
                    new String[]{"TREE_PRIFDDINAS", "IORWERTH_DUNGEON", "MELEE", "WATERFIEND", "", "", "HIGH_ALCHEMY", "Y", "", "3226, 6046, 0", "CAVE_IORWERTH", "3228, 12436, 0", "3247, 12439, 0", "3251, 12443, 0", "3251, 12454, 0", "3249, 12466, 0", "3240, 12473, 0", "3222, 12467, 0", "3209, 12466, 0"}; //stem from here if I add this task
            case "43035" ->
                    new String[]{"WATERBIRTH_ISLAND", "JORMUNGANDS_PRISON", "MELEE", "DAGANNOTH", "", "", "HIGH_ALCHEMY", "Y", "", ""};
            case "43043" -> new String[]{"DEFAULT", "", "MELEE", "BASILISK", "", "", "HIGH_ALCHEMY", "Y", "", ""};
            case "44034" -> new String[]{"DEFAULT", "DARKMEYER", "MELEE", "VAMPYRE", "", "", "HIGH_ALCHEMY", "Y", "", ""};
            case "45034" -> new String[]{"DEFAULT", "SLEPE", "MELEE", "VAMPYRE", "", "", "HIGH_ALCHEMY", "Y", "", ""};
            case "46048" -> new String[]{"DEFAULT", "MEIYERDITCH_LABORATORIES", "MELEE", "BLOODVELD", "", "", "HIGH_ALCHEMY", "Y", "", ""};



            case "47016" -> new String[]{"FAIRY_ISLANDS_SOUL_WARS",     "ISLE_OF_SOULS",            "MELEE",            "FIRE_GIANT",           "",             "",             "HIGH_ALCHEMY",         "N",    "2131, 9328, 0",    "CAVE_ISLE_OF_SOULS", "2152, 9315, 0", "2155, 9329, 0", "2142, 9335, 0", "2137, 9331, 0", "2133, 9328, 0"};
            case "47025" -> new String[]{"FAIRY_ISLANDS_SOUL_WARS",     "ISLE_OF_SOULS",            "DRAGON",           "BLUE_DRAGON",          "ANTI_FIRE",    "",             "HIGH_ALCHEMY",         "N",    "2135, 9306, 0",    "CAVE_ISLE_OF_SOULS", "2152, 9315, 0", "2155, 9329, 0", "2142, 9335, 0", "2137, 9331, 0", "2133, 9328, 0", "2130, 9320, 0", "2127, 2311, 0"};
            case "47029" -> new String[]{"FAIRY_ISLANDS_SOUL_WARS",     "ISLE_OF_SOULS",            "MELEE",            "GREATER_DEMON",        "",             "",             "HIGH_ALCHEMY",         "N",    "2156, 9322, 0",    "CAVE_ISLE_OF_SOULS", "2152, 9315, 0", "2155, 9329, 0"};
            case "47059" -> new String[]{"FAIRY_ISLANDS_SOUL_WARS",     "ISLE_OF_SOULS",            "DRAGON",           "IRON_DRAGON",          "ANTI_FIRE",    "",             "HIGH_ALCHEMY",         "N",    "2154, 9298, 0",    "CAVE_ISLE_OF_SOULS", "2152, 9315, 0", "2155, 9329, 0", "2142, 9335, 0", "2137, 9331, 0", "2133, 9328, 0", "2130, 9320, 0", "2127, 2311, 0", "2129, 9301, 0", "2136, 9297, 0", "2144, 9296, 0"};
            case "48016" -> new String[]{"FAIRY_CHASM_OF_FIRE",         "GIANTS_DEN",               "MELEE",            "FIRE_GIANT",           "",             "",             "HIGH_ALCHEMY",         "N",    "1457, 9903, 0",    "CAVE_GIANTS_DEN"};
            case "49122" -> new String[]{"DEFAULT",                     "POISON_WASTE_DUNGEON",     "MELEE",            "WARPED_CREATURE",      "",             "",             "HIGH_ALCHEMY",         "Y",    "",                 ""};
            case "50111" -> new String[]{"DEFAULT",                     "",                         "MELEE",            "WYRM",                 "",             "",             "HIGH_ALCHEMY",         "Y",    "",                 ""};
            case "50123" -> new String[]{"DEFAULT",                     "",                         "MELEE",            "LESSER_NAGUA",         "",             "",             "HIGH_ALCHEMY",         "Y",    "",                 ""};
            case "00901" -> new String[]{"FAIRY_TZHAAR",                "",                         "FIGHT_CAVES",      "TZTOK_JAD",            "",             "",             "HIGH_ALCHEMY",         "N",    "EXIT_JAD",         "13984, 1824, 0", "CAVE_JAD"};
            case "00902" -> new String[]{"FAIRY_TZHAAR",                "",                         "INFERNO",          "TZKAL_ZUK",            "",             "",             "HIGH_ALCHEMY",         "N",    "EXIT_ZUK",         ""};
            case "00903" -> new String[]{"FAIRY_TZHAAR",                "",                         "FIGHT_CAVES",      "JALTOK_JAD",           "",             "",             "HIGH_ALCHEMY",         "N",    "EXIT_ZUK",         "2544, 5111, 0", "TZHAAR_KET_RAK"};
            case "00904" -> new String[]{"DEFAULT",                     "",                         "COLOSSEUM",        "SOL_HEREDIT",          "",             "",             "HIGH_ALCHEMY",         "N",    "EXIT_ZUK",         "2544, 5111, 0", "TZHAAR_KET_RAK"};
            case "00910" -> new String[]{"DEFAULT",                     "",                         "TEKTON",           "CHAMBERS_OF_XERIC",    "",             "",             thralls(bot),   "N",    "EXIT_COX",         "EXIT_COX"};
            //                          |TELEPORT                       |LOCATION                   |STYLE              |MONSTER                |ITEMS          |CANNON         |THRALL         |SKIP   |DESTINATION        |OBSTACLES  ->


            case "4556" ->
                    new String[]{"DEFAULT", "GOD_WARS_DUNGEON", "ARMADYL", "KREE_ARRA", "", "", thralls(bot), "Y", "", ""};
            case "4557" ->
                    new String[]{"DEFAULT", "GOD_WARS_DUNGEON", "SARADOMIN", "COMMANDER_ZILYANA", "", "", thralls(bot), "Y", "", ""};
            case "4558" ->
                    new String[]{"DEFAULT", "GOD_WARS_DUNGEON", "BANDOS", "GENERAL_GRAARDOR", "", "", thralls(bot), "Y", "", ""};
            case "4559" ->
                    new String[]{"DEFAULT", "GOD_WARS_DUNGEON", "ZAMORAK", "KRIL_TSUTSAROTH", "", "", thralls(bot), "Y", "", ""};
            case "4560" ->
                    new String[]{"WATERBIRTH_ISLAND", "WATERBIRTH_ISLAND", "DAGANNOTH_SUPREME", "DAGANNOTH_KINGS", "", "", thralls(bot), "N", "", "CAVE_WATERBIRTH", "2490, 10164, 0", "rock event", "WALK TO 2490, 10162, 0 event", "DOOR_WATERBIRTH_CAVE", "Take rock", "2545, 10146, 0", "thrownaxe event", "DOOR_SUPPORT_WATERBIRTH", "LADDER_WATERBIRTH_1", "LADDER_WATERBIRTH_2", "LADDER_WATERBIRTH_3", "LADDER_WATERBIRTH_4", "LADDER_WATERBIRTH_5", "LADDER_WATERBIRTH_6", "LADDER_WATERBIRTH_7", "LADDER_WATERBIRTH_8", "LADDER_WATERBIRTH_9", "LADDER_WATERBIRTH_10", "LADDER_WATERBIRTH_11", "LADDER_WATERBIRTH_12", "LADDER_DAGANNOTH_KINGS"};
            case "4561" -> new String[]{"DEFAULT", "", "MELEE", "GIANT_MOLE", "", "", thralls(bot), "Y", "", ""};

            case "4562" ->
                    new String[]{"FAIRY_KALPHITE_CAVE", "KALPHITE_LAIR", "KALPHITE_MELEE", "KALPHITE_QUEEN", "", "", thralls(bot), "N", "3508, 9493, 0", "TUNNEL_KALPHITE_LAIR", "TUNNEL_KALPHITE_QUEEN"};
            case "4563" ->
                    new String[]{"GHORROCK", "", "DRAGON", "KING_BLACK_DRAGON", "", "", "HIGH_ALCHEMY", "N", "EXIT_KBD", "GATE_KBD", "LADDER_KBD", "LEVER_KBD"};

            case "4564" -> new String[]{"DEFAULT", "", "MELEE", "CALLISTO", "", "", thralls(bot), "Y", "", ""};
            case "4565" -> new String[]{"DEFAULT", "", "MELEE", "VENENATIS", "", "", thralls(bot), "Y", "", ""};
            case "4566" -> new String[]{"DEFAULT", "", "MELEE", "VET_ION", "", "", thralls(bot), "Y", "", ""};
            case "4567" -> new String[]{"DEFAULT", "", "MELEE", "CHAOS_ELEMENTAL", "", "", thralls(bot), "Y", "", ""};
            case "4568" -> new String[]{"DEFAULT", "", "MELEE", "CHAOS_FANATIC", "", "", thralls(bot), "Y", "", ""};
            case "4569" ->
                    new String[]{"DEFAULT", "", "MELEE", "CRAZY_ARCHAEOLOGIST", "", "", thralls(bot), "Y", "", ""};
            case "4570" -> new String[]{"DEFAULT", "", "MELEE", "SCORPIA", "", "", thralls(bot), "Y", "", ""};
            case "4571" -> new String[]{"DEFAULT", "", "MELEE", "ZULRAH", "", "", thralls(bot), "Y", "", ""};
            case "4572" -> new String[]{"DEFAULT", "", "MELEE", "BARROWS_BROTHERS", "", "", thralls(bot), "Y", "", ""};

            case "4573" ->
                    new String[]{"FAIRY_PISCATORIS_HUNTER_AREA", "KRAKEN_COVE", "KRAKEN", "KRAKEN", "FISHING_EXPLOSIVE", "", "HIGH_ALCHEMY", "N", "EXIT_KRAKEN", "CAVE_KRAKEN", "CREVICE_KRAKEN"};
            case "4574" ->
                    new String[]{"FAIRY_FELDIP_HILLS_CWARS", "SMOKE_DEVIL_DUNGEON", "THERMY", "THERMONUCLEAR_SMOKE_DEVIL", "", "", "HIGH_ALCHEMY", "N", "2371, 9452, 0", "SMOKY_CAVE", "2402, 9426, 0", "2394, 9436, 0", "2388, 9446, 0", "2379, 9452, 0", "CREVICE_SMOKY_CAVE"};
            case "4575" -> checkCerberusShortcuts(bot);
            case "4576" -> new String[]{"DEFAULT", "", "MELEE", "ABYSSAL_SIRE", "", "", thralls(bot), "Y", "", ""};
            case "4577" -> bot.getConfig().SLAYER_RING ?
                    new String[]{"ETERNAL_SLAYER_TOWER", "SLAYER_TOWER", "DAWN", "GROTESQUE_GUARDIANS", "ROCK_HAMMER", "", "HIGH_ALCHEMY", "N", "EXIT_GG", "CHAIN_SLAYER_TOWER_GROUND", "STEPS_SLAYER_TOWER_MID", "3424, 3544, 2", "ROOF_SLAYER_TOWER"} :
                    new String[]{"FAIRY_CANIFIS", "SLAYER_TOWER", "DAWN", "GROTESQUE_GUARDIANS", "ROCK_HAMMER", "", "HIGH_ALCHEMY", "N", "EXIT_GG", "3446, 3491, 0", "3444, 3495, 0", "3443, 3502, 0", "3436, 3512, 0", "3431, 3520, 0", "DOOR_SLAYER_TOWER_GROUND", "CHAIN_SLAYER_TOWER_GROUND", "STEPS_SLAYER_TOWER_MID", "3424, 3544, 2", "ROOF_SLAYER_TOWER"};
            case "4578" ->
                    new String[]{"WATERBIRTH_ISLAND", "", "VORKATH", "VORKATH", "", "", "CRUMBLE_UNDEAD", "N", "EXIT_VORKATH", "JARVALD", "2626, 3679, 0", "2636, 3682, 0", "TORFINN", "ICE_CHUNKS_UNGAEL"};
            case "4579" ->
                    new String[]{"FAIRY_MOUNT_KARUULM", "KARUULM_SLAYER_DUNGEON", "HYDRA", "ALCHEMICAL_HYDRA", "", "", thralls(bot), "N", "DOOR_ALCHEMICAL_HYDRA", "1317, 3762, 0", "MOUNT_KARUULM_ROCKS_1", "MOUNT_KARUULM_ROCKS_2", "ELEVATOR_KARUULM", "ROCK_KARUULM_BOTTOM_NORTH", "1312, 10227, 0", "1320, 10238, 0", "1346, 10240, 0", "ROCKS_ALCHEMICAL_HYDRA"};
            case "4580" ->
                    new String[]{"FAIRY_HOSIDIUS", "FORTHOS_DUNGEON", "MELEE", "SARACHNIS", "", "", thralls(bot), "N", "1841, 9918, 0", "LADDER_FORTHOS", "WEB_FORTHOS", "WEB_FORTHOS_2", "WEB_FORTHOS_3", "WEB_SARACHNIS"};

            case "4581" -> new String[]{"DEFAULT", "", "MELEE", "PHANTOM_MUSPAH", "", "", thralls(bot), "Y", "", ""};
            case "4582" -> new String[]{"DEFAULT", "", "MELEE", "VARDORVIS", "", "", thralls(bot), "Y", "", ""};
            case "4583" -> new String[]{"DEFAULT", "", "MELEE", "DUKE_SUCELLUS", "", "", thralls(bot), "Y", "", ""};
            case "4584" -> new String[]{"DEFAULT", "", "MELEE", "THE_WHISPERER", "", "", thralls(bot), "Y", "", ""};
            case "4585" -> new String[]{"DEFAULT", "", "MELEE", "THE_LEVIATHAN", "", "", thralls(bot), "Y", "", ""};

            default -> new String[]{};
        };
    }

    public static String[] checkKalphiteQueen(Bot bot) {
        return bot.getConfig().KALPHITE_QUEEN ?
                new String[]{"FAIRY_KALPHITE_CAVE", "KALPHITE_LAIR", "KALPHITE_MELEE", "KALPHITE_QUEEN", "", "", thralls(bot), "N", "3508, 9493, 0", "TUNNEL_KALPHITE_LAIR", "TUNNEL_KALPHITE_QUEEN"} :
                new String[]{"FAIRY_KALPHITE_CAVE", "KALPHITE_LAIR", "KALPHITE", "KALPHITE", "ANTI_POISON", "3466, 9483, 2", "HIGH_ALCHEMY", "N", "3460, 9483, 2", "TUNNEL_KALPHITE_LAIR"};

    }

    public static String[] checkGrotesqueGuardians(Bot bot) {
        return (Skill.SLAYER.getBaseLevel() >= 75 && bot.getConfig().GROTESQUE_GUARDIANS) ?
                (bot.getConfig().SLAYER_RING ?
                        new String[]{"ETERNAL_SLAYER_TOWER", "SLAYER_TOWER", "DAWN", "GROTESQUE_GUARDIANS", "ROCK_HAMMER", "", "HIGH_ALCHEMY", "N", "EXIT_GG", "CHAIN_SLAYER_TOWER_GROUND", "STEPS_SLAYER_TOWER_MID", "3424, 3544, 2", "ROOF_SLAYER_TOWER"} :
                        new String[]{"FAIRY_CANIFIS", "SLAYER_TOWER", "DAWN", "GROTESQUE_GUARDIANS", "ROCK_HAMMER", "", "HIGH_ALCHEMY", "N", "EXIT_GG", "3446, 3491, 0", "3444, 3495, 0", "3443, 3502, 0", "3436, 3512, 0", "3431, 3520, 0", "DOOR_SLAYER_TOWER_GROUND", "CHAIN_SLAYER_TOWER_GROUND", "STEPS_SLAYER_TOWER_MID", "3424, 3544, 2", "ROOF_SLAYER_TOWER"}) :
                (bot.getConfig().SLAYER_RING ?
                        new String[]{"ETERNAL_SLAYER_TOWER", "SLAYER_TOWER", "MELEE", "GARGOYLE", "ROCK_HAMMER", "", "HIGH_ALCHEMY", "N", "3422, 9945, 3", "LADDER_SLAYER_TOWER_GROUND"} :
                        new String[]{"FAIRY_CANIFIS", "SLAYER_TOWER", "MELEE", "GARGOYLE", "ROCK_HAMMER", "", "HIGH_ALCHEMY", "N", "3422, 9945, 3", "3446, 3491, 0", "3444, 3495, 0", "3443, 3502, 0", "3436, 3512, 0", "3431, 3520, 0", "DOOR_SLAYER_TOWER_GROUND", "LADDER_SLAYER_TOWER_GROUND"});
    }

    public static String[] checkKraken(Bot bot) {
        return (Skill.SLAYER.getBaseLevel() >= 87 && bot.getConfig().KRAKEN) ?
                new String[]{"FAIRY_PISCATORIS_HUNTER_AREA", "KRAKEN_COVE", "KRAKEN", "KRAKEN", "FISHING_EXPLOSIVE", "", "HIGH_ALCHEMY", "N", "EXIT_KRAKEN", "CAVE_KRAKEN", "CREVICE_KRAKEN"} :
                new String[]{"FAIRY_PISCATORIS_HUNTER_AREA", "KRAKEN_COVE", "KRAKEN", "CAVE_KRAKEN", "", "", "HIGH_ALCHEMY", "N", "2276, 10000, 0", "CAVE_KRAKEN"};
    }

    public static String[] checkCerberus(Bot bot) {
        return (Skill.SLAYER.getBaseLevel() >= 91 && bot.getConfig().CERBERUS) ?
                checkCerberusShortcuts(bot) :
                new String[]{"KOUREND_CASTLE", "CATACOMBS_OF_KOUREND", "MELEE", "HELLHOUND", "", "", "HIGH_ALCHEMY", "N", "1641, 10057, 0", "KOUREND_STATUE", "1641, 10047, 0"};

    }

    public static String[] checkThermy(Bot bot) {
        return (Skill.SLAYER.getBaseLevel() >= 93 && bot.getConfig().THERMONUCLEAR_SMOKE_DEVIL) ?
                new String[]{"FAIRY_FELDIP_HILLS_CWARS", "SMOKE_DEVIL_DUNGEON", "THERMY", "THERMONUCLEAR_SMOKE_DEVIL", "", "", "HIGH_ALCHEMY", "N", "2371, 9452, 0", "SMOKY_CAVE", "2402, 9426, 0", "2394, 9436, 0", "2388, 9446, 0", "2379, 9452, 0", "CREVICE_SMOKY_CAVE"} :
                new String[]{"FAIRY_FELDIP_HILLS_CWARS", "SMOKE_DEVIL_DUNGEON", bStyle(bot), "SMOKE_DEVIL", "", "", bSpell(bot), "N", "2402, 9426, 0", "SMOKY_CAVE"};
    }

    public static String[] checkHydra(Bot bot) {
        return (Skill.SLAYER.getBaseLevel() >= 95 && bot.getConfig().ALCHEMICAL_HYDRA) ?
                new String[]{"FAIRY_MOUNT_KARUULM", "KARUULM_SLAYER_DUNGEON", "HYDRA", "ALCHEMICAL_HYDRA", "", "", thralls(bot), "N", "DOOR_ALCHEMICAL_HYDRA", "MOUNT_KARUULM_ROCKS_2", "ELEVATOR_KARUULM", "ROCK_KARUULM_BOTTOM_NORTH", "ROCKS_ALCHEMICAL_HYDRA"} :
                new String[]{"FAIRY_MOUNT_KARUULM", "KARUULM_SLAYER_DUNGEON", "HYDRA", "HYDRA", "ANTI_POISON", "", "HIGH_ALCHEMY", "N", "ROCK_KARUULM_BOTTOM_NORTH", "MOUNT_KARUULM_ROCKS_2", "ELEVATOR_KARUULM"};
    }

    public static String[] check_taverley_blue_dragon_shortcuts() {
        if (Skill.AGILITY.getBaseLevel() >= 70) {
            return new String[]{"FALADOR", "TAVERLEY_DUNGEON", "DRAGON", "BLUE_DRAGON", "ANTI_FIRE", "", "HIGH_ALCHEMY", "N", "2903, 9813, 1", "WALL_FALADOR", "LADDER_TAVERLEY", "TAVERLEY_DUNGEON_PIPE", "STEPS_TAVERLY_BLUE"};
        } else {
            return new String[]{"FALADOR", "TAVERLEY_DUNGEON", "DRAGON", "BLUE_DRAGON", "ANTI_FIRE", "", "HIGH_ALCHEMY", "N", "2903, 9813, 1", "WALL_FALADOR", "LADDER_TAVERLEY", "TAVERLEY_DUNGEON_RAILING", "GATE_TAVERLEY_2", "STEPS_TAVERLY_BLUE"};
        }
    }

    public static String[] check_taverley_black_demon_shortcuts() {
        if (Skill.AGILITY.getBaseLevel() >= 70) {
            return new String[]{"FALADOR", "TAVERLEY_DUNGEON", "MELEE", "BLACK_DEMON", "", "2859, 9778, 0", "HIGH_ALCHEMY", "N", "2856, 9769, 0", "WALL_FALADOR", "LADDER_TAVERLEY", "TAVERLEY_DUNGEON_PIPE"};
        } else {
            return new String[]{"FALADOR", "TAVERLEY_DUNGEON", "MELEE", "BLACK_DEMON", "", "2859, 9778, 0", "HIGH_ALCHEMY", "N", "2856, 9769, 0", "WALL_FALADOR", "LADDER_TAVERLEY", "TAVERLEY_DUNGEON_RAILING", "GATE_TAVERLEY_2"};
        }
    }

    public static String[] checkTaverleyHellhoundsShortcuts() {
        if (Skill.AGILITY.getBaseLevel() >= 80) {
            return new String[]{"FALADOR", "TAVERLEY_DUNGEON", "MELEE", "HELLHOUND", "", "", "HIGH_ALCHEMY", "N", "2852, 9844, 0", "WALL_FALADOR", "LADDER_TAVERLEY", "TAVERLEY_DUNGEON_FLOOR"};
        } else if (Skill.AGILITY.getBaseLevel() >= 70) {
            return new String[]{"FALADOR", "TAVERLEY_DUNGEON", "MELEE", "HELLHOUND", "", "", "HIGH_ALCHEMY", "N", "2852, 9844, 0", "WALL_FALADOR", "LADDER_TAVERLEY", "TAVERLEY_DUNGEON_PIPE"};
        } else {
            return new String[]{"FALADOR", "TAVERLEY_DUNGEON", "MELEE", "HELLHOUND", "", "", "HIGH_ALCHEMY", "N", "2852, 9844, 0", "WALL_FALADOR", "LADDER_TAVERLEY", "TAVERLEY_DUNGEON_RAILING", "GATE_TAVERLEY_2"};
        }
    }

    public static String[] checkCerberusShortcuts(Bot bot) {
        if (Skill.AGILITY.getBaseLevel() >= 80) {
            return new String[]{"FALADOR", "TAVERLEY_DUNGEON", "CERBERUS", "CERBERUS", "", "", thralls(bot), "N", "PORTCULLIS_CERBERUS", "WALL_FALADOR", "LADDER_TAVERLEY", "TAVERLEY_DUNGEON_FLOOR", "CAVE_CERBERUS", "IRON_WINCH_CERBERUS"};
        } else if (Skill.AGILITY.getBaseLevel() >= 70) {
            return new String[]{"FALADOR", "TAVERLEY_DUNGEON", "CERBERUS", "CERBERUS", "", "", thralls(bot), "N", "PORTCULLIS_CERBERUS", "WALL_FALADOR", "LADDER_TAVERLEY", "TAVERLEY_DUNGEON_PIPE", "CAVE_CERBERUS", "IRON_WINCH_CERBERUS"};
        } else {
            return new String[]{"FALADOR", "TAVERLEY_DUNGEON", "CERBERUS", "CERBERUS", "", "", thralls(bot), "N", "PORTCULLIS_CERBERUS", "WALL_FALADOR", "LADDER_TAVERLEY", "TAVERLEY_DUNGEON_RAILING", "GATE_TAVERLEY_2", "CAVE_CERBERUS", "IRON_WINCH_CERBERUS"};
        }
    }

    private static String getSlayerItem(Bot bot, String item) {
        if (bot.getConfig().SLAYER_HELMET != null) {
            return bot.getConfig().SLAYER_HELMET;
        } else {
            return item;
        }
    }

    private static String thralls(Bot bot) {
        return bot.getConfig().USING_THRALLS ? "THRALL" : "HIGH_ALCHEMY";
    }

    private static String bStyle(Bot bot) {
        return bot.getConfig().BURSTING.equals("NONE") ? "MELEE" : "MAGIC";
    }

    private static String bSpell(Bot bot) {
        return switch (bot.getConfig().BURSTING) {
            case "ICE_BURST" -> "ICE_BURST";
            case "ICE_BARRAGE" -> "ICE_BARRAGE";
            default -> "HIGH_ALCHEMY";
        };
    }


    private static String slayerRing1(Bot bot) {
        return bot.getConfig().SLAYER_RING ? "ETERNAL_GNOME_STRONGHOLD" : "TREE_GNOME_STRONGHOLD";
    }
}
