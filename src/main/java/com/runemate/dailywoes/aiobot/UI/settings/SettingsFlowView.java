package com.runemate.dailywoes.aiobot.UI.settings;

import com.runemate.dailywoes.Bot;
import com.runemate.dailywoes.aiobot.UI.UserInterface;
import com.runemate.dailywoes.aiobot.Utils.InterfaceUtils;
import javafx.beans.property.StringProperty;
import javafx.collections.MapChangeListener;
import javafx.embed.swing.SwingFXUtils;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import lombok.Getter;
import lombok.extern.log4j.Log4j2;

import java.awt.image.BufferedImage;

@Getter
@Log4j2
public class SettingsFlowView extends VBox {
    @Getter
    final
    UserInterface root;
    final SettingsFlowProps props;
    final SettingsFlowNodes nodes;
    Bot bot;

    public SettingsFlowView(UserInterface root) {
        this.root = root;
        props = new SettingsFlowProps();
        nodes = new SettingsFlowNodes();
        buildPage();
        getProps().getPaneIndex().addListener((c) -> updateDisplay());
        getProps().getPaneMap().addListener((MapChangeListener<? super Integer, ? super VBox>) (c) -> bindButtonsVisibility());
    }

    public static void setLabelFont(Label label, FontWeight weight, int font) {
        label.setFont(Font.font("Exo", weight, font));
    }

    private void updateDisplay() {
        getNodes().getDisplayPane().getChildren().clear();
        getNodes().getDisplayPane().getChildren().add(getProps().getPaneMap().get(getProps().getPaneIndex().get()));
        getProps().getWidth().setValue(getProps().getPaneMap().get(getProps().getPaneIndex().get()).getWidth());
    }

    private void bindButtonsVisibility() {
        getNodes().getPrev().visibleProperty().bind(getProps().getPaneIndex().greaterThan(0));
        getNodes().getPrev().managedProperty().bind(getProps().getPaneIndex().greaterThan(0));
        int lastIndex = getProps().getPaneMap().size() - 1;
        getNodes().getNext().visibleProperty().bind(getProps().getPaneIndex().lessThan(lastIndex));
        getNodes().getNext().managedProperty().bind(getProps().getPaneIndex().lessThan(lastIndex));
    }

    private void buildPage() {
        defineThis();
        initNodes();
        addHeader();
        addNavHeader();
        addDisplayPaneAndFooter();
        bindButtonsVisibility();
        applyBindings();
    }

    private void applyBindings() {
        getNodes().getStopHours().disableProperty().bind(getProps().getIsStopAfter().not());
        getNodes().getStopMinutes().disableProperty().bind(getProps().getIsStopAfter().not());
        getNodes().getEnableStopTime().selectedProperty().bindBidirectional(getProps().getIsStopAfter());
    }

    private void addDisplayPaneAndFooter() {
        ScrollPane scroll = new ScrollPane();
        scroll.setMinViewportHeight(300);
        scroll.setMinViewportWidth(500);
        scroll.setMaxHeight(650);
        scroll.setMaxWidth(850);
        scroll.setFitToHeight(false);
        scroll.setFitToWidth(true);
        scroll.setContent(getNodes().getDisplayPane());
        getNodes().getDisplayPane().setAlignment(Pos.CENTER);
        getChildren().add(scroll);
        HBox box = InterfaceUtils.emptyHBox(700, 40, Pos.CENTER);
        box.setMaxWidth(620);
        HBox stop = InterfaceUtils.emptyHBox(300, 40, Pos.CENTER);
        stop.setMaxWidth(360);
        stop.setSpacing(2.5);
        Label minute = new Label("Minutes:");
        minute.setFont(Font.font(16));
        stop.getChildren().addAll(getNodes().getEnableStopTime(), getNodes().getStopHours(), minute, getNodes().getStopMinutes());
        HBox start = InterfaceUtils.emptyHBox(175, 40, Pos.CENTER);
        start.getChildren().add(getNodes().getStart());
        box.getChildren().addAll(stop, start);
        getChildren().add(box);
    }

    private void addHeader() {
        getChildren().add(buildAndAddTopRow());
    }

    private HBox buildAndAddTopRow() {
        HBox box = new HBox();
        InterfaceUtils.defineHBox(box, 750, 60);

        box.setAlignment(Pos.CENTER);
        box.getChildren().addAll(buildTopLeft(), buildCenter(), buildRight());
        return box;
    }

    private VBox buildDiscordButton() {
        VBox box = new VBox();
        InterfaceUtils.defineVBox(box, 55, 55);
        BufferedImage image = InterfaceUtils.loadCommonIcon("images/discord_logo.png");
        ImageView view = buildView(image);
        InterfaceUtils.addToolTipToVBox(box, "Misfits Discord");
        box.getChildren().add(view);
        return box;
    }

    private ImageView buildView(BufferedImage image) {
        ImageView view = new ImageView();
        view.setFitHeight(52);
        view.setFitWidth(52);
        view.setPreserveRatio(true);
        if (image != null) {
            view.setImage(SwingFXUtils.toFXImage(image, null));
        } else {
            image = InterfaceUtils.loadCommonIcon("images/missingIcon.png");
            if (image != null)
                view.setImage(SwingFXUtils.toFXImage(image, null));
        }
        return view;
    }

    private VBox buildTopLeft() {
        VBox left = new VBox();
        HBox timers = new HBox();
        left.setAlignment(Pos.CENTER_LEFT);
        timers.setAlignment(Pos.CENTER_LEFT);
        InterfaceUtils.defineVBox(left, 300, 55);
        InterfaceUtils.defineHBox(timers, 300, 55);
        timers.getChildren().addAll(
                buildTimerBox("Session :", getProps().getSessionTimer()));
        left.getChildren().add(timers);
        return left;
    }

    private VBox buildCenter() {
        VBox center = new VBox();
        HBox timers = new HBox();
        center.setAlignment(Pos.CENTER);
        timers.setAlignment(Pos.CENTER);
        InterfaceUtils.defineVBox(center, 300, 55);
        InterfaceUtils.defineHBox(timers, 300, 55);
        timers.getChildren().addAll(
                buildTimerBox("Next Break :", getProps().getNextBreak()),
                buildTimerBox("Next AFK :", getProps().getNextAFK()));
        center.getChildren().add(timers);
        return center;
    }

    private VBox buildRight() {
        VBox right = new VBox();
        HBox discord = new HBox();
        right.setAlignment(Pos.CENTER);
        discord.setAlignment(Pos.CENTER);
        getNodes().setDiscordButton(buildDiscordButton());
        InterfaceUtils.defineVBox(right, 300, 55);
        InterfaceUtils.defineHBox(discord, 300, 55);
        discord.getChildren().addAll(getNodes().getDiscordButton());
        right.getChildren().add(discord);
        return right;
    }

    private VBox buildTimerBox(String labelText, StringProperty prop) {
        VBox box = new VBox();
        InterfaceUtils.defineVBox(box, 120, 45);
        Label title = new Label(labelText);
        title.setAlignment(Pos.CENTER);
        setLabelFont(title, FontWeight.EXTRA_BOLD, 16);
        Label runTime = new Label("--:--:--");
        setLabelFont(runTime, FontWeight.SEMI_BOLD, 24);
        runTime.setAlignment(Pos.CENTER);
        InterfaceUtils.applyTextPropertyBind(runTime, prop);
        box.getChildren().addAll(title, runTime);
        box.setSpacing(0);
        return box;
    }


    private void addNavHeader() {
        HBox header = InterfaceUtils.emptyHBox(700, 35, Pos.CENTER);
        header.setSpacing(5);
        HBox controls = InterfaceUtils.borderedHBox(240, 35);
        controls.getChildren().addAll(getNodes().getPrev(), getNodes().getNext());
        header.getChildren().add(controls);
        getChildren().add(header);
    }

    private void initNodes() {
        getNodes().setPrev(new Button("Previous"));
        getNodes().setNext(new Button("Next"));
        getNodes().setStart(new Button("Apply Settings and Start"));
        getNodes().setDisplayPane(new StackPane());
        getNodes().getDisplayPane().setMaxHeight(3000);
        getNodes().setStopHours(new TextField("000"));
        getNodes().getStopHours().setMinWidth(20);
        getNodes().getStopHours().setMaxWidth(40);
        getNodes().setStopMinutes(new TextField("00"));
        getNodes().getStopMinutes().setMinWidth(20);
        getNodes().getStopMinutes().setMaxWidth(40);
        getNodes().setEnableStopTime(new CheckBox("Stop After: Hour"));
        getNodes().getEnableStopTime().setFont(Font.font(16));
    }

    private void defineThis() {
        InterfaceUtils.defineRootVBox(this);
    }
}
