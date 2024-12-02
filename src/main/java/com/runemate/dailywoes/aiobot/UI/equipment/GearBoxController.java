package com.runemate.dailywoes.aiobot.UI.equipment;

import com.runemate.dailywoes.aiobot.Utils.EquipmentUtils;
import com.runemate.game.api.hybrid.local.hud.interfaces.Equipment;
import com.runemate.game.api.hybrid.local.hud.interfaces.SpriteItem;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.When;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import lombok.extern.log4j.Log4j2;

import java.util.*;
import java.util.concurrent.CountDownLatch;

@Log4j2
public class GearBoxController extends GearBoxView {

    final GearBoxData data = new GearBoxData();
    final String gearName;

    public GearBoxController(String gearName) {
        super(gearName);
        this.gearName = gearName;
        applyActions();
    }

    private void applyActions() {
        getNodes().getEdit().onActionProperty().bind(Bindings.createObjectBinding(() -> getProps().getIsInEdit().get() ? onCancel() : onEdit(),
                getProps().getIsInEdit()));
        getNodes().getEdit().textProperty().bind(new When(getProps().getIsInEdit()).then("Cancel").otherwise("Edit"));
        getNodes().getLoad().setOnAction(onLoad());
        getNodes().getSave().setOnAction(onSave());
    }

    @Override
    public void updateSettings() {
        applySettings();
    }

    public void applySettings() {
        data.setGearSet(getProps().getGearSet().get());
        if(getProps().getEquipment() != null) data.setEquipment(Arrays.stream(getProps().getEquipment()).toList());
        if(getProps().getItemIDs() != null) data.setItemIDs(Arrays.stream(getProps().getItemIDs()).boxed().toList());
    }

    public List<String> saveSettings() {
        return new ArrayList<>();
    }

    @Override
    public void loadSettings(List<String> settings) {
    }

    public void loadSettings() {
        List<SpriteItem> items = new ArrayList<>();
        for(int id : getProps().getItemIDs()){
            if(id == -1) continue;
            items.add(new SpriteItem(id, 1));
        }
        getProps().getItems().setValue(items);
        for(SpriteItem item : getProps().getItems().getValue()){
            try{
                if(item == null) continue;
                if(item.getDefinition() == null) continue;
                if(item.getDefinition().getEquipmentSlot() == null) continue;
                getEquip().setEquipId(item.getDefinition().getEquipmentSlot(), item.getId());
            }catch(NullPointerException e){
                log.error("Failed to load item: " + item);
            }
        }
    }

    public EventHandler<ActionEvent> onEdit() {
        return (a) -> getProps().getIsInEdit().setValue(true);
    }

    public EventHandler<ActionEvent> onLoad() {
        return (a) -> {
            CountDownLatch latch = new CountDownLatch(1);
            bot.getPlatform().invoke(()-> {
                getProps().getItems().setValue(Equipment.getItems().asList());
                String[] equipment = EquipmentUtils.getEquipment(Equipment.getItems().asList());
                int[] itemIDs = EquipmentUtils.getEquipmentIDs(Equipment.getItems().asList());
                getProps().setEquipment(equipment);
                getProps().setItemIDs(itemIDs);
                latch.countDown();
            });
            try {
                latch.await();
                for(SpriteItem item : getProps().getItems().getValue()){
                    getEquip().setEquipId(Objects.requireNonNull(Objects.requireNonNull(item.getDefinition()).getEquipmentSlot()), item.getId());
                }
                log.info(Arrays.toString(getProps().getEquipment()));
                log.info(Arrays.toString(getProps().getItemIDs()));
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        };
    }

    private EventHandler<ActionEvent> onSave() {
        return (e) -> getProps().getIsInEdit().setValue(false);
    }

    private EventHandler<ActionEvent> onCancel() {
        return (e) -> getProps().getIsInEdit().setValue(false);
    }
}
