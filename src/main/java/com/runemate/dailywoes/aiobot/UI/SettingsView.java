package com.runemate.dailywoes.aiobot.UI;

import com.runemate.dailywoes.Bot;
import com.runemate.dailywoes.aiobot.UI.equipment.EquipmentBox;
import com.runemate.dailywoes.aiobot.Utils.InterfaceUtils;
import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.Spinner;
import javafx.scene.layout.HBox;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.log4j.Log4j2;

import java.util.List;

import static com.runemate.dailywoes.aiobot.Utils.InterfaceUtils.*;

@Log4j2
@Getter
public abstract class SettingsView extends SettingsBox {
    Bot bot;
    @Setter
    String profileName = "default";
    boolean isLoaded = false;

    final int boxWidth = 700;
    final int nodeHeight = 25;
    final double defSpacing = 2.5;

    public void buildPage() {
        defineThis();
        initNodes();
        cacheAndAddRowBoxes();
        addPropBindings();
    }

    private void defineThis() {
        setAlignment(Pos.CENTER);
        setSpacing(3.5);
        setPadding(INSET_2_5);
        setMaxWidth(boxWidth);
        setMinWidth(boxWidth);
        getBoxMaxHeight().setValue(3000);
        setMinHeight(100);
    }

    public void initNodes() {
    }

    public void cacheAndAddRowBoxes() {
    }

    public void addPropBindings() {
    }

    public TitledVBox buildGenericRowBox(String title, int cols, List<Node>  labelNodes, List<Node> typeNodes){
        int visible_cols;

        //center-align
        visible_cols = labelNodes.size();
        if(labelNodes.size() == 1 || labelNodes.size() == 2){
            labelNodes.add(0, buildLabel("filler", getBoxWidth() / (cols * visible_cols), getNodeHeight(), true, false));
            labelNodes.add(buildLabel("filler", getBoxWidth() / (cols * visible_cols), getNodeHeight(), true, false));
        }

        HBox[] labelBox = buildModularHBoxWithChildren(getBoxWidth(), 35, getBoxWidth(), visible_cols == 2 ? cols + 1 : cols, labelNodes);
        for(HBox h : labelBox){
            h.setPadding(new Insets(5, 10, -5, 10));
        }

        //center-align
        visible_cols = typeNodes.size();
        if(typeNodes.size() == 1 || typeNodes.size() == 2){
            typeNodes.add(0, buildLabel("filler", getBoxWidth() / (cols * visible_cols), getNodeHeight(), true, false));
            typeNodes.add(buildLabel("filler", getBoxWidth() / (cols * visible_cols), getNodeHeight(), true, false));
        }

        HBox[] typeBox = buildModularHBoxWithChildren(getBoxWidth(), 35, getBoxWidth(), visible_cols == 2 ? cols + 1 : cols, typeNodes);
        return buildRowBox(title, getBoxWidth(), 35 * ((int) Math.ceil((double) typeNodes.size() / cols)) + 10, getBoxWidth(), labelBox[0], typeBox[0]);
    }

    @SafeVarargs
    public final <E> EquipmentBox buildEquipmentRowBox(String type, int width, int height, int maxWidth, boolean managed, boolean visibility, E... children) {
        EquipmentBox box = new EquipmentBox(width, height, (type + " Settings"));
        box.setBorder(null);
        box.setManaged(managed);
        box.setMaxWidth(maxWidth);
        box.setVisible(visibility);
        box.getBoxProps().getTitleProp().setValue("");
        for(E child : children){
            box.getChildren().add((Node) child);
        }
        return box;
    }

    @SafeVarargs
    public final <E> TitledVBox buildRowBox(String type, int width, int height, int maxW, E... children) {
        TitledVBox box = new TitledVBox(width, height, (type));
        box.setMaxWidth(maxW);
        for(E child : children){
            box.getChildren().add((Node) child);
        }
        return box;
    }

    @SafeVarargs
    public final <E> HBox buildHBoxWithChildren(int prefW, int prefH, int maxW, E... children){
        HBox box = new HBox();
        InterfaceUtils.defineHBox(box, prefW, prefH, getDefSpacing(), Pos.CENTER);
        box.setMaxWidth(maxW);
        for(E child : children){
            box.getChildren().add((Node) child);
        }
        return box;
    }

    @SafeVarargs
    public final <E> HBox buildHBoxWithChildrenAndToolTip(int prefW, int prefH, int maxW, String tooltip, E... children){
        HBox box = new HBox();
        InterfaceUtils.defineHBox(box, prefW, prefH, getDefSpacing(), Pos.CENTER);
        box.setMaxWidth(maxW);
        for(E child : children){
            box.getChildren().add((Node) child);
        }
        addToolTipToHBox(box, tooltip);
        return box;
    }



    public final <E> HBox[] buildModularHBoxWithChildren(int prefW, int prefH, int maxW, int cols, List<E> children){
        HBox[] boxes = new HBox[(int) Math.ceil((double) children.size() / cols)];
        for(int x = 0; x < boxes.length; x++){
            boxes[x] = new HBox();
            InterfaceUtils.defineHBox(boxes[x], prefW, prefH);
            boxes[x].setMaxWidth(maxW);
        }
        int count = 0;
        for(E child : children){
            boxes[count / cols].getChildren().add((Node) child);
            count++;
        }
        return boxes;
    }

    public Label buildLabel(String text, int prefW, int prefH, boolean managed, boolean visibility){
        Label label = new Label();
        label.setText(text);
        label.setManaged(managed);
        label.setVisible(visibility);
        label.setPrefWidth(prefW);
        label.setPrefHeight(prefH);
        label.setAlignment(Pos.CENTER_LEFT);
        return label;
    }

    public ComboBox<String> buildComboBox(List<String> values, int prefW, boolean managed, boolean visibility){
        ComboBox<String> comboBox = new ComboBox<>();
        comboBox.setManaged(managed);
        comboBox.setVisible(visibility);
        comboBox.setMinHeight(28);
        comboBox.setPrefHeight(28);
        comboBox.setPrefWidth(prefW);
        comboBox.setItems(FXCollections.observableList(values));
        return comboBox;
    }

    public CheckBox buildCheckBox(int prefW, boolean managed, boolean visibility){
        CheckBox checkBox = new CheckBox();
        checkBox.setSelected(false);
        checkBox.setManaged(managed);
        checkBox.setVisible(visibility);
        checkBox.setMinHeight(25);
        checkBox.setPrefHeight(25);
        checkBox.setPrefWidth(prefW);
        checkBox.setAlignment(Pos.CENTER);
        return checkBox;
    }

    public Spinner<Integer> buildSpinner(int min, int max, int value, int prefW, int prefH) {
        Spinner<Integer> spinner = new Spinner<>(min, max, value);
        spinner.setEditable(true);
        spinner.setMinWidth(prefW);
        spinner.setPrefWidth(prefW);
        spinner.setPrefHeight(prefH);
        return spinner;
    }

    public List<Node> padNodes(List<Node> nodes, int prefW, int prefH){
        nodes.add(buildLabel("filler", prefW, prefH, true, false));
        return nodes;
    }
}
