package com.runemate.dailywoes.aiobot.Data.SettingsData.Prayers;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum RangePrayers {

    NONE,
    HAWK_EYE,
    EAGLE_EYE,
    RIGOUR
    ;

    public static RangePrayers getFrom(String val) {
        for (RangePrayers p : RangePrayers.values()) {
            if (p.toString().equalsIgnoreCase(val))
                return p;
        }
        return NONE;
    }
}