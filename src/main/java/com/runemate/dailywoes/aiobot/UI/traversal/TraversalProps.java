package com.runemate.dailywoes.aiobot.UI.traversal;

import com.runemate.pathfinder.data.JewelleryBox;
import com.runemate.pathfinder.data.PortalNexus;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleStringProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode
public class TraversalProps {
    SimpleBooleanProperty pohGlory = new SimpleBooleanProperty(false);
    SimpleBooleanProperty pohXerics = new SimpleBooleanProperty(false);
    SimpleBooleanProperty pohDigsite = new SimpleBooleanProperty(false);
    SimpleBooleanProperty pohFairyRing = new SimpleBooleanProperty(false);
    SimpleBooleanProperty pohSpiritTree = new SimpleBooleanProperty(false);
    SimpleStringProperty pohPortalNexus = new SimpleStringProperty(PortalNexus.Tier.NONE.toString());
    SimpleStringProperty pohJewelleryBox = new SimpleStringProperty(JewelleryBox.Tier.NONE.toString());

    SimpleBooleanProperty slayerRing = new SimpleBooleanProperty(false);

    SimpleBooleanProperty varrockMedium = new SimpleBooleanProperty(false);
    SimpleBooleanProperty desertHard = new SimpleBooleanProperty(false);
    SimpleBooleanProperty lumbridgeElite = new SimpleBooleanProperty(false);
    SimpleBooleanProperty karamjaElite = new SimpleBooleanProperty(false);
    SimpleBooleanProperty kourendElite = new SimpleBooleanProperty(false);
}
