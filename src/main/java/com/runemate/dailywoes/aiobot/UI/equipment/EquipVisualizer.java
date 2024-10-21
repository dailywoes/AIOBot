package com.runemate.dailywoes.aiobot.UI.equipment;

import com.runemate.dailywoes.Bot;
import com.runemate.dailywoes.aiobot.Utils.ResourcePaths;
import com.runemate.dailywoes.aiobot.Utils.InterfaceUtils;
import com.runemate.game.api.hybrid.Environment;
import com.runemate.game.api.hybrid.local.hud.interfaces.Equipment;
import com.runemate.game.api.hybrid.local.hud.interfaces.SpriteItem;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.collections.FXCollections;
import javafx.collections.MapChangeListener;
import javafx.collections.ObservableMap;
import javafx.embed.swing.SwingFXUtils;
import javafx.scene.Node;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import lombok.Getter;
import lombok.Setter;

import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import java.awt.image.BufferedImage;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CountDownLatch;

import static com.runemate.dailywoes.aiobot.Utils.ResourcePaths.IMG_OCCUPIED_SLOT;
import static com.runemate.dailywoes.aiobot.Utils.ResourcePaths.IMG_SELECTED_SLOT;

/**
 * @author DarkSage
 * @version 1.0
 **/
@Getter
@Setter
public class EquipVisualizer extends GridPane {
    Bot bot;
    double scale;
    ObservableMap<Equipment.Slot, Integer> equipmentIds = FXCollections.observableHashMap();
    ObjectProperty<Equipment.Slot> selectedSlot = new SimpleObjectProperty<>();
    EquipmentVisualizerProps props;

    public EquipVisualizer(double scale) {
        bot = (Bot) Environment.getBot();
        props = new EquipmentVisualizerProps();
        this.scale = scale;
        setVgap(4);
        setHgap(4);
        setFocusTraversable(true);
        setOnMouseClicked(this::onMouseClicked);
        equipmentIds.addListener((MapChangeListener<? super Equipment.Slot, ? super Integer>) observable -> update());
        selectedSlot.addListener(observable -> update());
        update();
    }

    void update() {
        this.getChildren().clear();
        for (Map.Entry<Equipment.Slot, EquipSlotDef> entry : EQUIP_SLOT_TO_GRID.entrySet()) {
            CountDownLatch latch = new CountDownLatch(1);
            bot.getPlatform().invoke(() -> {
                Integer itemID = equipmentIds.get(entry.getKey());
                getProps().setBackground(InterfaceUtils.loadCommonIcon("images/EquipmentSlots/" + entry.getValue().path + ".png"));
                getProps().setItemIcon(null);
                getProps().setSelected(null);
                if (itemID != null) {
                    getProps().setBackground(InterfaceUtils.loadCommonIcon("images/EquipmentSlots/" + IMG_OCCUPIED_SLOT + ".png"));
                    SpriteItem itemSprite = new SpriteItem(itemID, 1);
                    getProps().setItemIcon(itemSprite.getImage().get());
                    getProps().setSelected(Objects.equals(selectedSlot.get(), entry.getKey()) ? InterfaceUtils.loadCommonIcon("images/EquipmentSlots/" + IMG_SELECTED_SLOT + ".png") : null);
                }
                latch.countDown();
            });
            try {
                latch.await();
                StackPane slotPane = drawSlot(getProps().getBackground(), getProps().getItemIcon(), getProps().getSelected());
                this.add(slotPane, entry.getValue().col, entry.getValue().row);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }

    private void onMouseClicked(MouseEvent event) {
        Node clickedNode = event.getPickResult().getIntersectedNode();
        if (clickedNode instanceof ImageView) {
            clickedNode = clickedNode.getParent();
        }
        Integer colIndex = GridPane.getColumnIndex(clickedNode);
        Integer rowIndex = GridPane.getRowIndex(clickedNode);
        if (colIndex == null || rowIndex == null) {
            selectedSlot.set(null);
        } else {
            selectedSlot.set(getSlot(colIndex, rowIndex));
        }
    }

    @Nullable
    private static Equipment.Slot getSlot(int col, int row) {
        for (Map.Entry<Equipment.Slot, EquipSlotDef> entry : EQUIP_SLOT_TO_GRID.entrySet()) {
            Equipment.Slot slot = entry.getKey();
            EquipSlotDef def = entry.getValue();
            if (def.col == col && def.row == row) {
                return slot;
            }
        }
        return null;
    }

    public void setEquipId(@Nonnull Equipment.Slot slot, @Nullable Integer id) {
        equipmentIds.put(slot, id);
    }

    private StackPane createStackPane(BufferedImage... images) {
        StackPane pane = new StackPane();
        for (BufferedImage image : images) {
            if (image != null) {
                image = InterfaceUtils.getScaledImage(image, scale);
                pane.getChildren().add(new ImageView(SwingFXUtils.toFXImage(image, null)));
            }
        }
        return pane;
    }

    public StackPane drawSlot(BufferedImage... images) {
        return createStackPane(images);
    }

    final static Map<Equipment.Slot, EquipSlotDef> EQUIP_SLOT_TO_GRID = new HashMap<>();

    static {
        EQUIP_SLOT_TO_GRID.put(Equipment.Slot.HEAD, new EquipSlotDef(1, 0, ResourcePaths.IMG_HEAD_SLOT));
        EQUIP_SLOT_TO_GRID.put(Equipment.Slot.CAPE, new EquipSlotDef(0, 1, ResourcePaths.IMG_CAPE_SLOT));
        EQUIP_SLOT_TO_GRID.put(Equipment.Slot.NECK, new EquipSlotDef(1, 1, ResourcePaths.IMG_NECK_SLOT));
        EQUIP_SLOT_TO_GRID.put(Equipment.Slot.AMMUNITION, new EquipSlotDef(2, 1, ResourcePaths.IMG_AMMO_SLOT));
        EQUIP_SLOT_TO_GRID.put(Equipment.Slot.WEAPON, new EquipSlotDef(0, 2, ResourcePaths.IMG_WEAPON_SLOT));
        EQUIP_SLOT_TO_GRID.put(Equipment.Slot.BODY, new EquipSlotDef(1, 2, ResourcePaths.IMG_BODY_SLOT));
        EQUIP_SLOT_TO_GRID.put(Equipment.Slot.SHIELD, new EquipSlotDef(2, 2, ResourcePaths.IMG_SHIELD_SLOT));
        EQUIP_SLOT_TO_GRID.put(Equipment.Slot.LEGS, new EquipSlotDef(1, 3, ResourcePaths.IMG_LEGS_SLOT));
        EQUIP_SLOT_TO_GRID.put(Equipment.Slot.HANDS, new EquipSlotDef(0, 4, ResourcePaths.IMG_HANDS_SLOT));
        EQUIP_SLOT_TO_GRID.put(Equipment.Slot.FEET, new EquipSlotDef(1, 4, ResourcePaths.IMG_FEET_SLOT));
        EQUIP_SLOT_TO_GRID.put(Equipment.Slot.RING, new EquipSlotDef(2, 4, ResourcePaths.IMG_RING_SLOT));
    }

    static class EquipSlotDef {
        public final int col;
        public final int row;
        public final String path;

        public EquipSlotDef(int col, int row, String path) {
            this.col = col;
            this.row = row;
            this.path = path;
        }
    }
}
