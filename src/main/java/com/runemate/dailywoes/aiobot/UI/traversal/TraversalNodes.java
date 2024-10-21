package com.runemate.dailywoes.aiobot.UI.traversal;

import com.runemate.dailywoes.aiobot.UI.TitledVBox;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import lombok.Data;

@Data
public class TraversalNodes {
    Label   pohPortalNexusLabel, pohFairyRingLabel, pohSpiritTreeLabel, pohJewelleryBoxLabel,
            slayerRingLabel,
            varrockMediumLabel, desertHardLabel, lumbridgeEliteLabel, karamjaEliteLabel, kourendEliteLabel;
    CheckBox pohPortalNexus, pohFairyRing, pohSpiritTree, pohJewelleryBox,
            slayerRing,
            varrockMedium, desertHard, lumbridgeElite, karamjaElite, kourendElite;
    TitledVBox houseBox, itemBox, diaryBox;
}
