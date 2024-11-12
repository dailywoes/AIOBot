package com.runemate.dailywoes.aiobot.Data;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Item {

    private String name;
    private String fullName;
    private boolean versions;
    private String[] versionNames;
    private boolean value;
    private boolean alchable;
    private boolean ignore;
    private boolean food;
    private boolean potion;
    private boolean rune;
    private boolean ammunition;
    private boolean weapon;
    private boolean meleeWeapon;
    private boolean rangedWeapon;
    private boolean magicWeapon;
    private boolean specialAttack;
    private int specialEnergy;
    private int attackSpeed;
    private int attackRange;

    public boolean hasVersions() {
        return versions;
    }

    public boolean hasSpecialAttack() {
        return specialAttack;
    }



//
//    public Item(String name, String[] contents) {
//        this.name = name;
//        this.fullName = contents[0];
//        this.versions = Boolean.parseBoolean(contents[1]);
//        this.value = Boolean.parseBoolean(contents[2]);
//        this.alchable = Boolean.parseBoolean(contents[3]);
//        this.ignore = Boolean.parseBoolean(contents[4]);
//    }

}
