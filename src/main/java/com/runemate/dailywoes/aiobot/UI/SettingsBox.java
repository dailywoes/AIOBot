package com.runemate.dailywoes.aiobot.UI;

import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.geometry.Pos;
import javafx.scene.layout.VBox;
import lombok.Getter;

import java.util.List;

public abstract class SettingsBox extends VBox {
    public abstract void applySettings();

    public abstract void updateSettings();

    public abstract List<String> saveSettings();
    public abstract void loadSettings(List<String> settings);
    @Getter
    final
    IntegerProperty boxMaxHeight = new SimpleIntegerProperty(500);
    public SettingsBox() {
        setSpacing(2.5);
        setAlignment(Pos.CENTER);
        setMaxWidth(700);
        maxHeightProperty().bind(getBoxMaxHeight());
    }
}
