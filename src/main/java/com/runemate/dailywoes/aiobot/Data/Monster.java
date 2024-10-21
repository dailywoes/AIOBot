package com.runemate.dailywoes.aiobot.Data;

import com.runemate.game.api.hybrid.entities.Npc;
import com.runemate.game.api.hybrid.location.Area;
import com.runemate.game.api.hybrid.location.Coordinate;
import com.runemate.game.api.osrs.local.hud.interfaces.Prayer;
import lombok.Data;

@Data
public class Monster implements Cloneable {
    Npc monster;
    Coordinate currentPos;
    Coordinate nextPos;
    Area area;
    int ticks;
    int alternate;
    boolean delay;//
    boolean LOS;//
    boolean tag;//
    boolean stuck;
    boolean frozen;
    boolean alive;//
    boolean ignore;
    boolean isMoving;
    String name;//
    int index;
    int id;
    int length;//
    int LOSTicks;//
    int deathTicks;//
    int ignoreTicks;
    int lastLOSTicks;//
    Prayer prayerOverride;//
    int hp;

    @Override
    public Monster clone() {
        try {
            Monster clone = (Monster) super.clone();
            // TODO: copy mutable state here, so the clone can't change the internals of the original
            return clone;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError();
        }
    }
}
