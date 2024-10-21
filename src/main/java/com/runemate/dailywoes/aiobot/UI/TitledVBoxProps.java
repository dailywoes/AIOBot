package com.runemate.dailywoes.aiobot.UI;

import javafx.beans.property.*;
import javafx.scene.image.ImageView;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import lombok.Data;

@Data
public class TitledVBoxProps {
    DoubleProperty widthProp = new SimpleDoubleProperty(50);
    DoubleProperty heightProp = new SimpleDoubleProperty(50);
    BooleanProperty toolTipShown = new SimpleBooleanProperty(false);
    StringProperty titleProp = new SimpleStringProperty("Example");
    ObjectProperty<Font> fontProp = new SimpleObjectProperty<>(Font.font("Exo", FontWeight.BOLD, 14));
    ImageView helpIcon;

    public TitledVBoxProps(int width, int height, String title) {
        getWidthProp().setValue(width);
        getHeightProp().setValue(height);
        getTitleProp().setValue(title);
    }
}
