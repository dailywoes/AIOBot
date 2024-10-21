package com.runemate.dailywoes.aiobot.UI.traversal;

import javafx.beans.property.SimpleBooleanProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode
public class TraversalProps {
    SimpleBooleanProperty pohPortalNexus = new SimpleBooleanProperty(false);
    SimpleBooleanProperty pohFairyRing = new SimpleBooleanProperty(false);
    SimpleBooleanProperty pohSpiritTree = new SimpleBooleanProperty(false);
    SimpleBooleanProperty pohJewelleryBox = new SimpleBooleanProperty(false);

    SimpleBooleanProperty slayerRing = new SimpleBooleanProperty(false);

    SimpleBooleanProperty varrockMedium = new SimpleBooleanProperty(false);
    SimpleBooleanProperty desertHard = new SimpleBooleanProperty(false);
    SimpleBooleanProperty lumbridgeElite = new SimpleBooleanProperty(false);
    SimpleBooleanProperty karamjaElite = new SimpleBooleanProperty(false);
    SimpleBooleanProperty kourendElite = new SimpleBooleanProperty(false);

    public void assignLoaded(TraversalData p) {
        getPohPortalNexus().setValue(p.isPohPortalNexus());
        getPohFairyRing().setValue(p.isPohFairyRing());
        getPohSpiritTree().setValue(p.isPohSpiritTree());
        getPohJewelleryBox().setValue(p.isPohJewelleryBox());

        getSlayerRing().setValue(p.isSlayerRing());

        getVarrockMedium().setValue(p.isVarrockMedium());
        getDesertHard().setValue(p.isDesertHard());
        getLumbridgeElite().setValue(p.isLumbridgeElite());
        getKaramjaElite().setValue(p.isKaramjaElite());
        getKourendElite().setValue(p.isKourendElite());
    }
}
