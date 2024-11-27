package com.runemate.dailywoes.aiobot.UI.general;

import com.runemate.dailywoes.aiobot.Data.SettingsData.BankTeleport.BankTeleport;
import com.runemate.dailywoes.aiobot.Data.Banks;
import com.runemate.dailywoes.aiobot.Data.SettingsData.DragonStyle.DragonStyle;
import com.runemate.dailywoes.aiobot.Data.SettingsData.HouseTeleport.HouseTeleport;
import com.runemate.dailywoes.aiobot.Data.SettingsData.Prayers.MagicPrayers;
import com.runemate.dailywoes.aiobot.Data.SettingsData.Prayers.MeleePrayers;
import com.runemate.dailywoes.aiobot.Data.SettingsData.Prayers.RangePrayers;
import com.runemate.dailywoes.aiobot.Data.SettingsData.RunePouch.RunePouch;
import com.runemate.dailywoes.aiobot.Data.SettingsData.SlayerHelmet.SlayerHelmet;
import com.runemate.dailywoes.aiobot.Data.SettingsData.SlayerMaster.SlayerMaster;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleStringProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode
public class GeneralProps {
    SimpleStringProperty bank = new SimpleStringProperty(Banks.VARROCK_WEST.toString());
    SimpleBooleanProperty usingHouse = new SimpleBooleanProperty(false);
    SimpleStringProperty bankTeleport = new SimpleStringProperty(BankTeleport.VARROCK_TELEPORT.toString());
    SimpleStringProperty houseTeleport = new SimpleStringProperty(HouseTeleport.TELEPORT_TO_HOUSE.toString());
    SimpleBooleanProperty usingTeleportTabs = new SimpleBooleanProperty(false);

    SimpleStringProperty slayerMaster = new SimpleStringProperty(SlayerMaster.KONAR_QUO_MATEN.toString());
    SimpleStringProperty slayerHelmet = new SimpleStringProperty(SlayerHelmet.NONE.toString());

    SimpleStringProperty runePouch = new SimpleStringProperty(RunePouch.NONE.toString());
    SimpleStringProperty dragonStyle = new SimpleStringProperty(DragonStyle.MELEE.toString());

    SimpleBooleanProperty thralls = new SimpleBooleanProperty(false);
    SimpleBooleanProperty flicking = new SimpleBooleanProperty(false);
    SimpleBooleanProperty emptyPotions = new SimpleBooleanProperty(false);
    SimpleBooleanProperty useLootBrews = new SimpleBooleanProperty(false);

    SimpleStringProperty meleeBoost = new SimpleStringProperty(MeleePrayers.NONE.toString());
    SimpleStringProperty rangeBoost = new SimpleStringProperty(RangePrayers.NONE.toString());
    SimpleStringProperty magicBoost = new SimpleStringProperty(MagicPrayers.NONE.toString());
}
