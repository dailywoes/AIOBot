package com.runemate.dailywoes.aiobot.UI.general;

import com.runemate.dailywoes.aiobot.Data.SettingsData.BankTeleport.BankTeleport;
import com.runemate.dailywoes.aiobot.Data.Banks;
import com.runemate.dailywoes.aiobot.Data.SettingsData.DragonStyle.DragonStyle;
import com.runemate.dailywoes.aiobot.Data.SettingsData.HouseTeleport.HouseTeleport;
import com.runemate.dailywoes.aiobot.Data.SettingsData.Prayers.MagicPrayers;
import com.runemate.dailywoes.aiobot.Data.SettingsData.Prayers.MeleePrayers;
import com.runemate.dailywoes.aiobot.Data.SettingsData.Prayers.RangePrayers;
import com.runemate.dailywoes.aiobot.Data.SettingsData.RunePouch.RunePouch;
import com.runemate.dailywoes.aiobot.Data.SettingsData.SlayerHelmet.SlayerHelmet;
import com.runemate.dailywoes.aiobot.Data.SettingsData.SlayerMaster.SlayerMaster;
import com.runemate.dailywoes.Bot;
import com.runemate.dailywoes.aiobot.UI.SettingsView;
import com.runemate.dailywoes.aiobot.UI.TitledVBox;
import com.runemate.game.api.hybrid.Environment;
import javafx.geometry.Insets;
import javafx.scene.Node;
import javafx.scene.layout.HBox;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.log4j.Log4j2;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Log4j2
@Getter
public abstract class GeneralView extends SettingsView {
    final GeneralNodes nodes;
    final GeneralProps props;
    final Bot bot;

    final int cols = 3;

    public GeneralView() {
        bot = (Bot) Environment.getBot();
        nodes = new GeneralNodes();
        props = new GeneralProps();
        buildPage();
    }

    @Override
    public void initNodes() {
        boolean[] gs = bot.generalSettings();
        getNodes().setUsingHouseFillerLabel(buildLabel("Using House", getBoxWidth() / 3, 25, gs[1], false));
        getNodes().setUsingHouseLabel(buildLabel("Using House", getBoxWidth() / 3, 25, gs[1], gs[1]));
        getNodes().setUsingHouse(buildCheckBox(33, gs[1], gs[1]));
        getNodes().setBankLabel(buildLabel("Bank", getBoxWidth() / 3,  25, gs[0], gs[0]));
        getNodes().setBank(buildComboBox(Arrays.stream(Banks.values()).map(Banks::toString).toList(), getBoxWidth() / 3,  gs[0], gs[0]));
        getNodes().setBankTeleportLabel(buildLabel("Bank Teleport", getBoxWidth() / 3, 25, gs[2], gs[2]));
        getNodes().setBankTeleport(buildComboBox(Arrays.stream(BankTeleport.values()).map(BankTeleport::toString).toList(), getBoxWidth() / 3,  gs[2], gs[2]));
        getNodes().setHouseTeleportLabel(buildLabel("House Teleport", getBoxWidth() / 3, 25, gs[3], gs[3]));
        getNodes().setHouseTeleport(buildComboBox(Arrays.stream(HouseTeleport.values()).map(HouseTeleport::toString).toList(), getBoxWidth() / 3,  gs[3], gs[3]));
        getNodes().setUsingTeleportTabsFillerLabel(buildLabel("Use teletabs", getBoxWidth() / 3, 25, gs[1], false));
        getNodes().setUsingTeleportTabsLabel(buildLabel("Use teletabs", getBoxWidth() / 3, 25, gs[13], gs[13]));
        getNodes().setUsingTeleportTabs(buildCheckBox(33, gs[13], gs[13]));
        getNodes().setRunePouchLabel(buildLabel("Use Rune Pouch", getBoxWidth() / 3, 25, gs[11], gs[11]));
        getNodes().setRunePouch(buildComboBox(Arrays.stream(RunePouch.values()).map(RunePouch::toString).toList(), getBoxWidth() / 3,  gs[11],  gs[11]));

        getNodes().setMeleeBoostLabel(buildLabel("Melee Boost Prayer", getBoxWidth() / 3, 25, gs[4], gs[4]));
        getNodes().setMeleeBoost(buildComboBox(Arrays.stream(MeleePrayers.values()).map(MeleePrayers::toString).toList(), getBoxWidth() / 3,  gs[4],  gs[4]));
        getNodes().setRangeBoostLabel(buildLabel("Range Boost Prayer", getBoxWidth() / 3, 25, gs[5], gs[5]));
        getNodes().setRangeBoost(buildComboBox(Arrays.stream(RangePrayers.values()).map(RangePrayers::toString).toList(), getBoxWidth() / 3,  gs[5],  gs[5]));
        getNodes().setMagicBoostLabel(buildLabel("Magic Boost Prayer", getBoxWidth() / 3, 25, gs[6], gs[6]));
        getNodes().setMagicBoost(buildComboBox(Arrays.stream(MagicPrayers.values()).map(MagicPrayers::toString).toList(), getBoxWidth() / 3,  gs[6],  gs[6]));

        getNodes().setFlickingLabel(buildLabel("Use 1T Flicking", getBoxWidth() / 3, 35, gs[7], gs[7]));
        getNodes().setFlicking(buildCheckBox(33, gs[7], gs[7]));
        getNodes().setThrallsLabel(buildLabel("Use Thralls", getBoxWidth() / 3, 35, gs[8], gs[8]));
        getNodes().setThralls(buildCheckBox(33, gs[8], gs[8]));
        getNodes().setEmptyPotionsLabel(buildLabel("Bank out of Potions", getBoxWidth() / 3, 35, gs[14], gs[14]));
        getNodes().setEmptyPotions(buildCheckBox(33, gs[14], gs[14]));
        getNodes().setUseLootBrewsLabel(buildLabel("Use Brews We Loot", getBoxWidth() / 3, 35, gs[14], gs[14]));
        getNodes().setUseLootBrews(buildCheckBox(33, gs[15], gs[15]));

        getNodes().setSlayerMasterLabel(buildLabel("Slayer Master", getBoxWidth() / 3, 25, gs[9],  gs[9]));
        getNodes().setSlayerMaster(buildComboBox(Arrays.stream(SlayerMaster.values()).map(SlayerMaster::toString).toList(), getBoxWidth() / 3, gs[9],  gs[9]));
        getNodes().setSlayerHelmetLabel(buildLabel("Slayer Helmet", getBoxWidth() / 3, 25, gs[10],  gs[10]));
        getNodes().setSlayerHelmet(buildComboBox(Arrays.stream(SlayerHelmet.values()).map(SlayerHelmet::toString).toList(), getBoxWidth() / 3, gs[10],  gs[10]));
        getNodes().setDragonStyleLabel(buildLabel("Dragon Style", getBoxWidth() / 3, 25, gs[12], gs[12]));
        getNodes().setDragonStyle(buildComboBox(Arrays.stream(DragonStyle.values()).map(DragonStyle::toString).toList(), getBoxWidth() / 3,  gs[12],  gs[12]));
    }

    @Override
    public void cacheAndAddRowBoxes() {
        boolean[] gs = bot.generalSettings();
        List<TitledVBox> boxes = new ArrayList<>();

        if(!bot.getMetadata().getVariantName().contains("Prayer Helper")){
            if(gs[0] | gs[1] | gs[2] | gs[3] | gs[11]){
                getNodes().setGeneralBox(buildGeneralRowBox());
                boxes.add(getNodes().getGeneralBox());
            }
        }
        if(gs[4] | gs[5] | gs[6]){
            getNodes().setBoostBox(buildBoostRowBox());
            boxes.add(getNodes().getBoostBox());
        }
        if(gs[9] | gs[10] | gs[12]){
            getNodes().setSlayerBox(buildSlayerRowBox());
            boxes.add(getNodes().getSlayerBox());
        }
        if(gs[7] | gs[8]){
            getNodes().setMiscBox(buildMiscRowBox());
            boxes.add(getNodes().getMiscBox());
        }

        getChildren().addAll(boxes);
    }

    @Override
    public void addPropBindings() {
        getNodes().getBank().valueProperty().bindBidirectional(getProps().getBank());
        getNodes().getUsingHouse().selectedProperty().bindBidirectional(getProps().getUsingHouse());
        getNodes().getBankTeleport().valueProperty().bindBidirectional(getProps().getBankTeleport());
        getNodes().getHouseTeleport().valueProperty().bindBidirectional(getProps().getHouseTeleport());
        getNodes().getUsingTeleportTabs().selectedProperty().bindBidirectional(getProps().getUsingTeleportTabs());
        getNodes().getFlicking().selectedProperty().bindBidirectional(getProps().getFlicking());
        getNodes().getEmptyPotions().selectedProperty().bindBidirectional(getProps().getEmptyPotions());
        getNodes().getUseLootBrews().selectedProperty().bindBidirectional(getProps().getUseLootBrews());

        getNodes().getRunePouch().valueProperty().bindBidirectional(getProps().getRunePouch());
        getNodes().getThralls().selectedProperty().bindBidirectional(getProps().getThralls());

        getNodes().getSlayerMaster().valueProperty().bindBidirectional(getProps().getSlayerMaster());
        getNodes().getSlayerHelmet().valueProperty().bindBidirectional(getProps().getSlayerHelmet());
        getNodes().getDragonStyle().valueProperty().bindBidirectional(getProps().getDragonStyle());

        getNodes().getMeleeBoost().valueProperty().bindBidirectional(getProps().getMeleeBoost());
        getNodes().getRangeBoost().valueProperty().bindBidirectional(getProps().getRangeBoost());
        getNodes().getMagicBoost().valueProperty().bindBidirectional(getProps().getMagicBoost());
    }

    private TitledVBox buildGeneralRowBox() {
        int cols = 3;
        int teleportCase;

        List<Node> nodes = new ArrayList<>();

        if(getNodes().getUsingHouseFillerLabel().isManaged()) nodes.add(buildHBoxWithChildren(getBoxWidth() / cols, 35, getBoxWidth() / cols, getNodes().getUsingHouseFillerLabel()));
        if(getNodes().getBankLabel().isManaged()) nodes.add(buildHBoxWithChildren(getBoxWidth() / cols, 35, getBoxWidth() / cols, getNodes().getBankLabel()));
        if(getNodes().getBankTeleportLabel().isManaged()) nodes.add(buildHBoxWithChildren(getBoxWidth() / cols, 35, getBoxWidth() / cols, getNodes().getBankTeleportLabel()));
        if(getNodes().getHouseTeleportLabel().isManaged()) nodes.add(buildHBoxWithChildren(getBoxWidth() / cols, 35, getBoxWidth() / cols, getNodes().getHouseTeleportLabel()));
        if(getNodes().getUsingTeleportTabsLabel().isManaged()) nodes.add(buildHBoxWithChildren(getBoxWidth() / cols, 35, getBoxWidth() / cols, getNodes().getUsingTeleportTabsFillerLabel()));
        if(getNodes().getRunePouch().isManaged()) nodes.add(buildHBoxWithChildren(getBoxWidth() / cols, 35, getBoxWidth() / cols, getNodes().getRunePouchLabel()));

        teleportCase = getNodes().getHouseTeleportLabel().isManaged() ? 1 : 0;
        while((nodes.size() - teleportCase) % cols != 0) nodes = padNodes(nodes, getBoxWidth() / cols, 35);

        HBox[] labelBox = buildModularHBoxWithChildren(getBoxWidth(), 35, getBoxWidth(), cols + 1, nodes);

        for(HBox h : labelBox){
            h.setPadding(new Insets(5, 10, -5, 10));
        }

        nodes = new ArrayList<>();

        if(getNodes().getUsingHouse().isManaged()) nodes.add(buildHBoxWithChildrenAndToolTip(getBoxWidth() / cols, 35, getBoxWidth() / cols, "Using house requires portal nexus.", getNodes().getUsingHouseLabel(), getNodes().getUsingHouse()));
        if(getNodes().getBank().isManaged()) nodes.add(buildHBoxWithChildrenAndToolTip(getBoxWidth() / cols, 35, getBoxWidth() / cols, "What bank do you want to bank at.", getNodes().getBank()));
        if(getNodes().getBankTeleport().isManaged()) nodes.add(buildHBoxWithChildrenAndToolTip(getBoxWidth() / cols, 35, getBoxWidth() / cols, "If you're seeing this, we do not go to POH when banking.", getNodes().getBankTeleport()));
        if(getNodes().getHouseTeleport().isManaged()) nodes.add(buildHBoxWithChildrenAndToolTip(getBoxWidth() / cols, 35, getBoxWidth() / cols, "If you're seeing this, we go to POH when banking.", getNodes().getHouseTeleport()));
        if(getNodes().getUsingTeleportTabs().isManaged()) nodes.add(buildHBoxWithChildrenAndToolTip(getBoxWidth() / cols, 35, getBoxWidth() / cols, "Using teleport tabs requires teleport tabs in bank.", getNodes().getUsingTeleportTabsLabel(), getNodes().getUsingTeleportTabs()));
        if(getNodes().getRunePouch().isManaged()) nodes.add(buildHBoxWithChildrenAndToolTip(getBoxWidth() / cols, 35, getBoxWidth() / cols, "Rune pouch will NOT store teleport runes only combat / utility runes.", getNodes().getRunePouch()));

        teleportCase = getNodes().getHouseTeleport().isManaged() ? 1 : 0;
        while((nodes.size() - teleportCase) % cols != 0) nodes = padNodes(nodes, getBoxWidth() / cols, 35);

        HBox[] typeBox = buildModularHBoxWithChildren(getBoxWidth(), 35, getBoxWidth(), cols + 1, nodes);

        List<Node> boxes = new ArrayList<>();

        teleportCase = getNodes().getHouseTeleport().isManaged() ? 1 : 0;
        for(int x = 0; x < (int) Math.ceil((double) (nodes.size() - teleportCase) / cols); x++){
            boxes.add(labelBox[x]);
            boxes.add(typeBox[x]);
        }

        Node[] boxNodes = new Node[boxes.size()];

        for(int x = 0; x < boxNodes.length; x++){
            boxNodes[x] = boxes.get(x);
        }

        return buildRowBox("General Settings", getBoxWidth(), 20 * ((int) Math.ceil((double) nodes.size() / cols) + 2), getBoxWidth(), boxNodes);
    }


    private TitledVBox buildBoostRowBox() {
        List<Node> labelNodes = new ArrayList<>();
        if(getNodes().getMeleeBoost().isManaged()) labelNodes.add(buildHBoxWithChildren(getBoxWidth() / cols, 35, getBoxWidth() / cols, getNodes().getMeleeBoostLabel()));
        if(getNodes().getRangeBoost().isManaged()) labelNodes.add(buildHBoxWithChildren(getBoxWidth() / cols, 35, getBoxWidth() / cols, getNodes().getRangeBoostLabel()));
        if(getNodes().getMagicBoost().isManaged()) labelNodes.add(buildHBoxWithChildren(getBoxWidth() / cols, 35, getBoxWidth() / cols, getNodes().getMagicBoostLabel()));

        List<Node> typeNodes = new ArrayList<>();
        if(getNodes().getMeleeBoost().isManaged()) typeNodes.add(buildHBoxWithChildrenAndToolTip(getBoxWidth() / cols, 35, getBoxWidth() / cols, "Melee stat boosting prayer", getNodes().getMeleeBoost()));
        if(getNodes().getRangeBoost().isManaged()) typeNodes.add(buildHBoxWithChildrenAndToolTip(getBoxWidth() / cols, 35, getBoxWidth() / cols, "Range stat boosting prayer", getNodes().getRangeBoost()));
        if(getNodes().getMagicBoost().isManaged()) typeNodes.add(buildHBoxWithChildrenAndToolTip(getBoxWidth() / cols, 35, getBoxWidth() / cols, "Magic stat boosting prayer", getNodes().getMagicBoost()));

        return buildGenericRowBox("Prayer Boost Settings", 3, labelNodes, typeNodes);
    }

    private TitledVBox buildSlayerRowBox() {
        List<Node> labelNodes = new ArrayList<>();
        if(getNodes().getSlayerMaster().isManaged()) labelNodes.add(buildHBoxWithChildren(getBoxWidth() / cols, 35, getBoxWidth() / cols, getNodes().getSlayerMasterLabel()));
        if(getNodes().getSlayerHelmet().isManaged()) labelNodes.add(buildHBoxWithChildren(getBoxWidth() / cols, 35, getBoxWidth() / cols, getNodes().getSlayerHelmetLabel()));
        if(getNodes().getDragonStyle().isManaged()) labelNodes.add(buildHBoxWithChildren(getBoxWidth() / cols, 35, getBoxWidth() / cols, getNodes().getDragonStyleLabel()));

        List<Node> typeNodes = new ArrayList<>();
        if(getNodes().getSlayerMaster().isManaged()) typeNodes.add(buildHBoxWithChildren(getBoxWidth() / cols, 35, getBoxWidth() / cols, getNodes().getSlayerMaster()));
        if(getNodes().getSlayerHelmet().isManaged()) typeNodes.add(buildHBoxWithChildren(getBoxWidth() / cols, 35, getBoxWidth() / cols, getNodes().getSlayerHelmet()));
        if(getNodes().getDragonStyle().isManaged()) typeNodes.add(buildHBoxWithChildren(getBoxWidth() / cols, 35, getBoxWidth() / cols, getNodes().getDragonStyle()));

        return buildGenericRowBox("Slayer Settings", 3, labelNodes, typeNodes);
    }

    private TitledVBox buildMiscRowBox() {
        int cols = 1;

        List<Node> nodes = new ArrayList<>();

        if(getNodes().getFlicking().isManaged()) nodes.add(buildHBoxWithChildrenAndToolTip(getBoxWidth() / cols, 35, getBoxWidth() / cols, "Do you want to flick prayers?", getNodes().getFlickingLabel(), getNodes().getFlicking()));
        if(getNodes().getThralls().isManaged()) nodes.add(buildHBoxWithChildrenAndToolTip(getBoxWidth() / cols, 35, getBoxWidth() / cols, "Do you want to use thralls?", getNodes().getThrallsLabel(), getNodes().getThralls()));
        if(getNodes().getEmptyPotions().isManaged()) nodes.add(buildHBoxWithChildrenAndToolTip(getBoxWidth() / cols, 35, getBoxWidth() / cols, "Do you want to bank when out of boost potions?\n(will bank when out of food regardless)", getNodes().getEmptyPotionsLabel(), getNodes().getEmptyPotions()));
        if(getNodes().getUseLootBrews().isManaged()) nodes.add(buildHBoxWithChildrenAndToolTip(getBoxWidth() / cols, 35, getBoxWidth() / cols, "Do you want to use Sara Brews we loot?\n(if food is brews, ignore this)", getNodes().getUseLootBrewsLabel(), getNodes().getUseLootBrews()));

        while(nodes.size() % cols != 0) nodes = padNodes(nodes, getBoxWidth() / cols, 35);

        HBox[] box = buildModularHBoxWithChildren(getBoxWidth() / 3, 35, getBoxWidth() / 3, cols, nodes);
        return buildRowBox("Misc. Settings", getBoxWidth(), 35 * ((int) Math.ceil((double) nodes.size() / cols)) + 10, getBoxWidth(), box);
    }
}
