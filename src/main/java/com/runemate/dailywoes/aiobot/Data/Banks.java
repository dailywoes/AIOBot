package com.runemate.dailywoes.aiobot.Data;

import com.runemate.dailywoes.Bot;

public enum Banks {

    GRAND_EXCHANGE,
    VARROCK_WEST,
    TZHAAR_FIGHT_CAVES,
    TZHAAR_INFERNO
    //CASTLE_WARS,
    ;

    public static String[] getBankParameters(Bot bot, Banks bank) {
        switch(bank){
            case GRAND_EXCHANGE     -> {return new String[]{varrockMediumDiary(bot),    "3164, 3487, 0"};}
            case VARROCK_WEST       -> {return new String[]{"VARROCK",                  "3185, 3436, 0"};}
            case TZHAAR_FIGHT_CAVES -> {return new String[]{"FAIRY_TZHAAR",             "2445, 5180, 0"};}
            case TZHAAR_INFERNO     -> {return new String[]{"FAIRY_TZHAAR",             "2543, 5141, 0"};}
//            case CASTLE_WARS        -> {return new String[]{"JEWEL_CASTLE_WARS",""};}
            default                 -> {return new String[]{"", ""};}
        }
    }

    public static String varrockMediumDiary(Bot bot){
        return bot.getConfig().DIARY_VARROCK_MEDIUM ? "GRAND_EXCHANGE" : "VARROCK";
    }
}
