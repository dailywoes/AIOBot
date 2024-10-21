package com.runemate.dailywoes.aiobot.UI.traversal;

import com.runemate.dailywoes.Bot;
import com.runemate.dailywoes.aiobot.UI.SettingsView;
import com.runemate.dailywoes.aiobot.UI.TitledVBox;
import com.runemate.game.api.hybrid.Environment;
import javafx.scene.Node;
import javafx.scene.layout.HBox;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
public abstract class TraversalView extends SettingsView {
    final TraversalNodes nodes;
    final TraversalProps props;
    final Bot bot;
    @Setter
    String profileName = "default";
    
    final int cols = 1;

    public TraversalView() {
        bot = (Bot) Environment.getBot();
        nodes = new TraversalNodes();
        props = new TraversalProps();
        buildPage();
    }

    @Override
    public void initNodes() {
        if(bot instanceof Bot) {
            boolean[] ts = ((Bot) bot).traversalSettings();
            getNodes().setPohPortalNexusLabel(buildLabel("Use POH Portal Nexus", getBoxWidth() / cols, 35, ts[0], ts[0]));
            getNodes().setPohPortalNexus(buildCheckBox(33, ts[0], ts[0]));
            getNodes().setPohFairyRingLabel(buildLabel("Use POH Fairy Ring", getBoxWidth() / cols, 35, ts[1], ts[1]));
            getNodes().setPohFairyRing(buildCheckBox(33, ts[1], ts[1]));
            getNodes().setPohSpiritTreeLabel(buildLabel("Use POH Spirit Tree", getBoxWidth() / cols, 35, ts[2], ts[2]));
            getNodes().setPohSpiritTree(buildCheckBox(33, ts[2], ts[2]));
            getNodes().setPohJewelleryBoxLabel(buildLabel("Use POH Jewellery Box", getBoxWidth() / cols, 35, ts[3], ts[3]));
            getNodes().setPohJewelleryBox(buildCheckBox(33, ts[3], ts[3]));

            getNodes().setSlayerRingLabel(buildLabel("Use Slayer Ring", getBoxWidth() / cols, 35, ts[4], ts[4]));
            getNodes().setSlayerRing(buildCheckBox(33, ts[4], ts[4]));

            getNodes().setVarrockMediumLabel(buildLabel("Grand Exchange Tele (Varrock Medium)", getBoxWidth() / cols, 35, ts[5], ts[5]));
            getNodes().setVarrockMedium(buildCheckBox(33, ts[5], ts[5]));
            getNodes().setDesertHardLabel(buildLabel("No KQ Ropes (Desert Hard)", getBoxWidth() / cols, 35, ts[6], ts[6]));
            getNodes().setDesertHard(buildCheckBox(33, ts[6], ts[6]));
            getNodes().setLumbridgeEliteLabel(buildLabel("No Dramen Staff (Lumbridge Elite)", getBoxWidth() / cols, 35, ts[7], ts[7]));
            getNodes().setLumbridgeElite(buildCheckBox(33, ts[7], ts[7]));
            getNodes().setKaramjaEliteLabel(buildLabel("Karamja Gloves 4 (Karamja Elite)", getBoxWidth() / cols, 35, ts[8], ts[8]));
            getNodes().setKaramjaElite(buildCheckBox(33, ts[8], ts[8]));
            getNodes().setKourendEliteLabel(buildLabel("Rada's Blessing 4 (Kourend Elite)", getBoxWidth() / cols, 35, ts[9], ts[9]));
            getNodes().setKourendElite(buildCheckBox(33, ts[9], ts[9]));
        }
    }

    @Override
    public void cacheAndAddRowBoxes() {
        if(bot instanceof Bot) {
            boolean[] ts = ((Bot) bot).traversalSettings();

            List<TitledVBox> boxes = new ArrayList<>();

            if(ts[0] | ts[1] | ts[2] | ts[3]){
                getNodes().setHouseBox(buildHouseBox());
                boxes.add(getNodes().getHouseBox());
            }
            if(ts[4]){
                getNodes().setItemBox(buildItemBox());
                boxes.add(getNodes().getItemBox());
            }
            if(ts[5] | ts[6] | ts[7] | ts[8] | ts[9]){
                getNodes().setDiaryBox(buildDiaryBox());
                boxes.add(getNodes().getDiaryBox());
            }

            getChildren().addAll(boxes);
        }
    }

    @Override
    public void addPropBindings() {
        getNodes().getPohPortalNexus().selectedProperty().bindBidirectional(getProps().getPohPortalNexus());
        getNodes().getPohFairyRing().selectedProperty().bindBidirectional(getProps().getPohFairyRing());
        getNodes().getPohSpiritTree().selectedProperty().bindBidirectional(getProps().getPohSpiritTree());
        getNodes().getPohJewelleryBox().selectedProperty().bindBidirectional(getProps().getPohJewelleryBox());

        getNodes().getSlayerRing().selectedProperty().bindBidirectional(getProps().getSlayerRing());

        getNodes().getVarrockMedium().selectedProperty().bindBidirectional(getProps().getVarrockMedium());
        getNodes().getDesertHard().selectedProperty().bindBidirectional(getProps().getDesertHard());
        getNodes().getLumbridgeElite().selectedProperty().bindBidirectional(getProps().getLumbridgeElite());
        getNodes().getKaramjaElite().selectedProperty().bindBidirectional(getProps().getKaramjaElite());
        getNodes().getKourendElite().selectedProperty().bindBidirectional(getProps().getKourendElite());
    }

    private TitledVBox buildHouseBox() {

        List<Node> nodes = new ArrayList<>();

        if(getNodes().getPohPortalNexus().isManaged()) nodes.add(buildHBoxWithChildrenAndToolTip(getBoxWidth() / cols, 35, getBoxWidth() / cols, "Do you want to use Portal Nexus teleports?", getNodes().getPohPortalNexusLabel(), getNodes().getPohPortalNexus()));
        if(getNodes().getPohFairyRing().isManaged()) nodes.add(buildHBoxWithChildrenAndToolTip(getBoxWidth() / cols, 35, getBoxWidth() / cols, "Do you want to use POH Fairy Ring teleports?", getNodes().getPohFairyRingLabel(), getNodes().getPohFairyRing()));
        if(getNodes().getPohSpiritTree().isManaged()) nodes.add(buildHBoxWithChildrenAndToolTip(getBoxWidth() / cols, 35, getBoxWidth() / cols, "Do you want to use POH Spirit Tree teleports?", getNodes().getPohSpiritTreeLabel(), getNodes().getPohSpiritTree()));
        if(getNodes().getPohJewelleryBox().isManaged()) nodes.add(buildHBoxWithChildrenAndToolTip(getBoxWidth() / cols, 35, getBoxWidth() / cols, "Do you want to use Ornate Jewellery Box teleports?", getNodes().getPohJewelleryBoxLabel(), getNodes().getPohJewelleryBox()));

        while(nodes.size() % cols != 0) nodes = padNodes(nodes, getBoxWidth() / cols, 35);

        HBox[] box = buildModularHBoxWithChildren(getBoxWidth(), 35, getBoxWidth(), cols, nodes);
        return buildRowBox("House Teleport Settings", getBoxWidth() / 3, 35 * ((int) Math.ceil((double) nodes.size() / cols)) + 10, getBoxWidth() / 3, box);
    }

    private TitledVBox buildItemBox() {
        List<Node> nodes = new ArrayList<>();

        if(getNodes().getSlayerRing().isManaged()) nodes.add(buildHBoxWithChildrenAndToolTip(getBoxWidth() / cols, 35, getBoxWidth() / cols, "Do you want to use Slayer Ring teleports?", getNodes().getSlayerRingLabel(), getNodes().getSlayerRing()));

        while(nodes.size() % cols != 0) nodes = padNodes(nodes, getBoxWidth() / cols, 35);

        HBox[] box = buildModularHBoxWithChildren(getBoxWidth(), 35, getBoxWidth(), cols, nodes);
        return buildRowBox("Item Teleport Settings", getBoxWidth() / 3, 35 * ((int) Math.ceil((double) nodes.size() / cols)) + 10, getBoxWidth() / 3, box);
    }

    private TitledVBox buildDiaryBox() {
        List<Node> nodes = new ArrayList<>();

        if(getNodes().getVarrockMedium().isManaged()) nodes.add(buildHBoxWithChildrenAndToolTip(getBoxWidth() / cols, 35, getBoxWidth() / cols, "Do you want to use Grand Exchange teleports?", getNodes().getVarrockMediumLabel(), getNodes().getVarrockMedium()));
        if(getNodes().getDesertHard().isManaged()) nodes.add(buildHBoxWithChildrenAndToolTip(getBoxWidth() / cols, 35, getBoxWidth() / cols, "Do you want to skip using ropes for Kalphite Queen?", getNodes().getDesertHardLabel(), getNodes().getDesertHard()));
        if(getNodes().getLumbridgeElite().isManaged()) nodes.add(buildHBoxWithChildrenAndToolTip(getBoxWidth() / cols, 35, getBoxWidth() / cols, "Do you want to skip using Dramen Staff for Fairy Rings?", getNodes().getLumbridgeEliteLabel(), getNodes().getLumbridgeElite()));
        if(getNodes().getKaramjaElite().isManaged()) nodes.add(buildHBoxWithChildrenAndToolTip(getBoxWidth() / cols, 35, getBoxWidth() / cols, "Do you want to use Karamja gloves 4 teleports?", getNodes().getKaramjaEliteLabel(), getNodes().getKaramjaElite()));
        if(getNodes().getKourendElite().isManaged()) nodes.add(buildHBoxWithChildrenAndToolTip(getBoxWidth() / cols, 35, getBoxWidth() / cols, "Do you want to use Rada's Blessing 4 teleports?", getNodes().getKourendEliteLabel(), getNodes().getKourendElite()));


        while(nodes.size() % cols != 0) nodes = padNodes(nodes, getBoxWidth() / cols, 35);

        HBox[] box = buildModularHBoxWithChildren(getBoxWidth(), 35, getBoxWidth(), cols, nodes);
        return buildRowBox("Diary Teleport Settings", getBoxWidth() / 3, 35 * ((int) Math.ceil((double) nodes.size() / cols)) + 10, getBoxWidth() / 3, box);
    }
}