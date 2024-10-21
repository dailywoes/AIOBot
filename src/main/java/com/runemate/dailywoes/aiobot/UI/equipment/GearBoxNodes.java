package com.runemate.dailywoes.aiobot.UI.equipment;

import javafx.scene.control.Button;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import lombok.Data;

@Data
public class GearBoxNodes {
    HBox mainBox, buttonTopBox, buttonBotBox;
    VBox leftBox, rightBox, infoBox, buttonBox;
    Button edit, load, save;
}
