package com.runemate.dailywoes.aiobot.UI.equipment;

import com.runemate.dailywoes.Bot;
import com.runemate.dailywoes.aiobot.UI.SettingsView;
import com.runemate.dailywoes.aiobot.Utils.InterfaceUtils;
import com.runemate.game.api.hybrid.Environment;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.log4j.Log4j2;

import static com.runemate.dailywoes.aiobot.Utils.InterfaceUtils.*;

@Log4j2
@Getter
public abstract class GearBoxView extends SettingsView {
    final GearBoxNodes nodes;
    final GearBoxProps props;
    final Bot bot;
    @Setter
    String profileName = "default";
    private EquipVisualizer equip;

    public GearBoxView(String gearName) {
        bot = (Bot) Environment.getBot();
        nodes = new GearBoxNodes();
        props = new GearBoxProps(gearName);
        buildPage();
    }

    @Override
    public void buildPage() {
        defineThis();
        initNodes();
        cacheAndAddRowBoxes();
        addPropBindings();
    }

    public void defineThis() {
        setSpacing(5);
        setAlignment(Pos.CENTER);
        setBorder(WHITESMOKE);
        prefWidthProperty().bind(getProps().getWidthProp());
        prefHeightProperty().bind(getProps().getHeightProp());
        setMaxWidth(286);
        setPadding(INSET_3);
    }

    public void initNodes() {
        getNodes().setLeftBox(new VBox());
        getNodes().getLeftBox().setSpacing(2.5);
        getNodes().getLeftBox().setPadding(INSET_2);
        getNodes().getLeftBox().setAlignment(Pos.CENTER);
        getNodes().getLeftBox().setPrefWidth(130);
        getNodes().getLeftBox().setMaxWidth(130);
        getNodes().setMainBox(new HBox());
        getNodes().getMainBox().setAlignment(Pos.CENTER);
        getNodes().setButtonBox(new VBox());
        getNodes().setButtonTopBox(new HBox());
        getNodes().setButtonBotBox(new HBox());
        getNodes().getButtonBox().setSpacing(2.5);
        getNodes().getButtonBox().setPadding(INSET_2);
        getNodes().getButtonBox().setAlignment(Pos.CENTER);
        getNodes().getButtonBox().setMinHeight(60);
        getNodes().getButtonTopBox().setSpacing(2.5);
        getNodes().getButtonTopBox().setPadding(INSET_2);
        getNodes().getButtonTopBox().setAlignment(Pos.CENTER);
        getNodes().getButtonTopBox().setMinHeight(30);
        getNodes().getButtonBotBox().setSpacing(2.5);
        getNodes().getButtonBotBox().setPadding(INSET_2);
        getNodes().getButtonBotBox().setAlignment(Pos.CENTER);
        getNodes().getButtonBotBox().setMinHeight(30);
        getNodes().setEdit(new Button("Edit"));
        getNodes().setLoad(new Button("Load"));
        getNodes().setSave(new Button("Save"));
    }

    public void cacheAndAddRowBoxes() {
        HBox header = InterfaceUtils.emptyHBox(Pos.CENTER);
        header.setMaxHeight(22);
        Label name = new Label("Example Gear");
        name.textProperty().bind(getProps().getGearSet());
        header.getChildren().add(name);
        getChildren().add(header);
        getNodes().getMainBox().getChildren().addAll(getEquip());
        getNodes().getButtonTopBox().getChildren().addAll(getNodes().getLoad(), getNodes().getSave());
        getNodes().getButtonBotBox().getChildren().addAll(getNodes().getEdit());
        getNodes().getButtonBox().getChildren().addAll(getNodes().getButtonTopBox(), getNodes().getButtonBotBox());
        getChildren().addAll(getNodes().getMainBox(), getNodes().getButtonBox());
    }

    public void addPropBindings() {
        getNodes().getLoad().visibleProperty().bind(getProps().getIsInEdit());
        getNodes().getLoad().managedProperty().bind(getProps().getIsInEdit());
        getNodes().getSave().visibleProperty().bind(getProps().getIsInEdit());
        getNodes().getSave().managedProperty().bind(getProps().getIsInEdit());
        getNodes().getMainBox().minWidthProperty().bind(getProps().getWidthProp());
        getNodes().getButtonBox().minWidthProperty().bind(getProps().getWidthProp());
        getNodes().getMainBox().prefWidthProperty().bind(getProps().getWidthProp());
        getNodes().getButtonBox().prefWidthProperty().bind(getProps().getWidthProp());
    }

    public EquipVisualizer getEquip() {
        if (equip == null)
            equip = new EquipVisualizer(1);
        return equip;
    }
}
