package com.runemate.dailywoes.aiobot.UI.general;

import com.runemate.dailywoes.aiobot.UI.TitledVBox;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import lombok.Data;

@Data
public class GeneralNodes {
    Label   bankLabel, usingHouseFillerLabel, usingHouseLabel, bankTeleportLabel, houseTeleportLabel, usingTeleportTabsLabel, usingTeleportTabsFillerLabel,
            slayerMasterLabel, slayerHelmetLabel,
            thrallsLabel, flickingLabel, emptyPotionsLabel, useLootBrewsLabel, runePouchLabel, dragonStyleLabel,
            meleeBoostLabel, rangeBoostLabel, magicBoostLabel;
    ComboBox<String> bank, bankTeleport, houseTeleport,
            slayerMaster, slayerHelmet,
            runePouch, dragonStyle,
            meleeBoost, rangeBoost, magicBoost;
    CheckBox usingHouse, thralls, flicking, emptyPotions, useLootBrews, usingTeleportTabs;
    TitledVBox generalBox, boostBox, miscBox, slayerBox;
}
