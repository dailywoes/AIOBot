package com.runemate.dailywoes.aiobot.Data;

import java.util.ArrayList;
import java.util.List;

public enum Animations {

    MARBLE_GARGOYLE_SPECIAL,
    DUSK_CHARGE;

    //TODO fill out this data
    public static boolean isAnimationAOEAttack(int id){
        return switch(id){
            case 7802       -> true;    //DUSK CHARGE AOE
            case 7484       -> true;    //Tekton Sword Swing
            case 7483       -> true;    //Tekton
            case 7482       -> true;    //Tekton Sword Swing
            case 7494       -> true;    //Tekton
            case 7493       -> true;    //Tekton
            case 7492       -> true;    //Tekton
            default         -> false;
        };
    }

    public boolean isAnimationAvoidableAttack(int id) {
        return switch(id){
            case 7815       -> true;    //MARBLE AVOIDABLE TODO AOE
            default         -> false;
        };
    }


    public static ArrayList<Integer> getPlayerAttackAnimations() {
        return new ArrayList<>(List.of(
                422, 423,  //unarmed
                390,                //sword
                8145,               //rapier
                7552,               //armadyl crossbow
                1167,               //trident
                401,                //warhammer
                1378,               //dwh special
                393,1067,7514,      //dragon claws
                8288,8289,8290,     //dragon hunter lance
                7516,               //elder maul
                8056,               //scythe
                7045,7054,7055,     //bgs
                7642,7643,          //bgs spec
                426,                //tbow
                414,                //kodai
                428,440,419,        //staff of light
                7967,               //staff of light spec
                428,419,            //crystal halberd
                1203,               //crystal halberd spec
                5061,               //toxic blowpipe
                1979,1978,          //ancients barrage, blitz
                7618,               //chinchompa
                1658,               //whip
                7555,               //ballista
                9471,               //fang
                6118,               //fang spec
                4177,               //keris partisan
                1979                //ancients spells?
        ));
    }
}
