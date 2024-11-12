package com.runemate.dailywoes.aiobot.Data;

import com.runemate.dailywoes.Bot;

public enum GameObjectsData {
    //Obstacles to slayer masters
    TRAPDOOR_EDGEVILLE_DUNGEON("Trapdoor", "Climb-down", "3096, 3468, 0"),
    GATE_EDGEVILLE_DUNGEON("Gate", "Open", "3103, 9909, 0"),
    MOUNT_KARUULM_ROCKS_1("Rocks", "Climb", "1324, 3777, 0"),
    MOUNT_KARUULM_ROCKS_2("Rocks", "Climb", "1324, 3787, 0"),
    KOUREND_STATUE("Statue", "Investigate", "1636, 3670, 0"),
    CAVE_GIANTS_DEN("Cave", "Enter", "1420, 3589, 0"),
    TUNNEL_GRAND_EXCHANGE("Underwall tunnel", "Climb-into", "3142, 3513, 0"),
    PLANK_BRIMHAVEN_SHIP("Gangplank", "Cross", "2775, 3234, 1"),
    ENTRANCE_BRIMHAVEN_DUNGEON("Dungeon entrance", "Pay", "2744, 3152, 0"),
    ROOTS_BRIMHAVEN_DUNGEON("Vines", "Chop-down", "2691, 9564, 0"),
    PIPE_BRIMHAVEN_DUNGEON("Pipe", "Squeeze-through", "2655, 9566, 0"),
    STEPPING_STONE_BRIMHAVEN_DUNGEON("Stepping stone", "Jump-from", "2649, 9562, 0"),
    STAIRS_BRIMHAVEN_DUNGEON("Stairs", "Walk-up", "2637, 9517, 0"),
    ROOTS_BRIMHAVEN_DUNGEON_2("Vines", "Chop-down", "2674, 9479, 0"),
    ROOTS_BRIMHAVEN_DUNGEON_3("Vines", "Chop-down", "2693, 9482, 0"),
    WALL_FALADOR("Crumbling wall", "Climb-over", "2936, 3355, 0"),
    LADDER_TAVERLEY("Ladder", "Climb-down", "2884, 3396, 0"),
    DOOR_PRISON_DOOR_TAVERLEY("Prison door", "Open", "2888, 9830, 0"),
    GATE_TAVERLEY("Gate", "Open", "2897, 9831, 0"),
    GATE_TAVERLEY_2("Gate", "Open", "2924, 9803, 0"),
    TAVERLEY_DUNGEON_RAILING("Loose Railing", "Squeeze-through", "2936, 9810, 0"),
    TAVERLEY_DUNGEON_PIPE("Obstacle pipe", "Squeeze-through", "2886, 9799, 0"),
    TAVERLEY_DUNGEON_FLOOR("Strange floor", "Jump-over", "2880, 9813, 0"),
    CAVE_CERBERUS("Cave", "Crawl", "2873, 9847, 0"),
    IRON_WINCH_CERBERUS("Iron Winch", "Turn", "1309, 1269, 0"),
    PORTCULLIS_CERBERUS("Portcullis", "Examine", null),
    ROPE_CHASM_OF_FIRE("Chasm", "Enter", "1435, 3671, 0"),
    LIFT_CHASM_OF_FIRE("Lift", "Enter", "1438, 10093, 3"),
    LIFT_CHASM_OF_FIRE_2("Lift", "Enter", "1457, 10094, 2"),
    CAVE_GNOME_STRONGHOLD("Cave", "Enter", "2430, 3424, 0"),
    CAVE_KALPHITE_CAVE("Cave", "Enter", "3321, 3122, 0"),
    TUNNEL_KALPHITE_LAIR("Tunnel", "Use-Item", "3229, 3108, 0"),
    TUNNEL_KALPHITE_QUEEN("Tunnel entrance", "Use-Item", "3509, 9496, 2"),
    CAVE_SLAYER_CAVE("Cave", "Enter", "2796, 3615, 0"),
    STEPS_SLAYER_CAVE("Steps", "Climb", "2703, 9991, 0"),
    CAVE_ISLE_OF_SOULS("Cave", "Enter", "2310, 2919, 0"),
    TUNNEL_KELDAGRIM("Tunnel", "Enter", "2730, 3713, 0"),
    ROCK_KARUULM_BOTTOM_WEST("Rocks", "Climb", "1303, 10205, 0"),
    ROCK_KARUULM_BOTTOM_NORTH("Rocks", "Climb", "1311, 10214, 0"),
    ROCK_KARUULM_BOTTOM_EAST("Rocks", "Climb", "1320, 10205, 0"),
    STEPS_KARUULM_BOTTOM("Steps", "Climb", "1329, 10205, 0"),
    TUNNEL_KARUULM_MIDDLE("Tunnel", "Crawl through", "1329, 10238, 1"),
    STEPS_KARUULM_MID("Steps", "Climb", "1313, 10189, 1"),
    ROCKS_ALCHEMICAL_HYDRA("Rocks", "Climb", "1351, 10250, 0"),
    LADDER_SLAYER_TOWER_GROUND("Ladder", "Climb-down", "3417, 3536, 0"),
    DOOR_SLAYER_TOWER_GROUND("Door", "Open", "3428, 3535, 0"),
    CHAIN_SLAYER_TOWER_GROUND("Spikey chain", "Climb-up", "3422, 3549, 0"),
    STEPS_SLAYER_TOWER_GROUND("Staircase", "Climb-up", "3438, 3538, 0"),
    DOOR_SLAYER_TOWER_MID("Door", "Open", "3427, 3556, 1"),
    STEPS_SLAYER_TOWER_MID("Staircase", "Climb-up", "3412, 3540, 1"),
    DOOR_SLAYER_TOWER_TOP("Door", "Open", "3445, 3554, 2"),
    ROOF_SLAYER_TOWER("Roof Entrance", "Go-through", "3424, 3544, 2"),
    ELEVATOR_KARUULM("Elevator", "Activate", "1311, 3807, 0"),
    LADDER_FORTHOS("Ladder", "Climb-down", "1702, 3575, 0"),
    WEB_FORTHOS("Web", "Cut", "1833, 9944, 0"),
    WEB_FORTHOS_2("Web", "Cut", "1841, 9934, 0"),
    WEB_FORTHOS_3("Web", "Cut", "1847, 9920, 0"),
    WEB_SARACHNIS("Thick Web", "Quick-enter", "1841, 9912, 0"),
    GATE_VARROCK_EAST("Gate", "Open", "3318, 3467, 0"),
    TRAPDOOR_FOSSIL_ISLAND("Trap Door", "Climb Down", "3680, 3854, 0"),
    STAIRS_FOSSIL_ISLAND_WYVERNS("Stairs", "Climb", "3603, 10291, 0"),
    ROCKS_DEATH_PLATEAU("Rocks", "Climb", "2880, 3593, 0"),
    ROCKS_DEATH_PLATEAU_2("Rocks", "Climb", "2857, 3611, 0"),
    ROCKS_DEATH_PLATEAU_3("Rocks", "Climb", "2858, 3626, 0"),
    ROCKS_DEATH_PLATEAU_4("Rocks", "Climb", "2877, 3623, 0"),
    STEPS_TAVERLY_BLUE("Steps", "Climb", "2906, 9813, 0"),
    STEPS_TAVERLY_BLACK("Steps", "Climb", "2883, 9825, 0"),
    DOOR_LIGHTHOUSE("Doorway", "Walk-through", "2509, 3635, 0"),
    LADDER_LIGHTHOUSE("Iron ladder", "Climb", "2510, 3644, 0"),
    WALL_LIGHTHOUSE("Strange wall", "Open", "2516, 10002, 0"),
    LADDER_LIGHTHOUSE_2("Iron ladder", "Climb", "2515, 10005, 0"),
    CAVE_JAD("Cave entrance", "Enter", "2438, 5168, 0"),
    CAVE_KRAKEN("Cave Entrance", "Enter", "2278, 3610, 0"),
    CREVICE_KRAKEN("Crevice", "Private", "2280, 10016, 0"),
    GATE_KBD("Gate", "Open", "3007, 3849, 0"),
    LADDER_KBD("Ladder", "Climb-down", "3017, 3850, 0"),
    LEVER_KBD("Lever", "Private", "3067, 10253, 0"),
    DOOR_ALCHEMICAL_HYDRA("Alchemical door", "Quick-open", null),
    CHEMICAL_VENT("Chemical vent", null, null),
    CHEMICAL_VENT_RED("Chemical vent (red)", null, null),
    CHEMICAL_VENT_GREEN("Chemical vent (green)", null, null),
    CHEMICAL_VENT_BLUE("Chemical vent (blue)", null, null),
    SOUL_DEVOURER("Soul Devourer", null, null),
    EXIT_KBD("Rock", null, null),
    EXIT_KRAKEN("Crevice", null, null),
    EXIT_VORKATH("Ice chunks", null, null),
    EXIT_GG("Roof Exit", null, null),
    THE_CLOISTER_BELL("The Cloister Bell", "Quick-start", null),
    EXIT_CERBERUS("Flames", "Quick Pass", null),
    EXIT_JAD("Cave entrance", "Escape", null),
    EXIT_ZUK("Cave exit", "Quick-exit", null),
    SMOKY_CAVE("Smoky cave", "Enter", "2412, 3060, 0"),
    CREVICE_SMOKY_CAVE("Crevice", "Use", "2379, 9452, 0"),
    ROCK_TROLL_STRONGHOLD("Rocks", "Climb", "2839, 3693, 0"),//coming down from rooftop
    CAVE_TROLLWEISS("Cave entrance", "Enter", "2820, 3743, 0"),
    CREVASSE_TROLLWEISS("Crevasse", "Enter", "2772, 10233, 0"),
    LADDER_TREE_GNOME_VILLAGE("Ladder", "Climb-up", "2525, 3162, 0"),
    CAVE_DWARVEN_MINE("Cave", "Enter", "3059, 9764, 0"),
    ROCKFALL_MOTHERLOAD_MINE_1("Rockfall", "Mine", "3731, 5683, 0"),
    ROCKFALL_MOTHERLOAD_MINE_2("Rockfall", "Mine", "3733, 5680, 0"),
    STAIRS_SLEPE("Stairs", "Climb-down", "3727, 3300, 0"),
    STAIRS_SISTERHOOD_SANCTUARY("Stairs", "Climb-up", "3825, 9777, 1"),
    WILDERNESS_DITCH_EDGEVILLE("Wilderness Ditch", "Open", "3104, 3521, 0"),
    TRAPDOOR_GRAND_EXCHANGE("Trapdoor", "Travel", "3140, 3504, 0"),
    DOOR_DRUNKEN_DWARF("Door", "Open", "2913, 10219, 0"),
    DOOR_HARMONY_ISLAND("Large door", "Open", "3787, 2822, 0"),
    DOOR_BURTHORPE_BAR("Door", "Open", "2907, 3544, 0"),
    TRAPDOOR_BURTHORPE_BAR("Trapdoor", "Enter", "2905, 3537, 0"),
    DOOR_ROGUE_DEN("Door", "Open", "3061, 4984, 1"),
    DOOR_WISE_OLD_MAN("Door", "Open", "3088, 3251, 0"),
    TRAPDOOR_EVIL_DAVE("Open trapdoor", "Go-down", "3077, 3493, 0"),
    DOOR_EVIL_DAVE("Door", "Open", "3079, 3497, 0"),
    STAIRS_MARIM("Stairs", "Climb-down", "2795, 2795, 0"),
    DOOR_FISHER_REALM_1("Large door", "Open", "2634, 4693, 0"),
    DOOR_FISHER_REALM_2("Door", "Open", "2633, 4684, 0"),
    STAIRS_FISHER_REALM("Staircase", "Climb-up", "2633, 4680, 0"),
    DOOR_FISHER_REALM_3("Large door", "Open", "2638, 4684, 1"),
    DOOR_FISHER_REALM_4("Door", "Open", "2638, 4688, 1"),
    GATE_BARBARIAN_COURSE("Gate", "Open", "2545, 3570, 0"),
    PIPE_BARBARIAN_COURSE("Obstacle pipe", "Squeeze-through", "2552, 3559, 0"),
    HOLE_PISCATORIS("Hole", "Enter", "2344, 3651, 0"),
    GATE_PISCATORIS("Colony gate", "Open", "2344, 3662, 0"),
    STEPPING_STONE_ZULRAH("Stepping stone", "Cross", "2157, 3072, 0"),
    DENSE_FOREST_TYRAS_1("Dense forest", "Enter", "2187, 3163, 0"),
    DENSE_FOREST_TYRAS_2("Dense forest", "Enter", "2187, 3166, 0"),
    DENSE_FOREST_TYRAS_3("Dense forest", "Enter", "2187, 3169, 0"),
    STICKS_TYRAS("Sticks", "Pass", "2200, 3169, 0"),
    GATE_PRIFFDINAS_SOUTH("City Gate", "Exit", "3264, 6022, 0"),
    DENSE_FOREST_IORWERTH_1("Dense forest", "Enter", "2237, 3248, 0"),
    DENSE_FOREST_IORWERTH_2("Dense forest", "Enter", "2234, 3248, 0"),
    DENSE_FOREST_IORWERTH_3("Dense forest", "Enter", "2231, 3248, 0"),
    LOG_IORWERTH("Log balance", "Cross", "2193, 3237, 0"),
    STICKS_IORWERTH("Sticks", "Pass", "2181, 3209, 0"),
    CAVE_TZHAAR("Cave exit", "Enter", "2479, 5176, 0"),
    WALL_CRANDOR("Wall", "Open", "2836, 9600, 0"),
    ROPE_CRANDOR("Climbing rope", "Climb", "2833, 9657, 0"),
    GATE_GUTANOTH("City gate", "Open", "2504, 3062, 0"),
    ROCK_GUTANOTH("Battlement", "Climb-over", "2507, 3012, 0"),
    GAP_GUTANOTH("Gap", "Jump-Over", "2530, 3026, 0"),
    CAVE_GUTANOTH("Cave entrance", "Enter", "2499, 2989, 0"),
    GATE_SHIPYARD("Gate", "Open", "2945, 3042, 0"),
    GATE_PRIFFDINAS_EAST("City Gate", "Exit", "3320, 6080, 0"),
    STEPPING_STONE_MORT_MYRE("Stepping stone", "Cross", "3419, 3325, 0"),
    BRIDGE_MORT_MYRE("Bridge", "Jump", "3440, 3329, 0"),
    ROCK_CAIRN_ISLE("Rocks", "Climb", "2792, 2979, 0"),
    VINE_JUNGLE("Vine", "Climb", "2899, 2941, 0"),
    HANDHOLDS_SHAYZIEN("Handholds", "Climb", "1471, 3687, 0"),
    TRAVEL_CART_BRIMHAVEN("Travel cart", "Pay-fare", "2776, 3213, 0"),
    LADDER_SHILO_VILLAGE("Ladder", "Climb-up", "2871, 2970, 0"),
    CREVICE_BRIMHAVEN_METAL_DRAGONS("Crevice", "Enter", "2697, 9436, 0"),
    MAGICAL_BARRIER_MYTHS("Magical Barrier", "Pass", "2457, 2862, 0"),
    STATUE_MYTHS("Mythic Statue", "Enter", "2457, 2849, 0"),
    CAVE_WATERBIRTH("Cave entrance", "Enter", "2523, 3740, 0"),
    DOOR_WATERBIRTH("Door", "Open", "2490, 10162, 0"),
    LADDER_WATERBIRTH_1("Iron Ladder", "Climb-down", "2545, 10143, 0"),
    LADDER_WATERBIRTH_2("Ladder", "Climb-down", "1807, 4405, 3"),
    LADDER_WATERBIRTH_3("Ladder", "Climb-up", "1822, 4404, 2"),
    LADDER_WATERBIRTH_4("Ladder", "Climb-down", "1834, 4390, 3"),
    LADDER_WATERBIRTH_5("Ladder", "Climb-down", "1812, 4394, 2"),
    LADDER_WATERBIRTH_6("Ladder", "Climb-up", "1799, 4389, 1"),
    LADDER_WATERBIRTH_7("Ladder", "Climb-down", "1797, 4383, 2"),
    LADDER_WATERBIRTH_8("Ladder", "Climb-up", "1801, 4369, 1"),
    LADDER_WATERBIRTH_9("Ladder", "Climb-down", "1825, 4362, 2"),
    LADDER_WATERBIRTH_10("Ladder", "Climb-up", "1863, 4370, 1"),
    LADDER_WATERBIRTH_11("Ladder", "Climb-down", "1864, 4387, 2"),
    LADDER_WATERBIRTH_12("Ladder", "Climb-down", "1889, 4407, 1"),
    LADDER_DAGANNOTH_KINGS("Kings' ladder", "Standard", "1910, 4367, 0"),
    ICE_CHUNKS_UNGAEL("Ice chunks", "Climb-over", "2272, 4052, 0"),
    BARRIER_ADAMANT("Barrier", "Pass", "1562, 5074, 0"),
    BARRIER_RUNE("Barrier", "Pass", "1573, 5075, 0"),
    BROKEN_CART_BRIMHAVEN("Broken cart", "Climb over", "2880, 2952, 0"),
    METAL_GATE_BRIMHAVEN("Metal gate", "Open", "2876, 2952, 0"),
    WOODEN_GATE_BRIMHAVEN("Wooden gate", "Open", "2868, 2952, 0"),
    LITHKREN_STAIRS_1("Stairs", "Climb-up", "3561, 4003, 0"),
    LITHKREN_TRAPDOOR("Trapdoor", "Climb-down", "3554, 4000, 1"),
    LITHKREN_STAIRS_2("Staircase", "Climb-down", "3554, 4002, 0"),
    LITHKREN_VAULT_STAIRS("Staircase", "Climb", "3549, 10468, 0"),
    LITHKREN_VAULT_DOORS("Broken Doors", "Enter", "3549, 10481, 0"),
    WEST_ARDOUGNE_DOORS("Ardougne Wall Door", "Open", "2559, 3299, 0"),
    DOOR_MOURNER_1("Door", "Open", "2551, 3320, 0"),
    DOOR_MOURNER_2("Door", "Open", "2547, 3325, 0"),
    TRAPDOOR_MOURNER("Trapdoor", "Open", "2543, 3327, 0"),
    CAVE_IORWERTH("Cave", "Enter", "3226, 6046, 0"),
    DOOR_MOURNER_3("Door", "Open", "2034, 4636, 0"),
    TRAPDOOR_ICE_DUNGEON("Trapdoor", "Climb-down", "3009, 3150, 0"),
    CAVE_WYVERNS("Icy Cavern", "Enter", "3056, 9562, 0"),
    STEPS_WYVERNS("Steps", "Climb", "3060, 9555, 0"),
    DOOR_MOR_UL_REK("Hot vent door", "Pass", "2436, 5121, 0"),
    LADDER_BRAINDEATH_ISLAND("Ladder", "Climb-down", "2140, 5105, 1"),
    EXIT_COX("Steps", "Climb", null),
    COX_TEKTON_PASSAGE("Passage", "Enter", null),
    COX_TEKTON_FIRE("Fire", "Cross", null),
    COX_TEKTON_ANVIL("Giant anvil", null, null),
    INFERNO_ANCESTRAL_GLYPH("Ancestral Glyph", null, null),
    INFERNO_PILLAR("Rocky support", null, null),
    ;

    private final String fullName;
    private final String action;
    private final String coordinates;

    GameObjectsData(String fullName, String action, String coordinates) {
        this.fullName = fullName;
        this.action = action;
        this.coordinates = coordinates;
    }

    public String getFullName() {
        return fullName;
    }

    public String getAction(Bot bot) {
        if (bot.getConfig().DIARY_DESERT_HARD) {
            if (this == TUNNEL_KALPHITE_LAIR) {
                return "Climb-down";
            }
            if (this == TUNNEL_KALPHITE_QUEEN) {
                return "Climb-down";
            }
        }
        return action;
    }

    public String getBackupAction() {
        if (this == THE_CLOISTER_BELL) {
            return "Ring";
        } else {
            return null;
        }
    }

    public String getCoordinates() {
        return coordinates;
    }

    public String getCondition() {
        return switch (this) {
            case MOUNT_KARUULM_ROCKS_1 -> "AGILITY, 29";//doing this by itself makes pathing get weird.
            case MOUNT_KARUULM_ROCKS_2 -> "AGILITY, 62";
            case WALL_FALADOR -> "AGILITY, 5";
            case CHAIN_SLAYER_TOWER_GROUND -> "AGILITY, 61";
            case TAVERLEY_DUNGEON_RAILING -> "AGILITY, 63";
            case TAVERLEY_DUNGEON_PIPE -> "AGILITY, 70";
            case TAVERLEY_DUNGEON_FLOOR -> "AGILITY, 80";
            default -> null;
        };
    }

    public boolean isInstanced() {
        return switch (this) {
            case DOOR_ALCHEMICAL_HYDRA, CHEMICAL_VENT, SOUL_DEVOURER, PORTCULLIS_CERBERUS, EXIT_GG, EXIT_KBD, EXIT_KRAKEN, EXIT_VORKATH, EXIT_ZUK ->
                    true;
            default -> false;
        };
    }

    public Item getItem(Bot bot) {
        return switch (this) {
            case ENTRANCE_BRIMHAVEN_DUNGEON, TRAVEL_CART_BRIMHAVEN -> ItemsData.getItem("COINS");
            case ROOTS_BRIMHAVEN_DUNGEON -> ItemsData.getItem("AXE");
            case TUNNEL_KALPHITE_LAIR, TUNNEL_KALPHITE_QUEEN -> bot.getConfig().DIARY_DESERT_HARD ? null : ItemsData.getItem("ROPE");
            case GATE_TAVERLEY_2 -> ItemsData.getItem("DUSTY_KEY");
            default -> null;
        };
    }

    public boolean hasDialog() {
        return switch (this) {
            case ENTRANCE_BRIMHAVEN_DUNGEON, CREVICE_KRAKEN, LEVER_KBD, CAVE_WYVERNS -> true;
            default -> false;
        };
    }

    public String[] getDialog() {
        switch (this) {
            case ENTRANCE_BRIMHAVEN_DUNGEON, CREVICE_KRAKEN, LEVER_KBD, CAVE_WYVERNS -> {
                return new String[]{"KEY_1"};
            }
            default -> {
                return null;
            }
        }
    }
}
