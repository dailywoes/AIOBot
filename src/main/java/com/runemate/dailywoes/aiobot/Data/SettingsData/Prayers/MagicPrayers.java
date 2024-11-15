package com.runemate.dailywoes.aiobot.Data.SettingsData.Prayers;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum MagicPrayers {

    NONE,
    MYSTIC_LORE,
    MYSTIC_MIGHT,
    AUGURY
    ;
    public static MagicPrayers getFrom(String val) {
        for (MagicPrayers p : MagicPrayers.values()) {
            if (p.toString().equalsIgnoreCase(val))
                return p;
        }
        return NONE;
    }
}
