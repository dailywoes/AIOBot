package com.runemate.dailywoes.aiobot.Data;

import com.runemate.game.api.hybrid.local.Varps;

public enum SlayerLocations {
    CATACOMBS_OF_KOUREND(1,"Catacombs of Kourend"),
    STRONGHOLD_CAVE(2,"Stronghold Cave"),
    KARUULM_SLAYER_DUNGEON(3,"Karuulm Slayer Dungeon"),
    CHASM_OF_FIRE(4,"Chasm of Fire"),
    BRIMHAVEN_DUNGEON(5,"Brimhaven Dungeon"),
    TAVERLEY_DUNGEON(6,"Taverly Dungeon"),
    WITCHAVEN_DUNGEON(7,"Witchaven Dungeon"),
    WATERFALL_DUNGEON(8,"Waterfall Dungeon"),
    SLAYER_TOWER(9,"Slayer Tower"),
    GOD_WARS_DUNGEON(10,"God Wars Dungeon"),
    KALPHITE_LAIR(11,"Kalphite Lair"),
    KALPHITE_CAVE(12,"task-only Kalphite Cave"),
    KRAKEN_COVE(13,"Kraken Cove"),
    IN_THE_LIGHTHOUSE(14,"In the Lighthouse"),
    WATERBIRTH_ISLAND(15,"Waterbirth Island"),
    LIZARDMAN_CANYON(16,"Lizardman Canyon"),
    MOLCH(17,"Molch"),
    LIZARDMAN_SETTLEMENT(18,"Lizardman Settlement"),
    SMOKE_DEVIL_DUNGEON(19,"Smoke Devil Dungeon"),
    SMOKE_DUNGEON(20,"Smoke Dungeon"),
    DEATH_PLATEAU(21,"Death Plateau"),
    TROLL_STRONGHOLD(22,"Troll Stronghold"),
    KELDAGRIM(23,"Keldagrim"),
    SOUTH_OF_MOUNT_QUIDAMORTEM(24,"South of Mount Quidamortem"),
    FREMENNIK_ISLES(25,"Fremennik Isles"),
    SLAYER_CAVE(26,"Slayer Cave"),
    MYTHS_GUILD_DUNGEON(27,"Myths' Guild Dungeon"),
    MOURNER_TUNNELS(28,"Mourner Tunnels"),
    LITHKREN_VAULT(29,"Lithkren Vault"),
    ANCIENT_CAVERN(30,"Ancient Cavern"),
    STRONGHOLD_OF_SECURITY(31,"Stronghold of Security"),
    FOSSIL_ISLAND(32,"Fossil Island"),
    ASGARNIAN_ICE_DUNGEON(33,"Asgarnian Ice Dungeon"),
    OGRE_ENCLAVE(34,"Ogre Enclave"),
    BRINE_RAT_CAVERN(35,"Brine Rat Cavern"),
    ZANARIS(36,"Zanaris"),
    EVIL_CHICKENS_LAIR(37,"Evil Chicken's Lair"),
    ABYSS(38,"The Abyss"),
    KEBOS_SWAMP(39,"Kebos Swamp"),
    THE_BATTLEFRONT(40,"The Battlefront"),
    FORTHOS_DUNGEON(41,"Forthos Dungeon"),
    IORWERTH_DUNGEON(42,"Iorwerth Dungeon"),
    JORMUNGANDS_PRISON(43,"Jormungand's Prison"),
    DARKMEYER(44,"Darkmeyer"),
    SLEPE(45,"Slepe"),
    MEIYERDITCH_LABORATORIES(46,"Meiyerditch Laboratories"),
    ISLE_OF_SOULS(47,"Isle of Souls"),
    GIANTS_DEN(48,"Giants' Den"),
    POISON_WASTE_DUNGEON(49,"Poison Waste Dungeon"),
    NEYPOTZLI(50,"Neypotzli");

    private final int locationID;
    private final String locationName;
    
    SlayerLocations(int locationID, String locationName){
        this.locationID = locationID;
        this.locationName = locationName;
    }

    public static SlayerLocations lookupLocation(){
        for(SlayerLocations location : values()){
//            EnumDefinition enumDef = EnumDefinitions.load(4064);
//            for (int l : enumDef.getKeys()) {
//                System.out.println(l + " - " + enumDef.get(l));
//            }
            if(location.getLocationID() == Varps.getAt(2096).getValue()){
                return location;
            }
        }
        return null;
    }

    public int getLocationID(){
        return locationID;
    }

    public String getLocationName(){
        return locationName;
    }
}
