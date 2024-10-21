package com.runemate.dailywoes.aiobot.UI.settings;

import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.TextField;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import lombok.Data;

@Data
public class SettingsFlowNodes {
    VBox discordButton;
    Button prev, next, start;
    TextField stopHours, stopMinutes;
    StackPane displayPane;
    CheckBox enableStopTime;
}
