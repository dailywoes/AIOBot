package com.runemate.dailywoes.aiobot.Data;

import com.runemate.game.api.hybrid.local.Spell;
import com.runemate.game.api.hybrid.util.collections.Pair;
import com.runemate.game.api.osrs.local.hud.interfaces.Magic;
import lombok.Getter;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;

@Getter
public enum SpellsData {
    WIND_STRIKE("Wind Strike", Magic.Book.STANDARD, Magic.WIND_STRIKE, 1, 5.5, Type.COMBAT,
            Arrays.asList(new Pair<>(Runes.AIR_RUNE, 1), new Pair<>(Runes.MIND_RUNE, 1))),
    CONFUSE("Confuse", Magic.Book.STANDARD, Magic.CONFUSE, 3, 13, Type.COMBAT,
            Arrays.asList(new Pair<>(Runes.BODY_RUNE, 1), new Pair<>(Runes.EARTH_RUNE, 2), new Pair<>(Runes.WATER_RUNE, 3))),
    BOLT_OPAL("Enchant Crossbow Bolt", Magic.Book.STANDARD, Magic.ENCHANT_CROSSBOW_BOLT, 4, 9, Type.ENCHANTMENT,
            Arrays.asList(new Pair<>(Runes.COSMIC_RUNE, 1), new Pair<>(Runes.AIR_RUNE, 2))),
    WATER_STRIKE("Water Strike", Magic.Book.STANDARD, Magic.WATER_STRIKE, 5, 7.5, Type.COMBAT,
            Arrays.asList(new Pair<>(Runes.AIR_RUNE, 1), new Pair<>(Runes.MIND_RUNE, 1), new Pair<>(Runes.WATER_RUNE, 1))),
    BOLT_SAPPHIRE("Enchant Crossbow Bolt", Magic.Book.STANDARD, Magic.ENCHANT_CROSSBOW_BOLT, 7, 17.5, Type.ENCHANTMENT,
            Arrays.asList(new Pair<>(Runes.COSMIC_RUNE, 1), new Pair<>(Runes.MIND_RUNE, 1), new Pair<>(Runes.WATER_RUNE, 1))),
    //LVL_1_ENCHANT("Lvl-1 Enchant", Magic.Book.STANDARD, Magic.LVL_1_ENCHANT, 7, 17.5, Type.ENCHANTMENT, null),
    EARTH_STRIKE("Earth Strike", Magic.Book.STANDARD, Magic.EARTH_STRIKE, 9, 9.5, Type.COMBAT,
            Arrays.asList(new Pair<>(Runes.MIND_RUNE, 1), new Pair<>(Runes.AIR_RUNE, 1), new Pair<>(Runes.EARTH_RUNE, 2))),
    WEAKEN("Weaken", Magic.Book.STANDARD, Magic.WEAKEN, 11, 21, Type.COMBAT,
            Arrays.asList(new Pair<>(Runes.BODY_RUNE, 1), new Pair<>(Runes.EARTH_RUNE, 2), new Pair<>(Runes.WATER_RUNE, 3))),
    FIRE_STRIKE("Fire Strike", Magic.Book.STANDARD, Magic.FIRE_STRIKE, 13, 11.5, Type.COMBAT,
            Arrays.asList(new Pair<>(Runes.MIND_RUNE, 1), new Pair<>(Runes.AIR_RUNE, 1), new Pair<>(Runes.FIRE_RUNE, 3))),
    BOLT_JADE("Enchant Crossbow Bolt", Magic.Book.STANDARD, Magic.ENCHANT_CROSSBOW_BOLT, 14, 19, Type.ENCHANTMENT,
            Arrays.asList(new Pair<>(Runes.COSMIC_RUNE, 1), new Pair<>(Runes.EARTH_RUNE, 2))),
    BONES_BANANAS("Bones to Bananas", Magic.Book.STANDARD, Magic.BONES_TO_BANANAS, 15, 25, Type.SKILLING,
            Arrays.asList(new Pair<>(Runes.NATURE_RUNE, 1), new Pair<>(Runes.EARTH_RUNE, 2), new Pair<>(Runes.WATER_RUNE, 2))),
    WIND_BOLT("Wind Bolt", Magic.Book.STANDARD, Magic.WIND_BOLT, 17, 13.5, Type.COMBAT,
            Arrays.asList(new Pair<>(Runes.CHAOS_RUNE, 1), new Pair<>(Runes.AIR_RUNE, 2))),
    DRAYNOR_MANOR_TELEPORT("Draynor Manor Teleport", Magic.Book.ARCEUUS, Magic.Arceuus.DRAYNOR_MANOR_TELEPORT, 17, 16, Type.TELEPORT,
            Arrays.asList(new Pair<>(Runes.LAW_RUNE, 1), new Pair<>(Runes.EARTH_RUNE, 1), new Pair<>(Runes.WATER_RUNE, 1))),
    CURSE("Curse", Magic.Book.STANDARD, Magic.CURSE, 19, 29, Type.COMBAT,
            Arrays.asList(new Pair<>(Runes.BODY_RUNE, 1), new Pair<>(Runes.EARTH_RUNE, 3), new Pair<>(Runes.WATER_RUNE, 2))),
    BIND("Bind", Magic.Book.STANDARD, Magic.BIND, 20, 30, Type.COMBAT,
            Arrays.asList(new Pair<>(Runes.NATURE_RUNE, 2), new Pair<>(Runes.EARTH_RUNE, 3), new Pair<>(Runes.WATER_RUNE, 3))),
    LOW_ALCHEMY("Low Level Alchemy", Magic.Book.STANDARD, Magic.LOW_LEVEL_ALCHEMY, 21, 31, Type.SKILLING,
            Arrays.asList(new Pair<>(Runes.NATURE_RUNE, 1), new Pair<>(Runes.FIRE_RUNE, 3))),
    WATER_BOLT("Water Bolt", Magic.Book.STANDARD, Magic.WATER_BOLT, 23, 16.5, Type.COMBAT,
            Arrays.asList(new Pair<>(Runes.CHAOS_RUNE, 1), new Pair<>(Runes.AIR_RUNE, 2), new Pair<>(Runes.WATER_RUNE, 2))),
    BATTLEFRONT_TELEPORT("Battlefront Teleport", Magic.Book.ARCEUUS, Magic.Arceuus.BATTLEFRONT_TELEPORT, 23,19,Type.TELEPORT,
            Arrays.asList(new Pair<>(Runes.LAW_RUNE, 1), new Pair<>(Runes.FIRE_RUNE,1),new Pair<>(Runes.EARTH_RUNE,1))),
    BOLT_PEARL("Enchant Crossbow Bolt", Magic.Book.STANDARD, Magic.ENCHANT_CROSSBOW_BOLT, 24, 29, Type.ENCHANTMENT,
            Arrays.asList(new Pair<>(Runes.COSMIC_RUNE, 1), new Pair<>(Runes.WATER_RUNE, 2))),
    VARROCK_TELEPORT("Varrock Teleport", Magic.Book.STANDARD, Magic.VARROCK_TELEPORT, 25, 35, Type.TELEPORT,
            Arrays.asList(new Pair<>(Runes.LAW_RUNE, 1), new Pair<>(Runes.AIR_RUNE, 3), new Pair<>(Runes.FIRE_RUNE, 1))),
    //LVL_2_ENCHANT("Lvl-2 Enchant", Magic.Book.STANDARD, Magic.LVL_2_ENCHANT, 27, 37, Type.ENCHANTMENT, null),
    BOLT_EMERALD("Enchant Crossbow Bolt", Magic.Book.STANDARD, Magic.ENCHANT_CROSSBOW_BOLT, 27, 37, Type.ENCHANTMENT,
            Arrays.asList(new Pair<>(Runes.NATURE_RUNE, 1), new Pair<>(Runes.COSMIC_RUNE, 1), new Pair<>(Runes.AIR_RUNE, 3))),
    MIND_ALTAR_TELEPORT("Mind Altar Teleport", Magic.Book.ARCEUUS, Magic.Arceuus.MIND_ALTAR_TELEPORT, 28, 22, Type.TELEPORT,
            Arrays.asList(new Pair<>(Runes.LAW_RUNE, 1), new Pair<>(Runes.MIND_RUNE, 2))),
    EARTH_BOLT("Earth Bolt", Magic.Book.STANDARD, Magic.EARTH_BOLT, 29, 19.5, Type.COMBAT,
            Arrays.asList(new Pair<>(Runes.CHAOS_RUNE, 1), new Pair<>(Runes.AIR_RUNE, 2), new Pair<>(Runes.EARTH_RUNE, 3))),
    BOLT_R_TOPAZ("Enchant Crossbow Bolt", Magic.Book.STANDARD, Magic.ENCHANT_CROSSBOW_BOLT, 29, 33, Type.ENCHANTMENT,
            Arrays.asList(new Pair<>(Runes.COSMIC_RUNE, 1), new Pair<>(Runes.FIRE_RUNE, 2))),
    LUMBRIDGE_TELEPORT("Lumbridge Teleport", Magic.Book.STANDARD, Magic.LUMBRIDGE_TELEPORT, 31, 41, Type.TELEPORT,
            Arrays.asList(new Pair<>(Runes.LAW_RUNE, 1), new Pair<>(Runes.AIR_RUNE, 3), new Pair<>(Runes.EARTH_RUNE, 1))),
    TELEKINETIC_GRAB("Telekinetic Grab", Magic.Book.STANDARD, Magic.TELEKINETIC_GRAB, 33, 43, Type.SKILLING,
            Arrays.asList(new Pair<>(Runes.LAW_RUNE, 1), new Pair<>(Runes.AIR_RUNE, 1))),
    RESPAWN_TELEPORT("Respawn Teleport", Magic.Book.ARCEUUS, Magic.Arceuus.RESPAWN_TELEPORT, 34, 27, Type.TELEPORT,
            Arrays.asList(new Pair<>(Runes.SOUL_RUNE, 1), new Pair<>(Runes.LAW_RUNE, 1))),
    FIRE_BOLT("Fire Bolt", Magic.Book.STANDARD, Magic.FIRE_BOLT, 35, 22.5, Type.COMBAT,
            Arrays.asList(new Pair<>(Runes.CHAOS_RUNE, 1), new Pair<>(Runes.AIR_RUNE, 3), new Pair<>(Runes.FIRE_RUNE, 4))),
    FALADOR_TELEPORT("Falador Teleport", Magic.Book.STANDARD, Magic.FALADOR_TELEPORT, 37, 47, Type.TELEPORT,
            Arrays.asList(new Pair<>(Runes.LAW_RUNE, 1), new Pair<>(Runes.AIR_RUNE, 3), new Pair<>(Runes.WATER_RUNE, 1))),
    CRUMBLE_UNDEAD("Crumble Undead", Magic.Book.STANDARD, Magic.CRUMBLE_UNDEAD, 39, 24.5, Type.COMBAT,
            Arrays.asList(new Pair<>(Runes.CHAOS_RUNE, 1), new Pair<>(Runes.EARTH_RUNE, 2), new Pair<>(Runes.AIR_RUNE, 2))),
    TELEPORT_TO_HOUSE("Teleport to House", Magic.Book.STANDARD, Magic.TELEPORT_TO_HOUSE, 40, 30, Type.TELEPORT,
            Arrays.asList(new Pair<>(Runes.LAW_RUNE, 1), new Pair<>(Runes.AIR_RUNE, 1), new Pair<>(Runes.EARTH_RUNE, 1))),
    SALVE_GRAVEYARD_TELEPORT("Salve Graveyard Teleport", Magic.Book.ARCEUUS, Magic.Arceuus.SALVE_GRAVEYARD_TELEPORT, 40, 30, Type.TELEPORT,
            Arrays.asList(new Pair<>(Runes.SOUL_RUNE, 2), new Pair<>(Runes.LAW_RUNE, 1))),
    WIND_BLAST("Wind Blast", Magic.Book.STANDARD, Magic.WIND_BLAST, 41, 25.5, Type.COMBAT,
            Arrays.asList(new Pair<>(Runes.DEATH_RUNE, 1), new Pair<>(Runes.AIR_RUNE, 3))),
    SUPERHEAT_ITEM("Superheat Item", Magic.Book.STANDARD, Magic.SUPERHEAT_ITEM, 43, 53, Type.SKILLING,
            Arrays.asList(new Pair<>(Runes.NATURE_RUNE, 1), new Pair<>(Runes.FIRE_RUNE, 4))),
    CAMELOT_TELEPORT("Camelot Teleport", Magic.Book.STANDARD, Magic.CAMELOT_TELEPORT, 45, 55.5, Type.TELEPORT,
            Arrays.asList(new Pair<>(Runes.LAW_RUNE, 1), new Pair<>(Runes.AIR_RUNE, 5))),
    WATER_BLAST("Water Blast", Magic.Book.STANDARD, Magic.WATER_BLAST, 47, 28.5, Type.COMBAT,
            Arrays.asList(new Pair<>(Runes.DEATH_RUNE, 1), new Pair<>(Runes.AIR_RUNE, 3), new Pair<>(Runes.WATER_RUNE, 3))),
    FENKENSTRAINS_CASTLE_TELEPORT("Frankenstein's Castle Teleport", Magic.Book.ARCEUUS, Magic.Arceuus.FENKENSTRAINS_CASTLE_TELEPORT, 48, 50, Type.TELEPORT,
            Arrays.asList(new Pair<>(Runes.SOUL_RUNE, 1), new Pair<>(Runes.LAW_RUNE, 1), new Pair<>(Runes.EARTH_RUNE, 1))),
    KOUREND_CASTLE_TELEPORT("Teleport to Kourend", Magic.Book.STANDARD, Magic.KOUREND_CASTLE_TELEPORT, 48, 58, Type.TELEPORT,
            Arrays.asList(new Pair<>(Runes.LAW_RUNE, 2), new Pair<>(Runes.FIRE_RUNE, 1), new Pair<>(Runes.WATER_RUNE, 1))),
    // LVL_3_ENCHANT("Lvl-3 Enchant",Magic.Book.STANDARD, Magic.LVL_3_ENCHANT, 49,59,Type.ENCHANTMENT,null),
    BOLT_RUBY("Enchant Crossbow Bolt", Magic.Book.STANDARD, Magic.ENCHANT_CROSSBOW_BOLT, 49, 59, Type.ENCHANTMENT,
            Arrays.asList(new Pair<>(Runes.BLOOD_RUNE, 1), new Pair<>(Runes.COSMIC_RUNE, 1), new Pair<>(Runes.FIRE_RUNE, 5))),
//    IBAN_BLAST("Iban's Blast", Magic.Book.STANDARD, Magic.IBAN_BLAST, 50, 30, Type.COMBAT,
//            Arrays.asList(new Pair<>(Runes.DEATH_RUNE, 1), new Pair<>(Runes.FIRE_RUNE, 5)), true, Staff.IBAN_STAFF, Staff.IBAN_STAFF_U),
//    MAGIC_DART("Magic Dart", Magic.Book.STANDARD, Magic.MAGIC_DART, 50, 30, Type.COMBAT,
//            Arrays.asList(new Pair<>(Runes.DEATH_RUNE, 1), new Pair<>(Runes.MIND_RUNE, 4)), true, Staff.SLAYER_STAFF, Staff.SLAYER_STAFF_E),
    SMOKE_RUSH("Smoke Rush", Magic.Book.ANCIENT, Magic.Ancient.SMOKE_RUSH, 50, 30, Type.COMBAT,
            Arrays.asList(new Pair<>(Runes.DEATH_RUNE, 2), new Pair<>(Runes.CHAOS_RUNE, 2), new Pair<>(Runes.FIRE_RUNE, 1), new Pair<>(Runes.AIR_RUNE, 1))),
    SNARE("Snare", Magic.Book.STANDARD, Magic.SNARE, 50, 60, Type.COMBAT,
            Arrays.asList(new Pair<>(Runes.NATURE_RUNE, 3), new Pair<>(Runes.EARTH_RUNE, 4), new Pair<>(Runes.WATER_RUNE, 4))),
    ARDOUGNE_TELEPORT("Ardougne Teleport", Magic.Book.STANDARD, Magic.ARDOUGNE_TELEPORT, 51, 61, Type.TELEPORT,
            Arrays.asList(new Pair<>(Runes.LAW_RUNE, 2), new Pair<>(Runes.WATER_RUNE, 2))),
    SHADOW_RUSH("Shadow Rush", Magic.Book.ANCIENT, Magic.Ancient.SMOKE_RUSH, 52, 32, Type.COMBAT,
            Arrays.asList(new Pair<>(Runes.SOUL_RUNE, 1), new Pair<>(Runes.DEATH_RUNE, 2), new Pair<>(Runes.CHAOS_RUNE, 2), new Pair<>(Runes.AIR_RUNE, 1))),
    EARTH_BLAST("Earth Blast", Magic.Book.STANDARD, Magic.EARTH_BLAST, 53, 31.5, Type.COMBAT,
            Arrays.asList(new Pair<>(Runes.DEATH_RUNE, 1), new Pair<>(Runes.EARTH_RUNE, 4), new Pair<>(Runes.AIR_RUNE, 3))),
    //Paddewwa = Edgeville dungeon entrance
    PADDEWWA_TELEPORT("Paddewwa Teleport", Magic.Book.ANCIENT, Magic.Ancient.PADDEWWA_TELEPORT, 54, 64, Type.TELEPORT,
            Arrays.asList(new Pair<>(Runes.LAW_RUNE, 2), new Pair<>(Runes.FIRE_RUNE, 1), new Pair<>(Runes.AIR_RUNE, 1))),
    HIGH_ALCHEMY("High Level Alchemy", Magic.Book.STANDARD, Magic.HIGH_LEVEL_ALCHEMY, 55, 65, Type.SKILLING,
            Arrays.asList(new Pair<>(Runes.NATURE_RUNE, 1), new Pair<>(Runes.FIRE_RUNE, 5))),
    BLOOD_RUSH("Blood Rush", Magic.Book.ANCIENT, Magic.Ancient.BLOOD_RUSH, 56, 33, Type.COMBAT,
            Arrays.asList(new Pair<>(Runes.BLOOD_RUNE, 1), new Pair<>(Runes.DEATH_RUNE, 2), new Pair<>(Runes.CHAOS_RUNE, 2))),
    CHARGE_WATER_ORB("Charge Water Orb", Magic.Book.STANDARD, Magic.CHARGE_WATER_ORB, 56, 56, Type.ENCHANTMENT,
            Arrays.asList(new Pair<>(Runes.COSMIC_RUNE, 3), new Pair<>(Runes.WATER_RUNE, 30))),
    // LVL_4_ENCHANT("Lvl-4 Enchant", Magic.Book.STANDARD, Magic.LVL_4_ENCHANT, 57, 67, Type.ENCHANTMENT,null),
    BOLT_DIAMOND("Enchant Crossbow Bolt", Magic.Book.STANDARD, Magic.ENCHANT_CROSSBOW_BOLT, 57, 67, Type.ENCHANTMENT,
            Arrays.asList(new Pair<>(Runes.LAW_RUNE, 2), new Pair<>(Runes.COSMIC_RUNE, 1), new Pair<>(Runes.EARTH_RUNE, 10))),
    ICE_RUSH("Ice Rush", Magic.Book.ANCIENT, Magic.Ancient.ICE_RUSH, 58, 34, Type.COMBAT,
            Arrays.asList(new Pair<>(Runes.DEATH_RUNE, 2), new Pair<>(Runes.CHAOS_RUNE, 2), new Pair<>(Runes.WATER_RUNE, 4))),
    WATCHTOWER_TELEPORT("Watchtower Teleport", Magic.Book.STANDARD, Magic.WATCHTOWER_TELEPORT, 58, 68, Type.TELEPORT,
            Arrays.asList(new Pair<>(Runes.LAW_RUNE, 2), new Pair<>(Runes.EARTH_RUNE, 2))),
    FIRE_BLAST("Fire Blast", Magic.Book.STANDARD, Magic.FIRE_BLAST, 59, 34.5, Type.COMBAT,
            Arrays.asList(new Pair<>(Runes.DEATH_RUNE, 1), new Pair<>(Runes.FIRE_RUNE, 5), new Pair<>(Runes.AIR_RUNE, 4))),
    BONES_PEACHES("Bones to Peaches", Magic.Book.STANDARD, Magic.BONES_TO_PEACHES, 60, 65, Type.SKILLING,
            Arrays.asList(new Pair<>(Runes.NATURE_RUNE, 2), new Pair<>(Runes.EARTH_RUNE, 2), new Pair<>(Runes.WATER_RUNE, 4))),
    CHARGE_EARTH_ORB("Charge Earth Orb", Magic.Book.STANDARD, Magic.CHARGE_EARTH_ORB, 60, 70, Type.ENCHANTMENT,
            Arrays.asList(new Pair<>(Runes.COSMIC_RUNE, 3), new Pair<>(Runes.EARTH_RUNE, 30))),
//    SARADOMIN_STRIKE("Saradomin Strike", Magic.Book.STANDARD, Magic.SARADOMIN_STRIKE, 60, 35, Type.COMBAT,
//            Arrays.asList(new Pair<>(Runes.BLOOD_RUNE, 2), new Pair<>(Runes.FIRE_RUNE, 2), new Pair<>(Runes.AIR_RUNE, 4)), true, Staff.SARADOMIN_STAFF),
//    FLAMES_ZAMORAK("Flames of Zamorak", Magic.Book.STANDARD, Magic.FLAMES_OF_ZAMORAK, 60, 35, Type.COMBAT,
//            Arrays.asList(new Pair<>(Runes.BLOOD_RUNE, 2), new Pair<>(Runes.FIRE_RUNE, 4), new Pair<>(Runes.AIR_RUNE, 1)), true, Staff.ZAMORAK_STAFF),
//    CLAWS_GUTHIX("Claws of Guthix", Magic.Book.STANDARD, Magic.CLAWS_OF_GUTHIX, 60, 35, Type.COMBAT,
//            Arrays.asList(new Pair<>(Runes.BLOOD_RUNE, 2), new Pair<>(Runes.FIRE_RUNE, 1), new Pair<>(Runes.AIR_RUNE, 4)), true, Staff.GUTHIX_STAFF),
    //Senntisten - Digsite
    SENNTISTEN_TELEPORT("Senntisten Teleport", Magic.Book.ANCIENT, Magic.Ancient.SENNTISTEN_TELEPORT, 60, 70, Type.TELEPORT,
            Arrays.asList(new Pair<>(Runes.SOUL_RUNE, 1), new Pair<>(Runes.LAW_RUNE, 2))),
    TROLLHEIM_TELEPORT("Trollheim Teleport", Magic.Book.STANDARD, Magic.TROLLHEIM_TELEPORT, 61, 68, Type.TELEPORT,
            Arrays.asList(new Pair<>(Runes.LAW_RUNE, 2), new Pair<>(Runes.FIRE_RUNE, 2))),
    WEST_ARDOUGNE_TELEPORT("West Ardougne Teleport", Magic.Book.ARCEUUS, Magic.Arceuus.WEST_ARDOUGNE_TELEPORT, 61, 68, Type.TELEPORT,
            Arrays.asList(new Pair<>(Runes.SOUL_RUNE, 2), new Pair<>(Runes.LAW_RUNE, 2))),
    SMOKE_BURST("Smoke Burst", Magic.Book.ANCIENT, Magic.Ancient.SMOKE_BURST, 62, 36, Type.COMBAT,
            Arrays.asList(new Pair<>(Runes.DEATH_RUNE, 2), new Pair<>(Runes.CHAOS_RUNE, 4), new Pair<>(Runes.FIRE_RUNE, 2), new Pair<>(Runes.AIR_RUNE, 2))),
    WIND_WAVE("Wind Wave", Magic.Book.STANDARD, Magic.WIND_WAVE, 62, 36, Type.COMBAT,
            Arrays.asList(new Pair<>(Runes.BLOOD_RUNE, 1), new Pair<>(Runes.AIR_RUNE, 5))),
    CHARGE_FIRE_ORB("Charge Fire Orb", Magic.Book.STANDARD, Magic.CHARGE_FIRE_ORB, 63, 73, Type.ENCHANTMENT,
            Arrays.asList(new Pair<>(Runes.COSMIC_RUNE, 3), new Pair<>(Runes.FIRE_RUNE, 30))),
    SHADOW_BURST("Shadow Burst", Magic.Book.ANCIENT, Magic.Ancient.SHADOW_BURST, 64, 37, Type.COMBAT,
            Arrays.asList(new Pair<>(Runes.SOUL_RUNE, 2), new Pair<>(Runes.DEATH_RUNE, 4), new Pair<>(Runes.CHAOS_RUNE, 4), new Pair<>(Runes.AIR_RUNE, 1))),
    BAKE_PIE("Bake Pie", Magic.Book.LUNAR, Magic.Lunar.BAKE_PIE, 65, 60, Type.SKILLING,
            Arrays.asList(new Pair<>(Runes.ASTRAL_RUNE, 1), new Pair<>(Runes.FIRE_RUNE, 5), new Pair<>(Runes.WATER_RUNE, 4))),
    GEOMANCY("Geomancy", Magic.Book.LUNAR, Magic.Lunar.GEOMANCY, 65, 60, Type.SKILLING,
            Arrays.asList(new Pair<>(Runes.NATURE_RUNE, 3), new Pair<>(Runes.ASTRAL_RUNE, 3), new Pair<>(Runes.EARTH_RUNE, 8))),
    WATER_WAVE("Water Wave", Magic.Book.STANDARD, Magic.WATER_WAVE, 65, 37.5, Type.COMBAT,
            Arrays.asList(new Pair<>(Runes.BLOOD_RUNE, 1), new Pair<>(Runes.WATER_RUNE, 7), new Pair<>(Runes.AIR_RUNE, 5))),
    HARMONY_ISLAND_TELEPORT("Harmony Island Teleport", Magic.Book.ARCEUUS, Magic.Arceuus.HARMONY_ISLAND_TELEPORT, 65, 75, Type.TELEPORT,
            Arrays.asList(new Pair<>(Runes.SOUL_RUNE, 1), new Pair<>(Runes.LAW_RUNE, 1), new Pair<>(Runes.NATURE_RUNE, 1))),
    CHARGE_AIR_ORB("Charge Air Orb", Magic.Book.STANDARD, Magic.CHARGE_AIR_ORB, 66, 76, Type.ENCHANTMENT,
            Arrays.asList(new Pair<>(Runes.COSMIC_RUNE, 3), new Pair<>(Runes.AIR_RUNE, 30))),
    CURE_PLANT("Cure Plant", Magic.Book.LUNAR, Magic.Lunar.CURE_PLANT, 66, 60, Type.SKILLING,
            Arrays.asList(new Pair<>(Runes.ASTRAL_RUNE, 1), new Pair<>(Runes.EARTH_RUNE, 8))),
    //Kharyrll - canafis -7
    KHARYRLL_TELEPORT("Kharyrll Teleport", Magic.Book.ANCIENT, Magic.Ancient.KHARYRLL_TELEPORT, 66, 76, Type.TELEPORT,
            Arrays.asList(new Pair<>(Runes.BLOOD_RUNE, 1), new Pair<>(Runes.LAW_RUNE, 2))),
    VULNERABILITY("Vulnerability", Magic.Book.STANDARD, Magic.VULNERABILITY, 66, 76, Type.COMBAT,
            Arrays.asList(new Pair<>(Runes.SOUL_RUNE, 1), new Pair<>(Runes.EARTH_RUNE, 5), new Pair<>(Runes.WATER_RUNE, 5))),
    MONSTER_EXAMINE("Monster Examine", Magic.Book.LUNAR, Magic.Lunar.MONSTER_EXAMINE, 66, 61, Type.SKILLING,
            Arrays.asList(new Pair<>(Runes.COSMIC_RUNE, 1), new Pair<>(Runes.ASTRAL_RUNE, 1), new Pair<>(Runes.MIND_RUNE, 1))),
    NPC_CONTACT("NPC Contact", Magic.Book.LUNAR, Magic.Lunar.NPC_CONTACT, 67, 63, Type.SKILLING,
            Arrays.asList(new Pair<>(Runes.COSMIC_RUNE, 1), new Pair<>(Runes.ASTRAL_RUNE, 1), new Pair<>(Runes.AIR_RUNE, 2))),
    BLOOD_BURST("Blood Burst", Magic.Book.ANCIENT, Magic.Ancient.BLOOD_BURST, 68, 39, Type.COMBAT,
            Arrays.asList(new Pair<>(Runes.BLOOD_RUNE, 2), new Pair<>(Runes.DEATH_RUNE, 2), new Pair<>(Runes.CHAOS_RUNE, 4))),
    CURE_OTHER("Cure Other", Magic.Book.LUNAR, Magic.Lunar.CURE_OTHER, 68, 65, Type.COMBAT,
            Arrays.asList(new Pair<>(Runes.LAW_RUNE, 1), new Pair<>(Runes.ASTRAL_RUNE, 1), new Pair<>(Runes.EARTH_RUNE, 10))),
    // LVL_5_ENCHANT("Lvl-5 Enchant", Magic.Book.STANDARD, Magic.LVL_5_ENCHANT, 68, 78, Type.ENCHANTMENT,)
    BOLT_DRAGONSTONE("Enchant Crossbow Bolt", Magic.Book.STANDARD, Magic.ENCHANT_CROSSBOW_BOLT, 68, 78, Type.ENCHANTMENT,
            Arrays.asList(new Pair<>(Runes.SOUL_RUNE, 1), new Pair<>(Runes.COSMIC_RUNE, 1), new Pair<>(Runes.EARTH_RUNE, 15))),
    HUMIDIFY("Humidify", Magic.Book.LUNAR, Magic.Lunar.HUMIDIFY, 68, 65, Type.SKILLING,
            Arrays.asList(new Pair<>(Runes.ASTRAL_RUNE, 1), new Pair<>(Runes.FIRE_RUNE, 1), new Pair<>(Runes.WATER_RUNE, 3))),
    MOONCLAN_TELEPORT("Moonclan Teleport", Magic.Book.LUNAR, Magic.Lunar.MOONCLAN_TELEPORT, 69, 66, Type.TELEPORT,
            Arrays.asList(new Pair<>(Runes.LAW_RUNE, 1), new Pair<>(Runes.ASTRAL_RUNE, 2), new Pair<>(Runes.EARTH_RUNE, 2))),
    EARTH_WAVE("Earth Wave", Magic.Book.STANDARD, Magic.EARTH_WAVE, 70, 40, Type.COMBAT,
            Arrays.asList(new Pair<>(Runes.BLOOD_RUNE, 1), new Pair<>(Runes.EARTH_RUNE, 7), new Pair<>(Runes.AIR_RUNE, 5))),
    ICE_BURST("Ice Burst", Magic.Book.ANCIENT, Magic.Ancient.ICE_BURST, 70, 40, Type.COMBAT,
            Arrays.asList(new Pair<>(Runes.DEATH_RUNE, 2), new Pair<>(Runes.CHAOS_RUNE, 4), new Pair<>(Runes.WATER_RUNE, 4))),
    GROUP_MOONCLAN("Tele Group Moonclan", Magic.Book.LUNAR, Magic.Lunar.TELE_GROUP_MOONCLAN, 70, 67, Type.TELEPORT,
            Arrays.asList(new Pair<>(Runes.LAW_RUNE, 1), new Pair<>(Runes.ASTRAL_RUNE, 2), new Pair<>(Runes.EARTH_RUNE, 4))),
    CURE_ME("Cure Me", Magic.Book.LUNAR, Magic.Lunar.CURE_ME, 71, 69, Type.COMBAT,
            Arrays.asList(new Pair<>(Runes.LAW_RUNE, 1), new Pair<>(Runes.COSMIC_RUNE, 2), new Pair<>(Runes.ASTRAL_RUNE, 2))),
    HUNTER_KIT("Hunter Kit", Magic.Book.LUNAR, Magic.Lunar.HUNTER_KIT, 71, 70, Type.SKILLING,
            Arrays.asList(new Pair<>(Runes.ASTRAL_RUNE, 2), new Pair<>(Runes.EARTH_RUNE, 2))),
    CEMETERY_TELEPORT("Cemetery Teleport", Magic.Book.ARCEUUS, Magic.Arceuus.CEMETERY_TELEPORT, 71, 82, Type.TELEPORT,
            Arrays.asList(new Pair<>(Runes.SOUL_RUNE, 1), new Pair<>(Runes.BLOOD_RUNE, 1), new Pair<>(Runes.LAW_RUNE, 1))),
    OURANIA_TELEPORT("Ourania Teleport", Magic.Book.LUNAR, Magic.Lunar.OURANIA_TELEPORT, 71, 69, Type.TELEPORT,
            Arrays.asList(new Pair<>(Runes.LAW_RUNE, 1), new Pair<>(Runes.ASTRAL_RUNE, 2), new Pair<>(Runes.EARTH_RUNE, 6))),
    LASSAR_TELEPORT("Lassar Teleport", Magic.Book.ANCIENT, Magic.Ancient.LASSAR_TELEPORT, 72, 82, Type.TELEPORT,
            Arrays.asList(new Pair<>(Runes.LAW_RUNE, 2), new Pair<>(Runes.WATER_RUNE, 4))),
    WATERBIRTH_TELEPORT("Waterbirth Teleport", Magic.Book.LUNAR, Magic.Lunar.WATERBIRTH_TELEPORT, 72, 71, Type.TELEPORT,
            Arrays.asList(new Pair<>(Runes.LAW_RUNE, 1), new Pair<>(Runes.ASTRAL_RUNE, 2), new Pair<>(Runes.WATER_RUNE, 1))),
    ENFEEBLE("Enfeeble", Magic.Book.STANDARD, Magic.ENFEEBLE, 73, 83, Type.COMBAT,
            Arrays.asList(new Pair<>(Runes.SOUL_RUNE, 1), new Pair<>(Runes.EARTH_RUNE, 8), new Pair<>(Runes.WATER_RUNE, 8))),
    GROUP_WATERBIRTH("Tele Group Waterbirth", Magic.Book.LUNAR, Magic.Lunar.TELE_GROUP_WATERBIRTH, 73, 72, Type.TELEPORT,
            Arrays.asList(new Pair<>(Runes.LAW_RUNE, 1), new Pair<>(Runes.ASTRAL_RUNE, 2), new Pair<>(Runes.WATER_RUNE, 5))),
    CURE_GROUP("Cure Group", Magic.Book.LUNAR, Magic.Lunar.CURE_GROUP, 74, 74, Type.COMBAT,
            Arrays.asList(new Pair<>(Runes.LAW_RUNE, 2), new Pair<>(Runes.COSMIC_RUNE, 2), new Pair<>(Runes.ASTRAL_RUNE, 2))),
    SMOKE_BLITZ("Smoke Blitz", Magic.Book.ANCIENT, Magic.Ancient.SMOKE_BLITZ, 74, 42, Type.COMBAT,
            Arrays.asList(new Pair<>(Runes.BLOOD_RUNE, 2), new Pair<>(Runes.DEATH_RUNE, 2), new Pair<>(Runes.FIRE_RUNE, 2), new Pair<>(Runes.AIR_RUNE, 2))),
    TELEOTHER_LUMBRIDGE("Teleother Lumbridge", Magic.Book.STANDARD, Magic.TELEOTHER_LUMBRIDGE, 74, 84, Type.TELEPORT,
            Arrays.asList(new Pair<>(Runes.SOUL_RUNE, 1), new Pair<>(Runes.LAW_RUNE, 1), new Pair<>(Runes.EARTH_RUNE, 1))),
    BARBARIAN_TELEPORT("Barbarian Teleport", Magic.Book.LUNAR, Magic.Lunar.BARBARIAN_TELEPORT, 75, 76, Type.TELEPORT,
            Arrays.asList(new Pair<>(Runes.LAW_RUNE, 2), new Pair<>(Runes.ASTRAL_RUNE, 2), new Pair<>(Runes.FIRE_RUNE, 3))),
    FIRE_WAVE("Fire Wave", Magic.Book.STANDARD, Magic.FIRE_WAVE, 75, 42.5, Type.COMBAT,
            Arrays.asList(new Pair<>(Runes.BLOOD_RUNE, 1), new Pair<>(Runes.FIRE_RUNE, 7), new Pair<>(Runes.AIR_RUNE, 5))),
    STAT_SPY("Stat Spy", Magic.Book.LUNAR, Magic.Lunar.STAT_SPY, 75, 76, Type.COMBAT,
            Arrays.asList(new Pair<>(Runes.COSMIC_RUNE, 1), new Pair<>(Runes.ASTRAL_RUNE, 2), new Pair<>(Runes.BODY_RUNE, 5))),
    SPIN_FLAX("Spin Flax", Magic.Book.LUNAR, Magic.Lunar.SPIN_FLAX, 76, 75, Type.SKILLING,
            Arrays.asList(new Pair<>(Runes.NATURE_RUNE, 2), new Pair<>(Runes.ASTRAL_RUNE, 1), new Pair<>(Runes.AIR_RUNE, 5))),
    GROUP_BARBARIAN("Tele Group Barbarian", Magic.Book.LUNAR, Magic.Lunar.TELE_GROUP_BARBARIAN, 76, 77, Type.TELEPORT,
            Arrays.asList(new Pair<>(Runes.LAW_RUNE, 2), new Pair<>(Runes.ASTRAL_RUNE, 6), new Pair<>(Runes.FIRE_RUNE, 6))),
    SHADOW_BLITZ("Shadow Blitz", Magic.Book.ANCIENT, Magic.Ancient.SHADOW_BLITZ, 76, 43, Type.COMBAT,
            Arrays.asList(new Pair<>(Runes.SOUL_RUNE, 2), new Pair<>(Runes.DEATH_RUNE, 2), new Pair<>(Runes.CHAOS_RUNE, 2), new Pair<>(Runes.AIR_RUNE, 2))),
    SUPERGLASS("Superglass Make", Magic.Book.LUNAR, Magic.Lunar.SUPERGLASS_MAKE, 77, 78, Type.SKILLING,
            Arrays.asList(new Pair<>(Runes.ASTRAL_RUNE, 2), new Pair<>(Runes.FIRE_RUNE, 6), new Pair<>(Runes.AIR_RUNE, 10))),
    DAREEYAK_TELEPORT("Dareeyak Teleport", Magic.Book.ANCIENT, Magic.Ancient.DAREEYAK_TELEPORT, 78, 88, Type.TELEPORT,
            Arrays.asList(new Pair<>(Runes.LAW_RUNE, 2), new Pair<>(Runes.FIRE_RUNE, 3), new Pair<>(Runes.AIR_RUNE, 2))),
    KHAZARD_TELEPORT("Khazard Teleport", Magic.Book.LUNAR, Magic.Lunar.KHAZARD_TELEPORT, 78, 80, Type.TELEPORT,
            Arrays.asList(new Pair<>(Runes.LAW_RUNE, 2), new Pair<>(Runes.ASTRAL_RUNE, 2), new Pair<>(Runes.WATER_RUNE, 4))),
    TAN_LEATHER("Tan Leather", Magic.Book.LUNAR, Magic.Lunar.TAN_LEATHER, 78, 81, Type.SKILLING,
            Arrays.asList(new Pair<>(Runes.NATURE_RUNE, 1), new Pair<>(Runes.ASTRAL_RUNE, 2), new Pair<>(Runes.FIRE_RUNE, 5))),
    RESURRECT_CROP("Resurrect Crops", Magic.Book.ARCEUUS, Magic.Arceuus.RESURRECT_CROPS, 78, 90, Type.SKILLING,
            Arrays.asList(new Pair<>(Runes.SOUL_RUNE, 8), new Pair<>(Runes.BLOOD_RUNE, 8), new Pair<>(Runes.NATURE_RUNE, 12), new Pair<>(Runes.EARTH_RUNE, 25))),
    ENTANGLE("Entangle", Magic.Book.STANDARD, Magic.ENTANGLE, 79, 89, Type.COMBAT,
            Arrays.asList(new Pair<>(Runes.NATURE_RUNE, 4), new Pair<>(Runes.EARTH_RUNE, 5), new Pair<>(Runes.WATER_RUNE, 5))),
    GROUP_KHAZARD("Tele Group Khazard", Magic.Book.LUNAR, Magic.Lunar.TELE_GROUP_KHAZARD, 79, 81, Type.TELEPORT,
            Arrays.asList(new Pair<>(Runes.LAW_RUNE, 2), new Pair<>(Runes.ASTRAL_RUNE, 2), new Pair<>(Runes.WATER_RUNE, 8))),
    DREAM("Dream", Magic.Book.LUNAR, Magic.Lunar.DREAM, 79, 82, Type.SKILLING,
            Arrays.asList(new Pair<>(Runes.COSMIC_RUNE, 1), new Pair<>(Runes.ASTRAL_RUNE, 2), new Pair<>(Runes.BODY_RUNE, 5))),
    BLOOD_BLITZ("Blood Blitz", Magic.Book.ANCIENT, Magic.Ancient.BLOOD_BLITZ, 80, 45, Type.COMBAT,
            Arrays.asList(new Pair<>(Runes.BLOOD_RUNE, 4), new Pair<>(Runes.DEATH_RUNE, 2))),
    STUN("Stun", Magic.Book.STANDARD, Magic.STUN, 80, 90, Type.COMBAT,
            Arrays.asList(new Pair<>(Runes.SOUL_RUNE, 1), new Pair<>(Runes.EARTH_RUNE, 12), new Pair<>(Runes.WATER_RUNE, 12))),
    STRING_JEWELRY("String Jewelry", Magic.Book.LUNAR, Magic.Lunar.STRING_JEWELLERY, 80, 83, Type.SKILLING,
            Arrays.asList(new Pair<>(Runes.ASTRAL_RUNE, 2), new Pair<>(Runes.EARTH_RUNE, 10), new Pair<>(Runes.WATER_RUNE, 5))),
    CHARGE("Charge", Magic.Book.STANDARD, Magic.CHARGE, 80, 180, Type.COMBAT,
            Arrays.asList(new Pair<>(Runes.BLOOD_RUNE, 3), new Pair<>(Runes.FIRE_RUNE, 3), new Pair<>(Runes.AIR_RUNE, 3))),
    RESTORE_POT_SHARE("Stat Restore Pot Share", Magic.Book.LUNAR, Magic.Lunar.STAT_RESTORE_POT_SHARE, 81, 84, Type.COMBAT,
            Arrays.asList(new Pair<>(Runes.ASTRAL_RUNE, 2), new Pair<>(Runes.EARTH_RUNE, 10), new Pair<>(Runes.WATER_RUNE, 10))),
    WIND_SURGE("Wind Surge", Magic.Book.STANDARD, Magic.WIND_SURGE, 81, 44.5, Type.COMBAT,
            Arrays.asList(new Pair<>(Runes.WRATH_RUNE, 1), new Pair<>(Runes.AIR_RUNE, 7))),
    ICE_BLITZ("Ice Blitz", Magic.Book.ANCIENT, Magic.Ancient.ICE_BLITZ, 82, 46, Type.COMBAT,
            Arrays.asList(new Pair<>(Runes.BLOOD_RUNE, 2), new Pair<>(Runes.DEATH_RUNE, 2), new Pair<>(Runes.WATER_RUNE, 3))),
    MAGIC_IMBUE("Magic Imbue", Magic.Book.LUNAR, Magic.Lunar.MAGIC_IMBUE, 82, 86, Type.SKILLING,
            Arrays.asList(new Pair<>(Runes.ASTRAL_RUNE, 2), new Pair<>(Runes.FIRE_RUNE, 7), new Pair<>(Runes.WATER_RUNE, 7))),
    TELEOTHER_FALADOR("Teleother Falador", Magic.Book.STANDARD, Magic.TELEOTHER_FALADOR, 82, 92, Type.TELEPORT,
            Arrays.asList(new Pair<>(Runes.SOUL_RUNE, 1), new Pair<>(Runes.LAW_RUNE, 1), new Pair<>(Runes.WATER_RUNE, 1))),
    FERTILE_SOIL("Fertile Soil", Magic.Book.LUNAR, Magic.Lunar.FERTILE_SOIL, 83, 87, Type.SKILLING,
            Arrays.asList(new Pair<>(Runes.NATURE_RUNE, 2), new Pair<>(Runes.ASTRAL_RUNE, 3), new Pair<>(Runes.EARTH_RUNE, 15))),
    BARROWS_TELEPORT("Barrows Teleport", Magic.Book.ARCEUUS, Magic.Arceuus.BARROWS_TELEPORT, 83, 90, Type.TELEPORT,
            Arrays.asList(new Pair<>(Runes.SOUL_RUNE, 2), new Pair<>(Runes.BLOOD_RUNE, 1), new Pair<>(Runes.LAW_RUNE, 2))),
    BOOST_POT_SHARE("Boost Potion Share", Magic.Book.LUNAR, Magic.Lunar.BOOST_POTION_SHARE, 84, 88, Type.COMBAT,
            Arrays.asList(new Pair<>(Runes.ASTRAL_RUNE, 3), new Pair<>(Runes.EARTH_RUNE, 12), new Pair<>(Runes.WATER_RUNE, 10))),
    //Carrallangar - Graveyard of shadows -10
    CARRALLANGAR_TELEPORT("Carrallangar Teleport", Magic.Book.ANCIENT, Magic.Ancient.CARRALLANGAR_TELEPORT, 84, 82, Type.TELEPORT,
            Arrays.asList(new Pair<>(Runes.SOUL_RUNE, 2), new Pair<>(Runes.LAW_RUNE, 2))),
    TELE_BLOCK("Tele Block", Magic.Book.STANDARD, Magic.TELE_BLOCK, 85, 80, Type.COMBAT,
            Arrays.asList(new Pair<>(Runes.LAW_RUNE, 1), new Pair<>(Runes.DEATH_RUNE, 1), new Pair<>(Runes.CHAOS_RUNE, 1))),
    WATER_SURGE("Water Surge", Magic.Book.STANDARD, Magic.WATER_SURGE, 85, 46.5, Type.COMBAT,
            Arrays.asList(new Pair<>(Runes.WRATH_RUNE, 1), new Pair<>(Runes.WATER_RUNE, 10), new Pair<>(Runes.AIR_RUNE, 7))),
    FISHING_GUILD_TELEPORT("Fishing Guild Teleport", Magic.Book.LUNAR, Magic.Lunar.FISHING_GUILD_TELEPORT, 85, 89, Type.TELEPORT,
            Arrays.asList(new Pair<>(Runes.LAW_RUNE, 3), new Pair<>(Runes.ASTRAL_RUNE, 3), new Pair<>(Runes.WATER_RUNE, 10))),
    SMOKE_BARRAGE("Smoke Barrage", Magic.Book.ANCIENT, Magic.Ancient.SMOKE_BARRAGE, 86, 48, Type.COMBAT,
            Arrays.asList(new Pair<>(Runes.BLOOD_RUNE, 2), new Pair<>(Runes.DEATH_RUNE, 4), new Pair<>(Runes.FIRE_RUNE, 4), new Pair<>(Runes.AIR_RUNE, 5))),
    TELE_GROUP_FISHING_GUILD("Tele Group Fishing Guild", Magic.Book.LUNAR, Magic.Lunar.TELE_GROUP_FISHING_GUILD, 86, 90, Type.TELEPORT,
            Arrays.asList(new Pair<>(Runes.LAW_RUNE, 3), new Pair<>(Runes.ASTRAL_RUNE, 3), new Pair<>(Runes.WATER_RUNE, 14))),
    PLANK_MAKE("Plank Make", Magic.Book.LUNAR, Magic.Lunar.PLANK_MAKE, 86, 90, Type.SKILLING,
            Arrays.asList(new Pair<>(Runes.NATURE_RUNE, 1), new Pair<>(Runes.ASTRAL_RUNE, 2), new Pair<>(Runes.EARTH_RUNE, 15))),
    CATHERBY_TELEPORT("Catherby Teleport", Magic.Book.LUNAR, Magic.Lunar.CATHERBY_TELEPORT, 87, 92, Type.TELEPORT,
            Arrays.asList(new Pair<>(Runes.LAW_RUNE, 3), new Pair<>(Runes.ASTRAL_RUNE, 3), new Pair<>(Runes.WATER_RUNE, 10))),
    //  LVL_6_ENCHANT("Lvl-6 Enchant", Magic.Book.STANDARD, Magic.LVL_6_ENCHANT, 87, 97, Type.ENCHANTMENT,)
    BOLT_ONYX("Enchant Crossbow Bolt", Magic.Book.STANDARD, Magic.ENCHANT_CROSSBOW_BOLT, 87, 97, Type.ENCHANTMENT,
            Arrays.asList(new Pair<>(Runes.DEATH_RUNE, 1), new Pair<>(Runes.COSMIC_RUNE, 1), new Pair<>(Runes.FIRE_RUNE, 20))),
    SHADOW_BARRAGE("Shadow Barrage", Magic.Book.ANCIENT, Magic.Ancient.SHADOW_BARRAGE, 88, 48, Type.COMBAT,
            Arrays.asList(new Pair<>(Runes.SOUL_RUNE, 3), new Pair<>(Runes.BLOOD_RUNE, 2), new Pair<>(Runes.DEATH_RUNE, 4), new Pair<>(Runes.AIR_RUNE, 4))),
    GROUP_CATHERBY("Tele Group Catherby", Magic.Book.LUNAR, Magic.Lunar.TELE_GROUP_CATHERBY, 88, 93, Type.TELEPORT,
            Arrays.asList(new Pair<>(Runes.LAW_RUNE, 3), new Pair<>(Runes.ASTRAL_RUNE, 3), new Pair<>(Runes.WATER_RUNE, 15))),
    ICE_PLATEAU_TELEPORT("Ice Plateau Teleport", Magic.Book.LUNAR, Magic.Lunar.ICE_PLATEAU_TELEPORT, 89, 96, Type.TELEPORT,
            Arrays.asList(new Pair<>(Runes.LAW_RUNE, 3), new Pair<>(Runes.ASTRAL_RUNE, 3), new Pair<>(Runes.WATER_RUNE, 8))),
    RECHARGE_D_STONE("Recharge Dragonstone", Magic.Book.LUNAR, Magic.Lunar.RECHARGE_DRAGONSTONE, 89, 97.5, Type.SKILLING,
            Arrays.asList(new Pair<>(Runes.SOUL_RUNE, 1), new Pair<>(Runes.ASTRAL_RUNE, 1), new Pair<>(Runes.WATER_RUNE, 4))),
    //Annakarl - Demonic ruins (wild)
    ANNAKARL_TELEPORT("Annakarl Teleport", Magic.Book.ANCIENT, Magic.Ancient.ANNAKARL_TELEPORT, 90, 100, Type.TELEPORT,
            Arrays.asList(new Pair<>(Runes.BLOOD_RUNE, 2), new Pair<>(Runes.LAW_RUNE, 2))),
    TELEOTHER_CAMELOT("Teleother Camelot", Magic.Book.STANDARD, Magic.TELEOTHER_CAMELOT, 90, 100, Type.TELEPORT,
            Arrays.asList(new Pair<>(Runes.SOUL_RUNE, 2), new Pair<>(Runes.LAW_RUNE, 1))),
    GROUP_ICE_PLATEAU("Tele Group Ice Plateau", Magic.Book.LUNAR, Magic.Lunar.TELE_GROUP_ICE_PLATEAU, 90, 99, Type.TELEPORT,
            Arrays.asList(new Pair<>(Runes.LAW_RUNE, 3), new Pair<>(Runes.ASTRAL_RUNE, 3), new Pair<>(Runes.WATER_RUNE, 16))),
    EARTH_SURGE("Earth Surge", Magic.Book.STANDARD, Magic.EARTH_SURGE, 90, 48.5, Type.COMBAT,
            Arrays.asList(new Pair<>(Runes.WRATH_RUNE, 1), new Pair<>(Runes.EARTH_RUNE, 10), new Pair<>(Runes.AIR_RUNE, 7))),
    APE_ATOLL_PORT_A("Ape Atoll Teleport", Magic.Book.ARCEUUS, Magic.Arceuus.APE_ATOLL_TELEPORT, 90, 100, Type.TELEPORT,
            Arrays.asList(new Pair<>(Runes.SOUL_RUNE, 2), new Pair<>(Runes.BLOOD_RUNE, 2), new Pair<>(Runes.LAW_RUNE, 2))),
    ENERGY_TRANSFER("Energy Transfer", Magic.Book.LUNAR, Magic.Lunar.ENERGY_TRANSFER, 91, 100, Type.SKILLING,
            Arrays.asList(new Pair<>(Runes.LAW_RUNE, 2), new Pair<>(Runes.NATURE_RUNE, 1), new Pair<>(Runes.ASTRAL_RUNE, 3))),
    BLOOD_BARRAGE("Blood Barrage", Magic.Book.ANCIENT, Magic.Ancient.BLOOD_BARRAGE, 92, 51, Type.COMBAT,
            Arrays.asList(new Pair<>(Runes.SOUL_RUNE, 1), new Pair<>(Runes.BLOOD_RUNE, 4), new Pair<>(Runes.DEATH_RUNE, 4))),
    HEAL_OTHER("Heal Other", Magic.Book.LUNAR, Magic.Lunar.HEAL_OTHER, 92, 101, Type.COMBAT,
            Arrays.asList(new Pair<>(Runes.BLOOD_RUNE, 1), new Pair<>(Runes.LAW_RUNE, 3), new Pair<>(Runes.ASTRAL_RUNE, 3))),
    // LVL_7_ENCHANT("Lvl-7 Enchant", Magic.Book.STANDARD, null, 93, 110, Type.ENCHANTMENT,)
    VENGEANCE_OTHER("Vengeance Other", Magic.Book.LUNAR, Magic.Lunar.VENGEANCE_OTHER, 93, 108, Type.COMBAT,
            Arrays.asList(new Pair<>(Runes.DEATH_RUNE, 2), new Pair<>(Runes.ASTRAL_RUNE, 3), new Pair<>(Runes.EARTH_RUNE, 10))),
    ICE_BARRAGE("Ice Barrage", Magic.Book.ANCIENT, Magic.Ancient.ICE_BARRAGE, 94, 52, Type.COMBAT,
            Arrays.asList(new Pair<>(Runes.BLOOD_RUNE, 2), new Pair<>(Runes.DEATH_RUNE, 4), new Pair<>(Runes.WATER_RUNE, 6))),
    VENGEANCE("Vengeance", Magic.Book.LUNAR, Magic.Lunar.VENGEANCE, 94, 112, Type.COMBAT,
            Arrays.asList(new Pair<>(Runes.DEATH_RUNE, 2), new Pair<>(Runes.ASTRAL_RUNE, 4), new Pair<>(Runes.EARTH_RUNE, 10))),
    HEAL_GROUP("Heal Group", Magic.Book.LUNAR, Magic.Lunar.HEAL_GROUP, 95, 124, Type.COMBAT,
            Arrays.asList(new Pair<>(Runes.BLOOD_RUNE, 3), new Pair<>(Runes.LAW_RUNE, 6), new Pair<>(Runes.ASTRAL_RUNE, 4))),
    FIRE_SURGE("Fire Surge", Magic.Book.STANDARD, Magic.FIRE_SURGE, 95, 50.5, Type.COMBAT,
            Arrays.asList(new Pair<>(Runes.WRATH_RUNE, 1), new Pair<>(Runes.FIRE_RUNE, 10), new Pair<>(Runes.AIR_RUNE, 7))),
    //Ghorrock - Ice Plateau (wild)
    GHORROCK_TELEPORT("Ghorrock Teleport", Magic.Book.ANCIENT, Magic.Ancient.GHORROCK_TELEPORT, 96, 106, Type.TELEPORT,
            Arrays.asList(new Pair<>(Runes.LAW_RUNE, 2), new Pair<>(Runes.WATER_RUNE, 8))),
    SPELLBOOK_SWAP("Spellbook Swap", Magic.Book.LUNAR, Magic.Lunar.SPELLBOOK_SWAP, 96, 130, Type.SKILLING,
            Arrays.asList(new Pair<>(Runes.LAW_RUNE, 1), new Pair<>(Runes.COSMIC_RUNE, 2), new Pair<>(Runes.ASTRAL_RUNE, 3))),
    // -14
    ;

    private final String spellName;
    private final Magic.Book book;
    private final Spell spell;
    private final int skillReq;
    private final double baseXp;
    private final Type type;
    private final List<Pair<Runes, Integer>> runesNeeded;

    SpellsData(String spellName, Magic.Book book, Spell spell, int skillReq, double baseXp, Type type, List<Pair<Runes, Integer>> runesNeeded) {
        this.spellName = spellName;
        this.book = book;
        this.spell = spell;
        this.skillReq = skillReq;
        this.baseXp = baseXp;
        this.type = type;
        this.runesNeeded = runesNeeded;
    }

    public static String[] getSpells() {
        return Arrays.stream(values()).map(SpellsData::getSpellName).toArray(String[]::new);
    }

    public static String[] getSpells(Type type) {
        return Arrays.stream(values()).filter((val) -> val.getType().equals(type)).map(SpellsData::getSpellName).toArray(String[]::new);
    }

    public static String[] getSpells(Magic.Book book) {
        return Arrays.stream(values()).filter((val) -> val.getBook().equals(book)).map(SpellsData::getSpellName).toArray(String[]::new);
    }

    public static String[] getSpells(Magic.Book book, Type type) {
        return Arrays.stream(values()).filter((val) -> val.getBook().equals(book))
                .filter((val) -> val.getType().equals(type)).map(SpellsData::getSpellName).toArray(String[]::new);
    }

    public static String[] getCombatSpells(Magic.Book book) {
        return Arrays.stream(values()).filter((val) -> val.getBook().equals(book))
                .filter((val) -> val.getType().equals(Type.COMBAT)).map(SpellsData::getSpellName).toArray(String[]::new);
    }

    public static String[] getCombatSpells(Magic.Book book, int lvl) {
        return Arrays.stream(values())
                .filter((val) -> val.getBook().equals(book) && val.getType().equals(Type.COMBAT) && val.getSkillReq() <= lvl)
                .sorted(Comparator.comparingInt((SpellsData::getSkillReq)).reversed())
                .map(SpellsData::getSpellName).toArray(String[]::new);
    }

    public static SpellsData getValues(String spell) {
        return Arrays.stream(values()).filter((val) -> val.getSpellName().equals(spell)).findFirst().orElse(null);
    }

    public static SpellsData getValues(Spell spell) {
        return Arrays.stream(values()).filter((val) -> Objects.equals(val.getSpell(), spell)).findFirst().orElse(null);
    }

    public enum Type {
        COMBAT,
        NECROMANCY,
        TELEPORT,
        ENCHANTMENT,
        SKILLING,
    }
}
