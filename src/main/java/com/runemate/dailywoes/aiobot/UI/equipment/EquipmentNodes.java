package com.runemate.dailywoes.aiobot.UI.equipment;

import com.runemate.dailywoes.aiobot.UI.TitledVBox;
import lombok.Data;

@Data
public class EquipmentNodes {

    String[] gearSet = new String[]{
            "Melee",
            "Range",
            "Magic",

            "Kalphite",
            "Kalphite Queen P1",
            "Kalphite Queen P2",

            "Dragon",

            "Dagannoth Supreme",
            "Dagannoth Prime",
            "Dagannoth Rex",

            "Dusk",
            "Dawn",

            "Vorkath",
            "Kraken",
            "Cerberus",
            "Thermy",
            "Hydra",

            "Fight Caves",

            "Inferno",
            "Nibbler Freeze",
            "Inferno Defensive",

            "Tekton",
    };
    EquipmentBox[] equipment = new EquipmentBox[21];
    TitledVBox equipmentBox;
}