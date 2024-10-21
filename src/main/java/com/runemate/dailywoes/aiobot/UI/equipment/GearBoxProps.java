package com.runemate.dailywoes.aiobot.UI.equipment;
import com.runemate.game.api.hybrid.local.hud.interfaces.SpriteItem;
import javafx.beans.property.*;
import lombok.Data;
import lombok.extern.log4j.Log4j2;

import java.util.List;

@Log4j2
@Data
public class GearBoxProps {
    BooleanProperty isInEdit = new SimpleBooleanProperty(false);
    StringProperty gearSet = new SimpleStringProperty("Unknown");
    IntegerProperty widthProp = new SimpleIntegerProperty(0);
    IntegerProperty heightProp = new SimpleIntegerProperty(250);

    BooleanProperty isShown = new SimpleBooleanProperty(true);
    BooleanProperty isChanged = new SimpleBooleanProperty(false);
    BooleanProperty isFailed = new SimpleBooleanProperty(false);
    BooleanProperty isSaved = new SimpleBooleanProperty(false);

    SimpleObjectProperty<List<SpriteItem>> items = new SimpleObjectProperty<>();
    String[] equipment;
    int[] itemIDs;

    public GearBoxProps(String gearName){
        getGearSet().setValue(gearName);
    }
}
