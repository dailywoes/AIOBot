package com.runemate.dailywoes.aiobot.Data;

import com.runemate.dailywoes.Bot;

public enum TeleportObjects {
    TELEPORT_TO_HOUSE,
    VARROCK_TELEPORT,
    VARROCK_PORTAL,
    FALADOR_TELEPORT,
    FALADOR_PORTAL,
    CAMELOT_TELEPORT,
    CAMELOT_PORTAL,
    KOUREND_CASTLE_TELEPORT,
    KOUREND_PORTAL,
    ARDOUGNE_TELEPORT,
    ARDOUGNE_PORTAL,
    WATERBIRTH_TELEPORT,
    WATERBIRTH_PORTAL,
    SPIRIT_TREE,
    FAIRY_RING,
    PORTAL_NEXUS,
    ORNATE_JEWELLERY_BOX,
    SKILLS_NECKLACE,
    CONSTRUCT_CAPE,
    RADAS_BLESSING_4,
    KARAMJA_GLOVES_4,
    FREMENNIK_SEA_BOOTS_4,
    SLAYER_RING,
    ECTOPHIAL,
    ;

    public String[] getParameters() {
        switch (this) {
            case SPIRIT_TREE -> {
                return new String[]{"3183, 3508, 0"};
            }
            case FAIRY_RING -> {
                return new String[]{"3130, 3497, 0", "TUNNEL_GRAND_EXCHANGE"};
            }
            //BELOW IS FOR ARDOUGNE
            //case SPIRIT_TREE                -> { return new String[]{"2557, 3261, 0"};}
            default -> {
                return null;
            }
        }
    }

    public String getType(Bot bot) {
        return switch (this) {
            case VARROCK_PORTAL, FALADOR_PORTAL, CAMELOT_PORTAL, KOUREND_PORTAL, ARDOUGNE_PORTAL, WATERBIRTH_PORTAL, PORTAL_NEXUS, ORNATE_JEWELLERY_BOX -> "House";
            case SPIRIT_TREE -> (bot.getConfig().USING_HOUSE && bot.getConfig().HOUSE_SPIRIT_TREE) ? "House" : "World";
            case FAIRY_RING -> (bot.getConfig().USING_HOUSE && bot.getConfig().HOUSE_FAIRY_RINGS) ? "House" : "World";

            case SKILLS_NECKLACE, TELEPORT_TO_HOUSE, VARROCK_TELEPORT, FALADOR_TELEPORT, CAMELOT_TELEPORT, KOUREND_CASTLE_TELEPORT, ARDOUGNE_TELEPORT, WATERBIRTH_TELEPORT,
                    CONSTRUCT_CAPE, RADAS_BLESSING_4, KARAMJA_GLOVES_4, FREMENNIK_SEA_BOOTS_4, SLAYER_RING, ECTOPHIAL -> "Item";
        };
    }

    public String getText() {
        return switch (this) {
            case PORTAL_NEXUS -> "Portal Nexus";
            case ORNATE_JEWELLERY_BOX -> "Ornate Jewellery Box";
            case SPIRIT_TREE -> "Spirit tree";
            case FAIRY_RING -> "Fairy ring";
            case SKILLS_NECKLACE -> "Skills necklace";
            case TELEPORT_TO_HOUSE -> "Teleport to house";
            case VARROCK_TELEPORT -> "Varrock teleport";
            case VARROCK_PORTAL -> "Varrock Portal";
            case FALADOR_TELEPORT -> "Falador teleport";
            case FALADOR_PORTAL -> "Falador Portal";
            case CAMELOT_TELEPORT -> "Camelot teleport";
            case CAMELOT_PORTAL -> "Camelot Portal";
            case KOUREND_CASTLE_TELEPORT -> "Kourend castle teleport";
            case KOUREND_PORTAL -> "Kourend Portal";
            case ARDOUGNE_TELEPORT -> "Ardougne teleport";
            case ARDOUGNE_PORTAL -> "Ardougne Portal";
            case WATERBIRTH_TELEPORT -> "Waterbirth teleport";
            case WATERBIRTH_PORTAL -> "Waterbirth Portal";
            case CONSTRUCT_CAPE -> "Construct. cape";
            case RADAS_BLESSING_4 -> "Rada's blessing 4";
            case KARAMJA_GLOVES_4 -> "Karamja gloves 4";
            case FREMENNIK_SEA_BOOTS_4 -> "Fremennik sea boots 4";
            case SLAYER_RING -> "Slayer ring";
            case ECTOPHIAL -> "Ectophial";
        };
    }

    public int getID() {
        return switch (this) {
            case PORTAL_NEXUS -> 17;
            case ORNATE_JEWELLERY_BOX -> 590;
            case SPIRIT_TREE -> 187;
            case FAIRY_RING -> 381;
            case SKILLS_NECKLACE -> 239;
            default -> 0;
        };
    }

    public String getAction() {
        return switch (this) {
            case VARROCK_PORTAL -> "Varrock";
            case FALADOR_PORTAL, CAMELOT_PORTAL, KOUREND_PORTAL, ARDOUGNE_PORTAL, WATERBIRTH_PORTAL -> "Enter";
            case PORTAL_NEXUS, ORNATE_JEWELLERY_BOX -> "Teleport Menu";
            case SPIRIT_TREE -> "Travel";
            case FAIRY_RING -> "Configure";
            case SKILLS_NECKLACE, SLAYER_RING -> "Rub";
            case TELEPORT_TO_HOUSE, VARROCK_TELEPORT, FALADOR_TELEPORT, CAMELOT_TELEPORT, KOUREND_CASTLE_TELEPORT, ARDOUGNE_TELEPORT, WATERBIRTH_TELEPORT ->
                    "Break";
            case CONSTRUCT_CAPE -> "Tele to POH";
            case RADAS_BLESSING_4 -> "Mount Karuulm";
            case FREMENNIK_SEA_BOOTS_4 -> "Teleport";
            case KARAMJA_GLOVES_4 -> "Duradel";
            case ECTOPHIAL -> "Empty";
        };
    }

    public String getBackupAction() {
        if (this == FAIRY_RING) {
            return "Ring-configure";
        } else if (this == SPIRIT_TREE) {
            return "Tree";
        }
        return null;
    }

    public String getItem(Bot bot){
        if (this == FAIRY_RING && !bot.getConfig().isDIARY_LUMBRIDGE_ELITE()) {
            return "DRAMEN_STAFF";
        }
        return null;
    }
}
