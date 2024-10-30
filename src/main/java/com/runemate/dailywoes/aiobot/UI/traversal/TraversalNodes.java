package com.runemate.dailywoes.aiobot.UI.traversal;

import com.runemate.dailywoes.aiobot.UI.TitledVBox;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import lombok.Data;

@Data
public class TraversalNodes {
    Label   pohPortalNexusLabel, pohFairyRingLabel, pohSpiritTreeLabel, pohJewelleryBoxLabel,
            pohGloryLabel, pohXericsLabel, pohDigsiteLabel,
            slayerRingLabel,
            varrockMediumLabel, desertHardLabel, lumbridgeEliteLabel, karamjaEliteLabel, kourendEliteLabel;
    CheckBox pohFairyRing, pohSpiritTree, pohGlory, pohXerics, pohDigsite,
            slayerRing,
            varrockMedium, desertHard, lumbridgeElite, karamjaElite, kourendElite;
    ComboBox<String> pohPortalNexus, pohJewelleryBox;
    TitledVBox houseBox, itemBox, diaryBox;
}
