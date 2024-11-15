package com.runemate.dailywoes.aiobot.Data;

import com.runemate.game.api.hybrid.local.Varps;

import java.util.Objects;

public enum SlayerMonsters {
    MONKEY(1, "Monkey", null),
    GOBLIN(2, "Goblin", null),
    RAT(3, "Rat", null),
    SPIDER(4, "Spider", null),
    BIRD(5, "Bird", null),
    COW(6, "Cow", null),
    SCORPION(7, "Scorpion", null),
    BAT(8, "Bat", null),
    WOLF(9, "Wolf", null),
    ZOMBIE(10, "Zombie", null),
    SKELETON(11, "Skeleton", null),
    GHOST(12, "Ghost", null),
    BEAR(13, "Bear", null),
    HILL_GIANT(14, "Hill giant", null),
    ICE_GIANT(15, "Ice giant", null),
    FIRE_GIANT(16, "Fire giant", null),
    MOSS_GIANT(17, "Moss giant", null),
    TROLL(18, "Mountain troll", null),
    ICE_WARRIOR(19, "Ice warrior", null),
    OGRE(20, "Ogre", null),
    HOBGOBLIN(21, "Hobgoblin", null),
    DOG(22, "Dog", null),
    GHOUL(23, "Ghoul", null),
    GREEN_DRAGON(24, "Green dragon", null),
    BLUE_DRAGON(25, "Blue dragon", null),
    RED_DRAGON(26, "Red dragon", null),
    BLACK_DRAGON(27, "Black dragon", null),
    LESSER_DEMON(28, "Lesser demon", null),
    GREATER_DEMON(29, "Greater demon", null),
    BLACK_DEMON(30, "Black demon", null),
    HELLHOUND(31, "Hellhound", null),
    SHADOW_WARRIOR(32, "Shadow warrior", null),
    WEREWOLF(33, "Werewolf", null),
    VAMPYRE(34, "Vampyre", null),
    DAGANNOTH(35, "Dagannoth", null),
    TUROTH(36, "Turoth", "Spiked Turoth"),
    CAVE_CRAWLER(37, "Cave crawler", null),
    CRAWLING_HAND(38, "Crawling hand", null),
    BANSHEE(39, "Banshee", null),
    INFERNAL_MAGE(40, "Infernal mage", null),
    ABERRANT_SPECTRE(41, "Aberrant spectre","Abhorrent spectre"),
    ABYSSAL_DEMON(42, "Abyssal demon", "Greater abyssal demon"),
    BASILISK(43, "Basilisk", null),
    COCKATRICE(44, "Cockatrice", null),
    KURASK(45, "Kurask", "King kurask"),
    GARGOYLE(46, "Gargoyle", "Marble gargoyle"),
    PYREFIEND(47, "Pyrefiend", null),
    BLOODVELD(48, "Bloodveld", "Insatiable Bloodveld"),
    DUST_DEVIL(49, "Dust devil", "Choke devil"),
    JELLY(50, "Jelly", "Vitreous Jelly"),
    ROCKSLUG(51, "Rockslug", null),
    NECHRYAEL(52, "Nechryael", "Nechryarch"),
    KALPHITE(53, "Kalphite Soldier", null),
    EARTH_WARRIOR(54, "Earth warrior", null),
    OTHERWORLDLY_BEING(55, "Otherworldly being", null),
    ELF(56, "Iorwerth Warrior", null),
    DWARF(57, "Dwarf", null),
    BRONZE_DRAGON(58, "Bronze dragon", null),
    IRON_DRAGON(59, "Iron dragon", null),
    STEEL_DRAGON(60, "Steel dragon", null),
    WALL_BEAST(61, "Wall beast", null),
    CAVE_SLIME(62, "Cave slime", null),
    CAVE_BUG(63, "Cave bug", null),
    SHADE(64, "Shade", null),
    CROCODILE(65, "Crocodile", null),
    DARK_BEAST(66, "Dark Beast", null),
    MOGRE(67, "Mogre", null),
    LIZARD(68, "Lizard", null),
    FEVER_SPIDER(69, "Fever spider", null),
    HARPIE_BUG_SWARM(70, "Harpie bug swarm", null),
    SEA_SNAKE(71, "Sea snake", null),
    SKELETAL_WYVERN(72, "Skeletal Wyvern", null),
    KILLERWATT(73, "Killerwatt", null),
    MUTATED_ZYGOMITE(74, "Mutated zygomite", null),
    ICEFIEND(75, "Icefiend", null),
    MINOTAUR(76, "Minotaur", null),
    FLESHCRAWLER(77, "Fleshcrawler", null),
    CATABLEPON(78, "Catablepon", null),
    ANKOU(79, "Ankou", null),
    CAVE_HORROR(80, "Cave horror", null),
    JUNGLE_HORROR(81, "Jungle horror", null),
    GORAK(82, "Gorak", null),
    SUQAH(83, "Suqah", null),
    BRINE_RAT(84, "Brine rat", null),
    MINION_OF_SCABARAS(85, "Minion of scabaras", null),
    TERROR_DOG(86, "Terror dog", null),
    MOLANISK(87, "Molanisk", null),
    WATERFIEND(88, "Waterfiend", null),
    SPIRITUAL_CREATURE(89, "Spiritual Creatures", null),
    LIZARDMAN(90, "Lizardman", null),
    MAGIC_AXE(91, "Magic axe", null),
    CAVE_KRAKEN(92, "Cave kraken", null),
    MITHRIL_DRAGON(93, "Mithril dragon", null),
    AVIANSIE(94, "Aviansie", null),
    SMOKE_DEVIL(95, "Smoke devil", "Nuclear smoke devil"),
    TZHAAR(96, "Tzhaar", null),
    TZTOK_JAD(97, "TzTok-Jad", null),
    BOSSES(98, "Boss", null),
    MAMMOTH(99, "Mammoth", null),
    ROGUE(100, "Rogue", null),
    ENT(101, "Ent", null),
    BANDIT(102, "Bandit", null),
    DARK_WARRIOR(103, "Dark warrior", null),
    LAVA_DRAGON(104, "Lava dragon", null),
    TZKAL_ZUK(105, "TzKal-Zuk", null),
    FOSSIL_ISLAND_WYVERN(106, "Long-tailed Wyvern", null),
    REVENANT(107, "Revenant", null),
    ADAMANT_DRAGON(108, "Adamant dragon", null),
    RUNE_DRAGON(109, "Rune dragon", null),
    CHAOS_DRUID(110, "Chaos druid", null),
    WYRM(111, "Wyrm", "Shadow Wyrm"),
    DRAKE(112, "Drake", "Guardian Drake"),
    HYDRA(113, "Hydra", "Colossal Hydra"),
    TEMPLE_SPIDER(114, "Temple spider", null),
    UNDEAD_DRUID(115, "Undead druid", null),
    SULPHUR_LIZARD(116, "Sulphur lizard", null),
    BRUTAL_BLACK_DRAGON(117, "Brutal black dragon", null),
    SAND_CRAB(118, "Sand crab", null),
    BLACK_KNIGHT(119, "Black knight", null),
    PIRATE(120, "Pirate", null),
    SOURHOG(121, "Sourhog", null),
    WARPED_CREATURE(122, "Warped creature", null),
    LESSER_NAGUA(123, "Sulphur Nagua", null);

    private final int taskID;
    private final String fullName;
    private final String superiorName;

    SlayerMonsters(int taskID, String fullName, String superiorName){
        this.taskID = taskID;
        this.fullName = fullName;
        this.superiorName = superiorName;
    }

    public static SlayerMonsters lookupMonster(){
        if(Varps.getAt(395).getValue() == 98){
            return BOSSES;
        }
//        EnumDefinition enumDef = EnumDefinitions.load(693);
//        for (int l : enumDef.getKeys()) {
//            System.out.println(l + " - " + enumDef.get(l));
//        }
        for(SlayerMonsters monster : values()){
            if(monster.getTaskID() == Varps.getAt(395).getValue()){
                return monster;
            }
        }
        return null;
    }

    public int getTaskID(){
        return taskID;
    }

    public String getFullName(String location){
        if(Objects.equals(location, "CATACOMBS_OF_KOUREND") ||
                Objects.equals(location, "IORWERTH_DUNGEON")
        ){
            if(Objects.equals(this, BLUE_DRAGON)){
                return "Brutal blue dragon";
            }
            if(Objects.equals(this, RED_DRAGON)){
                return "Brutal red dragon";
            }
            if(Objects.equals(this, BLACK_DRAGON)){
                return "Brutal black dragon";
            }
            if(Objects.equals(this, ABERRANT_SPECTRE)){
                return "Deviant spectre";
            }
            if(Objects.equals(this, BLOODVELD)){
                return "Mutated Bloodveld";
            }
            if(Objects.equals(this, JELLY)){
                return "Warped Jelly";
            }
        }
        if(Objects.equals(this, NECHRYAEL)){
            if(!Objects.equals(location, "SLAYER_TOWER")){
                return "Greater Nechryael";
            }
        }
        return fullName;
    }

    public String getSuperiorName(String location){
        if(Objects.equals(location, "CATACOMBS_OF_KOUREND") ||
                Objects.equals(location, "IORWERTH_DUNGEON")
        ){
            if(Objects.equals(this, ABERRANT_SPECTRE)){
                return "Repugnant spectre";
            }
            if(Objects.equals(this, BLOODVELD)){
                return "Insatiable mutated Bloodveld";
            }
            if(Objects.equals(this, JELLY)){
                return "Vitreous warped Jelly";
            }
        }
        return superiorName;
    }
}




