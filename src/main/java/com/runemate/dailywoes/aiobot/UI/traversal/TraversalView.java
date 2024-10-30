package com.runemate.dailywoes.aiobot.UI.traversal;

import com.runemate.dailywoes.Bot;
import com.runemate.dailywoes.aiobot.Data.Prayers.MeleePrayers;
import com.runemate.dailywoes.aiobot.UI.SettingsView;
import com.runemate.dailywoes.aiobot.UI.TitledVBox;
import com.runemate.game.api.hybrid.Environment;
import com.runemate.pathfinder.data.JewelleryBox;
import com.runemate.pathfinder.data.PortalNexus;
import javafx.scene.Node;
import javafx.scene.layout.HBox;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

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
        boolean[] ts = bot.traversalSettings();
        getNodes().setPohFairyRingLabel(buildLabel("POH Fairy Ring", getBoxWidth() / cols, 35, ts[1], ts[1]));
        getNodes().setPohFairyRing(buildCheckBox(33, ts[1], ts[1]));
        getNodes().setPohSpiritTreeLabel(buildLabel("POH Spirit Tree", getBoxWidth() / cols, 35, ts[2], ts[2]));
        getNodes().setPohSpiritTree(buildCheckBox(33, ts[2], ts[2]));
        getNodes().setPohGloryLabel(buildLabel("POH Mounted Glory", getBoxWidth() / cols, 35, ts[10], ts[10]));
        getNodes().setPohGlory(buildCheckBox(33, ts[10], ts[10]));
        getNodes().setPohXericsLabel(buildLabel("POH Mounted Xeric's", getBoxWidth() / cols, 35, ts[11], ts[11]));
        getNodes().setPohXerics(buildCheckBox(33, ts[11], ts[11]));
        getNodes().setPohDigsiteLabel(buildLabel("POH Mounted Digsite", getBoxWidth() / cols, 35, ts[12], ts[12]));
        getNodes().setPohDigsite(buildCheckBox(33, ts[12], ts[12]));
        getNodes().setPohPortalNexusLabel(buildLabel("POH Portal Nexus", getBoxWidth() / (cols * 2), 35, ts[0], ts[0]));
        getNodes().setPohPortalNexus(buildComboBox(Arrays.stream(PortalNexus.Tier.values()).map(PortalNexus.Tier::toString).map(String::toUpperCase).toList(), getBoxWidth() / (cols * 2),  ts[0],  ts[0]));
        getNodes().setPohJewelleryBoxLabel(buildLabel("POH Jewellery Box", getBoxWidth() / (cols * 2), 35, ts[3], ts[3]));
        getNodes().setPohJewelleryBox(buildComboBox(Arrays.stream(JewelleryBox.Tier.values()).map(JewelleryBox.Tier::toString).map(String::toUpperCase).toList(), getBoxWidth() / (cols * 2),  ts[3],  ts[3]));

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

    @Override
    public void cacheAndAddRowBoxes() {
        boolean[] ts = bot.traversalSettings();

        List<TitledVBox> boxes = new ArrayList<>();

        if(ts[0] | ts[1] | ts[2] | ts[3] | ts[10] | ts[11] | ts[12]){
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

    @Override
    public void addPropBindings() {
        getNodes().getPohGlory().selectedProperty().bindBidirectional(getProps().getPohGlory());
        getNodes().getPohXerics().selectedProperty().bindBidirectional(getProps().getPohXerics());
        getNodes().getPohDigsite().selectedProperty().bindBidirectional(getProps().getPohDigsite());
        getNodes().getPohFairyRing().selectedProperty().bindBidirectional(getProps().getPohFairyRing());
        getNodes().getPohSpiritTree().selectedProperty().bindBidirectional(getProps().getPohSpiritTree());
        getNodes().getPohPortalNexus().valueProperty().bindBidirectional(getProps().getPohPortalNexus());
        getNodes().getPohJewelleryBox().valueProperty().bindBidirectional(getProps().getPohJewelleryBox());

        getNodes().getSlayerRing().selectedProperty().bindBidirectional(getProps().getSlayerRing());

        getNodes().getVarrockMedium().selectedProperty().bindBidirectional(getProps().getVarrockMedium());
        getNodes().getDesertHard().selectedProperty().bindBidirectional(getProps().getDesertHard());
        getNodes().getLumbridgeElite().selectedProperty().bindBidirectional(getProps().getLumbridgeElite());
        getNodes().getKaramjaElite().selectedProperty().bindBidirectional(getProps().getKaramjaElite());
        getNodes().getKourendElite().selectedProperty().bindBidirectional(getProps().getKourendElite());
    }

    private TitledVBox buildHouseBox() {

        List<Node> nodes = new ArrayList<>();
        if(getNodes().getPohFairyRing().isManaged()) nodes.add(buildHBoxWithChildrenAndToolTip(getBoxWidth() / cols, 35, getBoxWidth() / cols, "Do you want to use POH Fairy Ring teleports?", getNodes().getPohFairyRingLabel(), getNodes().getPohFairyRing()));
        if(getNodes().getPohSpiritTree().isManaged()) nodes.add(buildHBoxWithChildrenAndToolTip(getBoxWidth() / cols, 35, getBoxWidth() / cols, "Do you want to use POH Spirit Tree teleports?", getNodes().getPohSpiritTreeLabel(), getNodes().getPohSpiritTree()));
        if(getNodes().getPohGlory().isManaged()) nodes.add(buildHBoxWithChildrenAndToolTip(getBoxWidth() / cols, 35, getBoxWidth() / cols, "Do you want to use POH Mounted Glory teleports?", getNodes().getPohGloryLabel(), getNodes().getPohGlory()));
        if(getNodes().getPohXerics().isManaged()) nodes.add(buildHBoxWithChildrenAndToolTip(getBoxWidth() / cols, 35, getBoxWidth() / cols, "Do you want to use POH Mounted Xeric's Talisman teleports?", getNodes().getPohXericsLabel(), getNodes().getPohXerics()));
        if(getNodes().getPohDigsite().isManaged()) nodes.add(buildHBoxWithChildrenAndToolTip(getBoxWidth() / cols, 35, getBoxWidth() / cols, "Do you want to use POH Mounted Digsite Pendant teleports?", getNodes().getPohDigsiteLabel(), getNodes().getPohDigsite()));
        if(getNodes().getPohPortalNexus().isManaged()) nodes.add(buildHBoxWithChildrenAndToolTip(getBoxWidth() / (cols * 2), 35, getBoxWidth() / (cols * 2), "Do you want to use Portal Nexus teleports?", getNodes().getPohPortalNexusLabel(), getNodes().getPohPortalNexus()));
        if(getNodes().getPohJewelleryBox().isManaged()) nodes.add(buildHBoxWithChildrenAndToolTip(getBoxWidth() / (cols * 2), 35, getBoxWidth() / (cols * 2), "Do you want to use Ornate Jewellery Box teleports?", getNodes().getPohJewelleryBoxLabel(), getNodes().getPohJewelleryBox()));

        while(nodes.size() % cols != 0) nodes = padNodes(nodes, getBoxWidth() / (cols * 2), 35);

        HBox[] box = buildModularHBoxWithChildren(getBoxWidth(), 35, getBoxWidth(), cols, nodes);
        return buildRowBox("House Teleport Settings", getBoxWidth() / 2, 35 * ((int) Math.ceil((double) nodes.size() / cols)) + 10, getBoxWidth() / 2, box);
    }

    private TitledVBox buildItemBox() {
        List<Node> nodes = new ArrayList<>();

        if(getNodes().getSlayerRing().isManaged()) nodes.add(buildHBoxWithChildrenAndToolTip(getBoxWidth() / cols, 35, getBoxWidth() / cols, "Do you want to use Slayer Ring teleports?", getNodes().getSlayerRingLabel(), getNodes().getSlayerRing()));

        while(nodes.size() % cols != 0) nodes = padNodes(nodes, getBoxWidth() / (cols * 2), 35);

        HBox[] box = buildModularHBoxWithChildren(getBoxWidth(), 35, getBoxWidth(), cols, nodes);
        return buildRowBox("Item Teleport Settings", getBoxWidth() / 3, 35 * ((int) Math.ceil((double) nodes.size() / cols)) + 10, getBoxWidth() / 2, box);
    }

    private TitledVBox buildDiaryBox() {
        List<Node> nodes = new ArrayList<>();

        if(getNodes().getVarrockMedium().isManaged()) nodes.add(buildHBoxWithChildrenAndToolTip(getBoxWidth() / cols, 35, getBoxWidth() / cols, "Do you want to use Grand Exchange teleports?", getNodes().getVarrockMediumLabel(), getNodes().getVarrockMedium()));
        if(getNodes().getDesertHard().isManaged()) nodes.add(buildHBoxWithChildrenAndToolTip(getBoxWidth() / cols, 35, getBoxWidth() / cols, "Do you want to skip using ropes for Kalphite Queen?", getNodes().getDesertHardLabel(), getNodes().getDesertHard()));
        if(getNodes().getLumbridgeElite().isManaged()) nodes.add(buildHBoxWithChildrenAndToolTip(getBoxWidth() / cols, 35, getBoxWidth() / cols, "Do you want to skip using Dramen Staff for Fairy Rings?", getNodes().getLumbridgeEliteLabel(), getNodes().getLumbridgeElite()));
        if(getNodes().getKaramjaElite().isManaged()) nodes.add(buildHBoxWithChildrenAndToolTip(getBoxWidth() / cols, 35, getBoxWidth() / cols, "Do you want to use Karamja gloves 4 teleports?", getNodes().getKaramjaEliteLabel(), getNodes().getKaramjaElite()));
        if(getNodes().getKourendElite().isManaged()) nodes.add(buildHBoxWithChildrenAndToolTip(getBoxWidth() / cols, 35, getBoxWidth() / cols, "Do you want to use Rada's Blessing 4 teleports?", getNodes().getKourendEliteLabel(), getNodes().getKourendElite()));


        while(nodes.size() % cols != 0) nodes = padNodes(nodes, getBoxWidth() / (cols * 2), 35);

        HBox[] box = buildModularHBoxWithChildren(getBoxWidth(), 35, getBoxWidth(), cols, nodes);
        return buildRowBox("Diary Teleport Settings", getBoxWidth() / 3, 35 * ((int) Math.ceil((double) nodes.size() / cols)) + 10, getBoxWidth() / 2, box);
    }
}