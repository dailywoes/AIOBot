package com.runemate.dailywoes.aiobot.UI.consumables;

import com.runemate.dailywoes.aiobot.Data.SettingsData.Food.Food;
import com.runemate.dailywoes.aiobot.Data.SettingsData.Potions.*;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode
public class ConsumablesProps {
    SimpleStringProperty food = new SimpleStringProperty(Food.NONE.toString());
    ObjectProperty<Integer> foodQty = new SimpleObjectProperty<>(20);
    SimpleStringProperty bossFood = new SimpleStringProperty(Food.NONE.toString());
    ObjectProperty<Integer> bossFoodQty = new SimpleObjectProperty<>(20);
    SimpleStringProperty raidFood = new SimpleStringProperty(Food.NONE.toString());
    ObjectProperty<Integer> raidFoodQty = new SimpleObjectProperty<>(20);
    ObjectProperty<Integer> foodEscapeQty = new SimpleObjectProperty<>(2);
    SimpleBooleanProperty meleePotionShown = new SimpleBooleanProperty(true);
    SimpleStringProperty meleePotion = new SimpleStringProperty(MeleePotions.NONE.toString());
    ObjectProperty<Integer> meleePotionQty = new SimpleObjectProperty<>(0);
    SimpleBooleanProperty rangePotionShown = new SimpleBooleanProperty(true);
    SimpleStringProperty rangePotion = new SimpleStringProperty(RangePotions.NONE.toString());
    ObjectProperty<Integer> rangePotionQty = new SimpleObjectProperty<>(0);
    SimpleBooleanProperty magicPotionShown = new SimpleBooleanProperty(true);
    SimpleStringProperty magicPotion = new SimpleStringProperty(MagicPotions.NONE.toString());
    ObjectProperty<Integer> magicPotionQty = new SimpleObjectProperty<>(0);
    SimpleBooleanProperty restorePotionShown = new SimpleBooleanProperty(true);
    SimpleStringProperty restorePotion = new SimpleStringProperty(RestorePotions.NONE.toString());
    ObjectProperty<Integer> restorePotionQty = new SimpleObjectProperty<>(0);
    SimpleBooleanProperty energyPotionShown = new SimpleBooleanProperty(true);
    SimpleStringProperty energyPotion = new SimpleStringProperty(EnergyPotions.NONE.toString());
    ObjectProperty<Integer> energyPotionQty = new SimpleObjectProperty<>(0);
    SimpleBooleanProperty antifirePotionShown = new SimpleBooleanProperty(true);
    SimpleStringProperty antifirePotion = new SimpleStringProperty(AntifirePotions.NONE.toString());
    ObjectProperty<Integer> antifirePotionQty = new SimpleObjectProperty<>(0);
    SimpleBooleanProperty antipoisonPotionShown = new SimpleBooleanProperty(true);
    SimpleStringProperty antipoisonPotion = new SimpleStringProperty(AntipoisonPotions.NONE.toString());
    ObjectProperty<Integer> antipoisonPotionQty = new SimpleObjectProperty<>(0);
}
