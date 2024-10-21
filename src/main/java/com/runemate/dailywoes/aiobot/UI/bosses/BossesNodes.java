package com.runemate.dailywoes.aiobot.UI.bosses;

import com.runemate.dailywoes.aiobot.UI.TitledVBox;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import lombok.Data;

@Data
public class BossesNodes {
    Label kalphiteLabel, kbdLabel, kingsLabel, vorkathLabel, grotesqueLabel, krakenLabel, cerberusLabel, thermyLabel, hydraLabel;
    CheckBox kalphite, kbd, kings, vorkath, grotesque, kraken, cerberus, thermy, hydra;
    TitledVBox bossesBox;
}
