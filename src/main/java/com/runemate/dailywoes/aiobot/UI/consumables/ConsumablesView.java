package com.runemate.dailywoes.aiobot.UI.consumables;

import com.runemate.dailywoes.aiobot.Data.Food.Food;
import com.runemate.dailywoes.aiobot.Data.Potions.*;
import com.runemate.dailywoes.Bot;
import com.runemate.dailywoes.aiobot.UI.SettingsView;
import com.runemate.dailywoes.aiobot.UI.TitledVBox;
import com.runemate.game.api.hybrid.Environment;
import javafx.scene.Node;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.log4j.Log4j2;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Log4j2
@Getter
public abstract class ConsumablesView extends SettingsView {
    final ConsumablesNodes nodes;
    final ConsumablesProps props;
    final Bot bot;
    @Setter
    String profileName = "default";

    final int cols = 3;

    public ConsumablesView() {
        bot = (Bot) Environment.getBot();
        nodes = new ConsumablesNodes();
        props = new ConsumablesProps();
        buildPage();
    }

    @Override
    public void initNodes() {
        if(bot instanceof Bot) {
            boolean[] cs = ((Bot) bot).consumableSettings();
            getNodes().setFoodLabel(buildLabel("Food", getBoxWidth() / 3, 25, cs[0], cs[0]));
            getNodes().setFood(buildComboBox(Arrays.stream(Food.values()).map(Food::toString).toList(), getBoxWidth() / 3, cs[0], cs[0]));
            getNodes().setFoodQty(buildSpinner(0, 20, 0, 60, 35));
            getNodes().setBossFoodLabel(buildLabel("Boss Food", getBoxWidth() / 3, 25, cs[1], cs[1]));
            getNodes().setBossFood(buildComboBox(Arrays.stream(Food.values()).map(Food::toString).toList(), getBoxWidth() / 3, cs[1], cs[1]));
            getNodes().setBossFoodQty(buildSpinner(0, 20, 0, 60, 35));
            getNodes().setRaidFoodLabel(buildLabel("Raid Food", getBoxWidth() / 3, 25, cs[2], cs[2]));
            getNodes().setRaidFood(buildComboBox(Arrays.stream(Food.values()).map(Food::toString).toList(), getBoxWidth() / 3, cs[2], cs[2]));
            getNodes().setRaidFoodQty(buildSpinner(0, 20, 0, 60, 35));

            boolean foodEscapeToggle = cs[0] || cs[1] || cs[2];
            getNodes().setFoodEscapeLabel(buildLabel("Bank when less than X Food remaining.", getBoxWidth() / 3, 25, foodEscapeToggle, foodEscapeToggle));
            getNodes().setFoodEscapeQty(buildSpinner(0, 20, 0, 60, 35));

            getNodes().setMeleeLabel(buildLabel("Melee Potion", getBoxWidth() / 3, 25, cs[3], cs[3]));
            getNodes().setMeleePotion(buildComboBox(Arrays.stream(MeleePotions.values()).map(MeleePotions::toString).toList(), getBoxWidth() / 3, cs[3], cs[3]));
            getNodes().setMeleeQty(buildSpinner(0, 20, 0, 60, 35));
            getNodes().setRangeLabel(buildLabel("Range Potion", getBoxWidth() / 3, 25, cs[4], cs[4]));
            getNodes().setRangePotion(buildComboBox(Arrays.stream(RangePotions.values()).map(RangePotions::toString).toList(), getBoxWidth() / 3, cs[4], cs[4]));
            getNodes().setRangeQty(buildSpinner(0, 20, 0, 60, 35));
            getNodes().setMagicLabel(buildLabel("Magic Potion", getBoxWidth() / 3, 25, cs[5], cs[5]));
            getNodes().setMagicPotion(buildComboBox(Arrays.stream(MagicPotions.values()).map(MagicPotions::toString).toList(), getBoxWidth() / 3, cs[5], cs[5]));
            getNodes().setMagicQty(buildSpinner(0, 1, 0, 60, 35));

            getNodes().setRestoreLabel(buildLabel("Restore Potion", getBoxWidth() / 3, 25, cs[6], cs[6]));
            getNodes().setRestorePotion(buildComboBox(Arrays.stream(RestorePotions.values()).map(RestorePotions::toString).toList(), getBoxWidth() / 3, cs[6], cs[6]));
            getNodes().setRestoreQty(buildSpinner(0, 20, 0, 60, 35));
            getNodes().setEnergyLabel(buildLabel("Energy Potion", getBoxWidth() / 3, 25, cs[7], cs[7]));
            getNodes().setEnergyPotion(buildComboBox(Arrays.stream(EnergyPotions.values()).map(EnergyPotions::toString).toList(), getBoxWidth() / 3, cs[7], cs[7]));
            getNodes().setEnergyQty(buildSpinner(0, 20, 0, 60, 35));

            getNodes().setAntifireLabel(buildLabel("Antifire Potion", getBoxWidth() / 3, 25, cs[8], cs[8]));
            getNodes().setAntifirePotion(buildComboBox(Arrays.stream(AntifirePotions.values()).map(AntifirePotions::toString).toList(), getBoxWidth() / 3, cs[8], cs[8]));
            getNodes().setAntifireQty(buildSpinner(0, 20, 0, 60, 35));
            getNodes().setAntipoisonLabel(buildLabel("Antipoison Potion", getBoxWidth() / 3, 25, cs[9], cs[9]));
            getNodes().setAntipoisonPotion(buildComboBox(Arrays.stream(AntipoisonPotions.values()).map(AntipoisonPotions::toString).toList(), getBoxWidth() / 3, cs[9], cs[9]));
            getNodes().setAntipoisonQty(buildSpinner(0, 20, 0, 60, 35));
        }
    }

    @Override
    public void cacheAndAddRowBoxes() {
        if(bot instanceof Bot) {
            boolean[] cs = ((Bot) bot).consumableSettings();

            List<TitledVBox> boxes = new ArrayList<>();

            if(cs[0] | cs[1] | cs[2]){
                getNodes().setFoodBox(buildFoodRowBox());
                boxes.add(getNodes().getFoodBox());
            }
            if(cs[0] | cs[1] | cs[2]){
                getNodes().setFoodEscapeBox(buildFoodEscapeRowBox());
                boxes.add(getNodes().getFoodEscapeBox());
            }
            if(cs[3] | cs[4] | cs[5]){
                getNodes().setCombatPotionBox(buildCombatRowBox());
                boxes.add(getNodes().getCombatPotionBox());
            }
            if(cs[6] | cs[7]){
                getNodes().setUtilityPotionBox(buildUtilityRowBox());
                boxes.add(getNodes().getUtilityPotionBox());
            }
            if(cs[8] | cs[9]){
                getNodes().setSpecialPotionBox(buildSpecialRowBox());
                boxes.add(getNodes().getSpecialPotionBox());
            }

            getChildren().addAll(boxes);
        }
    }

    @Override
    public void addPropBindings() {
        getNodes().getFood().valueProperty().bindBidirectional(getProps().getFood());
        getNodes().getFoodQty().getValueFactory().valueProperty().bindBidirectional(getProps().getFoodQty());
        getNodes().getBossFood().valueProperty().bindBidirectional(getProps().getBossFood());
        getNodes().getBossFoodQty().getValueFactory().valueProperty().bindBidirectional(getProps().getBossFoodQty());
        getNodes().getRaidFood().valueProperty().bindBidirectional(getProps().getRaidFood());
        getNodes().getRaidFoodQty().getValueFactory().valueProperty().bindBidirectional(getProps().getRaidFoodQty());
        getNodes().getMeleePotion().valueProperty().bindBidirectional(getProps().getMeleePotion());
        getNodes().getMeleeQty().getValueFactory().valueProperty().bindBidirectional(getProps().getMeleePotionQty());
        getNodes().getRangePotion().valueProperty().bindBidirectional(getProps().getRangePotion());
        getNodes().getRangeQty().getValueFactory().valueProperty().bindBidirectional(getProps().getRangePotionQty());
        getNodes().getMagicPotion().valueProperty().bindBidirectional(getProps().getMagicPotion());
        getNodes().getMagicQty().getValueFactory().valueProperty().bindBidirectional(getProps().getMagicPotionQty());
        getNodes().getRestorePotion().valueProperty().bindBidirectional(getProps().getRestorePotion());
        getNodes().getRestoreQty().getValueFactory().valueProperty().bindBidirectional(getProps().getRestorePotionQty());
        getNodes().getEnergyPotion().valueProperty().bindBidirectional(getProps().getEnergyPotion());
        getNodes().getEnergyQty().getValueFactory().valueProperty().bindBidirectional(getProps().getEnergyPotionQty());
        getNodes().getAntifirePotion().valueProperty().bindBidirectional(getProps().getAntifirePotion());
        getNodes().getAntifireQty().getValueFactory().valueProperty().bindBidirectional(getProps().getAntifirePotionQty());
        getNodes().getAntipoisonPotion().valueProperty().bindBidirectional(getProps().getAntipoisonPotion());
        getNodes().getAntipoisonQty().getValueFactory().valueProperty().bindBidirectional(getProps().getAntipoisonPotionQty());
    }

    private TitledVBox buildFoodRowBox() {
        List<Node> labelNodes = new ArrayList<>();
        if(getNodes().getFood().isManaged()) labelNodes.add(buildHBoxWithChildren(getBoxWidth() / cols, getNodeHeight(), getBoxWidth() / cols, getNodes().getFoodLabel()));
        if(getNodes().getBossFood().isManaged()) labelNodes.add(buildHBoxWithChildren(getBoxWidth() / cols, getNodeHeight(), getBoxWidth() / cols, getNodes().getBossFoodLabel()));
        if(getNodes().getRaidFood().isManaged()) labelNodes.add(buildHBoxWithChildren(getBoxWidth() / cols, getNodeHeight(), getBoxWidth() / cols, getNodes().getRaidFoodLabel()));

        List<Node> typeNodes = new ArrayList<>();
        if(getNodes().getFood().isManaged()) typeNodes.add(buildHBoxWithChildrenAndToolTip(getBoxWidth() / cols, getNodeHeight(), getBoxWidth() / cols, "Food for general combat.", getNodes().getFood(), getNodes().getFoodQty()));
        if(getNodes().getBossFood().isManaged()) typeNodes.add(buildHBoxWithChildrenAndToolTip(getBoxWidth() / cols, getNodeHeight(), getBoxWidth() / cols, "Food for bossing.", getNodes().getBossFood(), getNodes().getBossFoodQty()));
        if(getNodes().getRaidFood().isManaged()) typeNodes.add(buildHBoxWithChildrenAndToolTip(getBoxWidth() / cols, getNodeHeight(), getBoxWidth() / cols, "Food for raids.", getNodes().getRaidFood(), getNodes().getRaidFoodQty()));

        return buildGenericRowBox("Food", 3, labelNodes, typeNodes);
    }

    private TitledVBox buildFoodEscapeRowBox() {
        List<Node> labelNodes = new ArrayList<>();
        if(getNodes().getFoodEscapeQty().isManaged()) labelNodes.add(buildHBoxWithChildren(getBoxWidth() / cols, getNodeHeight(), getBoxWidth() / cols, getNodes().getFoodEscapeLabel()));

        List<Node> typeNodes = new ArrayList<>();
        if(getNodes().getFoodEscapeQty().isManaged()) typeNodes.add(buildHBoxWithChildrenAndToolTip(getBoxWidth() / cols, getNodeHeight(), getBoxWidth() / cols, "Bank when we're running low on food.", getNodes().getFoodEscapeQty()));

        return buildGenericRowBox("Food", 3, labelNodes, typeNodes);
    }

    private TitledVBox buildCombatRowBox() {
        List<Node> labelNodes = new ArrayList<>();
        if(getNodes().getMeleePotion().isManaged()) labelNodes.add(buildHBoxWithChildren(getBoxWidth() / cols, getNodeHeight(), getBoxWidth() / cols, getNodes().getMeleeLabel()));
        if(getNodes().getRangePotion().isManaged()) labelNodes.add(buildHBoxWithChildren(getBoxWidth() / cols, getNodeHeight(), getBoxWidth() / cols, getNodes().getRangeLabel()));
        if(getNodes().getMagicPotion().isManaged()) labelNodes.add(buildHBoxWithChildren(getBoxWidth() / cols, getNodeHeight(), getBoxWidth() / cols, getNodes().getMagicLabel()));

        List<Node> typeNodes = new ArrayList<>();
        if(getNodes().getMeleePotion().isManaged()) typeNodes.add(buildHBoxWithChildrenAndToolTip(getBoxWidth() / cols, getNodeHeight(), getBoxWidth() / cols, "Melee boost potion.", getNodes().getMeleePotion(), getNodes().getMeleeQty()));
        if(getNodes().getRangePotion().isManaged()) typeNodes.add(buildHBoxWithChildrenAndToolTip(getBoxWidth() / cols, getNodeHeight(), getBoxWidth() / cols, "Range boost potion.", getNodes().getRangePotion(), getNodes().getRangeQty()));
        if(getNodes().getMagicPotion().isManaged()) typeNodes.add(buildHBoxWithChildrenAndToolTip(getBoxWidth() / cols, getNodeHeight(), getBoxWidth() / cols, "Magic boost potion.", getNodes().getMagicPotion(), getNodes().getMagicQty()));

        return buildGenericRowBox("Combat Potion", 3, labelNodes, typeNodes);
    }

    private TitledVBox buildUtilityRowBox() {
        List<Node> labelNodes = new ArrayList<>();
        if(getNodes().getRestorePotion().isManaged()) labelNodes.add(buildHBoxWithChildren(getBoxWidth() / cols, getNodeHeight(), getBoxWidth() / cols, getNodes().getRestoreLabel()));
        if(getNodes().getEnergyPotion().isManaged()) labelNodes.add(buildHBoxWithChildren(getBoxWidth() / cols, getNodeHeight(), getBoxWidth() / cols, getNodes().getEnergyLabel()));

        List<Node> typeNodes = new ArrayList<>();
        if(getNodes().getRestorePotion().isManaged()) typeNodes.add(buildHBoxWithChildrenAndToolTip(getBoxWidth() / cols, getNodeHeight(), getBoxWidth() / cols, "Stat Restore potion (Not needed when 1T Flicking).", getNodes().getRestorePotion(), getNodes().getRestoreQty()));
        if(getNodes().getEnergyPotion().isManaged()) typeNodes.add(buildHBoxWithChildrenAndToolTip(getBoxWidth() / cols, getNodeHeight(), getBoxWidth() / cols, "Energy Potion (I recommend 1).", getNodes().getEnergyPotion(), getNodes().getEnergyQty()));

        return buildGenericRowBox("Utility Potion", 3, labelNodes, typeNodes);
    }

    private TitledVBox buildSpecialRowBox() {
        List<Node> labelNodes = new ArrayList<>();
        if(getNodes().getAntifirePotion().isManaged()) labelNodes.add(buildHBoxWithChildren(getBoxWidth() / cols, getNodeHeight(), getBoxWidth() / cols, getNodes().getAntifireLabel()));
        if(getNodes().getAntipoisonPotion().isManaged()) labelNodes.add(buildHBoxWithChildren(getBoxWidth() / cols, getNodeHeight(), getBoxWidth() / cols, getNodes().getAntipoisonLabel()));

        List<Node> typeNodes = new ArrayList<>();
        if(getNodes().getAntifirePotion().isManaged()) typeNodes.add(buildHBoxWithChildrenAndToolTip(getBoxWidth() / cols, getNodeHeight(), getBoxWidth() / cols, "Only used if needed.", getNodes().getAntifirePotion(), getNodes().getAntifireQty()));
        if(getNodes().getAntipoisonPotion().isManaged()) typeNodes.add(buildHBoxWithChildrenAndToolTip(getBoxWidth() / cols, getNodeHeight(), getBoxWidth() / cols, "Only used if needed.", getNodes().getAntipoisonPotion(), getNodes().getAntipoisonQty()));

        return buildGenericRowBox("Special Potion", 3, labelNodes, typeNodes);
    }
}