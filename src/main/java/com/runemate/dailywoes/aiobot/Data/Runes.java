package com.runemate.dailywoes.aiobot.Data;

public enum Runes {
    AIR_RUNE("Air rune", 1),
    WATER_RUNE("Water rune", 2),
    EARTH_RUNE("Earth rune", 3),
    FIRE_RUNE("Fire rune", 4),
    MIND_RUNE("Mind rune", 5),
    CHAOS_RUNE("Chaos rune", 6),
    DEATH_RUNE("Death rune", 7),
    BLOOD_RUNE("Blood rune", 8),
    COSMIC_RUNE("Cosmic rune", 9),
    NATURE_RUNE("Nature rune", 10),
    LAW_RUNE("Law rune", 11),
    BODY_RUNE("Body rune", 12),
    SOUL_RUNE("Soul rune", 13),
    ASTRAL_RUNE("Astral rune", 14),
    WRATH_RUNE("Wrath rune", 0);

    //1 is air
    //2 is water
    //3 is earth
    //4 is fire
    //5 is mind
    //6 is chaos
    //7 is death
    //8 is blood
    //9 is cosmic
    //10 is nature
    //11 is law
    //12 is body
    //13 is soul
    //14 is astral
    //19 is steam

    private final String name;
    private final int runepouchID;

    Runes(String name, int runepouchID) {
        this.name = name;
        this.runepouchID = runepouchID;
    }

    public String getName(){
        return name;
    }

    public int getRunepouchID(){
        return runepouchID;
    }
}
