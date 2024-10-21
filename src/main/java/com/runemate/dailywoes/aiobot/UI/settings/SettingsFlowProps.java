package com.runemate.dailywoes.aiobot.UI.settings;

import com.runemate.dailywoes.aiobot.UI.SettingsBox;
import javafx.beans.property.*;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.ObservableMap;
import javafx.scene.layout.VBox;
import lombok.Data;

import java.util.HashMap;

@Data
public class SettingsFlowProps {
    StringProperty sessionTimer = new SimpleStringProperty("--:--:--");
    StringProperty nextBreak = new SimpleStringProperty("NONE");
    StringProperty nextAFK = new SimpleStringProperty("NONE");

    IntegerProperty width = new SimpleIntegerProperty(300);
    IntegerProperty paneIndex = new SimpleIntegerProperty(0);
    BooleanProperty isStopAfter = new SimpleBooleanProperty(false);
    ObservableList<SettingsBox> settingsBoxes = FXCollections.observableArrayList();
    ObservableMap<Integer, VBox> paneMap = FXCollections.observableMap(new HashMap<>());
}
