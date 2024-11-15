package com.runemate.dailywoes.aiobot.Data.SettingsData.Prayers;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum MeleePrayers {

    NONE,
    ULTIMATE_STRENGTH,
    CHIVALRY,
    PIETY
    ;

    public static MeleePrayers getFrom(String val) {
        for (MeleePrayers p : MeleePrayers.values()) {
            if (p.toString().equalsIgnoreCase(val))
                return p;
        }
        return NONE;
    }
}
