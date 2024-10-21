package com.runemate.dailywoes.aiobot.UI.consumables;

import com.runemate.dailywoes.Bot;
import com.runemate.game.api.hybrid.Environment;
import lombok.extern.log4j.Log4j2;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Log4j2
public class ConsumablesController extends ConsumablesView {
    final ConsumablesData data = new ConsumablesData();
    final Bot bot;

    public ConsumablesController() {
        bot = (Bot) Environment.getBot();
    }

    @Override
    public void updateSettings() {
        applySettings();
    }

    public void applySettings() {
        if(!bot.getMetadata().getVariantName().contains("Prayer Helper")){
            data.setFood(getProps().getFood().get());
            data.setFoodQty(getProps().getFoodQty().get());
            data.setBossFood(getProps().getBossFood().get());
            data.setBossFoodQty(getProps().getBossFoodQty().get());
            data.setRaidFood(getProps().getRaidFood().get());
            data.setRaidFoodQty(getProps().getRaidFoodQty().get());
            data.setFoodEscapeQty(getProps().getFoodEscapeQty().get());
            data.setMeleePotion(getProps().getMeleePotion().get());
            data.setMeleePotionQty(getProps().getMeleePotionQty().get());
            data.setRangePotion(getProps().getRangePotion().get());
            data.setRangePotionQty(getProps().getRangePotionQty().get());
            data.setMagicPotion(getProps().getMagicPotion().get());
            data.setMagicPotionQty(getProps().getMagicPotionQty().get());
            data.setRestorePotion(getProps().getRestorePotion().get());
            data.setRestorePotionQty(getProps().getRestorePotionQty().get());
            data.setEnergyPotion(getProps().getEnergyPotion().get());
            data.setEnergyPotionQty(getProps().getEnergyPotionQty().get());
            data.setAntifirePotion(getProps().getAntifirePotion().get());
            data.setAntifirePotionQty(getProps().getAntifirePotionQty().get());
            data.setAntipoisonPotion(getProps().getAntipoisonPotion().get());
            data.setAntipoisonPotionQty(getProps().getAntipoisonPotionQty().get());

            bot.getConfig().setFOOD(getProps().getFood().getValue());
            bot.getConfig().setFOOD_QTY(getProps().getFoodQty().getValue());
            bot.getConfig().setBOSS_FOOD(getProps().getBossFood().getValue());
            bot.getConfig().setBOSS_FOOD_QTY(getProps().getBossFoodQty().getValue());
            bot.getConfig().setRAID_FOOD(getProps().getRaidFood().getValue());
            bot.getConfig().setRAID_FOOD_QTY(getProps().getRaidFoodQty().getValue());
            bot.getConfig().setFOOD_ESCAPE_QTY(getProps().getFoodEscapeQty().getValue());
            bot.getConfig().setMELEE_POTION(Objects.equals(getProps().getMeleePotion().getValue(), "NONE") ? "" : getProps().getMeleePotion().getValue());
            bot.getConfig().setMELEE_POTION_QTY(getProps().getMeleePotionQty().getValue());
            bot.getConfig().setRANGE_POTION(Objects.equals(getProps().getRangePotion().getValue(), "NONE") ? "" : getProps().getRangePotion().getValue());
            bot.getConfig().setRANGE_POTION_QTY(getProps().getRangePotionQty().getValue());
            bot.getConfig().setMAGIC_POTION(Objects.equals(getProps().getMagicPotion().getValue(), "NONE") ? "" : getProps().getMagicPotion().getValue());
            bot.getConfig().setRESTORE_POTION(Objects.equals(getProps().getRestorePotion().getValue(), "NONE") ? "" : getProps().getRestorePotion().getValue());
            bot.getConfig().setRESTORE_POTION_QTY(getProps().getRestorePotionQty().getValue());
            bot.getConfig().setENERGY_POTION(Objects.equals(getProps().getEnergyPotion().getValue(), "NONE") ? "" : getProps().getEnergyPotion().getValue());
            bot.getConfig().setENERGY_POTION_QTY(getProps().getEnergyPotionQty().getValue());
            bot.getConfig().setANTIFIRE_POTION(Objects.equals(getProps().getAntifirePotion().getValue(), "NONE") ? "" : getProps().getAntifirePotion().getValue());
            bot.getConfig().setANTIFIRE_POTION_QTY(getProps().getAntifirePotionQty().getValue());
            bot.getConfig().setANTIPOISON_POTION(Objects.equals(getProps().getAntipoisonPotion().getValue(), "NONE") ? "" : getProps().getAntipoisonPotion().getValue());
            bot.getConfig().setANTIPOISON_POTION_QTY(getProps().getAntipoisonPotionQty().getValue());
        }
    }

    public List<String> saveSettings() {
        List<String> settings = new ArrayList<>();
        settings.add("Consumables Settings");
        settings.add("food:" + data.food);
        settings.add("bossFood:" + data.bossFood);
        settings.add("raidFood:" + data.raidFood);
        settings.add("meleePotion:" + data.meleePotion);
        settings.add("meleePotionQty:" + data.meleePotionQty);
        settings.add("rangePotion:" + data.rangePotion);
        settings.add("rangePotionQty:" + data.rangePotionQty);
        settings.add("magicPotion:" + data.magicPotion);
        settings.add("magicPotionQty:" + data.magicPotionQty);
        settings.add("magicPotion:" + data.restorePotion);
        settings.add("magicPotionQty:" + data.restorePotionQty);
        settings.add("energyPotion:" + data.energyPotion);
        settings.add("energyPotionQty:" + data.energyPotionQty);
        settings.add("antifirePotion:" + data.antifirePotion);
        settings.add("antifirePotionQty:" + data.antifirePotionQty);
        settings.add("antipoisonPotion:" + data.antipoisonPotion);
        settings.add("antipoisonPotionQty:" + data.antipoisonPotionQty);

        settings.add("foodQty:" + data.foodQty);
        settings.add("bossFoodQty:" + data.bossFoodQty);
        settings.add("raidFoodQty:" + data.raidFoodQty);
        settings.add("foodEscapeQty:" + data.foodEscapeQty);

        settings.add(" ");

        return settings;
    }

    public void loadSettings(List<String> settings) {
        List<String> consumablesSettings = new ArrayList<>();
        boolean flag = false;
        for(String s : settings){
            if(flag){
                consumablesSettings.add(s);
            }
            if(s.equals("Consumables Settings")){
                flag = true;
            }
            if(flag && s.equals(" ")){
                break;
            }
        }

        if(consumablesSettings.size() == 0) return;

        for(int i = 0; i < consumablesSettings.size(); i++){
            if(consumablesSettings.get(i).equals(" ")) break;
            if(i == 0) getProps().getFood().setValue(String.valueOf(consumablesSettings.get(0).split(":")[1]));
            if(i == 1) getProps().getBossFood().setValue(String.valueOf(consumablesSettings.get(1).split(":")[1]));
            if(i == 2) getProps().getRaidFood().setValue(String.valueOf(consumablesSettings.get(2).split(":")[1]));

            if(i == 3) getProps().getMeleePotion().setValue(String.valueOf(consumablesSettings.get(3).split(":")[1]));
            if(i == 4) getProps().getMeleePotionQty().setValue(Integer.valueOf(consumablesSettings.get(4).split(":")[1]));
            if(i == 5) getProps().getRangePotion().setValue(String.valueOf(consumablesSettings.get(5).split(":")[1]));
            if(i == 6) getProps().getRangePotionQty().setValue(Integer.valueOf(consumablesSettings.get(6).split(":")[1]));
            if(i == 7) getProps().getMagicPotion().setValue(String.valueOf(consumablesSettings.get(7).split(":")[1]));
            if(i == 8) getProps().getMagicPotionQty().setValue(Integer.valueOf(consumablesSettings.get(8).split(":")[1]));

            if(i == 9) getProps().getRestorePotion().setValue(String.valueOf(consumablesSettings.get(9).split(":")[1]));
            if(i == 10) getProps().getRestorePotionQty().setValue(Integer.valueOf(consumablesSettings.get(10).split(":")[1]));
            if(i == 11) getProps().getEnergyPotion().setValue(String.valueOf(consumablesSettings.get(11).split(":")[1]));
            if(i == 12) getProps().getEnergyPotionQty().setValue(Integer.valueOf(consumablesSettings.get(12).split(":")[1]));

            if(i == 13) getProps().getAntifirePotion().setValue(String.valueOf(consumablesSettings.get(13).split(":")[1]));
            if(i == 14) getProps().getAntifirePotionQty().setValue(Integer.valueOf(consumablesSettings.get(14).split(":")[1]));
            if(i == 15) getProps().getAntipoisonPotion().setValue(String.valueOf(consumablesSettings.get(15).split(":")[1]));
            if(i == 16) getProps().getAntipoisonPotionQty().setValue(Integer.valueOf(consumablesSettings.get(16).split(":")[1]));

            if(i == 17) getProps().getFoodQty().setValue(Integer.valueOf(consumablesSettings.get(17).split(":")[1]));
            if(i == 18) getProps().getBossFoodQty().setValue(Integer.valueOf(consumablesSettings.get(18).split(":")[1]));
            if(i == 19) getProps().getRaidFoodQty().setValue(Integer.valueOf(consumablesSettings.get(19).split(":")[1]));
            if(i == 20) getProps().getFoodEscapeQty().setValue(Integer.valueOf(consumablesSettings.get(20).split(":")[1]));
        }
    }
}
