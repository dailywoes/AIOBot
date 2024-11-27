package com.runemate.dailywoes.aiobot.UI.general;

import com.runemate.dailywoes.Bot;
import com.runemate.game.api.hybrid.Environment;
import com.runemate.game.api.osrs.local.hud.interfaces.Prayer;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.layout.HBox;
import lombok.extern.log4j.Log4j2;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Log4j2
public class GeneralController extends GeneralView {
    final GeneralData data = new GeneralData();
    final Bot bot;

    public GeneralController() {
        bot = (Bot) Environment.getBot();
        applyActions();
    }

    private void applyActions() {
        getNodes().getUsingHouse().setOnAction(toggleHouse());
        toggleHouseSettingNodes();
    }

    private EventHandler<ActionEvent> toggleHouse(){
        return (a) -> toggleHouseSettingNodes();
    }

    private void toggleHouseSettingNodes(){
        getNodes().getBankTeleportLabel().visibleProperty().bind(getProps().getUsingHouse().not());
        getNodes().getBankTeleport().visibleProperty().bind(getProps().getUsingHouse().not());
        getNodes().getHouseTeleportLabel().visibleProperty().bind(getProps().getUsingHouse());
        getNodes().getHouseTeleport().visibleProperty().bind(getProps().getUsingHouse());

        getNodes().getBankTeleportLabel().managedProperty().bind(getProps().getUsingHouse().not());
        getNodes().getBankTeleport().managedProperty().bind(getProps().getUsingHouse().not());
        getNodes().getHouseTeleportLabel().managedProperty().bind(getProps().getUsingHouse());
        getNodes().getHouseTeleport().managedProperty().bind(getProps().getUsingHouse());

        if(getNodes().getGeneralBox() != null){
            ((HBox) getNodes().getGeneralBox().getChildren().get(1)).getChildren().get(2).managedProperty().bind(getProps().getUsingHouse().not());
            ((HBox) getNodes().getGeneralBox().getChildren().get(2)).getChildren().get(2).managedProperty().bind(getProps().getUsingHouse().not());
            ((HBox) getNodes().getGeneralBox().getChildren().get(1)).getChildren().get(3).managedProperty().bind(getProps().getUsingHouse());
            ((HBox) getNodes().getGeneralBox().getChildren().get(2)).getChildren().get(3).managedProperty().bind(getProps().getUsingHouse());
        }
    }

    @Override
    public void updateSettings() {
        applySettings();
    }

    public void applySettings() {
        data.setBank(getProps().getBank().getValue());
        data.setUsingHouse(getProps().getUsingHouse().getValue());
        data.setBankTeleport(getProps().getBankTeleport().getValue());
        data.setHouseTeleport(getProps().getHouseTeleport().getValue());
        data.setUsingTeleportTabs(getProps().getUsingTeleportTabs().getValue());

        data.setSlayerMaster(getProps().getSlayerMaster().getValue());
        data.setSlayerHelmet(getProps().getSlayerHelmet().getValue());

        data.setRunePouch(getProps().getRunePouch().getValue());
        data.setDragonStyle(getProps().getDragonStyle().getValue());
        data.setThralls(getProps().getThralls().getValue());
        data.setFlicking(getProps().getFlicking().getValue());
        data.setEmptyPotions(getProps().getEmptyPotions().getValue());
        data.setUseLootBrews(getProps().getUseLootBrews().getValue());

        data.setMeleeBoost(getProps().getMeleeBoost().getValue() == null || Objects.equals(getProps().getMeleeBoost().getValue(), "NONE")  || Objects.equals(getProps().getMeleeBoost().getValue(), "null")? null : getProps().getMeleeBoost().getValue());
        data.setRangeBoost(getProps().getMeleeBoost().getValue() == null || Objects.equals(getProps().getRangeBoost().getValue(), "NONE")  || Objects.equals(getProps().getRangeBoost().getValue(), "null")? null : getProps().getRangeBoost().getValue());
        data.setMagicBoost(getProps().getMeleeBoost().getValue() == null || Objects.equals(getProps().getMagicBoost().getValue(), "NONE")  || Objects.equals(getProps().getMagicBoost().getValue(), "null")? null : getProps().getMagicBoost().getValue());

        bot.getConfig().setBANK(getProps().getBank().getValue());
        bot.getConfig().setUSING_HOUSE(getProps().getUsingHouse().getValue());
        bot.getConfig().setBANK_TELEPORT(getProps().getBankTeleport().getValue());
        bot.getConfig().setHOUSE_TELEPORT(getProps().getHouseTeleport().getValue());
        bot.getConfig().setUSING_TELEPORT_TABS(getProps().getUsingTeleportTabs().getValue());

        bot.getConfig().setSLAYER_MASTER(getProps().getSlayerMaster().getValue());
        bot.getConfig().setSLAYER_HELMET(getProps().getSlayerHelmet().getValue() == null || Objects.equals(getProps().getSlayerHelmet().getValue(), "NONE") || Objects.equals(getProps().getSlayerHelmet().getValue(), "null") ? null : getProps().getSlayerHelmet().getValue());

        bot.getConfig().setRUNE_POUCH(getProps().getRunePouch().getValue() == null || Objects.equals(getProps().getRunePouch().getValue(), "NONE") || Objects.equals(getProps().getRunePouch().getValue(), "null") ? null : getProps().getRunePouch().getValue());
        bot.getConfig().setDRAGON_STYLE(getProps().getDragonStyle().getValue());
        bot.getConfig().setUSING_THRALLS(getProps().getThralls().getValue());
        bot.getConfig().setUSING_FLICKING(getProps().getFlicking().getValue());
        bot.getConfig().setEMPTY_POTIONS(getProps().getEmptyPotions().getValue());
        bot.getConfig().setUSE_LOOT_BREWS(getProps().getUseLootBrews().getValue());

        bot.getConfig().setMELEE_PRAYER(getProps().getMeleeBoost().getValue() == null || Objects.equals(getProps().getMeleeBoost().getValue(), "NONE") || Objects.equals(getProps().getMeleeBoost().getValue(), "null") ? null : Prayer.valueOf(getProps().getMeleeBoost().getValue()));
        bot.getConfig().setRANGE_PRAYER(getProps().getRangeBoost().getValue() == null || Objects.equals(getProps().getRangeBoost().getValue(), "NONE") || Objects.equals(getProps().getRangeBoost().getValue(), "null") ? null : Prayer.valueOf(getProps().getRangeBoost().getValue()));
        bot.getConfig().setMAGIC_PRAYER(getProps().getMagicBoost().getValue() == null || Objects.equals(getProps().getMagicBoost().getValue(), "NONE") || Objects.equals(getProps().getMagicBoost().getValue(), "null") ? null : Prayer.valueOf(getProps().getMagicBoost().getValue()));
    }

    public List<String> saveSettings() {
        List<String> settings = new ArrayList<>();
        settings.add("General Settings");
        settings.add("bank:" + data.bank);
        settings.add("usingHouse:" + data.usingHouse);
        settings.add("bankTeleport:" + data.bankTeleport);
        settings.add("houseTeleport:" + data.houseTeleport);
        settings.add("slayerMaster:" + data.slayerMaster);
        settings.add("slayerHelmet:" + data.slayerHelmet);
        settings.add("runePouch:" + data.runePouch);
        settings.add("dragonStyle:" + data.dragonStyle);
        settings.add("thralls:" + data.thralls);
        settings.add("flicking:" + data.flicking);
        settings.add("meleeBoost:" + data.meleeBoost);
        settings.add("rangeBoost:" + data.rangeBoost);
        settings.add("magicBoost:" + data.magicBoost);
        settings.add("usingTeleportTabs:" + data.usingTeleportTabs);
        settings.add("emptyPotions:" + data.emptyPotions);
        settings.add("useLootBrews:" + data.useLootBrews);
        settings.add(" ");

        return settings;
    }

    public void loadSettings(List<String> settings) {
        List<String> generalSettings = new ArrayList<>();
        boolean flag = false;
        for(String s : settings){
            if(flag){
                generalSettings.add(s);
            }
            if(s.equals("General Settings")){
                flag = true;
            }
            if(flag && s.equals(" ")){
                break;
            }
        }

        if(generalSettings.isEmpty()) return;

        for(int i = 0; i < generalSettings.size(); i++) {
            if (generalSettings.get(i).equals(" ")) break;
            if(i == 0) getProps().getBank().setValue(String.valueOf(generalSettings.get(0).split(":")[1]));
            if(i == 1) getProps().getUsingHouse().setValue(Boolean.valueOf(generalSettings.get(1).split(":")[1]));
            if(i == 2) getProps().getBankTeleport().setValue(String.valueOf(generalSettings.get(2).split(":")[1]));
            if(i == 3) getProps().getHouseTeleport().setValue(String.valueOf(generalSettings.get(3).split(":")[1]));

            if(i == 4) getProps().getSlayerMaster().setValue(String.valueOf(generalSettings.get(4).split(":")[1]));
            if(i == 5) getProps().getSlayerHelmet().setValue(String.valueOf(generalSettings.get(5).split(":")[1]));

            if(i == 6) getProps().getRunePouch().setValue(String.valueOf(generalSettings.get(6).split(":")[1]));
            if(i == 7) getProps().getDragonStyle().setValue(String.valueOf(generalSettings.get(7).split(":")[1]));
            if(i == 8) getProps().getThralls().setValue(Boolean.valueOf(generalSettings.get(8).split(":")[1]));
            if(i == 9) getProps().getFlicking().setValue(Boolean.valueOf(generalSettings.get(9).split(":")[1]));

            if(i == 10) getProps().getMeleeBoost().setValue(String.valueOf(generalSettings.get(10).split(":")[1]));
            if(i == 11) getProps().getRangeBoost().setValue(String.valueOf(generalSettings.get(11).split(":")[1]));
            if(i == 12) getProps().getMagicBoost().setValue(String.valueOf(generalSettings.get(12).split(":")[1]));

            if(i == 13) getProps().getUsingTeleportTabs().setValue(Boolean.valueOf(generalSettings.get(13).split(":")[1]));

            if(i == 14) getProps().getEmptyPotions().setValue(Boolean.valueOf(generalSettings.get(14).split(":")[1]));
        }
    }
}