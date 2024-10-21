package com.runemate.dailywoes.aiobot.UI.consumables;

import lombok.Data;

@Data
public class ConsumablesData {
    String food;
    String bossFood;
    String raidFood;
    String meleePotion;
    String rangePotion;
    String magicPotion;
    String restorePotion;
    String energyPotion;
    String antifirePotion;
    String antipoisonPotion;
    int foodQty;
    int bossFoodQty;
    int raidFoodQty;
    int foodEscapeQty;
    int meleePotionQty;
    int rangePotionQty;
    int magicPotionQty;
    int restorePotionQty;
    int energyPotionQty;
    int antifirePotionQty;
    int antipoisonPotionQty;

    String[] settings;
}
