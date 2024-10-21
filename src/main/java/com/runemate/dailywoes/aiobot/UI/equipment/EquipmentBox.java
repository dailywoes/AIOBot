package com.runemate.dailywoes.aiobot.UI.equipment;

import com.runemate.dailywoes.aiobot.UI.TitledVBox;
import com.runemate.game.api.hybrid.local.hud.interfaces.SpriteItem;
import javafx.beans.property.SimpleObjectProperty;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class EquipmentBox extends TitledVBox {

    SimpleObjectProperty<List<SpriteItem>> items = new SimpleObjectProperty<>();
    String[] equipment = new String[11];

    boolean editable;

    public EquipmentBox(int width, int height, String title) {
        super(width, height, title);
    }
}
