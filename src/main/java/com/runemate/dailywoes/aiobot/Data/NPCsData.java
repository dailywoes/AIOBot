package com.runemate.dailywoes.aiobot.Data;

@SuppressWarnings("DuplicatedCode")
public enum NPCsData {

    VANNAKA, KONAR_QUO_MATEN, NIEVE, STEVE, DURADEL, KURADEL,

    CAPTAIN_BARNABY, BARGE_GUARD, DOOR_SUPPORT_WATERBIRTH, JARVALD, TORFINN,

    JARDRIC,

    BARAEK, SABA, CAPTAIN_TOBIAS, JARAAH, ARETHA, CAROLINE, FATHER_AERECK, ORACLE, CHARLIE_THE_TRAMP,
    BRIMSTAIL, MADAME_CALDARIUM, NICHOLAS, BRUNDT_THE_CHIEFTAN, CAPTAIN_KHALED, ZOO_KEEPER, LOWE,

    BRAMBRICKLE, LUMBRIDGE_GUIDE, BOLKOY, GNOME_COACH, PROSPECTOR_PERCY, DAER_KRAND, DARK_MAGE, DOOMSAYER,
    STRANGE_OLD_MAN, DRUNKEN_DWARF, BROTHER_OMAD, LAMMY_LANGLE, CAPN_IZZY_NO_BEARD, BROTHER_TRANQUILITY,
    MARTIN_THWAIT, WISE_OLD_MAN, EVIL_DAVE, KING_AWOWOGEI, FAIRY_QUEEN, FAIRY_GODFATHER, ELUNED, OTTO_GODBLESSED,
    KING_PERCIVAL, WEIRD_OLD_MAN, PIRATE_PETE, GUNNJORN, ARNOLD_LYDSPOR,

    TZHAAR_KET_RAK;

    public boolean hasDialog(){
        return switch (this) {
            case PIRATE_PETE    -> true;
            case TZHAAR_KET_RAK -> true;
            default             ->  false;
        };
    }

    public String[] getDialog(){
        switch (this) {
            case PIRATE_PETE    -> { return new String[]{"KEY_SPACE", "KEY_SPACE", "KEY_SPACE", "KEY_SPACE", "KEY_SPACE", "KEY_1", "KEY_SPACE", "KEY_SPACE", "KEY_SPACE", "KEY_SPACE", "KEY_SPACE"};}
            case TZHAAR_KET_RAK -> { return new String[]{"KEY_1"};}
            default             -> { return null;}
        }
    }

    //TODO coins for boat

    public String getName(){
        return switch (this) {
            case CAPTAIN_BARNABY        -> "Captain Barnaby";
            case BARGE_GUARD            -> "Barge guard";
            case DOOR_SUPPORT_WATERBIRTH -> "Door-support";
            case JARVALD                -> "Jarvald";
            case TORFINN                -> "Torfinn";
            case JARDRIC                -> "Jardric";



            case VANNAKA                -> "Vannaka";
            case KONAR_QUO_MATEN        -> "Konar quo Maten";
            case NIEVE                  -> "Nieve";
            case STEVE                  -> "Steve";
            case DURADEL                -> "Duradel";
            case KURADEL                -> "Kuradel";


            case BRAMBRICKLE            -> "Brambrickle";
            case LUMBRIDGE_GUIDE        -> "Lumbridge Guide";
            case BOLKOY                 -> "Bolkoy";
            case GNOME_COACH            -> "Gnome Coach";
            case PROSPECTOR_PERCY       -> "Prospector Percy";
            case DAER_KRAND             -> "Daer Krand";
            case DARK_MAGE              -> "Dark Mage";
            case DOOMSAYER              -> "Doomsayer";
            case STRANGE_OLD_MAN        -> "Strange Old Man";
            case DRUNKEN_DWARF          -> "Drunken Dwarf";
            case BROTHER_OMAD           -> "Brother Omad";
            case LAMMY_LANGLE           -> "Lammy Langle";
            case CAPN_IZZY_NO_BEARD     -> "Cap'n Izzy no Beard";
            case BROTHER_TRANQUILITY    -> "Brother Tranquility";
            case MARTIN_THWAIT          -> "Martin Thwait";
            case WISE_OLD_MAN           -> "Wise Old Man";
            case EVIL_DAVE              -> "Evil Dave";
            case KING_AWOWOGEI          -> "King Awowogei";
            case FAIRY_QUEEN            -> "";
            case FAIRY_GODFATHER        -> "Fairy Godfather";
            case ELUNED                 -> "Eluned";
            case OTTO_GODBLESSED        -> "Otto Godblessed";
            case KING_PERCIVAL          -> "King Percival";
            case WEIRD_OLD_MAN          -> "Weird Old Man";
            case PIRATE_PETE            -> "Pirate Pete";
            case GUNNJORN               -> "Gunnjorn";
            case ARNOLD_LYDSPOR         -> "Arnold Lydspor";

            case TZHAAR_KET_RAK         -> "TzHaar-Ket-Rak";
            default -> null;
        };
    }

    public String getCoordinates(){
        return switch (this) {
            case CAPTAIN_BARNABY        -> "2680, 3275, 0";
            case BARGE_GUARD            -> "3362, 3445, 0";
            case DOOR_SUPPORT_WATERBIRTH -> "2543, 10143, 0";
            case JARVALD                -> "2544, 3761, 0";
            case TORFINN                -> "2640, 3696, 0";
            case JARDRIC                -> "3663, 3849, 0";


            case VANNAKA                -> "3145, 9914, 0";
            case KONAR_QUO_MATEN        -> "1308, 3784, 0";
            case NIEVE                  -> "2433, 3423, 0";
            case STEVE                  -> "2433, 3423, 0";
            case DURADEL                -> "2869, 3981, 1";
            case KURADEL                -> "2869, 3981, 1";


            case BRAMBRICKLE            -> "2785, 3862, 0";
            case LUMBRIDGE_GUIDE        -> "3238, 3220, 0";
            case BOLKOY                 -> "2527, 3162, 1";
            case GNOME_COACH            -> "2396, 3481, 0";//TODO EXCEPTION ROAMING
            case PROSPECTOR_PERCY       -> "3757, 5667, 0";
            case DAER_KRAND             -> "3821, 9778, 2";
            case DARK_MAGE              -> "3107, 3558, 0";//TODO EXCEPTION MULTIPLE NPC
            case DOOMSAYER              -> "3232, 3223, 0";
            case STRANGE_OLD_MAN        -> "3565, 3289, 0";
            case DRUNKEN_DWARF          -> "2913, 10221, 0";
            case BROTHER_OMAD           -> "2606, 3210, 0";
            case LAMMY_LANGLE           -> "1693, 3540, 0";
            case CAPN_IZZY_NO_BEARD     -> "2808, 3192, 0";
            case BROTHER_TRANQUILITY    -> "3788, 2824, 0";
            case MARTIN_THWAIT          -> "3048, 4975, 1";
            case WISE_OLD_MAN           -> "3088, 3255, 0";
            case EVIL_DAVE              -> "3080, 9890, 0";
            case KING_AWOWOGEI          -> "2802, 2765, 0";//TODO EXCEPTION MULTIPLE NPC, OBJECT
            case FAIRY_QUEEN            -> "FAIRY_QUEEN";
            case FAIRY_GODFATHER        -> "2446, 4428, 0";
            case ELUNED                 -> "3229, 6062, 0";
            case OTTO_GODBLESSED        -> "2503, 3488, 0";
            case KING_PERCIVAL          -> "2633, 4688, 1";
            case WEIRD_OLD_MAN          -> "3227, 3110, 0";
            case PIRATE_PETE            -> "3680, 3536, 0";
            case GUNNJORN               -> "2540, 3546, 0";
            case ARNOLD_LYDSPOR         -> "2333, 3689, 0";

            case TZHAAR_KET_RAK         -> "2544, 5111, 0";
            default -> null;
        };
    }

    public String getAction() {
        return switch (this) {
            case CAPTAIN_BARNABY        -> "Brimhaven";
            case BARGE_GUARD            -> "Quick-Travel";
            case DOOR_SUPPORT_WATERBIRTH -> "Destroy";
            case JARVALD                -> "Rellekka";
            case TORFINN                -> "Ungael";
            case JARDRIC                -> "Travel";

            case VANNAKA                -> "Talk-to";
            case BRAMBRICKLE            -> "Talk-to";
            case LUMBRIDGE_GUIDE        -> "Talk-to";
            case BOLKOY                 -> "Talk-to";
            case GNOME_COACH            -> "Talk-to";
            case PROSPECTOR_PERCY       -> "Talk-to";
            case DAER_KRAND             -> "Talk-to";
            case DARK_MAGE              -> "Talk-to";
            case DOOMSAYER              -> "Talk-to";
            case STRANGE_OLD_MAN        -> "Talk-to";
            case DRUNKEN_DWARF          -> "Talk-to";
            case BROTHER_OMAD           -> "Talk-to";
            case LAMMY_LANGLE           -> "Talk-to";
            case CAPN_IZZY_NO_BEARD     -> "Talk-to";
            case BROTHER_TRANQUILITY    -> "Talk-to";
            case MARTIN_THWAIT          -> "Talk-to";
            case WISE_OLD_MAN           -> "Talk-to";
            case EVIL_DAVE              -> "Talk-to";
            case KING_AWOWOGEI          -> "Talk-to";
            case FAIRY_QUEEN            -> "Talk-to";
            case FAIRY_GODFATHER        -> "Talk-to";
            case ELUNED                 -> "Talk-to";
            case OTTO_GODBLESSED        -> "Talk-to";
            case KING_PERCIVAL          -> "Talk-to";
            case WEIRD_OLD_MAN          -> "Talk-to";
            case PIRATE_PETE            -> "Talk-to";
            case GUNNJORN               -> "Talk-to";
            case ARNOLD_LYDSPOR         -> "Talk-to";

            case TZHAAR_KET_RAK         -> "Challenge";
            default -> null;
        };
    }
}
