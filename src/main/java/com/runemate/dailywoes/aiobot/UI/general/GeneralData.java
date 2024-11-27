package com.runemate.dailywoes.aiobot.UI.general;

import lombok.Data;

@Data
public class GeneralData {
    String bank;
    boolean usingHouse;
    String bankTeleport;
    String houseTeleport;
    boolean usingTeleportTabs;

    String slayerMaster;
    String slayerHelmet;

    String runePouch;
    String dragonStyle;
    boolean thralls;
    boolean flicking;

    String meleeBoost;
    String rangeBoost;
    String magicBoost;

    boolean emptyPotions;
    boolean useLootBrews;

    String[] settings;
}
