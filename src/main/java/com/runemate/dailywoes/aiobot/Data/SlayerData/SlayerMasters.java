package com.runemate.dailywoes.aiobot.Data.SlayerData;

import com.runemate.dailywoes.aiobot.Data.NPCsData;
import com.runemate.dailywoes.Bot;
import lombok.extern.log4j.Log4j2;

@Log4j2
public class SlayerMasters {

    public static String[] getMasterParameters(Bot bot, NPCsData master) {
        log.info("Slayer master is " + master);
        return switch (master) {
            case VANNAKA ->
                    new String[]{"JEWEL_EDGEVILLE", "VANNAKA", "3145, 9914, 0", "TRAPDOOR_EDGEVILLE_DUNGEON", "GATE_EDGEVILLE_DUNGEON"};
            case KONAR_QUO_MATEN ->
                    new String[]{konarTeleport(bot), "KONAR_QUO_MATEN", "1308, 3784, 0", "MOUNT_KARUULM_ROCKS_1", "MOUNT_KARUULM_ROCKS_2"};
            case NIEVE -> new String[]{nieveTeleport(bot), "NIEVE", "2433, 3423, 0", "2433, 3423, 0"};
            case STEVE -> new String[]{nieveTeleport(bot), "STEVE", "2433, 3423, 0", "2433, 3423, 0"};
            case DURADEL ->
                    new String[]{duradelTeleport(bot), "DURADEL", "2869, 2981, 1", "2880, 2952, 0", "BROKEN_CART_BRIMHAVEN", "METAL_GATE_BRIMHAVEN", "WOODEN_GATE_BRIMHAVEN", "LADDER_SHILO_VILLAGE"};
            case KURADEL ->
                    new String[]{duradelTeleport(bot), "DURADEL", "2869, 2981, 1", "2880, 2952, 0", "BROKEN_CART_BRIMHAVEN", "METAL_GATE_BRIMHAVEN", "WOODEN_GATE_BRIMHAVEN", "LADDER_SHILO_VILLAGE"};
            default ->
                    new String[]{"JEWEL_EDGEVILLE", "VANNAKA", "3145, 9914, 0", "TRAPDOOR_EDGEVILLE_DUNGEON", "GATE_EDGEVILLE_DUNGEON"};
        };
    }

    public static String nieveTeleport(Bot bot) {
        return bot.getConfig().SLAYER_RING ? "ETERNAL_GNOME_STRONGHOLD" : "TREE_GNOME_STRONGHOLD";
    }

    public static String konarTeleport(Bot bot) {
        return bot.getConfig().DIARY_KOUREND_ELITE ? "DIARY_KONAR" : "FAIRY_MOUNT_KARUULM";
    }

    public static String duradelTeleport(Bot bot) {
        return bot.getConfig().DIARY_KARAMJA_ELITE ? "DIARY_DURADEL" : "FAIRY_TAI_BWO_WANNAI";
    }
}
