package com.runemate.dailywoes.aiobot.UI.bosses;

import javafx.beans.property.SimpleBooleanProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode
public class BossesProps {
    SimpleBooleanProperty kalphite = new SimpleBooleanProperty(false);
    SimpleBooleanProperty kbd = new SimpleBooleanProperty(false);
    SimpleBooleanProperty kings = new SimpleBooleanProperty(false);
    SimpleBooleanProperty vorkath = new SimpleBooleanProperty(false);
    SimpleBooleanProperty grotesque = new SimpleBooleanProperty(false);
    SimpleBooleanProperty kraken = new SimpleBooleanProperty(false);
    SimpleBooleanProperty cerberus = new SimpleBooleanProperty(false);
    SimpleBooleanProperty thermy = new SimpleBooleanProperty(false);
    SimpleBooleanProperty hydra = new SimpleBooleanProperty(false);
}
