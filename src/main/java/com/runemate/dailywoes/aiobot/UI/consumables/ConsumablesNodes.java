package com.runemate.dailywoes.aiobot.UI.consumables;

import com.runemate.dailywoes.aiobot.UI.TitledVBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.Spinner;
import lombok.Data;

@Data
public class ConsumablesNodes {
    Label foodLabel, bossFoodLabel, raidFoodLabel, foodEscapeLabel, meleeLabel, rangeLabel, magicLabel, restoreLabel, energyLabel, antifireLabel, antipoisonLabel;
    ComboBox<String> food, bossFood, raidFood, meleePotion, rangePotion, magicPotion, restorePotion, energyPotion, antifirePotion, antipoisonPotion;
    Spinner<Integer> foodQty, bossFoodQty, raidFoodQty, foodEscapeQty, meleeQty, rangeQty, magicQty, restoreQty, energyQty, antifireQty, antipoisonQty;
    TitledVBox foodBox, foodEscapeBox, combatPotionBox, utilityPotionBox, specialPotionBox;
}
