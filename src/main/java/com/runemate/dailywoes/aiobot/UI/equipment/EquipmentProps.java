package com.runemate.dailywoes.aiobot.UI.equipment;

import javafx.beans.property.SimpleObjectProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode
public class EquipmentProps {
    SimpleObjectProperty<EquipmentBox> meleeEquipment = new SimpleObjectProperty<>();
    SimpleObjectProperty<EquipmentBox> rangeEquipment = new SimpleObjectProperty<>();
    SimpleObjectProperty<EquipmentBox> magicEquipment = new SimpleObjectProperty<>();
    SimpleObjectProperty<EquipmentBox> kalphiteEquipment = new SimpleObjectProperty<>();
    SimpleObjectProperty<EquipmentBox> kalphiteQueenP1Equipment = new SimpleObjectProperty<>();
    SimpleObjectProperty<EquipmentBox> kalphiteQueenP2Equipment = new SimpleObjectProperty<>();
    SimpleObjectProperty<EquipmentBox> dragonEquipment = new SimpleObjectProperty<>();

    SimpleObjectProperty<EquipmentBox> dagganothSupremeEquipment = new SimpleObjectProperty<>();
    SimpleObjectProperty<EquipmentBox> dagganothPrimeEquipment = new SimpleObjectProperty<>();
    SimpleObjectProperty<EquipmentBox> dagganothRexEquipment = new SimpleObjectProperty<>();

    SimpleObjectProperty<EquipmentBox> duskEquipment = new SimpleObjectProperty<>();
    SimpleObjectProperty<EquipmentBox> dawnEquipment = new SimpleObjectProperty<>();

    SimpleObjectProperty<EquipmentBox> vorkathEquipment = new SimpleObjectProperty<>();
    SimpleObjectProperty<EquipmentBox> krakenEquipment = new SimpleObjectProperty<>();
    SimpleObjectProperty<EquipmentBox> cerberusEquipment = new SimpleObjectProperty<>();
    SimpleObjectProperty<EquipmentBox> thermyEquipment = new SimpleObjectProperty<>();
    SimpleObjectProperty<EquipmentBox> hydraEquipment = new SimpleObjectProperty<>();

    SimpleObjectProperty<EquipmentBox> fightCavesEquipment = new SimpleObjectProperty<>();

    SimpleObjectProperty<EquipmentBox> infernoEquipment = new SimpleObjectProperty<>();
    SimpleObjectProperty<EquipmentBox> nibblerFreezeEquipment = new SimpleObjectProperty<>();
    SimpleObjectProperty<EquipmentBox> meleeFreezeEquipment = new SimpleObjectProperty<>();

    SimpleObjectProperty<EquipmentBox> tektonEquipment = new SimpleObjectProperty<>();
}
