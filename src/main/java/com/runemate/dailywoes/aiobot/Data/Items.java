package com.runemate.dailywoes.aiobot.Data;

import java.util.ArrayList;
import java.util.List;

public enum Items {
    COINS                           ("Coins", false, true, false, true),
    TOKKUL                          ("Tokkul", false, true, false, true),
    BOSS_HELPER_TOOL                ("Boss helper tool", false, false, false, true),

    //TOOLS
    DRAMEN_STAFF                    ("Dramen staff", true, true, false, false),
    LUNAR_STAFF                     ("Lunar staff", false, true, false, false),
    LAMP                            ("Lamp", false, false, false, false),
    ROPE                            ("Rope", false, true, false, true),
    AXE                             ("axe", false, true, false, true),
    CHISEL                          ("Chisel", false, true, false, true),
    HAMMER                          ("Hammer", false, true, false, true),
    KNIFE                           ("Knife", false, true, false, true),
    PESTLE_AND_MORTAR               ("Pestle and mortar", false, true, false, true),
    PICKAXE                         ("Pickaxe", false, true, false, true),
    SAW                             ("Saw", false, true, false, true),
    SHEARS                          ("Shears", false, true, false, true),
    TINDERBOX                       ("Tinderbox", false, true, false, true),
    AMMO_MOULD                      ("Ammo mould", false, true, false, true),
    AMULET_MOULD                    ("Amulet mould", false, true, false, true),
    BOLT_MOULD                      ("Bolt mould", false, true, false, true),
    BRACELET_MOULD                  ("Bracelet mould", false, true, false, true),
    GLASSBLOWING_PIPE               ("Glassblowing pipe", false, true, false, true),
    HOLY_MOULD                      ("Holy mould", false, true, false, true),
    NECKLACE_MOULD                  ("Necklace mould", false, true, false, true),
    NEEDLE                          ("Needle", false, true, false, true),
    RING_MOULD                      ("Ring mould", false, true, false, true),
    SICKLE_MOULD                    ("Sickle mould", false, true, false, true),
    TIARA_MOULD                     ("Tiara mould", false, true, false, true),
    UNHOLY_MOULD                    ("Unholy mould", false, true, false, true),
    GARDENING_TROWEL                ("Gardening trowel", false, true, false, true),
    RAKE                            ("Rake", false, true, false, true),
    SECATEURS                       ("Secateurs", false, true, false, true),
    MAGIC_SECATEURS                 ("Magic secateurs", false, true, false, true),
    SEED_DIBBER                     ("Seed dibber", false, true, false, true),
    SPADE                           ("Spade", false, true, false, true),
    WATERING_CAN                    ("Watering can", false, true, false, true),
    BARBARIAN_ROD                   ("Barbarian rod", false, true, false, true),
    BIG_FISHING_NET                 ("Big fishing net", false, true, false, true),
    FISHING_ROD                     ("Fishing rod", false, true, false, true),
    FLY_FISHING_ROD                 ("Fly fishing rod", false, true, false, true),
    HARPOON                         ("Harpoon", false, true, false, true),
    CRYSTAL_HARPOON                 ("Crystal harpoon", false, true, false, true),
    KARAMBWAN_VESSEL                ("Karambwan vessel", false, true, false, true),
    LOBSTER_POT                     ("Lobster pot", false, true, false, true),
    SMALL_FISHING_NET               ("Small fishing net", false, true, false, true),
    //TODO HUNTER TOOLS
    BLACK_MASK                      ("Black mask", true, true, false, false),
    SLAYER_HELMET                   ("Slayer helmet", true, true, false, false),
    BLACK_SLAYER_HELMET             ("Black slayer helmet", false, true, false, false),
    BLACK_SLAYER_HELMET_I           ("Black slayer helmet (i)", false, true, false, false),
    GREEN_SLAYER_HELMET             ("Green slayer helmet", false, true, false, false),
    GREEN_SLAYER_HELMET_I           ("Green slayer helmet (i)", false, true, false, false),
    RED_SLAYER_HELMET               ("Red slayer helmet", false, true, false, false),
    RED_SLAYER_HELMET_I             ("Red slayer helmet (i)", false, true, false, false),
    PURPLE_SLAYER_HELMET            ("Purple slayer helmet", false, true, false, false),
    PURPLE_SLAYER_HELMET_I          ("Purple slayer helmet (i)", false, true, false, false),
    TURQUOISE_SLAYER_HELMET         ("Turquoise slayer helmet", false, true, false, false),
    TURQUOISE_SLAYER_HELMET_I       ("Turquoise slayer helmet (i)", false, true, false, false),
    HYDRA_SLAYER_HELMET             ("Hydra slayer helmet", false, true, false, false),
    HYDRA_SLAYER_HELMET_I           ("Hydra slayer helmet (i)", false, true, false, false),
    TWISTED_SLAYER_HELMET           ("Twisted slayer helmet", false, true, false, false),
    TWISTED_SLAYER_HELMET_I         ("Twisted slayer helmet (i)", false, true, false, false),
    TZTOK_SLAYER_HELMET             ("Tztok slayer helmet", false, true, false, false),
    TZTOK_SLAYER_HELMET_I           ("Tztok slayer helmet (i)", false, true, false, false),
    VAMPYRIC_SLAYER_HELMET          ("Vampyric slayer helmet", false, true, false, false),
    VAMPYRIC_SLAYER_HELMET_I        ("Vampyric slayer helmet (i)", false, true, false, false),
    TZKAL_SLAYER_HELMET             ("Tzkal slayer helmet", false, true, false, false),
    TZKAL_SLAYER_HELMET_I           ("Tzkal slayer helmet (i)", false, true, false, false),
    SPINY_HELMET                    ("Spiny helmet", false, true, false, false),
    FACEMASK                        ("Facemask", false, true, false, false),
    EARMUFFS                        ("Earmuffs", false, true, false, false),
    MIRROR_SHIELD                   ("Mirror shield", false, true, false, false),
    FISHING_EXPLOSIVE               ("Fishing explosive", false, true, false, false),
    INSULATED_BOOTS                 ("Insulated boots", false, true, false, false),
    BOOTS_OF_STONE                  ("Boots of stone", false, true, false, false),
    BOOTS_OF_BRIMSTONE              ("Boots of brimstone", false, true, false, false),
    NOSE_PEG                        ("Nose peg", false, true, false, false),
    ROCK_HAMMER                     ("Rock hammer", false, true, false, false),
    ELEMENTAL_SHIELD                ("Elemental shield", false, true, false, false),
    SLAYER_GLOVES                   ("Slayer gloves", false, true, false, false),
    //TOOLS

    //CANNON
    CANNONBALL                      ("Cannonball", false, true, false, false),
    CANNON_BASE                     ("Cannon base", false, true, false, false),
    CANNON_STAND                    ("Cannon stand", false, true, false, false),
    CANNON_FURNACE                  ("Cannon furnace", false, true, false, false),
    CANNON_BARRELS                  ("Cannon barrels", false, true, false, false),
    //CANNON

    //TELEPORTS
    TELEPORT_TO_HOUSE               ("Teleport to house", false, true, false, false),
    VARROCK_TELEPORT                ("Varrock teleport", false, true, false, false),
    FALADOR_TELEPORT                ("Falador teleport", false, true, false, false),
    KOUREND_CASTLE_TELEPORT         ("Kourend castle teleport", false, true, false, false),
    ARDOUGNE_TELEPORT               ("Ardougne teleport", false, true, false, false),
    ECTOPHIAL                       ("Ectophial", false, true, false, false),
    //TELEPORTS

    //CONSUMABLES
    //POTIONS
    VIAL                            ("Vial", false, false, false, true),
    ATTACK_POTION                   ("Attack potion(4)", false, true, false, false),
    STRENGTH_POTION                 ("Strength potion(4)", false, true, false, false),
    DEFENCE_POTION                  ("Strength potion(4)", false, true, false, false),
    RANGING_POTION                  ("Ranging potion(4)", false, true, false, false),
    MAGIC_POTION                    ("Magic potion(4)", false, true, false, false),
    PRAYER_POTION                   ("Prayer potion(4)", false, true, false, false),
    SUPER_ATTACK                    ("Super attack(4)", false, true, false, false),
    SUPER_STRENGTH                  ("Super strength(4)", false, true, false, false),
    SUPER_RESTORE                   ("Super restore(4)", false, true, false, false),
    SANFEW_SERUM                    ("Sanfew serum(4)", false, true, false, false),
    SUPER_DEFENCE                   ("Super defence(4)", false, true, false, false),
    ANTIDOTE_PLUS                   ("Antidote+(4)", false, true, false, false),
    ANTIFIRE_POTION                 ("Antifire potion(4)", false, true, false, false),
    DIVINE_RANGING_POTION           ("Divine ranging potion(4)", false, true, false, false),
    STAMINA_POTION                  ("Stamina potion(4)", false, true, false, false),
    ANTIDOTE_PLUS_PLUS              ("Antidote++(4)", false, true, false, false),
    BASTION_POTION                  ("Bastion potion(4)", false, true, false, false),
    SARADOMIN_BREW                  ("Saradomin brew(4)", false, true, false, false),
    EXTENDED_ANTIFIRE               ("Extended antifire(4)", false, true, false, false),
    DIVINE_BASTION_POTION           ("Divine bastion potion(4)", false, true, false, false),
    ANTI_VENOM                      ("Anti-venom(4)", false, true, false, false),
    SUPER_COMBAT_POTION             ("Super combat potion(4)", false, true, false, false),
    DIVINE_SUPER_COMBAT_POTION      ("Divine super combat potion(4)", false, true, false, false),
    SUPER_ANTIFIRE_POTION           ("Super antifire potion(4)", false, true, false, false),
    ANTI_VENOM_PLUS                 ("Anti-venom+(4)", false, true, false, false),
    EXTENDED_SUPER_ANTIFIRE         ("Extended super antifire(4)", false, true, false, false),
    //POTIONS

    //RAW FOOD
    RAW_SHARK                           ("Raw shark", false, true, false, false),
    //RAW FOOD

    //FOOD
    TROUT                           ("Trout", false, false, false, true),
    SALMON                          ("Salmon", false, false, false, true),
    TUNA                            ("Tuna", false, false, false, true),
    CAKE                            ("Cake", false, false, false, true),
    LOBSTER                         ("Lobster", false, false, false, false),
    SWORDFISH                       ("Swordfish", false, false, false, false),
    CHOCOLATE_CAKE                  ("Chocolate cake", false, false, false, false),
    MONKFISH                        ("Monkfish", false, true, false, false),
    COOKED_KARAMBWAN                ("Cooked karambwan", false, true, false, false),
    MUSHROOM_POTATO                 ("Mushroom potato", false, true, false, false),
    SHARK                           ("Shark", false, true, false, false),
    SEA_TURTLE                      ("Sea turtle", false, true, false, false),
    MANTA_RAY                       ("Manta ray", false, true, false, false),
    TUNA_POTATO                     ("Tuna potato", false, true, false, false),
    DARK_CRAB                       ("Dark crab", false, true, false, false),
    ANGLERFISH                      ("Anglerfish", false, true, false, false),
    //FOOD
    //CONSUMABLES

    //ABYSSAL SIRE
    UNSIRED                         ("Unsired", false, true, false, false),
    ABYSSAL_HEAD                    ("Abyssal head", false, true, false, false),
    BLUDGEON_SPINE                  ("Bludgeon spine", false, true, false, false),
    BLUDGEON_CLAW                   ("Bludgeon claw", false, true, false, false),
    BLUDGEON_AXON                   ("Bludgeon axon", false, true, false, false),
    JAR_OF_MIASMA                   ("Jar of miasma", false, true, false, false),
    ABYSSAL_WHIP                    ("Abyssal whip", false, true, false, false),
    FROZEN_ABYSSAL_WHIP             ("Frozen abyssal whip", false, true, false, false),
    VOLCANIC_ABYSSAL_WHIP           ("Volcanic abyssal whip", false, true, false, false),
    ABYSSAL_DAGGER                  ("Abyssal dagger", false, true, false, false),
    ABYSSAL_BLUDGEON                ("Abyssal bludgeon", false, true, false, false),
    //ABYSSAL SIRE

    //ALCHEMICAL HYDRA
    HYDRAS_CLAW                     ("Hydra's claw", false, true, false, false),
    HYDRA_TAIL                      ("Hydra tail", false, true, false, false),
    HYDRA_LEATHER                   ("Hydra leather", false, true, false, false),
    HYDRAS_FANG                     ("Hydra's fang", false, true, false, false),
    HYDRAS_EYE                      ("Hydra's eye", false, true, false, false),
    HYDRAS_HEART                    ("Hydra's heart", false, true, false, false),
    FEROCIOUS_GLOVES                ("Ferocious gloves", false, true, false, false),
    BRIMSTONE_RING                  ("Brimstone ring", false, true, false, false),
    DRAGON_KNIFE                    ("Dragon knife", false, true, false, false),
    RUNE_THROWNAXE                ("Rune thrownaxe", false, true, false, false),
    DRAGON_THROWNAXE                ("Dragon thrownaxe", false, true, false, false),
    JAR_OF_CHEMICALS                ("Jar of chemicals", false, true, false, false),
    ALCHEMICAL_HYDRA_HEADS          ("Alchemical hydra heads", false, true, false, false),
    //ALCHEMICAL HYDRA

    //ARAXXOR
    NOXIOUS_POMMEL                  ("Noxious pommel", false, true, false, false),
    NOXIOUS_POINT                   ("Noxious point", false, true, false, false),
    NOXIOUS_BLADE                   ("Noxious blade", false, true, false, false),
    ARAXYTE_FANG                    ("Araxyte fang", false, true, false, false),
    ARAXYTE_VENOM_SACK              ("Araxyte venom sack", false, true, false, false),
    ARAXYTE_HEAD                    ("Araxyte head", false, true, false, false),
    SPIDER_CAVE_TELEPORT            ("Spider cave teleport", false, true, false, false),
    JAR_OF_VENOM                    ("Jar of venom", false, true, false, false),
    NOXIOUS_HALBERD                 ("Noxious halberd", false, true, false, false),
    AMULET_OF_RANCOUR               ("Amulet of rancour", false, true, false, false),
    AMULET_OF_RANCOUR_S             ("Amulet of rancour (s)", false, true, false, false),
    //ARAXXOR

    //BARROWS
    AHRIMS_HOOD                     ("Ahrim's hood", true, true, false, false),
    AHRIMS_ROBETOP                  ("Ahrim's robetop", true, true, false, false),
    AHRIMS_ROBESKIRT                ("Ahrim's robeskirt", true, true, false, false),
    AHRIMS_STAFF                    ("Ahrim's staff", true, true, false, false),
    DHAROKS_HELM                    ("Dharok's helm", true, true, false, false),
    DHAROKS_PLATEBODY               ("Dharok's platebody", true, true, false, false),
    DHAROKS_PLATELEGS               ("Dharok's platelegs", true, true, false, false),
    DHAROKS_GREATEAXE               ("Dharok's greataxe", true, true, false, false),
    GUTHANS_HELM                    ("Guthan's helm", true, true, false, false),
    GUTHANS_PLATEBODY               ("Guthan's platebody", true, true, false, false),
    GUTHANS_CHAINSKIRT              ("Guthan's chainskirt", true, true, false, false),
    GUTHANS_WARSPEAR                ("Guthan's warspear", true, true, false, false),
    KARILS_COIF                     ("Karil's coif", true, true, false, false),
    KARILS_LEATHERTOP               ("Karil's leathertop", true, true, false, false),
    KARILS_LEATHERSKIRT             ("Karil's leatherskirt", true, true, false, false),
    KARILS_CROSSBOW                 ("Karil's crossbow", true, true, false, false),
    BOLT_RACK                       ("Bolt rack", false, true, false, false),
    TORAGS_HELMET                   ("Torag's helmet", true, true, false, false),
    TORAGS_PLATEBODY                ("Torag's platebody", true, true, false, false),
    TORAGS_PLATELEGS                ("Torag's platelegs", true, true, false, false),
    TORAGS_HAMMERS                  ("Torag's hammers", true, true, false, false),
    VERACS_HELM                     ("Verac's helm", true, true, false, false),
    VERACS_BRASSARD                 ("Verac's brassard", true, true, false, false),
    VERACS_PLATESKIRT               ("Verac's plateskirt", true, true, false, false),
    VERACS_FLAIL                    ("Verac's flail", true, true, false, false),

    //BARROWS

    //BRYOPHYTA
    BRYOPHYTAS_ESSENCE              ("Bryophyta's essence", false, true, false, false),
    //BRYOPHYTA

    //CALLISTO/ARTIO
    TYRANNICAL_RING                 ("Tyrannical ring", false, true, false, false),
    DRAGON_PICKAXE                  ("Dragon pickaxe", false, true, false, false),
    DRAGON_PICKAXE_OR               ("Dragon pickaxe (or)", false, true, false, false),
    DRAGON_2H_SWORD                 ("Dragon 2h sword", false, true, false, false),
    CLAWS_OF_CALLISTO               ("Claws of callisto", false, true, false, false),
    VOIDWAKER_HILT                  ("Voidwaker hilt", false, true, false, false),
    VOIDWAKER                       ("Voidwaker", false, true, false, false),
    //CALLISTO/ARTIO

    //CERBERUS
    ETERNAL_CRYSTAL                 ("Eternal crystal", false, true, false, false),
    ETERNAL_BOOTS                   ("Eternal boots", false, true, false, false),
    PEGASIAN_CRYSTAL                ("Pegasian crystal", false, true, false, false),
    PEGASIAN_BOOTS                  ("Pegasian boots", false, true, false, false),
    PRIMORDIAL_CRYSTAL              ("Primordial crystal", false, true, false, false),
    PRIMORDIAL_BOOTS                ("Primordial boots", false, true, false, false),
    JAR_OF_SOULS                    ("Jar of souls", false, true, false, false),
    SMOULDERING_STONE               ("Smouldering stone", false, true, false, false),
    KEY_MASTER_TELEPORT             ("Key master teleport", false, true, false, false),
    //CERBERUS


    //CHAOS FANATIC
    ODIUM_SHARD_1                   ("Odium shard 1", false, true, false, false),
    MALEDICTION_SHARD_1             ("Malediction shard 1", false, true, false, false),
    //CHAOS FANATIC

    //GWD
    GODSWORD_SHARD_1                ("Godsword shard 1", false, true, false, false),
    GODSWORD_SHARD_2                ("Godsword shard 2", false, true, false, false),
    GODSWORD_SHARD_3                ("Godsword shard 3", false, true, false, false),
    //GWD

    //COMMANDER ZILYANA
    ARMADYL_CROSSBOW                ("Armadyl crossbow", false, true, false, false),
    SARADOMIN_SWORD                 ("Saradomin sword", false, true, false, false),
    //TODO BLESSED SARA SWORD
    SARADOMINS_LIGHT                ("Saradomin's light", false, true, false, false),
    SARADOMIN_HILT                  ("Saradomin hilt", false, true, false, false),
    SARADOMIN_GODSWORD              ("Saradomin godsword", false, true, false, false),
    SARADOMIN_GODSWORD_OR           ("Saradomin godsword (or)", false, true, false, false),
    //COMMANDER ZILYANA

    //CORPOREAL BEAST
    ELYSIAN_SIGIL                   ("Elysian sigil", false, true, false, false),
    SPECTRAL_SIGIL                  ("Spectral sigil", false, true, false, false),
    ARCANE_SIGIL                    ("Arcane sigil", false, true, false, false),
    HOLY_ELIXER                     ("Holy elixer", false, true, false, false),
    SPIRIT_SHIELD                   ("Spirit shield", false, true, false, false),
    JAR_OF_SPIRITS                  ("Jar of spirits", false, true, false, false),
    BLESSED_SPIRIT_SHIELD           ("Blessed spirit shield", false, true, false, false),
    SPECTRAL_SPIRIT_SHIELD          ("Spectral spirit shield", false, true, false, false),
    ARCANE_SPIRIT_SHIELD            ("Arcane spirit shield", false, true, false, false),
    ELYSIAN_SPIRIT_SHIELD           ("Elysian spirit shield", false, true, false, false),
    //CORPOREAL BEAST

    //CRAZY ARCHAEOLOGIST
    ODIUM_SHARD_2                   ("Odium shard 2", false, true, false, false),
    MALEDICTION_SHARD_2             ("Malediction shard 2", false, true, false, false),
    FEDORA                          ("Fedora", false, true, false, false),
    //CRAZY ARCHAEOLOGIST

    //DAGANNOTH KINGS
    BERSERKER_RING                  ("Berserker ring", true, true, false, false),
    ARCHERS_RING                    ("Archers ring", true, true, false, false),
    SEERS_RING                      ("Seers ring", true, true, false, false),
    WARRIOR_RING                    ("Warrior ring", true, true, false, false),
    DRAGON_AXE                      ("Dragon axe", false, true, false, false),
    SEERCULL                        ("Seercull", false, true, false, false),
    MUD_BATTLESTAFF                 ("Mud battlestaff", false, true, false, false),
    //DAGANNOTH KINGS

    //DUKE
    CHROMIUM_INGOT                  ("Chromium ingot", false, true, false, false),
    MAGUS_VESTIGE                   ("Magus vestige", false, true, false, false),
    MAGUS_RING                      ("Magus ring", false, true, false, false),
    EYE_OF_THE_DUKE                 ("Eye of the duke", false, true, false, false),
    FROZEN_TABLET                   ("Frozen tablet", false, true, false, false),
    AWAKENERS_ORB                   ("Awakener's orb", false, true, false, false),
    ICE_QUARTZ                      ("Ice quartz", false, true, false, false),
    //DUKE

    //GENERAL GRAARDOR
    BANDOS_CHESTPLATE               ("Bandos chestplate", false, true, false, false),
    BANDOS_TASSETS                  ("Bandos tassets", false, true, false, false),
    BANDOS_BOOTS                    ("Bandos boots", false, true, false, false),
    BANDOS_HILT                     ("Bandos hilt", false, true, false, false),
    BANDOS_GODSWORD                 ("Bandos godsword", false, true, false, false),
    BANDOS_GODSWORD_OR              ("Bandos godsword (or)", false, true, false, false),
    //GENERAL GRAARDOR

    //GIANT MOLE
    MOLE_SKIN                       ("Mole skin", false, true, false, false),
    MOLE_CLAW                       ("Mole claw", false, true, false, false),
    //GIANT MOLE

    //GAUNTLET
    CRYSTAL_SHIELD                  ("Crystal shield", false, true, false, false),
    CRYSTAL_WEAPON_SEED             ("Crystal weapon seed", false, true, false, false),
    CRYSTAL_ARMOUR_SEED             ("Crystal armour seed", false, true, false, false),
    ENHANCED_CRYSTAL_WEAPON_SEED    ("Enhanced crystal weapon seed", false, true, false, false),
    BLADE_OF_SAELDOR                ("Blade of saeldor", false, true, false, false),
    BLADE_OF_SAELDOR_C              ("Blade of saeldor (c)", false, true, false, false),
    BLADE_OF_SAELDOR_C_ITHELL       ("Blade of saeldor (c) (Ithell)", false, true, false, false),
    BLADE_OF_SAELDOR_C_IORWERTH     ("Blade of saeldor (c) (Iorwerth)", false, true, false, false),
    BLADE_OF_SAELDOR_C_TRAHAEARN    ("Blade of saeldor (c) (Trahaearn)", false, true, false, false),
    BLADE_OF_SAELDOR_C_CADARN       ("Blade of saeldor (c) (Cadarn)", false, true, false, false),
    BLADE_OF_SAELDOR_C_CRWYS        ("Blade of saeldor (c) (Crwys)", false, true, false, false),
    BLADE_OF_SAELDOR_C_MEILYR       ("Blade of saeldor (c) (Meilyr)", false, true, false, false),
    BLADE_OF_SAELDOR_C_HEFIN        ("Blade of saeldor (c) (Hefin)", false, true, false, false),
    BLADE_OF_SAELDOR_C_AMLODD       ("Blade of saeldor (c) (Amlodd)", false, true, false, false),
    BOW_OF_FAERDHINEN               ("Bow of faerdhinen", false, true, false, false),
    BOW_OF_FAERDHINEN_C             ("Bow of faerdhinen (c)", false, true, false, false),
    BOW_OF_FAERDHINEN_C_ITHELL      ("Bow of faerdhinen (c) (Ithell)", false, true, false, false),
    BOW_OF_FAERDHINEN_C_IORWERTH    ("Bow of faerdhinen (c) (Iorwerth)", false, true, false, false),
    BOW_OF_FAERDHINEN_C_TRAHAEARN   ("Bow of faerdhinen (c) (Trahaearn)", false, true, false, false),
    BOW_OF_FAERDHINEN_C_CADARN      ("Bow of faerdhinen (c) (Cadarn)", false, true, false, false),
    BOW_OF_FAERDHINEN_C_CRWYS       ("Bow of faerdhinen (c) (Crwys)", false, true, false, false),
    BOW_OF_FAERDHINEN_C_MEILYR      ("Bow of faerdhinen (c) (Meilyr)", false, true, false, false),
    BOW_OF_FAERDHINEN_C_HEFIN       ("Bow of faerdhinen (c) (Hefin)", false, true, false, false),
    BOW_OF_FAERDHINEN_C_AMLODD      ("Bow of faerdhinen (c) (Amlodd)", false, true, false, false),
    //GAUNTLET

    //GROTESQUE_GUARDIANS
    BLACK_TOURMALINE_CORE           ("Black tourmaline core", false, true, false, false),
    GRANITE_GLOVES                  ("Granite gloves", false, true, false, false),
    GRANITE_RING                    ("Granite ring", false, true, false, false),
    GRANITE_HAMMER                  ("Granite hammer", false, true, false, false),
    JAR_OF_STONE                    ("Jar of stone", false, true, false, false),
    GRANITE_DUST                    ("Granite dust", false, true, false, false),
    //GROTESQUE_GUARDIANS

    //TODO HESPORI

    //KALPHITE QUEEN
    KQ_HEAD                         ("Kq head", false, true, false, false),
    KQ_HEAD_TATTERED                ("Kq head (tattered)", false, true, false, false),
    JAR_OF_SAND                     ("Jar of sand", false, true, false, false),
    //DRAGON_2H_SWORD                   ("Dragon 2h sword", false, true, false, false),
    DRAGON_CHAINBODY                ("Dragon chainbody", false, true, false, false),
    //DRAGON_PICKAXE                     ("Dragon pickaxe", false, true, false, false),
    //KALPHITE QUEEN

    //KING BLACK DRAGON
    KBD_HEADS                       ("Kbd heads", false, true, false, false),
    //DRAGON_PICKAXE                     ("Dragon pickaxe", false, true, false, false),
    DRACONIC_VISAGE                 ("Draconic visage", false, true, false, false),
    //KING BLACK DRAGON

    //KRAKEN
    KRAKEN_TENTACLE                 ("Kraken tentacle", false, true, false, false),
    TRIDENT_OF_THE_SEAS_FULL        ("Trident of the seas (full)", false, true, false, false),
    TRIDENT_OF_THE_SEAS             ("Trident of the seas", false, true, false, false),
    TRIDENT_OF_THE_SEAS_E           ("Trident of the seas (e)", false, true, false, false),
    JAR_OF_DIRT                     ("Jar of dirt", false, true, false, false),
    ABYSSAL_TENTACLE                ("Abyssal tentacle", false, true, false, false),
    ABYSSAL_TENTACLE_OR             ("Abyssal tentacle (or)", false, true, false, false),
    //KRAKEN

    //KREE ARRA
    ARMADYL_HELMET                  ("Armadyl helmet", false, true, false, false),
    ARMADYL_CHESTPLATE              ("Armadyl chestplate", false, true, false, false),
    ARMADYL_CHAINSKIRT              ("Armadyl chainskirt", false, true, false, false),
    ARMADYL_HILT                    ("Armadyl hilt", false, true, false, false),
    ARMADYL_GODSWORD                ("Armadyl godsword", false, true, false, false),
    ARMADYL_GODSWORD_OR             ("Armadyl godsword (or)", false, true, false, false),
    //KREE ARRA

    //KRIL TSUTSAROTH
    STAFF_OF_THE_DEAD               ("Staff of the dead", false, true, false, false),
    TOXIC_STAFF_OF_THE_DEAD         ("Toxic staff of the dead", false, true, false, false),
    TOXIC_STAFF_UNCHARGED           ("Toxic staff uncharged", false, true, false, false),
    ZAMORAKIAN_SPEAR                ("Zamorakian spear", false, true, false, false),
    STEAM_BATTLESTAFF               ("Steam battlestaff", false, true, false, false),
    STEAM_BATTLESTAFF_OR            ("Steam battlestaff (or)", false, true, false, false),
    ZAMORAK_HILT                    ("Zamorak hilt", false, true, false, false),
    ZAMORAK_GODSWORD                ("Zamorak godsword", false, true, false, false),
    ZAMORAK_GODSWORD_OR             ("Zamorak godsword (or)", false, true, false, false),
    //KRIL TSUTSAROTH

    //LEVIATHAN
    VENATOR_VESTIGE                 ("Venator vestige", false, true, false, false),
    VENATOR_RING                    ("Venator ring", false, true, false, false),
    LEVIATHANS_LURE                 ("Leviathan's lure", false, true, false, false),
    SCARRED_TABLET                  ("Scarred tablet", false, true, false, false),
    SMOKE_QUARTZ                    ("Smoke quartz", false, true, false, false),
    //LEVIATHAN

    //NEX
    ZARYTE_VAMBRACES                ("Zaryte vambraces", false, true, false, false),
    NIHIL_HORN                      ("Nihil horn", false, true, false, false),
    NIHIL_DUST                      ("Nihil dust", false, true, false, false),
    ZARYTE_CROSSBOW                 ("Zaryte crossbow", false, true, false, false),
    TORVA_FULL_HELM                 ("Torva full helm", false, true, false, false),
    SANGUINE_TORVA_FULL_HELM        ("Sanguine torva full helm", false, true, false, false),
    TORVA_FULL_HELM_DAMAGED         ("Torva full helm (damaged)", false, true, false, false),
    TORVA_PLATEBODY                 ("Torva platebody", false, true, false, false),
    SANGUINE_TORVA_PLATEBODY        ("Sanguine torva platebody", false, true, false, false),
    TORVA_PLATEBODY_DAMAGED         ("Torva platebody (damaged)", false, true, false, false),
    TORVA_PLATELEGS                 ("Torva platelegs", false, true, false, false),
    SANGUINE_TORVA_PLATELEGS        ("Sanguine torva platelegs", false, true, false, false),
    TORVA_PLATELEGS_DAMAGED         ("Torva platelegs (damaged)", false, true, false, false),
    ANCIENT_HILT                    ("Ancient hilt", false, true, false, false),
    ANCIENT_GODSWORD                ("Ancient godsword", false, true, false, false),
    //NEX

    //NIGHTMARE
    NIGHTMARE_STAFF                 ("Nightmare staff", false, true, false, false),
    INQUISITORS_GREAT_HELM          ("Inquisitor's great helm", false, true, false, false),
    INQUISITORS_HAUBERK             ("Inquisitor's hauberk", false, true, false, false),
    INQUISITORS_PLATESKIRT          ("Inquisitor's plateskirt", false, true, false, false),
    INQUISITORS_MACE                ("Inquisitor's mace", false, true, false, false),
    ELDRITCH_ORB                    ("Eldritch orb", false, true, false, false),
    ELDRITCH_NIGHTMARE_STAFF        ("Eldritch nightmare staff", false, true, false, false),
    HARMONISED_ORB                  ("Harmonised orb", false, true, false, false),
    HARMONISED_NIGHTMARE_STAFF      ("Harmonised nightmare staff", false, true, false, false),
    VOLATILE_ORB                    ("Volatile orb", false, true, false, false),
    VOLATILE_NIGHTMARE_STAFF        ("Volatile nightmare staff", false, true, false, false),
    //NIGHTMARE

    //OBOR
    HILL_GIANT_CLUB                 ("Hill giant club", false, true, false, false),
    //OBOR

    //MUSPAH
    ANCIENT_ESSENCE                 ("Ancient essence", false, true, false, false),
    FROZEN_CACHE                    ("Frozen cache", false, true, false, false),
    ANCIENT_ICON                    ("Ancient icon", false, true, false, false),
    ANCIENT_SCEPTRE                 ("Ancient sceptre", false, true, false, false),
    VENATOR_SHARD                   ("Venator shard", false, true, false, false),
    VENATOR_BOW                     ("Venator bow", false, true, false, false),
    CHARGED_ICE                     ("Charged ice", false, true, false, false),
    //MUSPAH

    //SARACHNIS
    JAR_OF_EYES                     ("Jar of eyes", false, true, false, false),
    GIANT_EGG_SAC_FULL              ("Giant egg sac(full)", false, true, false, false),
    SARACHNIS_CUDGEL                ("Sarachnis cudgel", false, true, false, false),
    //SARACHNIS

    //SCORPIA
    ODIUM_SHARD_3                   ("Odium shard 3", false, true, false, false),
    MALEDICTION_SHARD_3             ("Malediction shard 3", false, true, false, false),
    //SCORPIA

    //SCURRIUS
    SCURRIUS_SPINE                  ("Scurrius' spine", false, true, false, false),
    //SCURRIUS

    //TODO SKOTIZO

    //TEMPOROSS

    //THERMONUCLEAR SMOKE DEVIL
    OCCULT_NECKLACE                 ("Occult necklace", false, true, false, false),
    OCCULT_NECKLACE_OR              ("Occult necklace (or)", false, true, false, false),
    SMOKE_BATTLESTAFF               ("Smoke battlestaff", false, true, false, false),
    JAR_OF_SMOKE                    ("Jar of smoke", false, true, false, false),
    //THERMONUCLEAR SMOKE DEVIL


    //VARDORVIS
    ULTOR_VESTIGE                   ("Ultor vestige", false, true, false, false),
    ULTOR_RING                      ("Ultor ring", false, true, false, false),
    EXECUTIONERS_AXE_HEAD           ("Executioner's axe head", false, true, false, false),
    STRANGLED_TABLET                ("Strangled tablet", false, true, false, false),
    BLOOD_QUARTZ                    ("Blood quartz", false, true, false, false),
    //VARDORVIS

    //VENENATIS/SPINDEL
    TREASONOUS_RING                 ("Treasonous ring", false, true, false, false),
    FANGS_OF_VENENATIS              ("Fangs of venenatis", false, true, false, false),
    VOIDWAKER_GEM                   ("Voidwaker gem", false, true, false, false),
    //VENENATIS/SPINDEL

    //VETION/CALVARION
    RING_OF_THE_GODS                ("Ring of the gods", false, true, false, false),
    SKULL_OF_VETION                 ("Skull of vet'ion", false, true, false, false),
    VOIDWAKER_BLADE                 ("Voidwaker blade", false, true, false, false),
    //VETION/CALVARION

    //VORKATH
    VORKATHS_HEAD                   ("Vorkath's head", false, true, false, false),
    SKELETAL_VISAGE                 ("Skeletal visage", false, true, false, false),
    JAR_OF_DECAY                    ("Jar of decay", false, true, false, false),
    DRAGONBONE_NECKLACE             ("Dragonbone necklace", false, true, false, false),
    SCALY_BLUE_DRAGONHIDE           ("Scaly blue dragonhide", false, false, false, false),
    //VORKATH

    //WHISPERER
    BELLATOR_VESTIGE                ("Bellator vestige", false, true, false, false),
    BELLATOR_RING                   ("Bellator ring", false, true, false, false),
    SIRENS_STAFF                    ("Siren's staff", false, true, false, false),
    SIRENIC_TABLET                  ("Sirenic tablet", false, true, false, false),
    SHADOW_QUARTZ                   ("Shadow quartz", false, true, false, false),
    //WHISPERER

    //TODO WINTERTODT

    //TODO ZALCANO

    //ZULRAH
    TANZANITE_MUTAGEN               ("Tanzanite mutagen", false, true, false, false),
    MAGMA_MUTAGEN                   ("Magma mutagen", false, true, false, false),
    JAR_OF_SWAMP                    ("Jar of swamp", false, true, false, false),
    MAGIC_FANG                      ("Magic fang", false, true, false, false),
    SERPENTINE_VISAGE               ("Serpentine visage", false, true, false, false),
    SERPENTINE_HELM                 ("Serpentine helm", false, true, false, false),
    TANZANITE_FANG                  ("Tanzanite fang", false, true, false, false),
    ZUL_ANDRA_TELEPORT              ("Zul-andra teleport", false, true, false, false),
    UNCUT_ONYX                      ("Uncut onyx", false, true, false, false),
    ZULRAHS_SCALES                  ("Zulrah's scales", false, true, false, false),
    TRIDENT_OF_THE_SWAMP            ("Trident of the swamp", false, true, false, false),
    TRIDENT_OF_THE_SWAMP_E          ("Trident of the swamp (e)", false, true, false, false),
    //ZULRAH

    //CHAMBERS OF XERIC
    TWISTED_BOW                     ("Twisted bow", false, true, false, false),
    ELDER_MAUL                      ("Elder maul", false, true, false, false),
    ELDER_MAUL_OR                   ("Elder maul (or)", false, true, false, false),
    KODAI_INSIGNIA                  ("Kodai insignia", false, true, false, false),
    KODAI_WAND                      ("Kodai wand", false, true, false, false),
    DRAGON_CLAWS                    ("Dragon claws", false, true, false, false),
    ANCESTRAL_HAT                   ("Ancestral hat", false, true, false, false),
    ANCESTRAL_ROBE_TOP              ("Ancestral robe top", false, true, false, false),
    ANCESTRAL_ROBE_BOTTOM           ("Ancestral robe bottom", false, true, false, false),
    TWISTED_ANCESTRAL_HAT           ("Twisted ancestral hat", false, true, false, false),
    TWISTED_ANCESTRAL_ROBE_TOP      ("Twisted ancestral robe top", false, true, false, false),
    TWISTED_ANCESTRAL_ROBE_BOTTOM   ("Twisted ancestral robe bottom", false, true, false, false),
    DINHS_BULWARK                   ("Dinh's bulwark", false, true, false, false),
    DRAGON_HUNTER_CROSSBOW          ("Dragon hunter crossbow", false, true, false, false),
    DRAGON_HUNTER_CROSSBOW_B        ("Dragon hunter crossbow (b)", false, true, false, false),
    DRAGON_HUNTER_CROSSBOW_T        ("Dragon hunter crossbow (t)", false, true, false, false),
    DRAGON_HUNTER_LANCE             ("Dragon hunter lance", false, true, false, false),
    TWISTED_BUCKLER                 ("Twisted buckler", false, true, false, false),
    //CHAMBERS OF XERIC

    //THEATRE OF BLOOD
    SCYTHE_OF_VITUR_UNCHARGED       ("Scythe of vitur (uncharged)", false, true, false, false),
    SCYTHE_OF_VITUR                 ("Scythe of vitur", false, true, false, false),
    HOLY_SCYTHE_OF_VITUR_UNCHARGED  ("Holy scythe of vitur (uncharged)", false, true, false, false),
    HOLY_SCYTHE_OF_VITUR            ("Holy scythe of vitur", false, true, false, false),
    SANGUINE_SCYTHE_OF_VITUR_UNCHARGED("Sanguine scythe of vitur (uncharged)", false, true, false, false),
    SANGUINE_SCYTHE_OF_VITUR        ("Sanguine scythe of vitur", false, true, false, false),
    GHRAZI_RAPIER                   ("Ghrazi rapier", false, true, false, false),
    HOLY_GHRAZI_RAPIER              ("Holy ghrazi rapier", false, true, false, false),
    SANGUINESTI_STAFF_UNCHARGED     ("Sanguinesti staff (uncharged)", false, true, false, false),
    SANGUINESTI_STAFF               ("Sanguinesti staff", false, true, false, false),
    HOLY_SANGUINESTI_STAFF          ("Holy sanguinesti staff", false, true, false, false),
    JUSTICIAR_FACEGUARD             ("Justiciar faceguard", false, true, false, false),
    JUSTICIAR_CHESTGUARD            ("Justiciar chestguard", false, true, false, false),
    JUSTICIAR_LEGGUARDS             ("Justiciar legguards", false, true, false, false),
    AVERNIC_DEFENDER_HILT           ("Avernic defender hilt", false, true, false, false),
    VIAL_OF_BLOOD                   ("Vial of blood", false, true, false, false),
    //THEATRE OF BLOOD

    //TOMBS OF AMASCUT
    TUMEKENS_SHADOW_UNCHARGED       ("Tumeken's shadow (uncharged)", false, true, false, false),
    TUMEKENS_SHADOW                 ("Tumeken's shadow", false, true, false, false),
    ELIDINIS_WARD                   ("Elidinis' ward", false, true, false, false),
    ELIDINIS_WARD_F                 ("Elidinis' ward (f)", false, true, false, false),
    ELIDINIS_WARD_OR                ("Elidinis' ward (or)", false, true, false, false),
    MASORI_MASK                     ("Masori mask", false, true, false, false),
    MASORI_MASK_F                   ("Masori mask (f)", false, true, false, false),
    MASORI_BODY                     ("Masori body", false, true, false, false),
    MASORI_BODY_F                   ("Masori body (f)", false, true, false, false),
    MASORI_CHAPS                    ("Masori chaps", false, true, false, false),
    MASORI_CHAPS_F                  ("Masori chaps (f)", false, true, false, false),
    LIGHTBEARER                     ("Lightbearer", false, true, false, false),
    OSMUMTENS_FANG                  ("Osmumten's fang", false, true, false, false),
    OSMUMTENS_FANG_OR               ("Osmumten's fang (or)", false, true, false, false),
    //TOMBS OF AMASCUT


    //FISHING
    ANGLER_HAT                      ("Angler hat", false, true, false, false),
    ANGLER_TOP                      ("Angler top", false, true, false, false),
    ANGLER_WADERS                   ("Angler waders", false, true, false, false),
    ANGLER_BOOTS                    ("Angler boots", false, true, false, false),
    //FISHING

    //MAGIC TRAINING ARENA
    BEGINNER_WAND                   ("Beginner wand", false, true, false, false),
    APPRENTICE_WAND                 ("Apprentice wand", false, true, false, false),
    TEACHER_WAND                    ("Teacher wand", false, true, false, false),
    MASTER_WAND                     ("Master wand", false, true, false, false),
    INFINITY_HAT                    ("Infinity hat", false, true, false, false),
    INFINITY_TOP                    ("Infinity top", false, true, false, false),
    INFINITY_BOTTOMS                ("Infinity bottoms", false, true, false, false),
    DARK_INFINITY_HAT               ("Dark infinity hat", false, true, false, false),
    DARK_INFINITY_TOP               ("Dark infinity top", false, true, false, false),
    DARK_INFINITY_BOTTOMS           ("Dark infinity bottoms", false, true, false, false),
    LIGHT_INFINITY_HAT              ("Light infinity hat", false, true, false, false),
    LIGHT_INFINITY_TOP              ("Light infinity top", false, true, false, false),
    LIGHT_INFINITY_BOTTOMS          ("Light infinity bottoms", false, true, false, false),
    INFINITY_BOOTS                  ("Infinity boots", false, true, false, false),
    INFINITY_GLOVES                 ("Infinity gloves", false, true, false, false),
    MAGES_BOOK                      ("Mage's book", false, true, false, false),
    //MAGIC TRAINING ARENA

    //ROGUES DEN
    ROGUE_MASK                      ("Rogue mask", false, true, false, false),
    ROGUE_TOP                       ("Rogue top", false, true, false, false),
    ROGUE_TROUSERS                  ("Rogue trousers", false, true, false, false),
    ROGUE_BOOTS                     ("Rogue boots", false, true, false, false),
    ROGUE_GLOVES                    ("Rogue gloves", false, true, false, false),
    //ROGUES DEN

    //WOODCUTTING
    LUMBERJACK_HAT                  ("Lumberjack hat", false, true, false, false),
    LUMBERJACK_TOP                  ("Lumberjack top", false, true, false, false),
    LUMBERJACK_LEGS                 ("Lumberjack legs", false, true, false, false),
    LUMBERJACK_BOOTS                ("Lumberjack boots", false, true, false, false),
    //WOODCUTTING

    //CHAMPIONS CHALLENGE
    EARTH_WARRIOR_CHAMPION_SCROLL   ("Earth warrior champion scroll", false, true, false, false),
    GIANT_CHAMPION_SCROLL           ("Giant champion scroll", false, true, false, false),
    GHOUL_CHAMPION_SCROLL           ("Ghoul champion scroll", false, true, false, false),
    GOBLIN_CHAMPION_SCROLL          ("Goblin champion scroll", false, true, false, false),
    HOBGOBLIN_CHAMPION_SCROLL       ("Hobgoblin champion scroll", false, true, false, false),
    IMP_CHAMPION_SCROLL             ("Imp champion scroll", false, true, false, false),
    JOGRE_CHAMPION_SCROLL           ("Jogre champion scroll", false, true, false, false),
    LESSER_DEMON_CHAMPION_SCROLL    ("Lesser demon champion scroll", false, true, false, false),
    SKELETON_CHAMPION_SCROLL        ("Skeleton champion scroll", false, true, false, false),
    ZOMBIE_CHAMPION_SCROLL          ("Zombie champion scroll", false, true, false, false),
    //CHAMPIONS CHALLENGE

    //CHAOS DRUIDS
    ELDER_CHAOS_TOP                 ("Elder chaos top", false, true, false, false),
    ELDER_CHAOS_ROBE                ("Elder chaos robe", false, true, false, false),
    ELDER_CHAOS_HOOD                ("Elder chaos hood", false, true, false, false),
    ELDER_CHAOS_TOP_OR              ("Elder chaos top (or)", false, true, false, false),
    ELDER_CHAOS_ROBE_OR             ("Elder chaos robe (or)", false, true, false, false),
    ELDER_CHAOS_HOOD_OR             ("Elder chaos hood (or)", false, true, false, false),
    //CHAOS DRUIDS

    //MINING
    PROSPECTOR_HELMET               ("Prospector helmet", false, true, false, false),
    PROSPECTOR_JACKET               ("Prospector jacket", false, true, false, false),
    PROSPECTOR_LEGS                 ("Prospector legs", false, true, false, false),
    PROSPECTOR_BOOTS                ("Prospector boots", false, true, false, false),
    //MINING

    //REVENANTS
    VIGGORAS_CHAINMACE_U            ("Viggora's chainmace (u)", false, true, false, false),
    CRAWS_BOW_U                     ("Craw's bow (u)", false, true, false, false),
    THAMMARONS_SCEPTRE_U            ("Thammaron's sceptre (u)", false, true, false, false),
    AMULET_OF_AVARICE               ("Amulet of avarice", false, true, false, false),
    VIGGORAS_CHAINMACE              ("Viggora's chainmace", false, true, false, false),
    CRAWS_BOW                       ("Craw's bow", false, true, false, false),
    THAMMARONS_SCEPTRE              ("Thammaron's sceptre", false, true, false, false),
    URSINE_CHAINMACE_U              ("Ursine chainmace (u)", false, true, false, false),
    WEBWEAVER_BOW_U                 ("Webweaver bow (u)", false, true, false, false),
    ACCURSED_SCEPTRE_U              ("Accursed sceptre (u)", false, true, false, false),
    URSINE_CHAINMACE                ("Ursine chainmace", false, true, false, false),
    WEBWEAVER_BOW                   ("Webweaver bow", false, true, false, false),
    ACCURSED_SCEPTRE                ("Accursed sceptre", false, true, false, false),
    //REVENANTS

    //GRACEFUL
    GRACEFUL_HOOD                   ("Graceful hood", false, true, false, false),
    GRACEFUL_CAPE                   ("Graceful cape", false, true, false, false),
    GRACEFUL_TOP                    ("Graceful top", false, true, false, false),
    GRACEFUL_LEGS                   ("Graceful legs", false, true, false, false),
    GRACEFUL_GLOVES                 ("Graceful gloves", false, true, false, false),
    GRACEFUL_BOOTS                  ("Graceful boots", false, true, false, false),
    //GRACEFUL

    //SLAYER
    CRAWLING_HAND                   ("Crawling hand", false, true, false, false),
    COCKATRICE_HEAD                 ("Cockatrice head", false, true, false, false),
    BASILISK_HEAD                   ("Basilisk head", false, true, false, false),
    KURASK_HEAD                     ("Kurask head", false, true, false, false),
    IMBUED_HEART                    ("Imbued heart", false, true, false, false),
    SATURATED_HEART                 ("Saturated heart", false, true, false, false),
    ETERNAL_GEM                     ("Eternal gem", false, true, false, false),
    DUST_BATTLESTAFF                ("Dust battlestaff", false, true, false, false),
    MIST_BATTLESTAFF                ("Mist battlestaff", false, true, false, false),
    GRANITE_MAUL                    ("Granite maul", false, true, false, false),
    MUDSKIPPER_HAT                  ("Mudskipper hat", false, true, false, false),
    FLIPPERS                        ("Flippers", false, true, false, false),
    BRINE_SABER                     ("Brine saber", false, true, false, false),
    LEAF_BLADED_SWORD               ("Leaf-bladed sword", false, true, false, false),
    LEAF_BLADED_BATTLEAXE           ("Leaf-bladed battleaxe", false, true, false, false),
    GRANITE_LONGSWORD               ("Granite longsword", false, true, false, false),
    GRANITE_BOOTS                   ("Granite boots", false, true, false, false),
    WYVERN_VISAGE                   ("Wyvern visage", false, true, false, false),
    GRANITE_LEGS                    ("Granite legs", false, true, false, false),
    GRANITE_HELM                    ("Granite helm", false, true, false, false),
    ADAMANT_BOOTS                   ("Adamant boots", false, false, false, false),
    RUNE_BOOTS                      ("Rune boots", false, true, false, false),
    DRAGON_BOOTS                    ("Dragon boots", false, true, false, false),
    DRAGON_BOOTS_G                  ("Dragon boots (g)", false, true, false, false),
    UNCHARGED_TRIDENT               ("Uncharged trident", false, true, false, false),
    DARK_BOW                        ("Dark bow", false, true, false, false),
    DRAGON_HARPOON                  ("Dragon harpoon", false, true, false, false),
    DRAGON_SWORD                    ("Dragon sword", false, true, false, false),
    BROKEN_DRAGON_HASTA             ("Broken dragon hasta", false, true, false, false),
    DRAKES_TOOTH                    ("Drake's tooth", false, true, false, false),
    DRAKES_CLAW                     ("Drake's claw", false, true, false, false),
    MYSTIC_HAT_LIGHT                ("Mystic hat (light)", false, true, false, false),
    MYSTIC_ROBE_TOP_LIGHT           ("Mystic robe top (light)", false, true, false, false),
    MYSTIC_ROBE_BOTTOM_LIGHT        ("Mystic robe bottom (light)", false, true, false, false),
    MYSTIC_GLOVES_LIGHT             ("Mystic gloves (light)", false, true, false, false),
    MYSTIC_BOOTS_LIGHT              ("Mystic boots (light)", false, true, false, false),
    MYSTIC_HAT_DARK                 ("Mystic hate (dark)", false, true, false, false),
    MYSTIC_ROBE_TOP_DARK            ("Mystic robe top (dark)", false, true, false, false),
    MYSTIC_ROBE_BOTTOM_DARK         ("Mystic robe bottom (dark)", false, true, false, false),
    MYSTIC_GLOVES_DARK              ("Mystic gloves (dark)", false, true, false, false),
    MYSTIC_BOOTS_DARK               ("Mystic boots (dark)", false, true, false, false),
    MYSTIC_HAT_DUSK                 ("Mystic hat (dusk)", false, true, false, false),
    MYSTIC_ROBE_TOP_DUSK            ("Mystic robe top (dusk)", false, true, false, false),
    MYSTIC_ROBE_BOTTOM_DUSK         ("Mystic robe bottom (dusk)", false, true, false, false),
    MYSTIC_GLOVES_DUSK              ("Mystic gloves (dusk)", false, true, false, false),
    MYSTIC_BOOTS_DUSK               ("Mystic boots (or)", false, true, false, false),
    MYSTIC_HAT_OR                   ("Mystic hat (or)", false, true, false, false),
    MYSTIC_ROBE_TOP_OR              ("Mystic robe top (or)", false, true, false, false),
    MYSTIC_ROBE_BOTTOM_OR           ("Mystic robe bottom (or)", false, true, false, false),
    MYSTIC_GLOVES_OR                ("Mystic gloves (or)", false, true, false, false),
    MYSTIC_BOOTS_OR                 ("Mystic boots (or)", false, true, false, false),
    BASILISK_JAW                    ("Basilisk jaw", false, true, false, false),
    DAGONHAI_HAT                    ("Dagon'hai hat", false, true, false, false),
    DAGONHAI_ROBE_TOP               ("Dagon'hai robe top", false, true, false, false),
    DAGONHAI_ROBE_BOTTOM            ("Dagon'hai robe bottom", false, true, false, false),
    BLOOD_SHARD                     ("Blood shard", false, true, false, false),
    ANCIENT_CEREMONIAL_MASK         ("Ancient ceremonial mask", false, true, false, false),
    ANCIENT_CEREMONIAL_TOP          ("Ancient ceremonial top", false, true, false, false),
    ANCIENT_CEREMONIAL_LEGS         ("Ancient ceremonial legs", false, true, false, false),
    ANCIENT_CEREMONIAL_GLOVES       ("Ancient ceremonial gloves", false, true, false, false),
    ANCIENT_CEREMONIAL_BOOTS        ("Ancient ceremonial boots", false, true, false, false),
    WARPED_SCEPTRE                  ("Warped sceptre", false, true, false, false),
    ARANEA_BOOTS                    ("Aranea boots", false, true, false, false),
    //SLAYER

    //TZHAAR
    OBSIDIAN_CAPE                   ("Obsidian cape", false, true, false, false),
    TOKTZ_KET_XIL                   ("Toktz-ket-xil", false, true, false, false),
    TZHAAR_KET_OM                   ("Tzhaar-ket-om", false, true, false, false),
    TOKTZ_XIL_AK                    ("Toktz-xil-ak", false, true, false, false),
    TOKTZ_XIL_EK                    ("Toktz-xil-ek", false, true, false, false),
    TOKTZ_MEJ_TAL                   ("Toktz-mej-tal", false, true, false, false),
    TOKTZ_XIL_UL                    ("Toktz-xil-ul", false, true, false, false),
    OBSIDIAN_HELMET                 ("Obsidian helmet", false, true, false, false),
    OBSIDIAN_PLATEBODY              ("Obsidian platebody", false, true, false, false),
    OBSIDIAN_PLATELEGS              ("Obsidian platelegs", false, true, false, false),
    //TZHAAR

    //MISC
    ANTI_DRAGON_SHIELD              ("Anti-dragon shield", false, true, false, false),
    DRAGONFIRE_SHIELD               ("Dragonfire shield", false, true, false, false),
    DRAGON_WARHAMMER                ("Dragon warhammer", false, true, false, false),
    LONG_BONE                       ("Long bone", false, true, false, false),
    CURVED_BONE                     ("Curved bone", false, true, false, false),
    ECUMENICAL_KEY                  ("Ecumenical key", false, true, false, false),
    ANCIENT_SHARD                   ("Ancient shard", false, true, false, false),
    DARK_TOTEM_BASE                 ("Dark totem base", false, true, false, false),
    DARK_TOTEM_MIDDLE               ("Dark totem middle", false, true, false, false),
    DARK_TOTEM_TOP                  ("Dark totem top", false, true, false, false),
    CHEWED_BONES                    ("Chewed bones", false, true, false, false),
    DRAGON_FULL_HELM                ("Dragon full helm", false, true, false, false),
    SHIELD_LEFT_HALF                ("Shield left half", false, true, false, false),
    DRAGON_METAL_SLICE              ("Dragon metal slice", false, true, false, false),
    DRAGON_METAL_LUMP               ("Dragon metal lump", false, true, false, false),
    DRAGON_LIMBS                    ("Dragon limbs", false, true, false, false),
    DRAGON_SPEAR                    ("Dragon spear", false, true, false, false),
    AMULET_OF_ETERNAL_GLORY         ("Amulet of eternal glory", false, true, false, false),
    SHAMAN_MASK                     ("Shaman mask", false, true, false, false),
    RIGHT_SKULL_HALF                ("Right skull half", false, true, false, false),
    LEFT_SKULL_HALF                 ("Left skull half", false, true, false, false),
    TOP_OF_SCEPTRE                  ("Top of sceptre", false, true, false, false),
    BOTTOM_OF_SCEPTRE               ("Bottom of sceptre", false, true, false, false),
    MOSSY_KEY                       ("Mossy key", false, true, false, false),
    GIANT_KEY                       ("Giant key", false, true, false, false),
    HESPORI_SEED                    ("Hespori seed", false, true, false, false),
    CRYSTAL_SHARD                   ("Crystal shard", false, true, false, false),
    DUSTY_KEY                       ("Dusty key", false, true, false, false),
    BRITTLE_KEY                     ("Brittle key", false, true, false, false),
    BRIMSTONE_KEY                   ("Brimstone key", false, true, false, false),
    LOOP_HALF_OF_KEY                ("Loop half of key", false, true, false, false),
    TOOTH_HALF_OF_KEY               ("Tooth half of key", false, true, false, false),
    CRYSTAL_KEY                     ("Crystal key", false, true, false, false),
    CLUE_SCROLL_MEDIUM              ("Clue scroll (medium)", false, true, false, false),
    CLUE_SCROLL_HARD                ("Clue scroll (hard)", false, true, false, false),
    CLUE_SCROLL_ELITE               ("Clue scroll (elite)", false, true, false, false),
    DIAMOND_BOLT_TIPS               ("Diamond bolt tips", false, true, false, false),
    DRAGONSTONE_BOLT_TIPS           ("Dragonstone bolt tips", false, true, false, false),
    ONYX_BOLT_TIPS                  ("Onyx bolt tips", false, true, false, false),
    BONECRUSHER_NECKLACE            ("Bonecrusher necklace", false, true, false, false),
    ZAMORAKIAN_HASTA                ("Zamorakian hasta", false, true, false, false),
    //MISC

    //ADAMANT ITEMS
    ADAMANT_AXE                      ("Adamant axe", false, true, true, false),
    ADAMANT_MED_HELM                 ("Adamant med helm", false, true, true, false),
    ADAMANT_BATTLEAXE                ("Adamant batleaxe", false, true, true, false),
    //ADAMANT ITEMS

    //RUNE ITEMS
    RUNE_DAGGER                     ("Rune dagger", false, true, true, false),
    RUNE_AXE                        ("Rune axe", false, true, true, false),
    RUNE_PICKAXE                    ("Rune pickaxe", false, true, true, false),
    RUNE_MACE                       ("Rune mace", false, true, true, false),
    RUNE_MED_HELM                   ("Rune med helm", false, true, true, false),
    RUNITE_BOLTS_UNF                ("Runite bolts (unf)", false, true, false, false),
    RUNITE_BOLTS                    ("Runite bolts", false, true, false, false),
    RUNE_DART_TIP                   ("Rune dart tip", false, true, false, false),
    RUNE_DART                       ("Rune dart", false, true, false, false),
    RUNE_SCIMITAR                   ("Rune scimitar", false, true, true, false),
    RUNE_SPEAR                      ("Rune spear", false, true, true, false),
    RUNE_HASTA                      ("Rune hasta", false, true, true, false),
    RUNE_ARROWTIPS                  ("Rune arrowtips", false, true, false, false),
    RUNITE_LIMBS                    ("Runite limbs", false, true, false, false),
    RUNITE_CROSSBOW_U               ("Runite crossbow (u)", false, true, false, false),
    RUNE_CROSSBOW                   ("Rune crossbow", false, true, false, false),
    RUNE_LONGSWORD                  ("Rune longsword", false, true, true, false),
    RUNE_JAVELIN_HEADS              ("Rune javelin heads", false, true, false, false),
    RUNE_FULL_HELM                  ("Rune full helm", false, true, true, false),
    RUNE_KNIFE                      ("Rune knife", false, true, false, false),
    RUNE_SQ_SHIELD                  ("Rune sq shield", false, true, true, false),
    RUNE_WARHAMMER                  ("Rune warhammer", false, true, true, false),
    RUNE_BATTLEAXE                  ("Rune battleaxe", false, true, true, false),
    RUNE_CHAINBODY                  ("Rune chainbody", false, true, true, false),
    RUNE_KITESHIELD                 ("Rune kiteshield", false, true, true, false),
    RUNE_CLAWS                      ("Rune claws", false, true, true, false),
    RUNE_2H_SWORD                   ("Rune 2h sword", false, true, true, false),
    RUNE_PLATELEGS                  ("Rune platelegs", false, true, true, false),
    RUNE_PLATESKIRT                 ("Rune plateskirt", false, true, true, false),
    RUNE_PLATEBODY                  ("Rune platebody", false, true, true, false),
    //RUNE ITEMS

    //DRAGON ITEMS
    DRAGON_MED_HELM                 ("Dragon med helm", false, true, true, false),
    DRAGON_DAGGER                   ("Dragon dagger", false, true, true, false),
    DRAGON_MACE                     ("Dragon mace", false, true, true, false),
    DRAGON_HASTA                    ("Dragon hasta", false, true, true, false),
    DRAGON_SCIMITAR                 ("Dragon scimitar", false, true, true, false),
    DRAGON_LONGSWORD                ("Dragon longsword", false, true, true, false),
    DRAGON_BATTLEAXE                ("Dragon battleaxe", false, true, true, false),
    DRAGON_HALBERD                  ("Dragon halberd", false, true, true, false),
    DRAGON_PLATESKIRT               ("Dragon plateskirt", false, true, true, false),
    DRAGON_PLATELEGS                ("Dragon platelegs", false, true, true, false),
    DRAGON_CROSSBOW_U               ("Dragon crossbow (u)", false, true, false, false),
    DRAGON_CROSSBOW                 ("Dragon crossbow", false, true, false, false),
    DRAGON_DART_TIP                 ("Dragon dart tip", false, true, false, false),
    DRAGON_DART                     ("Dragon dart", false, true, false, false),
    DRAGON_ARROWTIPS                ("Dragon arrowtips", false, true, false, false),
    DRAGON_ARROW                    ("Dragon arrow", false, true, false, false),
    DRAGON_BOLTS_UNF                ("Dragon bolts (unf)", false, true, false, false),
    DRAGON_BOLTS                    ("Dragon bolts", false, true, false, false),
    DRAGON_JAVELIN_HEADS            ("Dragon javelin heads", false, true, false, false),
    //DRAGON ITEMS

    //MOON ITEMS
    ECLIPSE_ATLATL                  ("Eclipse atlatl", false, true, false, false),
    ECLIPSE_MOON_HELM               ("Eclipse moon helm", false, true, false, false),
    ECLIPSE_MOON_CHESTPLATE         ("Eclipse moon chestplate", false, true, false, false),
    ECLIPSE_MOON_TASSETS            ("Eclipse moon tassets", false, true, false, false),
    DUAL_MACUAHUITL                 ("Dual macuahuitl", false, true, false, false),
    BLOOD_MOON_HELM                 ("Blood moon helm", false, true, false, false),
    BLOOD_MOON_CHESTPLATE           ("Blood moon chestplate", false, true, false, false),
    BLOOD_MOON_TASSETS              ("Blood moon tassets", false, true, false, false),
    BLUE_MOON_SPEAR                 ("Blue moon spear", false, true, false, false),
    BLUE_MOON_HELM                  ("Blue moon helm", false, true, false, false),
    BLUE_MOON_CHESTPLATE            ("Blue moon chestplate", false, true, false, false),
    BLUE_MOON_TASSETS               ("Blue moon tassets", false, true, false, false),
    ATLATL_DART                     ("Atlatl dart", false, true, false, false),
    //MOON ITEMS

    //JEWELLERY
    BURNING_AMULET                  ("Burning amulet", true, true, false, false),
    AMULET_OF_MAGIC                 ("Amulet of magic", false, true, false, false),
    AMULET_OF_MAGIC_T               ("Amulet of magic (t)", false, true, false, false),
    AMULET_OF_STRENGTH              ("Amulet of strength", false, true, false, false),
    AMULET_OF_STRENGTH_T            ("Amulet of strength (t)", false, true, false, false),
    AMULET_OF_POWER                 ("Amulet of power", false, true, false, false),
    AMULET_OF_POWER_T               ("Amulet of power (t)", false, true, false, false),
    AMULET_OF_GLORY                 ("Amulet of glory", true, true, false, false),
    AMULET_OF_GLORY_T               ("Amulet of glory", true, true, false, false),
    AMULET_OF_FURY                  ("Amulet of fury", false, true, false, false),
    AMULET_OF_FURY_OR               ("Amulet of fury (or)", false, true, false, false),
    AMULET_OF_TORTURE               ("Amulet of torture", false, true, false, false),
    AMULET_OF_TORTURE_OR            ("Amulet of torture (or)", false, true, false, false),
    AMULET_OF_BLOOD_FURY            ("Amulet of blood fury", false, true, false, false),
    SALVE_AMULET                    ("Salve amulet", false, true, false, false),
    SALVE_AMULET_I                  ("Salve amulet (i)", false, true, false, false),
    SALVE_AMULET_E                  ("Salve amulet (e)", false, true, false, false),
    SALVE_AMULET_EI                 ("Salve amulet (ei)", false, true, false, false),
    GAMES_NECKLACE                  ("Games necklace", false, true, false, false),
    BINDING_NECKLACE                ("Binding necklace", false, true, false, false),
    DIGSITE_PENDANT                 ("Digsite pendant", true, true, false, false),
    PHOENIX_NECKLACE                ("Phoenix necklace", false, true, false, false),
    SKILLS_NECKLACE                 ("Skills necklace", true, true, false, false),
    BERSERKER_NECKLACE              ("Berserker necklace", false, true, false, false),
    BERSERKER_NECKLACE_OR           ("Berserker necklace (or)", false, true, false, false),
    NECKLACE_OF_ANGUISH             ("Necklace of anguish", false, true, false, false),
    NECKLACE_OF_ANGUISH_OR          ("Necklace of anguish (or)", false, true, false, false),
    RING_OF_DUELING                 ("Ring of dueling", true, true, false, false),
    RING_OF_RECOIL                  ("Ring of recoil", false, true, false, false),
    RING_OF_FORGING                 ("Ring of forging", false, true, false, false),
    RING_OF_LIFE                    ("Ring of life", false, true, false, false),
    RING_OF_WEALTH                  ("Ring of wealth", true, true, false, false),
    RING_OF_STONE                   ("Ring of stone", false, true, false, false),
    RING_OF_SUFFERING               ("Ring of suffering", true, true, false, false),
    COMBAT_BRACELET                 ("Combat bracelet", true, true, false, false),
    REGEN_BRACELET                  ("Regen bracelet", false, true, false, false),
    TORMENTED_BRACELET              ("Tormented bracelet", false, true, false, false),
    TORMENTED_BRACELET_OR           ("Tormented bracelet (or)", false, true, false, false),
    //TODO SLAYER RING SUPPORT
    SLAYER_RING                     ("Slayer ring", true, true, false, false),
    SLAYER_RING_ETERNAL             ("Slayer ring (eternal)", false, true, false, false),
    //JEWELLERY

    //MELEE GEAR
    BERSERKER_HELM                  ("Berserker helm", false, true, false, false),
    HELM_OF_NEITIZNOT               ("Helm of neitiznot", false, true, false, false),
    NEITIZNOT_FACEGUARD             ("Neitiznot faceguard", false, true, false, false),
    SPIKED_MANACLES                 ("Spiked manacles", false, true, false, false),

    FIGHTER_TORSO                   ("Fighter torso", true, true, false, false),
    FIGHTER_TORSO_OR                ("Fighter torso", true, true, false, false),
    ADAMANT_DEFENDER                ("Adamant defender", false, true, false, false),
    RUNE_DEFENDER                   ("Rune defender", true, true, false, false),
    DRAGON_DEFENDER                 ("Dragon defender", true, true, false, false),
    AVERNIC_DEFENDER                ("Avernic defender", true, true, false, false),
    GHOMMALS_AVERNIC_DEFENDER       ("Ghommal's avernic defender", true, true, false, false),
    MITHRIL_GLOVES                  ("Mithril gloves", false, true, false, false),
    ADAMANT_GLOVES                  ("Adamant gloves", false, true, false, false),
    RUNE_GLOVES                     ("Rune gloves", false, true, false, false),
    DRAGON_GLOVES                   ("Dragon gloves", false, true, false, false),
    BARROWS_GLOVES                  ("Barrows gloves", false, true, false, false),
    FIRE_CAPE                       ("Fire cape", true, true, false, false),
    MYTHICAL_CAPE                   ("Mythical cape", false, true, false, false),
    INFERNAL_CAPE                   ("Infernal cape", true, true, false, false),
    FIRE_MAX_CAPE                   ("Fire max cape", true, true, false, false),
    INFERNAL_MAX_CAPE               ("Infernal max cape", true, true, false, false),
    ARCLIGHT                        ("Arclight", false, true, false, false),
    DRAGON_DAGGER_P_PLUS_PLUS       ("Dragon dagger(p++)", false, true, false, false),
    KERIS_PARTISAN                  ("Keris partisan", false, true, false, false),
    KERIS_PARTISAN_OF_CORRUPTION    ("Keris partisan of corruption", false, true, false, false),
    KERIS_PARTISAN_OF_THE_SUN       ("Keris partisan of the sun", false, true, false, false),
    KERIS_PARTISAN_OF_BREACHING     ("Keris partisan of breaching", false, true, false, false),
    ZOMBIE_AXE                      ("Zombie axe", false, true, false, false),
    //MELEE GEAR

    //RANGING GEAR
    BLACK_CHINCHOMPA                ("Black chinchompa", false, true, false, false),
    CARNIVOROUS_CHINCHOMPA          ("Carnivorous chinchompa", false, true, false, false),
    CHINCHOMPA                      ("Chinchompa", false, true, false, false),
    SNAKESKIN_BANDANA               ("Snakeskin bandana", false, true, false, false),
    SNAKESKIN_BODY                  ("Snakeskin body", false, true, false, false),
    SNAKESKIN_BOOTS                 ("Snakeskin boots", false, true, false, false),
    SNAKESKIN_CHAPS                 ("Snakeskin chaps", false, true, false, false),
    SNAKESKIN_VAMBRACES             ("Snakeskin vambraces", false, true, false, false),
    SNAKESKIN_SHIELD                ("Snakeskin shield", false, true, false, false),
    MAGIC_SHORTBOW                  ("Magic shortbow", false, false, false, false),
    MAGIC_SHORTBOW_I                ("Magic shortbow (i)", false, true, false, false),
    DORGESHUUN_CROSSBOW             ("Dorgeshuun crossbow", false, true, false, false),
    ROBIN_HOOD_HAT                  ("Robin hood hat", false, true, false, false),
    RANGERS_TUNIC                   ("Rangers' tunic", false, true, false, false),
    RANGERS_TIGHTS                  ("Rangers' tights", false, true, false, false),
    RANGER_GLOVES                   ("Ranger gloves", false, true, false, false),
    RANGER_BOOTS                    ("Ranger boots", false, true, false, false),
    GREEN_DHIDE_BODY                ("Green d'hide body", false, false, true, false),
    GREEN_DHIDE_CHAPS               ("Green d'hide chaps", false, false, true, false),
    GREEN_DHIDE_VAMBRACES           ("Green d'hide vambraces", false, false, true, false),
    GREEN_DHIDE_SHIELD              ("Green d'hide shield", false, true, false, false),
    GREEN_DHIDE_BODY_G              ("Green d'hide body (g)", false, false, false, false),
    GREEN_DHIDE_CHAPS_G             ("Green d'hide chaps (g)", false, false, false, false),
    GREEN_DHIDE_VAMBRACES_G         ("Green d'hide vambraces (g)", false, false, false, false),
    GREEN_DHIDE_BODY_T              ("Green d'hide body (t)", false, false, false, false),
    GREEN_DHIDE_CHAPS_T             ("Green d'hide chaps (t)", false, false, false, false),
    GREEN_DHIDE_VAMBRACES_T         ("Green d'hide vambraces (t)", false, false, false, false),
    BLUE_DHIDE_BODY                 ("Blue d'hide body", false, false, true, false),
    BLUE_DHIDE_CHAPS                ("Blue d'hide chaps", false, false, true, false),
    BLUE_DHIDE_VAMBRACES            ("Blue d'hide vambraces", false, false, true, false),
    BLUE_DHIDE_SHIELD               ("Blue d'hide shield", false, true, false, false),
    BLUE_DHIDE_BODY_G               ("Blue d'hide body (g)", false, false, false, false),
    BLUE_DHIDE_CHAPS_G              ("Blue d'hide chaps (g)", false, false, false, false),
    BLUE_DHIDE_VAMBRACES_G          ("Blue d'hide vambraces (g)", false, false, false, false),
    BLUE_DHIDE_BODY_T               ("Blue d'hide body (t)", false, false, false, false),
    BLUE_DHIDE_CHAPS_T              ("Blue d'hide chaps (t)", false, false, false, false),
    BLUE_DHIDE_VAMBRACES_T          ("Blue d'hide vambraces (t)", false, false, false, false),
    RED_DHIDE_BODY                  ("Red d'hide body", false, false, true, false),
    RED_DHIDE_CHAPS                 ("Red d'hide chaps", false, false, true, false),
    RED_DHIDE_VAMBRACES             ("Red d'hide vambraces", false, false, true, false),
    RED_DHIDE_SHIELD                ("Red d'hide shield", false, true, false, false),
    RED_DHIDE_BODY_G                ("Red d'hide body (g)", false, false, false, false),
    RED_DHIDE_CHAPS_G               ("Red d'hide chaps (g)", false, false, false, false),
    RED_DHIDE_VAMBRACES_G           ("Red d'hide vambraces (g)", false, false, false, false),
    RED_DHIDE_BODY_T                ("Red d'hide body (t)", false, false, false, false),
    RED_DHIDE_CHAPS_T               ("Red d'hide chaps (t)", false, false, false, false),
    RED_DHIDE_VAMBRACES_T           ("Red d'hide vambraces (t)", false, false, false, false),
    BLACK_DHIDE_BODY                ("Black d'hide body", false, false, false, false),
    BLACK_DHIDE_CHAPS               ("Black d'hide chaps", false, false, false, false),
    BLACK_DHIDE_VAMBRACES           ("Black d'hide vambraces", false, false, false, false),
    BLACK_DHIDE_SHIELD              ("Black d'hide shield", false, true, false, false),
    BLACK_DHIDE_BODY_G              ("Black d'hide body (g)", false, false, false, false),
    BLACK_DHIDE_CHAPS_G             ("Black d'hide chaps (g)", false, false, false, false),
    BLACK_DHIDE_VAMBRACES_G         ("Black d'hide vambraces (g)", false, false, false, false),
    BLACK_DHIDE_BODY_T              ("Black d'hide body (t)", false, false, false, false),
    BLACK_DHIDE_CHAPS_T             ("Black d'hide chaps (t)", false, false, false, false),
    BLACK_DHIDE_VAMBRACES_T         ("Black d'hide vambraces (t)", false, false, false, false),
    ANCIENT_COIF                    ("Ancient coif", false, true, false, false),
    ANCIENT_DHIDE_BODY              ("Ancient d'hide body", false, true, false, false),
    ANCIENT_CHAPS                   ("Ancient chaps", false, true, false, false),
    ANCIENT_BRACERS                 ("Ancient bracers", false, true, false, false),
    ANCIENT_DHIDE_BOOTS             ("Ancient d'hide boots", false, true, false, false),
    ANCIENT_DHIDE_SHIELD            ("Ancient d'hide shield", false, true, false, false),
    ARMADYL_COIF                    ("Armadyl coif", false, true, false, false),
    ARMADYL_DHIDE_BODY              ("Armadyl d'hide body", false, true, false, false),
    ARMADYL_CHAPS                   ("Armadyl chaps", false, true, false, false),
    ARMADYL_BRACERS                 ("Armadyl bracers", false, true, false, false),
    ARMADYL_DHIDE_BOOTS             ("Armadyl d'hide boots", false, true, false, false),
    ARMADYL_DHIDE_SHIELD            ("Armadyl d'hide shield", false, true, false, false),
    BANDOS_COIF                     ("Bandos coif", false, true, false, false),
    BANDOS_DHIDE_BODY               ("Bandos d'hide body", false, true, false, false),
    BANDOS_CHAPS                    ("Bandos chaps", false, true, false, false),
    BANDOS_BRACERS                  ("Bandos bracers", false, true, false, false),
    BANDOS_DHIDE_BOOTS              ("Bandos d'hide boots", false, true, false, false),
    BANDOS_DHIDE_SHIELD             ("Bandos d'hide shield", false, true, false, false),
    GUTHIX_COIF                     ("Guthix coif", false, true, false, false),
    GUTHIX_DHIDE_BODY               ("Guthix d'hide body", false, true, false, false),
    GUTHIX_CHAPS                    ("Guthix chaps", false, true, false, false),
    GUTHIX_BRACERS                  ("Guthix bracers", false, true, false, false),
    GUTHIX_DHIDE_BOOTS              ("Guthix d'hide boots", false, true, false, false),
    GUTHIX_DHIDE_SHIELD             ("Guthix d'hide shield", false, true, false, false),
    SARADOMIN_COIF                  ("Saradomin coif", false, true, false, false),
    SARADOMIN_DHIDE_BODY            ("Saradomin d'hide body", false, true, false, false),
    SARADOMIN_CHAPS                 ("Saradomin chaps", false, true, false, false),
    SARADOMIN_BRACERS               ("Saradomin bracers", false, true, false, false),
    SARADOMIN_DHIDE_BOOTS           ("Saradomin d'hide boots", false, true, false, false),
    SARADOMIN_DHIDE_SHIELD          ("Saradomin d'hide shield", false, true, false, false),
    ZAMORAK_COIF                    ("Zamorak coif", false, true, false, false),
    ZAMORAK_DHIDE_BODY              ("Zamorak d'hide body", false, true, false, false),
    ZAMORAK_CHAPS                   ("Zamorak chaps", false, true, false, false),
    ZAMORAK_BRACERS                 ("Zamorak bracers", false, true, false, false),
    ZAMORAK_DHIDE_BOOTS             ("Zamorak d'hide boots", false, true, false, false),
    ZAMORAK_DHIDE_SHIELD            ("Zamorak d'hide shield", false, true, false, false),
    CRYSTAL_HELM                    ("Crystal helm", false, true, false, false),
    CRYSTAL_BODY                    ("Crystal body", false, true, false, false),
    CRYSTAL_LEGS                    ("Crystal legs", false, true, false, false),
    TOXIC_BLOWPIPE                  ("Toxic blowpipe", false, true, false, false),
    BLAZING_BLOWPIPE                ("Blazing blowpipe", false, true, false, false),
    ODIUM_WARD                      ("Odium ward", false, true, false, false),
    DRAGONFIRE_WARD                 ("Dragonfire ward", false, true, false, false),
    AVAS_ATTRACTOR                  ("Ava's attractor", false, true, false, false),
    AVAS_ACCUMULATOR                ("Ava's accumulator", false, true, false, false),
    BOLT_POUCH                      ("Bolt pouch", false, true, false, false),
    BROAD_BOLTS                     ("Broad bolts", false, true, false, false),
    AMETHYST_BROAD_BOLTS            ("Amethyst broad bolts", false, true, false, false),
    SAPPHIRE_BOLTS_E                ("Sapphire bolts (e)", false, true, false, false),
    RUBY_BOLTS_E                    ("Ruby bolts (e)", false, true, false, true),
    DIAMOND_BOLTS_E                 ("Diamond bolts (e)", false, true, false, true),
    ONYX_BOLTS_E                    ("Onyx bolts (e)", false, true, false, false),
    SAPPHIRE_DRAGON_BOLTS_E         ("Sapphire dragon bolts (e)", false, true, false, false),
    RUBY_DRAGON_BOLTS_E             ("Ruby dragon bolts (e)", false, true, false, false),
    DIAMOND_DRAGON_BOLTS_E          ("Diamond dragon bolts (e)", false, true, false, false),
    ONYX_DRAGON_BOLTS_E             ("Onyx dragon bolts (e)", false, true, false, false),
    ADAMANT_DART                    ("Adamant dart", false, false, false, true),
    AMETHYST_DART                   ("Amethyst dart", false, false, false, true),
    BROAD_ARROW                     ("Broad arrow", false, true, false, false),
    RUNE_ARROW                      ("Rune arrow", false, true, false, false),
    AMETHYST_ARROW                  ("Amethyst arrow", false, true, false, false),
    AVAS_ASSEMBLER                  ("Ava's assembler", true, true, false, false),
    MASORI_ASSEMBLER                ("Masori assembler", true, true, false, false),
    DIZANAS_QUIVER                  ("Dizana's quiver", true, true, false, false),
    BLESSED_DIZANAS_QUIVER          ("Blessed dizana's quiver", true, true, false, false),
    ACCUMULATOR_MAX_CAPE            ("Accumulator max cape", false, true, false, false),
    ASSEMBLER_MAX_CAPE              ("Assembler max cape", true, true, false, false),
    MASORI_ASSEMBLER_MAX_CAPE       ("Masori assembler max cape", true, true, false, false),
    DIZANAS_MAX_CAPE                ("Dizana's max cape", true, true, false, false),
    MIXED_HIDE_TOP                  ("Mixed hide top", true, true, false, false),
    MIXED_HIDE_LEGS                 ("Mixed hide legs", true, true, false, false),
    MIXED_HIDE_BOOTS                ("Mixed hide boots", true, true, false, false),
    MIXED_HIDE_CAPE                 ("Mixed hide cape", true, true, false, false),
    HUNTERS_CROSSBOW                ("Hunters' crossbow", false, true, false, false),
    HUNTERS_SUNLIGHT_CROSSBOW       ("Hunters' sunlight crossbow", false, true, false, false),
    //RANGING GEAR

    //MAGIC GEAR
    ENCHANTED_HAT                   ("Enchanted hat", false, false, false, false),
    ENCHANTED_TOP                   ("Enchanted hat", false, false, false, false),
    ENCHANTED_ROBE                  ("Enchanted hat", false, false, false, false),

    XERICIAN_HAT                    ("Xerician hat", false, false, false, false),
    XERICIAN_TOP                    ("Xerician hat", false, false, false, false),
    XERICIAN_ROBE                   ("Xerician hat", false, false, false, false),

    LUNAR_HELM                      ("Lunar helm", false, true, false, false),
    LUNAR_TORSO                     ("Lunar torso", false, true, false, false),
    LUNAR_LEGS                      ("Lunar legs", false, true, false, false),
    LUNAR_GLOVES                    ("Lunar gloves", false, true, false, false),
    LUNAR_BOOTS                     ("Lunar boots", false, true, false, false),
    LUNAR_CAPE                      ("Lunar cape", false, true, false, false),
    LUNAR_AMULET                    ("Lunar amulet", false, true, false, false),
    LUNAR_RING                      ("Lunar ring", false, true, false, false),

    SLAYER_STAFF                    ("Slayer's staff", false, true, false, false),
    IBANS_STAFF                     ("Iban's staff", false, true, false, false),
    IBANS_STAFF_U                   ("Iban's staff (u)", false, true, false, false),
    HEALER_HAT                      ("Healer hat", false, true, false, false),
    RING_OF_SHADOWS                 ("Ring of shadows", false, true, false, false),
    BEACON_RING                     ("Beacon ring", false, true, false, false),
    FARSEER_HELM                    ("Farseer helm", false, true, false, false),
    BLOODBARK_HELM                  ("Bloodbark helm", false, true, false, false),
    BLOODBARK_BODY                  ("Bloodbark body", false, true, false, false),
    BLOODBARK_LEGS                  ("Bloodbark legs", false, true, false, false),
    BLOODBARK_GAUNTLETS             ("Bloodbark gauntlets", false, true, false, false),
    BLOODBARK_BOOTS                 ("Bloodbark boots", false, true, false, false),
    SWAMPBARK_HELM                  ("Swampbark helm", false, true, false, false),
    SWAMPBARK_BODY                  ("Swampbark body", false, true, false, false),
    SWAMPBARK_LEGS                  ("Swampbark legs", false, true, false, false),
    SWAMPBARK_GAUNTLETS             ("Swampbark gauntlets", false, true, false, false),
    SWAMPBARK_BOOTS                 ("Swampbark boots", false, true, false, false),
    WIZARD_BOOTS                    ("Wizard boots", false, true, false, false),
    MYSTIC_HAT                      ("Mystic hate", false, true, false, false),
    MYSTIC_ROBE_TOP                 ("Mystic robe top", false, true, false, false),
    MYSTIC_ROBE_BOTTOM              ("Mystic robe bottom", false, true, false, false),
    MYSTIC_GLOVES                   ("Mystic gloves", false, true, false, false),
    MYSTIC_BOOTS                    ("Mystic boots", false, true, false, false),
    STAFF_OF_AIR                    ("Staff of air", false, false, false, false),
    STAFF_OF_WATER                  ("Staff of water", false, false, false, false),
    STAFF_OF_EARTH                  ("Staff of earth", false, false, false, false),
    STAFF_OF_FIRE                   ("Staff of fire", false, false, false, false),
    BATTLESTAFF                     ("Battlestaff", false, true, false, false),
    AIR_BATTLESTAFF                 ("Air battlestaff", false, true, false, false),
    WATER_BATTLESTAFF               ("Water battlestaff", false, true, false, false),
    EARTH_BATTLESTAFF               ("Earth battlestaff", false, true, false, false),
    FIRE_BATTLESTAFF                ("Fire battlestaff", false, true, false, false),
    MYSTIC_AIR_STAFF                ("Mystic air staff", false, true, false, false),
    MYSTIC_WATER_STAFF              ("Mystic water staff", false, true, false, false),
    MYSTIC_EARTH_STAFF              ("Mystic earth staff", false, true, false, false),
    MYSTIC_FIRE_STAFF               ("Mystic fire staff", false, true, false, false),
    TOME_OF_FIRE                    ("Tome of fire", false, true, false, false),
    TOME_OF_WATER                   ("Tome of water", false, true, false, false),
    BOOK_OF_THE_DEAD                ("Book of the dead", false, true, false, false),
    RUNE_POUCH                      ("Rune pouch", true, true, false, false),
    DIVINE_RUNE_POUCH               ("Divine rune pouch", true, true, false, false),
    ANCIENT_STAFF                   ("Ancient staff", false, true, false, false),
    SLAYERS_STAFF                   ("Slayer's staff", false, true, false, false),
    BLOOD_ANCIENT_SCEPTRE           ("Blood ancient sceptre", true, true, false, false),
    ICE_ANCIENT_SCEPTRE             ("Ice ancient sceptre", true, true, false, false),
    SHADOW_ANCIENT_SCEPTRE          ("Shadow ancient sceptre", true, true, false, false),
    SMOKE_ANCIENT_SCEPTRE           ("Smoke ancient sceptre", true, true, false, false),
    VIRTUS_MASK                     ("Virtus mask", false, true, false, false),
    VIRTUS_ROBE_TOP                 ("Virtus robe top", false, true, false, false),
    VIRTUS_ROBE_BOTTOM              ("Virtus robe bottom", false, true, false, false),
    GUTHIX_CAPE                     ("Guthix cape", false, true, false, false),
    SARADOMIN_CAPE                  ("Saradomin cape", false, true, false, false),
    ZAMORAK_CAPE                    ("Zamorak cape", false, true, false, false),
    GUTHIX_MAX_CAPE                 ("Guthix max cape", false, true, false, false),
    SARADOMIN_MAX_CAPE              ("Saradomin max cape", false, true, false, false),
    ZAMORAK_MAX_CAPE                ("Zamorak max cape", false, true, false, false),
    IMBUED_GUTHIX_CAPE              ("Imbued guthix cape", true, true, false, false),
    IMBUED_SARADOMIN_CAPE           ("Imbued saradomin cape", true, true, false, false),
    IMBUED_ZAMORAK_CAPE             ("Imbued zamorak cape", true, true, false, false),
    IMBUED_GUTHIX_MAX_CAPE          ("Imbued guthix max cape", true, true, false, false),
    IMBUED_SARADOMIN_MAX_CAPE       ("Imbued saradomin max cape", true, true, false, false),
    IMBUED_ZAMORAK_MAX_CAPE         ("Imbued zamorak max cape", true, true, false, false),
    //MAGIC GEAR

    //PURE GEAR
    GHOSTLY_HOOD                    ("Imbued zamorak max cape", true, true, false, false),
    GHOSTLY_ROBE_TOP                ("Imbued zamorak max cape", true, true, false, false),
    GHOSTLY_ROBE_BOTTOM             ("Imbued zamorak max cape", true, true, false, false),
    GHOSTLY_GLOVES                  ("Imbued zamorak max cape", true, true, false, false),
    GHOSTLY_BOOTS                   ("Imbued zamorak max cape", true, true, false, false),
    GHOSTLY_CLOAK                   ("Imbued zamorak max cape", true, true, false, false),
    CLIMBING_BOOTS                  ("Climbing boots", true, false, false, false),
    CLIMBING_BOOTS_G                ("Climbing boots (g)", true, false, false, false),
    //PURE GEAR

    //BLESSINGS
    ANCIENT_BLESSING                ("Ancient blessing", false, true, false, false),
    HOLY_BLESSING                   ("Holy blessing", false, true, false, false),
    HONORABLE_BLESSING              ("Honorable blessing", false, true, false, false),
    PEACEFUL_BLESSING               ("Peaceful blessing", false, true, false, false),
    UNHOLY_BLESSING                 ("Unholy blessing", false, true, false, false),
    WAR_BLESSING                    ("War blessing", false, true, false, false),
    //BLESSINGS

    //DIARY
    ARDOUGNE_CLOAK_1                ("Ardougne cloak 1", false, true, false, false),
    ARDOUGNE_CLOAK_2                ("Ardougne cloak 2", false, true, false, false),
    ARDOUGNE_CLOAK_3                ("Ardougne cloak 3", false, true, false, false),
    ARDOUGNE_CLOAK_4                ("Ardougne cloak 4", false, true, false, false),
    KARAMJA_GLOVES_1                ("Karamja gloves 1", false, true, false, false),
    KARAMJA_GLOVES_2                ("Karamja gloves 2", false, true, false, false),
    KARAMJA_GLOVES_3                ("Karamja gloves 3", false, true, false, false),
    KARAMJA_GLOVES_4                ("Karamja gloves 4", false, true, false, false),
    RADAS_BLESSING_1                ("Rada's blessing 1", false, true, false, false),
    RADAS_BLESSING_2                ("Rada's blessing 2", false, true, false, false),
    RADAS_BLESSING_3                ("Rada's blessing 3", false, true, false, false),
    RADAS_BLESSING_4                ("Rada's blessing 4", false, true, false, false),
    VARROCK_ARMOUR_1                ("Varrock armour 1", false, true, false, false),
    VARROCK_ARMOUR_2                ("Varrock armour 2", false, true, false, false),
    VARROCK_ARMOUR_3                ("Varrock armour 3", false, true, false, false),
    VARROCK_ARMOUR_4                ("Varrock armour 4", false, true, false, false),
    FREMENNIK_SEA_BOOTS_1               ("Fremennik sea boots 1", false, true, false, false),
    FREMENNIK_SEA_BOOTS_2               ("Fremennik sea boots 2", false, true, false, false),
    FREMENNIK_SEA_BOOTS_3               ("Fremennik sea boots 3", false, true, false, false),
    FREMENNIK_SEA_BOOTS_4               ("Fremennik sea boots 4", false, true, false, false),
    //DIARY

    //CAPES
    CRAFTING_CAPE                   ("Crafting cape", true, true, false, false),
    CONSTRUCT_CAPE                  ("Construct. cape", true, true, false, false),
    RANGING_CAPE                    ("Ranging cape", true, true, false, false),
    //CAPES

    //VOID
    VOID_MELEE_HELM                 ("Void melee helm", true, true, false, false),
    VOID_RANGER_HELM                ("Void ranger helm", true, true, false, false),
    VOID_MAGE_HELM                  ("Void mage helm", true, true, false, false),
    VOID_KNIGHT_TOP                 ("Void knight top", true, true, false, false),
    ELITE_VOID_TOP                  ("Elite void top", true, true, false, false),
    VOID_KNIGHT_ROBE                ("Void knight robe", true, true, false, false),
    ELITE_VOID_ROBE                 ("Elite void robe", true, true, false, false),
    VOID_KNIGHT_GLOVES              ("Void knight gloves", true, true, false, false),
    VOID_MELEE_HELM_OR              ("Void melee helm (or)", true, true, false, false),
    VOID_RANGER_HELM_OR             ("Void ranger helm (or)", true, true, false, false),
    VOID_MAGE_HELM_OR               ("Void mage helm (or)", true, true, false, false),
    VOID_KNIGHT_TOP_OR              ("Void knight top (or)", true, true, false, false),
    ELITE_VOID_TOP_OR               ("Elite void top (or)", true, true, false, false),
    VOID_KNIGHT_ROBE_OR             ("Void knight robe (or)", true, true, false, false),
    ELITE_VOID_ROBE_OR              ("Elite void robe (or)", true, true, false, false),
    VOID_KNIGHT_GLOVES_OR           ("Void knight gloves (or)", true, true, false, false),
    //VOID

    //PRAYER GEAR
    HOLY_BOOK                       ("Holy book", false, true, false, false),
    BOOK_OF_BALANCE                 ("Book of balance", false, true, false, false),
    UNHOLY_BOOK                     ("Unholy book", false, true, false, false),
    BOOK_OF_DARKNESS                ("Book of darkness", false, true, false, false),
    BOOK_OF_LAW                     ("Book of law", false, true, false, false),
    BOOK_OF_WAR                     ("Book of war", false, true, false, false),
    DEVOUT_BOOTS                    ("Devout boots", false, true, false, false),
    HOLY_SANDALS                    ("Holy sandals", false, true, false, false),
    GUARDIAN_BOOTS                  ("Guardian boots", false, true, false, false),
    ECHO_BOOTS                      ("Echo boots", false, true, false, false),
    HOLY_WRAPS                      ("Holy wraps", false, true, false, false),
    SOUL_CAPE                       ("Soul cape", false, true, false, false),
    ZEALOTS_HELM                    ("Zealot's helm", false, true, false, false),
    ZEALOTS_ROBE_TOP                ("Zealot's robe top", false, true, false, false),
    ZEALOTS_ROBE_BOTTOM             ("Zealot's robe bottom", false, true, false, false),
    ZEALOTS_BOOTS                   ("Zealot's boots", false, true, false, false),
    INITIATE_SALLET                 ("Initiate sallet", false, true, false, false),
    INITIATE_HAUBERK                ("Initiate hauberk", false, true, false, false),
    INITIATE_CUISSE                 ("Initiate cuisse", false, true, false, false),
    PROSELYTE_SALLET                ("Proselyte sallet", false, true, false, false),
    PROSELYTE_HAUBERK               ("Proselyte hauberk", false, true, false, false),
    PROSELYTE_CUISSE                ("Proselyte cuisse", false, true, false, false),
    PROSELYTE_TASSET                ("Proselyte tasset", false, true, false, false),
    SHADE_ROBE_TOP                  ("Shade robe top", false, false, false, false),
    SHADE_ROBE                      ("Shade robe", false, false, false, false),


    MONKS_ROBE_TOP                  ("Monk's robe top", true, false, false, false),
    MONKS_ROBE                      ("Monk's robe", true, false, false, false),
    MONKS_ROBE_TOP_T                ("Monk's robe top (t)", true, false, false, false),
    MONKS_ROBE_T                    ("Monk's robe (t)", true, false, false, false),
    MONKS_ROBE_TOP_G                ("Monk's robe top (g)", true, false, false, false),
    MONKS_ROBE_G                    ("Monk's robe (g)", true, false, false, false),
    SUNFIRE_FANATIC_HELM            ("Sunfire fanatic helm", false, true, false, false),
    SUNFIRE_FANATIC_CUIRASS         ("Sunfire fanatic cuirass", false, true, false, false),
    SUNFIRE_FANATIC_CHAUSSES        ("Sunfire fanatic chausses", false, true, false, false),
    SARADOMIN_ROBE_TOP              ("Saradomin robe top", false, true, false, false),
    SARADOMIN_ROBE_LEGS             ("Saradomin robe legs", false, true, false, false),
    SARADOMIN_MITRE                 ("Saradomin mitre", false, true, false, false),
    SARADOMIN_CLOAK                 ("Saradomin cloak", false, true, false, false),
    SARADOMIN_STOLE                 ("Saradomin stole", false, true, false, false),
    SARADOMIN_CROZIER               ("Saradomin crozier", false, true, false, false),
    GUTHIX_ROBE_TOP                 ("Guthix robe top", false, true, false, false),
    GUTHIX_ROBE_LEGS                ("Guthix robe legs", false, true, false, false),
    GUTHIX_MITRE                    ("Guthix mitre", false, true, false, false),
    GUTHIX_CLOAK                    ("Guthix cloak", false, true, false, false),
    GUTHIX_STOLE                    ("Guthix stole", false, true, false, false),
    GUTHIX_CROZIER                  ("Guthix crozier", false, true, false, false),
    ZAMORAK_ROBE_TOP                ("Zamorak robe top", false, true, false, false),
    ZAMORAK_ROBE_LEGS               ("Zamorak robe legs", false, true, false, false),
    ZAMORAK_MITRE                   ("Zamorak mitre", false, true, false, false),
    ZAMORAK_CLOAK                   ("Zamorak cloak", false, true, false, false),
    ZAMORAK_STOLE                   ("Zamorak stole", false, true, false, false),
    ZAMORAK_CROZIER                 ("Zamorak crozier", false, true, false, false),
    ARMADYL_ROBE_TOP                ("Armadyl robe top", false, true, false, false),
    ARMADYL_ROBE_LEGS               ("Armadyl robe legs", false, true, false, false),
    ARMADYL_MITRE                   ("Armadyl mitre", false, true, false, false),
    ARMADYL_CLOAK                   ("Armadyl cloak", false, true, false, false),
    ARMADYL_STOLE                   ("Armadyl stole", false, true, false, false),
    ARMADYL_CROZIER                 ("Armadyl crozier", false, true, false, false),
    BANDOS_ROBE_TOP                 ("Bandos robe top", false, true, false, false),
    BANDOS_ROBE_LEGS                ("Bandos robe legs", false, true, false, false),
    BANDOS_MITRE                    ("Bandos mitre", false, true, false, false),
    BANDOS_CLOAK                    ("Bandos cloak", false, true, false, false),
    BANDOS_STOLE                    ("Bandos stole", false, true, false, false),
    BANDOS_CROZIER                  ("Bandos crozier", false, true, false, false),
    ANCIENT_ROBE_TOP                ("Ancient robe top", false, true, false, false),
    ANCIENT_ROBE_LEGS               ("Ancient robe legs", false, true, false, false),
    ANCIENT_MITRE                   ("Ancient mitre", false, true, false, false),
    ANCIENT_CLOAK                   ("Ancient cloak", false, true, false, false),
    ANCIENT_STOLE                   ("Ancient stole", false, true, false, false),
    ANCIENT_CROZIER                 ("Ancient crozier", false, true, false, false),
    ELITE_BLACK_FULL_HELM           ("Elite black full helm", false, true, false, false),
    ELITE_BLACK_PLATEBODY           ("Elite black platebody", false, true, false, false),
    ELITE_BLACK_PLATELEGS           ("Elite black platelegs", false, true, false, false),
    //PRAYER GEAR

    //RUNES
    AIR_RUNE                        ("Air rune", false, false, false, true),
    MIND_RUNE                       ("Mind rune", false, false, false, true),
    WATER_RUNE                      ("Water rune", false, false, false, true),
    EARTH_RUNE                      ("Earth rune", false, false, false, true),
    FIRE_RUNE                       ("Fire rune", false, false, false, true),
    SMOKE_RUNE                      ("Smoke rune", false, false, false, true),
    DUST_RUNE                       ("Dust rune", false, false, false, true),
    MIST_RUNE                       ("Mist rune", false, false, false, true),
    MUD_RUNE                        ("Mud rune", false, false, false, true),
    BODY_RUNE                       ("Body rune", false, false, false, true),
    COSMIC_RUNE                     ("Cosmic rune", false, false, false, false),
    CHAOS_RUNE                      ("Chaos rune", false, false, false, false),
    NATURE_RUNE                     ("Nature rune", false, false, false, false),
    LAW_RUNE                        ("Law rune", false, false, false, false),
    DEATH_RUNE                      ("Death rune", false, true, false, false),
    ASTRAL_RUNE                     ("Astral rune", false, false, false, false),
    BLOOD_RUNE                      ("Blood rune", false, true, false, false),
    SOUL_RUNE                       ("Soul rune", false, true, false, false),
    WRATH_RUNE                      ("Wrath rune", false, true, false, false),
    SUNFIRE_RUNE                    ("Sunfire rune", false, true, false, false),
    //RUNES

    //LOGS
    YEW_LOGS                        ("Yew logs", false, false, false, false),
    MAGIC_LOGS                      ("Magic logs", false, false, false, false),
    //LOGS

    //GEMS
    RUBY                            ("Ruby", false, false, false, false),
    DIAMOND                         ("Diamond", false, false, false, false),
    DRAGONSTONE                     ("Dragonstone", false, true, false, false),
    UNCUT_RUBY                      ("Uncut ruby", false, false, false, false),
    UNCUT_DIAMOND                   ("Uncut diamond", false, false, false, false),
    UNCUT_DRAGONSTONE               ("Uncut dragonstone", false, true, false, false),
    //GEMS

    //ORES/BARS
    IRON_ORE                        ("Iron ore", false, false, false, false),
    IRON_BAR                        ("Iron bar", false, false, false, false),
    COAL                            ("Coal", false, false, false, false),
    STEEL_BAR                       ("Steel bar", false, false, false, false),
    GOLD_ORE                        ("Gold ore", false, false, false, false),
    GOLD_BAR                        ("Gold bar", false, false, false, false),
    MITHRIL_ORE                     ("Mithril ore", false, false, false, false),
    MITHRIL_BAR                     ("Mithril bar", false, false, false, false),
    ADAMANTITE_ORE                  ("Adamantite ore", false, false, false, false),
    ADAMANTITE_BAR                  ("Adamantite bar", false, false, false, false),
    RUNITE_ORE                      ("Runite ore", false, false, false, false),
    RUNITE_BAR                      ("Runite bar", false, false, false, false),
    //ORES/BARS

    //HERBLORE
    GRIMY_TOADFLAX                  ("Grimy toadflax", false, false, false, false),
    GRIMY_RANARR_WEED               ("Grimy ranarr weed", false, true, false, false),
    GRIMY_AVANTOE                   ("Grimy avantoe", false, true, false, false),
    GRIMY_KWUARM                    ("Grimy kwuarm", false, true, false, false),
    GRIMY_SNAPDRAGON                ("Grimy snapdragon", false, true, false, false),
    GRIMY_CADANTINE                 ("Grimy cadantine", false, true, false, false),
    GRIMY_TORSTOL                   ("Grimy torstol", false, true, false, false),
    SNAPE_GRASS                     ("Snape grass", false, false, false, false),
    POTATO_CACTUS                   ("Potato cactus", false, false, false, false),
    WINE_OF_ZAMORAK                 ("Wine of zamorak", false, false, false, false),
    WEAPON_POISON_PLUS_PLUS         ("Weapon poison(++)", false, false, false, false),
    CACTUS_SPINE                    ("Cactus spine", false, false, false, false),
    LIMPWURT_ROOT                   ("Limpwurt root", false, true, false, false),
    //HERBLORE

    //SEEDS
    RANARR_SEED                     ("Ranarr seed", false, true, false, false),
    SNAPDRAGON_SEED                 ("Snapdragon seed", false, true, false, false),
    SNAPE_GRASS_SEED                ("Snape grass seed", false, true, false, false),
    TORSTOL_SEED                    ("Torstol seed", false, true, false, false),
    MAPLE_SEED                      ("Maple seed", false, true, false, false),
    YEW_SEED                        ("Yew seed", false, true, false, false),
    MAGIC_SEED                      ("Magic seed", false, true, false, false),
    PALM_TREE_SEED                  ("Palm tree seed", false, true, false, false),
    DRAGONFRUIT_TREE_SEED           ("Dragonfruit tree seed", false, true, false, false),
    CALQUAT_TREE_SEED               ("Calquat tree seed", false, true, false, false),
    SPIRIT_SEED                     ("Spirit seed", false, true, false, false),
    CELASTRUS_SEED                  ("Celastrus seed", false, true, false, false),
    REDWOOD_TREE_SEED               ("Redwood tree seed", false, true, false, false),
    //SEEDS

    //BONES
    WYVERN_BONES                    ("Wyvern bones", false, true, false, false),
    DRAGON_BONES                    ("Dragon bones", false, true, false, false),
    WYRM_BONES                      ("Wyrm bones", false, true, false, false),
    DRAKE_BONES                     ("Drake bones", false, true, false, false),
    HYDRA_BONES                     ("Hydra bones", false, true, false, false),
    SUPERIOR_DRAGON_BONES           ("Superior dragon bones", false, true, false, false),
    //BONES

    //HIDES
    GREEN_DRAGONHIDE                ("Green dragonhide", false, false, false, false),
    BLUE_DRAGONHIDE                 ("Blue dragonhide", false, false, false, false),
    RED_DRAGONHIDE                  ("Red dragonhide", false, false, false, false),
    BLACK_DRAGONHIDE                ("Black dragonhide", false, false, false, false),
    //HIDES

    //ENSOULED HEADS
    ENSOULED_BLOODVELD_HEAD         ("Ensouled bloodveld head", false, true, false, false),
    ENSOULED_DEMON_HEAD             ("Ensouled demon head", false, true, false, false),
    ENSOULED_HELLHOUND_HEAD         ("Ensouled hellhound head", false, true, false, false),
    ENSOULED_AVIANSIE_HEAD          ("Ensouled aviansie head", false, true, false, false),
    ENSOULED_ABYSSAL_HEAD           ("Ensouled abyssal head", false, true, false, false),
    ENSOULED_DRAGON_HEAD            ("Ensouled dragon head", false, true, false, false),
    //ENSOULED HEADS

    //FOSSILS
    UNIDENTIFIED_SMALL_FOSSIL       ("Unidentified small fossil", false, true, false, false),
    UNIDENTIFIED_MEDIUM_FOSSIL      ("Unidentified medium fossil", false, true, false, false),
    UNIDENTIFIED_LARGE_FOSSIL       ("Unidentified large fossil", false, true, false, false),
    UNIDENTIFIED_RARE_FOSSIL        ("Unidentified rare fossil", false, true, false, false),
    //FOSSILS
    ;

    private final String fullName;
    private final boolean versions;
    private final boolean value;
    private final boolean alchable;
    private final boolean ignore;

    Items(String fullName, boolean versions, boolean value, boolean alchable, boolean ignore) {
        this.fullName = fullName;
        this.versions = versions;
        this.value = value;
        this.alchable = alchable;
        this.ignore = ignore;
    }

    public String getFullName(){
        return fullName;
    }

    public boolean hasVersions(){
        return versions;
    }

    public boolean getValue(){
        return value;
    }

    public boolean getAlchable(){
        return alchable;
    }

    public boolean getIgnore(){
        return ignore;
    }

    public boolean IsJewellery(){
        return switch (this) {
            case BURNING_AMULET -> true;
            case RING_OF_DUELING -> true;
            case DIGSITE_PENDANT -> true;
            case RING_OF_WEALTH -> true;
            case SKILLS_NECKLACE -> true;
            case COMBAT_BRACELET -> true;
            case AMULET_OF_GLORY -> true;
            case AMULET_OF_GLORY_T -> true;
            case SLAYER_RING -> true;
            default -> false;
        };
    }

    public ArrayList<String> getVersions(){
        return switch (this) {
            case BURNING_AMULET     -> new ArrayList<>(List.of(
                    "Burning amulet(5)", "Burning amulet(4)", "Burning amulet(3)", "Burning amulet(2)",
                    "Burning amulet(1)"));
            case RING_OF_DUELING    -> new ArrayList<>(List.of(
                    "Ring of dueling(8)", "Ring of dueling(7)", "Ring of dueling(6)", "Ring of dueling(5)",
                    "Ring of dueling(4)", "Ring of dueling(3)", "Ring of dueling(2)", "Ring of dueling(1)"));
            case DIGSITE_PENDANT    -> new ArrayList<>(List.of(
                    "Digsite pendant(5)", "Digsite pendant(4)", "Digsite pendant(3)", "Digsite pendant(2)",
                    "Digsite pendant(1)"));
            case RING_OF_WEALTH     -> new ArrayList<>(List.of(
                    "Ring of wealth (5)", "Ring of wealth (4)", "Ring of wealth (3)", "Ring of wealth (2)",
                    "Ring of wealth (1)", "Ring of wealth"));
            case SKILLS_NECKLACE    -> new ArrayList<>(List.of(
                    "Skills necklace(6)", "Skills necklace(5)", "Skills necklace(4)", "Skills necklace(3)",
                    "Skills necklace(2)", "Skills necklace(1)", "Skills necklace"));
            case COMBAT_BRACELET    -> new ArrayList<>(List.of(
                    "Combat bracelet(6)", "Combat bracelet(5)", "Combat bracelet(4)", "Combat bracelet(3)",
                    "Combat bracelet(2)", "Combat bracelet(1)", "Combat bracelet"));
            case AMULET_OF_GLORY    -> new ArrayList<>(List.of(
                    "Amulet of glory(6)", "Amulet of glory(5)", "Amulet of glory(4)", "Amulet of glory(3)",
                    "Amulet of glory(2)", "Amulet of glory(1)", "Amulet of glory"));
            case AMULET_OF_GLORY_T    -> new ArrayList<>(List.of(
                    "Amulet of glory (t6)", "Amulet of glory (t5)", "Amulet of glory (t4)", "Amulet of glory (t3)",
                    "Amulet of glory (t2)", "Amulet of glory (t1)", "Amulet of glory (t)"));
            case SLAYER_RING        -> new ArrayList<>(List.of(
                    "Slayer ring (8)", "Slayer ring (7)", "Slayer ring (6)", "Slayer ring (5)",
                    "Slayer ring (4)", "Slayer ring (3)", "Slayer ring (2)", "Slayer ring (1)",
                    "Slayer ring (eternal)"));

            case AHRIMS_HOOD        -> new ArrayList<>(List.of(
                    "Ahrim's hood",             "Ahrim's hood 100",         "Ahrim's hood 75",
                    "Ahrim's hood 50",          "Ahrim's hood 25",          "Ahrim's hood 0"));
            case AHRIMS_ROBETOP     -> new ArrayList<>(List.of(
                    "Ahrim's robetop",          "Ahrim's robetop 100",      "Ahrim's robetop 75",
                    "Ahrim's robetop 50",       "Ahrim's robetop 25",       "Ahrim's robetop 0"));
            case AHRIMS_ROBESKIRT   -> new ArrayList<>(List.of(
                    "Ahrim's robeskirt",        "Ahrim's robeskirt 100",    "Ahrim's robeskirt 75",
                    "Ahrim's robeskirt 50",     "Ahrim's robeskirt 25",     "Ahrim's hood 0"));
            case AHRIMS_STAFF       -> new ArrayList<>(List.of(
                    "Ahrim's staff",            "Ahrim's staff 100",        "Ahrim's staff 75",
                    "Ahrim's staff 50",         "Ahrim's staff 25",         "Ahrim's staff 0"));
            case DHAROKS_HELM       -> new ArrayList<>(List.of(
                    "Dharok's helm",            "Dharok's helm 100",        "Dharok's helm 75",
                    "Dharok's helm 50",         "Dharok's helm 25",         "Dharok's helm 0"));
            case DHAROKS_PLATEBODY  -> new ArrayList<>(List.of(
                    "Dharok's platebody",       "Dharok's platebody 100",   "Dharok's platebody 75",
                    "Dharok's platebody 50",    "Dharok's platebody 25",    "Dharok's platebody 0"));
            case DHAROKS_PLATELEGS  -> new ArrayList<>(List.of(
                    "Dharok's platelegs",       "Dharok's platelegs 100",   "Dharok's platelegs 75",
                    "Dharok's platelegs 50",    "Dharok's platelegs 25",    "Dharok's platelegs 0"));
            case DHAROKS_GREATEAXE  -> new ArrayList<>(List.of(
                    "Dharok's greataxe",        "Dharok's greataxe 100",    "Dharok's greataxe 75",
                    "Dharok's greataxe 50",     "Dharok's greataxe 25",     "Dharok's greataxe 0"));

            case GUTHANS_HELM       -> new ArrayList<>(List.of(
                    "Guthan's helm",            "Guthan's helm 100",        "Guthan's helm 75",
                    "Guthan's helm 50",         "Guthan's helm 25",         "Guthan's helm 0"));
            case GUTHANS_PLATEBODY  -> new ArrayList<>(List.of(
                    "Guthan's platebody",       "Guthan's platebody 100",   "Guthan's platebody 75",
                    "Guthan's platebody 50",    "Guthan's platebody 25",    "Guthan's platebody 0"));
            case GUTHANS_CHAINSKIRT -> new ArrayList<>(List.of(
                    "Guthan's helm",            "Guthan's chainskirt 100",  "Guthan's chainskirt 75",
                    "Guthan's helm 50",         "Guthan's chainskirt 25",   "Guthan's chainskirt 0"));
            case GUTHANS_WARSPEAR   -> new ArrayList<>(List.of(
                    "Guthan's warspear",        "Guthan's warspear 100",    "Guthan's warspear 75",
                    "Guthan's warspear 50",     "Guthan's warspear 25",     "Guthan's warspear 0"));

            case KARILS_COIF        -> new ArrayList<>(List.of(
                    "Karil's coif",             "Karil's coif 100",         "Karil's coif 75",
                    "Karil's coif 50",          "Karil's coif 25",          "Karil's coif 0"));
            case KARILS_LEATHERTOP  -> new ArrayList<>(List.of(
                    "Karil's leathertop",       "Karil's leathertop 100",   "Karil's leathertop 75",
                    "Karil's leathertop 50",    "Karil's leathertop 25",    "Karil's leathertop 0"));
            case KARILS_LEATHERSKIRT-> new ArrayList<>(List.of(
                    "Karil's leatherskirt",     "Karil's leatherskirt 100", "Karil's leatherskirt 75",
                    "Karil's leatherskirt 50",  "Karil's leatherskirt 25",  "Karil's leatherskirt 0"));
            case KARILS_CROSSBOW    -> new ArrayList<>(List.of(
                    "Karil's crossbow",         "Karil's crossbow 100",     "Karil's crossbow 75",
                    "Karil's crossbow 50",      "Karil's crossbow 25",      "Karil's crossbow 0"));

            case TORAGS_HELMET      -> new ArrayList<>(List.of(
                    "Torag's helmet",           "Torag's helmet 100",       "Torag's helmet 75",
                    "Torag's helmet 50",        "Torag's helmet 25",        "Torag's helmet 0"));
            case TORAGS_PLATEBODY   -> new ArrayList<>(List.of(
                    "Torag's platebody",        "Torag's platebody 100",    "Torag's platebody 75",
                    "Torag's platebody 50",     "Torag's platebody 25",     "Torag's platebody 0"));
            case TORAGS_PLATELEGS   -> new ArrayList<>(List.of(
                    "Torag's platelegs",        "Torag's platelegs 100",    "Torag's platelegs 75",
                    "Torag's platelegs 50",     "Torag's platelegs 25",     "Torag's platelegs 0"));
            case TORAGS_HAMMERS     -> new ArrayList<>(List.of(
                    "Torag's hammers",          "Torag's hammers 100",      "Torag's hammers 75",
                    "Torag's hammers 50",       "Torag's hammers 25",       "Torag's hammers 0"));

            case VERACS_HELM        -> new ArrayList<>(List.of(
                    "Verac's helm",             "Verac's helm 100",         "Verac's helm 75",
                    "Verac's helm 50",          "Verac's helm 25",          "Verac's helm 0"));
            case VERACS_BRASSARD    -> new ArrayList<>(List.of(
                    "Verac's brassard",         "Verac's brassard 100",     "Verac's brassard 75",
                    "Verac's brassard 50",      "Verac's brassard 25",      "Verac's brassard 0"));
            case VERACS_PLATESKIRT  -> new ArrayList<>(List.of(
                    "Verac's plateskirt",       "Verac's plateskirt 100",   "Verac's plateskirt 75",
                    "Verac's plateskirt 50",    "Verac's plateskirt 25",    "Verac's plateskirt 0"));
            case VERACS_FLAIL       -> new ArrayList<>(List.of(
                    "Verac's flail",            "Verac's flail 100",        "Verac's flail 75",
                    "Verac's flail 50",         "Verac's flail 25",         "Verac's flail 0"));

            case VOID_MELEE_HELM        -> new ArrayList<>(List.of(
                    "Void melee helm (l)",      "Void melee helm"));
            case VOID_RANGER_HELM       -> new ArrayList<>(List.of(
                    "Void ranger helm (l)",     "Void ranger helm"));
            case VOID_MAGE_HELM         -> new ArrayList<>(List.of(
                    "Void mage helm (l)",       "Void mage helm"));
            case VOID_KNIGHT_TOP        -> new ArrayList<>(List.of(
                    "Void knight top (l)",      "Void knight top"));
            case VOID_KNIGHT_ROBE       -> new ArrayList<>(List.of(
                    "Void knight robe (l)",     "Void knight robe"));
            case ELITE_VOID_TOP         -> new ArrayList<>(List.of(
                    "Elite void top (l)",       "Elite void top"));
            case ELITE_VOID_ROBE        -> new ArrayList<>(List.of(
                    "Elite void robe (l)",      "Elite void robe"));
            case VOID_KNIGHT_GLOVES     -> new ArrayList<>(List.of(
                    "Void knight gloves (l)",   "Void knight gloves"));

            case VOID_MELEE_HELM_OR        -> new ArrayList<>(List.of(
                    "Void melee helm (l)(or)",      "Void melee helm (or)"));
            case VOID_RANGER_HELM_OR       -> new ArrayList<>(List.of(
                    "Void ranger helm (l)(or)",     "Void ranger helm (or)"));
            case VOID_MAGE_HELM_OR         -> new ArrayList<>(List.of(
                    "Void mage helm (l)(or)",       "Void mage helm (or)"));
            case VOID_KNIGHT_TOP_OR        -> new ArrayList<>(List.of(
                    "Void knight top (l)(or)",      "Void knight top (or)"));
            case VOID_KNIGHT_ROBE_OR       -> new ArrayList<>(List.of(
                    "Void knight robe (l)(or)",     "Void knight robe (or)"));
            case ELITE_VOID_TOP_OR         -> new ArrayList<>(List.of(
                    "Elite void top (l)(or)",       "Elite void top (or)"));
            case ELITE_VOID_ROBE_OR        -> new ArrayList<>(List.of(
                    "Elite void robe (l)(or)",      "Elite void robe (or)"));
            case VOID_KNIGHT_GLOVES_OR     -> new ArrayList<>(List.of(
                    "Void knight gloves (l)(or)",   "Void knight gloves (or)"));

            case RUNE_DEFENDER                  -> new ArrayList<>(List.of(
                    "Rune defender (l)",        "Rune defender",
                    "Rune defender (l)(t)",     "Rune defender (t)"));
            case DRAGON_DEFENDER                -> new ArrayList<>(List.of(
                    "Dragon defender (l)",      "Dragon defender",
                    "Dragon defender (l)(t)",   "Dragon defender (t)"));
            case AVERNIC_DEFENDER               -> new ArrayList<>(List.of(
                    "Avernic defender (l)",     "Avernic defender"));
            case GHOMMALS_AVERNIC_DEFENDER      -> new ArrayList<>(List.of(
                    "Ghommal's avernic defender 6 (l)", "Ghommal's avernic defender 6",
                    "Ghommal's avernic defender 5 (l)", "Ghommal's avernic defender 5"));

            case FIGHTER_TORSO                  -> new ArrayList<>(List.of(
                    "Fighter torso (l)",            "Fighter torso"));
            case FIGHTER_TORSO_OR               -> new ArrayList<>(List.of(
                    "Fighter torso (l)(or)",        "Fighter torso (or)"));

            case FIRE_CAPE                      -> new ArrayList<>(List.of(
                    "Fire cape (l)",                "Fire cape"));
            case INFERNAL_CAPE                  -> new ArrayList<>(List.of(
                    "Infernal cape (l)",            "Infernal cape"));
            case FIRE_MAX_CAPE                  -> new ArrayList<>(List.of(
                    "Fire max cape (l)",            "Fire max cape"));
            case INFERNAL_MAX_CAPE              -> new ArrayList<>(List.of(
                    "Infernal max cape (l)",        "Infernal max cape"));

            case IMBUED_GUTHIX_CAPE             -> new ArrayList<>(List.of(
                    "Imbued guthix cape (l)",       "Imbued guthix cape"));
            case IMBUED_SARADOMIN_CAPE          -> new ArrayList<>(List.of(
                    "Imbued saradomin cape (l)",    "Imbued saradomin cape"));
            case IMBUED_ZAMORAK_CAPE            -> new ArrayList<>(List.of(
                    "Imbued zamorak cape (l)",      "Imbued zamorak cape"));
            case IMBUED_GUTHIX_MAX_CAPE         -> new ArrayList<>(List.of(
                    "Imbued guthix max cape (l)",   "Imbued guthix max cape"));
            case IMBUED_SARADOMIN_MAX_CAPE      -> new ArrayList<>(List.of(
                    "Imbued saradomin max cape (l)","Imbued saradomin max cape"));
            case IMBUED_ZAMORAK_MAX_CAPE        -> new ArrayList<>(List.of(
                    "Imbued zamorak max cape (l)",  "Imbued zamorak max cape"));

            case BLOOD_ANCIENT_SCEPTRE          -> new ArrayList<>(List.of(
                    "Blood ancient sceptre (l)", "Blood ancient sceptre"));
            case ICE_ANCIENT_SCEPTRE            -> new ArrayList<>(List.of(
                    "Ice ancient sceptre (l)", "Ice ancient sceptre"));
            case SHADOW_ANCIENT_SCEPTRE         -> new ArrayList<>(List.of(
                    "Shadow ancient sceptre (l)", "Shadow ancient sceptre"));
            case SMOKE_ANCIENT_SCEPTRE          -> new ArrayList<>(List.of(
                    "Smoke ancient sceptre (l)", "Smoke ancient sceptre"));

            case RUNE_POUCH                     -> new ArrayList<>(List.of(
                    "Rune pouch (l)",               "Rune pouch"));
            case DIVINE_RUNE_POUCH              -> new ArrayList<>(List.of(
                    "Divine rune pouch (l)",        "Divine rune pouch"));

            case AVAS_ASSEMBLER                 -> new ArrayList<>(List.of(
                    "Ava's assembler (l)",          "Ava's assembler"));
            case MASORI_ASSEMBLER               -> new ArrayList<>(List.of(
                    "Masori assembler (l)",         "Masori assembler"));
            case DIZANAS_QUIVER                 -> new ArrayList<>(List.of(
                    "Dizana's quiver (l)",          "Dizana's quiver"));
            case BLESSED_DIZANAS_QUIVER         -> new ArrayList<>(List.of(
                    "Blessed dizana's quiver (l)",  "Blessed dizana's quiver"));
            case ASSEMBLER_MAX_CAPE             -> new ArrayList<>(List.of(
                    "Assembler max cape (l)",       "Assembler max cape"));
            case MASORI_ASSEMBLER_MAX_CAPE      -> new ArrayList<>(List.of(
                    "Masori assembler max cape (l)","Masori assembler max cape"));
            case DIZANAS_MAX_CAPE               -> new ArrayList<>(List.of(
                    "Dizana's max cape (l)",        "Dizana's max cape"));

            case CONSTRUCT_CAPE                 -> new ArrayList<>(List.of(
                    "Construct. cape(t)",           "Construct. cape"));
            case CRAFTING_CAPE                  -> new ArrayList<>(List.of(
                    "Crafting cape(t)",             "Crafting cape"));
            case RANGING_CAPE                   -> new ArrayList<>(List.of(
                    "Ranging cape(t)",              "Ranging cape"));

            case DRAMEN_STAFF                   -> new ArrayList<>(List.of(
                    "Lunar staff",                  "Dramen staff"));

            case BLACK_MASK                     -> new ArrayList<>(List.of(
                    "Black mask (i)",               "Black mask"));
            case SLAYER_HELMET                  -> new ArrayList<>(List.of(
                    "Slayer helmet (i)",            "Slayer helmet"));

            case BERSERKER_RING                 -> new ArrayList<>(List.of(
                    "Berserker ring (i)",            "Berserker ring"));

            case ARCHERS_RING                 -> new ArrayList<>(List.of(
                    "Archers ring (i)",            "Archers ring"));

            case SEERS_RING                 -> new ArrayList<>(List.of(
                    "Seers ring (i)",            "Seers ring"));

            case WARRIOR_RING                 -> new ArrayList<>(List.of(
                    "Warrior ring (i)",            "Warrior ring"));

            case RING_OF_SUFFERING              -> new ArrayList<>(List.of(
                    "Ring of suffering (ri)",       "Ring of suffering (r)",
                    "Ring of suffering (i)",        "Ring of suffering"));
            default -> null;
        };
    }

    public boolean dontIgnoreIfBossLoot() {
        return switch (this) {
            case COINS                          -> true;
            default                             -> false;
        };
    }

    public boolean isFood() {
        return switch (this) {
            case TROUT                          -> true;
            case SALMON                         -> true;
            case TUNA                           -> true;
            case CAKE                           -> true;
            case LOBSTER                        -> true;
            case SWORDFISH                      -> true;
            case CHOCOLATE_CAKE                 -> true;
            case MONKFISH                       -> true;
            case COOKED_KARAMBWAN               -> true;
            case MUSHROOM_POTATO                -> true;
            case SHARK                          -> true;
            case SEA_TURTLE                     -> true;
            case MANTA_RAY                      -> true;
            case TUNA_POTATO                    -> true;
            case DARK_CRAB                      -> true;
            case ANGLERFISH                     -> true;
            case SARADOMIN_BREW                 -> true;
            default -> false;
        };
    }

    public boolean isAmmunition(){
        return switch (this) {
            case BOLT_RACK                      -> true;
            case BROAD_BOLTS                    -> true;
            case AMETHYST_BROAD_BOLTS           -> true;
            case SAPPHIRE_BOLTS_E               -> true;
            case RUBY_BOLTS_E                   -> true;
            case DIAMOND_BOLTS_E                -> true;
            case RUNITE_BOLTS                   -> true;
            case ONYX_BOLTS_E                   -> true;
            case DRAGON_BOLTS                   -> true;
            case SAPPHIRE_DRAGON_BOLTS_E        -> true;
            case RUBY_DRAGON_BOLTS_E            -> true;
            case DIAMOND_DRAGON_BOLTS_E         -> true;
            case ONYX_DRAGON_BOLTS_E            -> true;
            case BROAD_ARROW                    -> true;
            case RUNE_ARROW                     -> true;
            case AMETHYST_ARROW                 -> true;
            case DRAGON_ARROW                   -> true;
            case ADAMANT_DART                   -> true;
            case RUNE_DART                      -> true;
            case AMETHYST_DART                  -> true;
            case DRAGON_DART                    -> true;
            case ATLATL_DART                    -> true;
            default -> false;
        };
    }

    public boolean isRune(){
        return switch (this) {
            case AIR_RUNE                       -> true;
            case MIND_RUNE                      -> true;
            case WATER_RUNE                     -> true;
            case EARTH_RUNE                     -> true;
            case FIRE_RUNE                      -> true;
            case BODY_RUNE                      -> true;
            case COSMIC_RUNE                    -> true;
            case CHAOS_RUNE                     -> true;
            case NATURE_RUNE                    -> true;
            case LAW_RUNE                       -> true;
            case DEATH_RUNE                     -> true;
            case ASTRAL_RUNE                    -> true;
            case BLOOD_RUNE                     -> true;
            case SOUL_RUNE                      -> true;
            case WRATH_RUNE                     -> true;
            default -> false;
        };
    }

    //TODO HEALING TAG

    public boolean specialAttack(){
        return switch (this) {
            case DRAGON_DAGGER              -> true;
            case DRAGON_DAGGER_P_PLUS_PLUS  -> true;
            case DRAGON_CLAWS               -> true;
            case ARMADYL_CROSSBOW           -> true;
            case ZARYTE_CROSSBOW            -> true;
            case ARCLIGHT                   -> true;
            case ANCIENT_GODSWORD           -> true;
            case BANDOS_GODSWORD            -> true;
            case SARADOMIN_GODSWORD         -> true;
            case ZAMORAK_GODSWORD           -> true;
            case ARMADYL_GODSWORD           -> true;
            case TOXIC_BLOWPIPE             -> true;
            case BLAZING_BLOWPIPE           -> true;
            case ACCURSED_SCEPTRE           -> true;
            case ACCURSED_SCEPTRE_U         -> true;
            case OSMUMTENS_FANG             -> true;
            case OSMUMTENS_FANG_OR          -> true;
            case ELDRITCH_NIGHTMARE_STAFF   -> true;
            case VOLATILE_NIGHTMARE_STAFF   -> true;
            case WEBWEAVER_BOW              -> true;
            case WEBWEAVER_BOW_U            -> true;
            case URSINE_CHAINMACE           -> true;
            case URSINE_CHAINMACE_U         -> true;
            default -> false;
        };
    }

    public int specialAttackAmount(){
        return switch (this) {
            case DRAGON_DAGGER              -> 250;
            case DRAGON_DAGGER_P_PLUS_PLUS  -> 250;
            case DRAGON_CLAWS               -> 500;
            case ARMADYL_CROSSBOW           -> 500;
            case ZARYTE_CROSSBOW            -> 750;
            case ARCLIGHT                   -> 500;
            case ANCIENT_GODSWORD           -> 500;
            case BANDOS_GODSWORD            -> 500;
            case SARADOMIN_GODSWORD         -> 500;
            case ZAMORAK_GODSWORD           -> 500;
            case ARMADYL_GODSWORD           -> 500;
            case TOXIC_BLOWPIPE             -> 500;
            case BLAZING_BLOWPIPE           -> 500;
            case ACCURSED_SCEPTRE           -> 500;
            case ACCURSED_SCEPTRE_U         -> 500;
            case OSMUMTENS_FANG             -> 250;
            case OSMUMTENS_FANG_OR          -> 250;
            case ELDRITCH_NIGHTMARE_STAFF   -> 550;
            case VOLATILE_NIGHTMARE_STAFF   -> 550;
            case WEBWEAVER_BOW              -> 500;
            case WEBWEAVER_BOW_U            -> 500;
            case URSINE_CHAINMACE           -> 500;
            case URSINE_CHAINMACE_U         -> 500;
            default -> 9999;
        };
    }

    //TODO MELEE WEAPON TAG
    public int attackSpeed(){
        return switch (this) {
            case TOXIC_BLOWPIPE, BLAZING_BLOWPIPE, DRAGON_DART, AMETHYST_DART, RUNE_DART, ADAMANT_DART, DRAGON_KNIFE, RUNE_KNIFE
                    -> 2;
            case CRAWS_BOW, CRAWS_BOW_U, WEBWEAVER_BOW, WEBWEAVER_BOW_U, CHINCHOMPA, CARNIVOROUS_CHINCHOMPA, BLACK_CHINCHOMPA,
                    HUNTERS_CROSSBOW, HUNTERS_SUNLIGHT_CROSSBOW, MAGIC_SHORTBOW, MAGIC_SHORTBOW_I, ECLIPSE_ATLATL
                    -> 3;
            case DRAGON_HUNTER_LANCE, BOW_OF_FAERDHINEN, BOW_OF_FAERDHINEN_C, BOW_OF_FAERDHINEN_C_AMLODD, BOW_OF_FAERDHINEN_C_CADARN,
                    BOW_OF_FAERDHINEN_C_CRWYS, BOW_OF_FAERDHINEN_C_HEFIN, BOW_OF_FAERDHINEN_C_IORWERTH, BOW_OF_FAERDHINEN_C_ITHELL,
                    BOW_OF_FAERDHINEN_C_MEILYR, BOW_OF_FAERDHINEN_C_TRAHAEARN, VENATOR_BOW, DORGESHUUN_CROSSBOW, THAMMARONS_SCEPTRE,
                    THAMMARONS_SCEPTRE_U, ACCURSED_SCEPTRE, ACCURSED_SCEPTRE_U, TRIDENT_OF_THE_SEAS, TRIDENT_OF_THE_SEAS_E,
                    TRIDENT_OF_THE_SEAS_FULL, TRIDENT_OF_THE_SWAMP, TRIDENT_OF_THE_SWAMP_E, UNCHARGED_TRIDENT, SANGUINESTI_STAFF,
                    SANGUINESTI_STAFF_UNCHARGED, HOLY_SANGUINESTI_STAFF, WARPED_SCEPTRE, URSINE_CHAINMACE, VIGGORAS_CHAINMACE,
                    URSINE_CHAINMACE_U, VIGGORAS_CHAINMACE_U, RUNE_MACE, DRAGON_MACE, INQUISITORS_MACE, RUNE_HASTA, DRAGON_HASTA,
                    ZAMORAKIAN_HASTA, DRAGON_SPEAR, RUNE_SPEAR, ZAMORAKIAN_SPEAR, DRAGON_DAGGER_P_PLUS_PLUS, DRAGON_DAGGER,
                    RUNE_DAGGER, GHRAZI_RAPIER, HOLY_GHRAZI_RAPIER, DRAGON_SCIMITAR, RUNE_SCIMITAR, ABYSSAL_WHIP, FROZEN_ABYSSAL_WHIP,
                    VOLCANIC_ABYSSAL_WHIP, ABYSSAL_TENTACLE, ABYSSAL_TENTACLE_OR, ABYSSAL_BLUDGEON, ABYSSAL_DAGGER, DRAGON_CLAWS,
                    RUNE_CLAWS, LEAF_BLADED_SWORD, SARADOMIN_SWORD, DRAGON_SWORD, GRANITE_HAMMER, DRAGON_THROWNAXE, RUNE_THROWNAXE
                    -> 4;
            case RUNE_CROSSBOW, DRAGON_CROSSBOW, DRAGON_HUNTER_CROSSBOW, DRAGON_HUNTER_CROSSBOW_B, DRAGON_HUNTER_CROSSBOW_T,
                    KARILS_CROSSBOW, ARMADYL_CROSSBOW, ZARYTE_CROSSBOW, NOXIOUS_HALBERD, AIR_BATTLESTAFF, WATER_BATTLESTAFF,
                    EARTH_BATTLESTAFF, FIRE_BATTLESTAFF, MYSTIC_AIR_STAFF, MYSTIC_WATER_STAFF, TWISTED_BOW, BATTLESTAFF,
                    MYSTIC_EARTH_STAFF, MYSTIC_FIRE_STAFF, OSMUMTENS_FANG, OSMUMTENS_FANG_OR, DINHS_BULWARK, BLUE_MOON_SPEAR,
                    DRAGON_AXE, RUNE_AXE, DRAGON_PICKAXE_OR, DRAGON_PICKAXE, RUNE_PICKAXE, GUTHANS_WARSPEAR, VERACS_FLAIL,
                    TORAGS_HAMMERS, SCYTHE_OF_VITUR, SCYTHE_OF_VITUR_UNCHARGED, SANGUINE_SCYTHE_OF_VITUR,
                    SANGUINE_SCYTHE_OF_VITUR_UNCHARGED, HOLY_SCYTHE_OF_VITUR, HOLY_SCYTHE_OF_VITUR_UNCHARGED, LEAF_BLADED_BATTLEAXE,
                    DRAGON_LONGSWORD, GRANITE_LONGSWORD, RUNE_LONGSWORD, SMOKE_BATTLESTAFF, MUD_BATTLESTAFF, MIST_BATTLESTAFF,
                    DUST_BATTLESTAFF, STEAM_BATTLESTAFF_OR, STEAM_BATTLESTAFF, SLAYER_STAFF, IBANS_STAFF, IBANS_STAFF_U,
                    LUNAR_STAFF, TOXIC_STAFF_OF_THE_DEAD, TOXIC_STAFF_UNCHARGED, ANCIENT_STAFF, ANCIENT_SCEPTRE,
                    BLOOD_ANCIENT_SCEPTRE, ICE_ANCIENT_SCEPTRE, SHADOW_ANCIENT_SCEPTRE, SMOKE_ANCIENT_SCEPTRE, STAFF_OF_AIR,
                    STAFF_OF_WATER, STAFF_OF_EARTH, STAFF_OF_FIRE, MASTER_WAND, KODAI_WAND, NIGHTMARE_STAFF,
                    ELDRITCH_NIGHTMARE_STAFF, HARMONISED_NIGHTMARE_STAFF, VOLATILE_NIGHTMARE_STAFF, STAFF_OF_THE_DEAD,
                    AHRIMS_STAFF, SLAYERS_STAFF
                    -> 5;
            case ANCIENT_GODSWORD, ARMADYL_GODSWORD, BANDOS_GODSWORD, ARMADYL_GODSWORD_OR, BANDOS_GODSWORD_OR, SARADOMIN_GODSWORD,
                    SARADOMIN_GODSWORD_OR, ZAMORAK_GODSWORD, ZAMORAK_GODSWORD_OR, DRAGON_WARHAMMER, RUNE_WARHAMMER,
                    DRAGON_BATTLEAXE, RUNE_BATTLEAXE, ELDER_MAUL_OR, ELDER_MAUL
                    -> 6;
            case DHAROKS_GREATEAXE, DRAGON_HALBERD, DRAGON_2H_SWORD, RUNE_2H_SWORD, GRANITE_MAUL
                    -> 7;
            default -> 5;
        };
    }

    public int weaponRange(){
        return switch (this) {
            case NOXIOUS_HALBERD
                    -> 2;
            case DRAGON_DART, AMETHYST_DART, RUNE_DART, ADAMANT_DART
                    -> 3;
            case DRAGON_KNIFE, RUNE_KNIFE, DRAGON_THROWNAXE, RUNE_THROWNAXE
                    -> 4;
            case TOXIC_BLOWPIPE, BLAZING_BLOWPIPE
                    -> 5;
            case VENATOR_BOW, DORGESHUUN_CROSSBOW, ECLIPSE_ATLATL
                    -> 6;
            case MAGIC_SHORTBOW, MAGIC_SHORTBOW_I, RUNE_CROSSBOW, DRAGON_CROSSBOW, DRAGON_HUNTER_CROSSBOW, THAMMARONS_SCEPTRE, THAMMARONS_SCEPTRE_U,
                    ACCURSED_SCEPTRE, ACCURSED_SCEPTRE_U, TRIDENT_OF_THE_SEAS, TRIDENT_OF_THE_SEAS_E,
                    TRIDENT_OF_THE_SWAMP, TRIDENT_OF_THE_SWAMP_E, SANGUINESTI_STAFF, WARPED_SCEPTRE, DRAGON_HUNTER_CROSSBOW_B,
                    DRAGON_HUNTER_CROSSBOW_T, HOLY_SANGUINESTI_STAFF, SANGUINESTI_STAFF_UNCHARGED, TRIDENT_OF_THE_SEAS_FULL,
                    UNCHARGED_TRIDENT
                    -> 7;
            case KARILS_CROSSBOW, ARMADYL_CROSSBOW, ZARYTE_CROSSBOW, TUMEKENS_SHADOW, HUNTERS_CROSSBOW, HUNTERS_SUNLIGHT_CROSSBOW
                    -> 8;
            case CRAWS_BOW, CRAWS_BOW_U, WEBWEAVER_BOW, WEBWEAVER_BOW_U, CHINCHOMPA, CARNIVOROUS_CHINCHOMPA, BLACK_CHINCHOMPA
                    -> 9;
            case BOW_OF_FAERDHINEN, AIR_BATTLESTAFF, WATER_BATTLESTAFF, EARTH_BATTLESTAFF, FIRE_BATTLESTAFF,
                    MYSTIC_AIR_STAFF, MYSTIC_WATER_STAFF, TWISTED_BOW, BATTLESTAFF, MYSTIC_EARTH_STAFF,
                    MYSTIC_FIRE_STAFF, SLAYERS_STAFF, MASTER_WAND, KODAI_WAND, AHRIMS_STAFF, NIGHTMARE_STAFF,
                    ELDRITCH_NIGHTMARE_STAFF, HARMONISED_NIGHTMARE_STAFF, VOLATILE_NIGHTMARE_STAFF, STAFF_OF_THE_DEAD,
                    TOXIC_STAFF_OF_THE_DEAD, ANCIENT_STAFF, ANCIENT_SCEPTRE, BLOOD_ANCIENT_SCEPTRE, ICE_ANCIENT_SCEPTRE,
                    SHADOW_ANCIENT_SCEPTRE, SMOKE_ANCIENT_SCEPTRE, STAFF_OF_AIR, STAFF_OF_WATER, STAFF_OF_EARTH, STAFF_OF_FIRE,
                    BOW_OF_FAERDHINEN_C, BOW_OF_FAERDHINEN_C_AMLODD, BOW_OF_FAERDHINEN_C_CADARN, BOW_OF_FAERDHINEN_C_CRWYS,
                    BOW_OF_FAERDHINEN_C_HEFIN, BOW_OF_FAERDHINEN_C_IORWERTH, BOW_OF_FAERDHINEN_C_ITHELL, BOW_OF_FAERDHINEN_C_MEILYR,
                    BOW_OF_FAERDHINEN_C_TRAHAEARN, SMOKE_BATTLESTAFF, MUD_BATTLESTAFF, MIST_BATTLESTAFF,
                    DUST_BATTLESTAFF, STEAM_BATTLESTAFF_OR, STEAM_BATTLESTAFF, SLAYER_STAFF, IBANS_STAFF, IBANS_STAFF_U,
                    TOXIC_STAFF_UNCHARGED, LUNAR_STAFF
                    -> 10;
            default -> 1;
        };
    }

    public boolean meleeWeapon(){
        return switch (this) {
            case SCYTHE_OF_VITUR, SCYTHE_OF_VITUR_UNCHARGED, SANGUINE_SCYTHE_OF_VITUR, SANGUINE_SCYTHE_OF_VITUR_UNCHARGED,
                    HOLY_SCYTHE_OF_VITUR, HOLY_SCYTHE_OF_VITUR_UNCHARGED, ANCIENT_GODSWORD, ARMADYL_GODSWORD,
                    BANDOS_GODSWORD, ARMADYL_GODSWORD_OR, BANDOS_GODSWORD_OR, SARADOMIN_GODSWORD, SARADOMIN_GODSWORD_OR,
                    ZAMORAK_GODSWORD, ZAMORAK_GODSWORD_OR, LEAF_BLADED_BATTLEAXE, LEAF_BLADED_SWORD, DRAGON_2H_SWORD,
                    RUNE_2H_SWORD, SARADOMIN_SWORD, DRAGON_SWORD, DRAGON_LONGSWORD, GRANITE_LONGSWORD, RUNE_LONGSWORD,
                    DRAGON_BATTLEAXE, RUNE_BATTLEAXE, GRANITE_HAMMER, DRAGON_WARHAMMER, RUNE_WARHAMMER, ELDER_MAUL_OR,
                    ELDER_MAUL, GRANITE_MAUL, DRAGON_HALBERD, DRAGON_CLAWS, RUNE_CLAWS, ABYSSAL_BLUDGEON, ABYSSAL_DAGGER,
                    ABYSSAL_WHIP, FROZEN_ABYSSAL_WHIP, VOLCANIC_ABYSSAL_WHIP, ABYSSAL_TENTACLE, ABYSSAL_TENTACLE_OR,
                    DHAROKS_GREATEAXE, TORAGS_HAMMERS, VERACS_FLAIL, GUTHANS_WARSPEAR, DRAGON_PICKAXE_OR, DRAGON_PICKAXE,
                    RUNE_PICKAXE, DRAGON_AXE, RUNE_AXE, DRAGON_SCIMITAR, RUNE_SCIMITAR, GHRAZI_RAPIER, HOLY_GHRAZI_RAPIER,
                    DRAGON_DAGGER_P_PLUS_PLUS, DRAGON_DAGGER, RUNE_DAGGER, ZAMORAKIAN_SPEAR, BLUE_MOON_SPEAR,
                    DRAGON_SPEAR, RUNE_SPEAR, RUNE_HASTA, DRAGON_HASTA, ZAMORAKIAN_HASTA, DRAGON_HUNTER_LANCE,
                    DRAGON_MACE, INQUISITORS_MACE, RUNE_MACE, URSINE_CHAINMACE, VIGGORAS_CHAINMACE, URSINE_CHAINMACE_U,
                    VIGGORAS_CHAINMACE_U, DINHS_BULWARK, OSMUMTENS_FANG, OSMUMTENS_FANG_OR, NOXIOUS_HALBERD
                    -> true;
            default -> false;
        };
    }

    public boolean rangeWeapon(){
        return switch (this) {
            case DORGESHUUN_CROSSBOW, MAGIC_SHORTBOW, MAGIC_SHORTBOW_I, RUNE_CROSSBOW, DRAGON_CROSSBOW, KARILS_CROSSBOW,
                    ARMADYL_CROSSBOW, ZARYTE_CROSSBOW, DRAGON_HUNTER_CROSSBOW, TOXIC_BLOWPIPE, BLAZING_BLOWPIPE, CRAWS_BOW,
                    CRAWS_BOW_U, WEBWEAVER_BOW, WEBWEAVER_BOW_U, BOW_OF_FAERDHINEN, BOW_OF_FAERDHINEN_C, BOW_OF_FAERDHINEN_C_AMLODD,
                    BOW_OF_FAERDHINEN_C_CADARN, BOW_OF_FAERDHINEN_C_CRWYS, BOW_OF_FAERDHINEN_C_HEFIN,
                    BOW_OF_FAERDHINEN_C_IORWERTH, BOW_OF_FAERDHINEN_C_ITHELL, BOW_OF_FAERDHINEN_C_MEILYR,
                    BOW_OF_FAERDHINEN_C_TRAHAEARN, VENATOR_BOW, TWISTED_BOW, ECLIPSE_ATLATL, DRAGON_THROWNAXE,
                    DRAGON_KNIFE, RUNE_KNIFE, DRAGON_DART, AMETHYST_DART, RUNE_DART, ADAMANT_DART, CHINCHOMPA,
                    CARNIVOROUS_CHINCHOMPA, BLACK_CHINCHOMPA, HUNTERS_CROSSBOW, HUNTERS_SUNLIGHT_CROSSBOW,
                    DRAGON_HUNTER_CROSSBOW_B, DRAGON_HUNTER_CROSSBOW_T, RUNE_THROWNAXE
                    -> true;
            default -> false;
        };
    }

    public boolean magicWeapon(){
        return switch (this) {
            case BATTLESTAFF, AIR_BATTLESTAFF, WATER_BATTLESTAFF, EARTH_BATTLESTAFF, FIRE_BATTLESTAFF, MYSTIC_AIR_STAFF,
                    MYSTIC_WATER_STAFF, MYSTIC_EARTH_STAFF, MYSTIC_FIRE_STAFF, ANCIENT_STAFF, ANCIENT_SCEPTRE,
                    BLOOD_ANCIENT_SCEPTRE, ICE_ANCIENT_SCEPTRE, SHADOW_ANCIENT_SCEPTRE, SMOKE_ANCIENT_SCEPTRE,
                    SLAYERS_STAFF, MASTER_WAND, THAMMARONS_SCEPTRE, THAMMARONS_SCEPTRE_U, ACCURSED_SCEPTRE,
                    ACCURSED_SCEPTRE_U, AHRIMS_STAFF, NIGHTMARE_STAFF, ELDRITCH_NIGHTMARE_STAFF,
                    HARMONISED_NIGHTMARE_STAFF, VOLATILE_NIGHTMARE_STAFF, STAFF_OF_THE_DEAD, TOXIC_STAFF_OF_THE_DEAD,
                    TRIDENT_OF_THE_SEAS, TRIDENT_OF_THE_SEAS_E, TRIDENT_OF_THE_SWAMP, TRIDENT_OF_THE_SWAMP_E, KODAI_WAND,
                    SANGUINESTI_STAFF, TUMEKENS_SHADOW, WARPED_SCEPTRE, TRIDENT_OF_THE_SEAS_FULL, UNCHARGED_TRIDENT, STAFF_OF_AIR,
                    STEAM_BATTLESTAFF, STAFF_OF_EARTH, STAFF_OF_FIRE, STAFF_OF_WATER, SLAYER_STAFF, HOLY_SANGUINESTI_STAFF,
                    IBANS_STAFF, LUNAR_STAFF, SANGUINESTI_STAFF_UNCHARGED, IBANS_STAFF_U, TOXIC_STAFF_UNCHARGED, SMOKE_BATTLESTAFF,
                    MUD_BATTLESTAFF, MIST_BATTLESTAFF, DUST_BATTLESTAFF, STEAM_BATTLESTAFF_OR, DRAMEN_STAFF
                    -> true;
            default -> false;
        };
    }
}