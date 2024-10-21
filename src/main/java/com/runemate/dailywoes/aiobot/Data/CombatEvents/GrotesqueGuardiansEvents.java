package com.runemate.dailywoes.aiobot.Data.CombatEvents;

import com.runemate.dailywoes.Bot;
import com.runemate.dailywoes.aiobot.Utils.PathingUtils;
import com.runemate.game.api.hybrid.entities.GameObject;
import com.runemate.game.api.hybrid.entities.Npc;
import com.runemate.game.api.hybrid.entities.Player;
import com.runemate.game.api.hybrid.input.direct.DirectInput;
import com.runemate.game.api.hybrid.input.direct.MenuAction;
import com.runemate.game.api.hybrid.local.hud.interfaces.Inventory;
import com.runemate.game.api.hybrid.local.hud.interfaces.SpriteItem;
import com.runemate.game.api.hybrid.location.Coordinate;
import com.runemate.game.api.hybrid.region.GameObjects;
import com.runemate.game.api.hybrid.region.Npcs;
import lombok.extern.log4j.Log4j2;

import java.util.ArrayList;
import java.util.regex.Pattern;

import static com.runemate.dailywoes.aiobot.Data.GameObjectsData.THE_CLOISTER_BELL;
import static com.runemate.dailywoes.aiobot.Utils.CombatUtils.getMonsterArea;
import static com.runemate.dailywoes.aiobot.Utils.PathingUtils.*;
import static com.runemate.dailywoes.aiobot.Utils.Utils.delay;
import static com.runemate.dailywoes.aiobot.Utils.Utils.delayWhileMoving;

@Log4j2
public enum GrotesqueGuardiansEvents {

    P1_POSITION {
        @Override
        public boolean setEvent(Bot bot, Player player) {
            if(bot.getCombatVariables().getDICounter() >= bot.getConfig().DI_COUNTER_THRESHOLD) return false;
            GameObject o = GameObjects.newQuery().names(THE_CLOISTER_BELL.getFullName()).results().nearest();
            if(o == null) return false;
            Coordinate c = new Coordinate(o.getPosition().getX() + 2, o.getPosition().getY() - 9, o.getPosition().getPlane());
            if(!c.getArea().grow(3, 3).contains(player)){
                PathingUtils.generateAndWalkPath(bot, player.getServerPosition(), c, false, true);
                return false;
            }
            bot.getCombatVariables().setCombatEventToggle(false);
            bot.getCombatVariables().setCombatEvent(false);
            bot.getCombatVariables().setEventStep(0);
            return false;
        }
    },

    DAWN_P3 {
        @Override
        public boolean setEvent(Bot bot, Player player) {
            if(bot.getCombatVariables().getDICounter() >= bot.getConfig().DI_COUNTER_THRESHOLD) return false;
            if (checkDawnHealth()) return false;
            if (checkDawnSpheres(bot)) return false;
            bot.getCombatVariables().setCombatEventToggle(false);
            bot.getCombatVariables().setCombatEvent(false);
            bot.getCombatVariables().setEventStep(0);
            return false;
        }

        public boolean checkDawnHealth() {
            Npc dawn = Npcs.newQuery().names(Pattern.compile("Dawn")).results().nearest();
            if (dawn != null && dawn.getHealthGauge() != null && dawn.getHealthGauge().getCurrentWidth() <= 2) {
                log.info("Attempting to smash Dawn.");
                SpriteItem rockHammer = Inventory.getItems("Rock hammer").first();
                DirectInput.sendItemUseOn(rockHammer, dawn);
                delay(450, 600);
                delayWhileMoving(1200, 1200);
                delay(1050, 1200);
                return true;
            }
            return false;
        }

        public boolean checkDawnSpheres(Bot bot) {
            if (bot.getCombatVariables().getEventStep() == 1) {
                GameObject o = GameObjects.newQuery().provider(() -> bot.getCombatVariables().getEventObjects()).results().nearest();
                if (o != null) {
                    do {
                        log.info("Attempting to click Energy Sphere.");
                        DirectInput.send(MenuAction.forGameObject(o, "Absorb"));
                        delay(250, 300);
                        delayWhileMoving(250, 300);
                        delay(250, 300);
                        o = GameObjects.newQuery().names("Energy Sphere").results().nearest();
                    } while (o != null);
                    return true;
                }
            }
            return false;
        }
    },

    DUSK_EVENTS {
        @Override
        public boolean setEvent(Bot bot, Player player) {
            if(bot.getCombatVariables().getDICounter() >= bot.getConfig().DI_COUNTER_THRESHOLD) return false;
            if (checkDuskHealth()) return false;
            if (checkDuskSpecial(bot)) return false;
            bot.getCombatVariables().setCombatEventToggle(false);
            bot.getCombatVariables().setCombatEvent(false);
            bot.getCombatVariables().setEventStep(0);
            return false;
        }

        public boolean checkDuskHealth() {
            Npc dusk = Npcs.newQuery().names(Pattern.compile("Dusk")).results().nearest();
            if ((dusk != null && dusk.getHealthGauge() != null && dusk.getHealthGauge().getCurrentWidth() <= 2)) {
                log.info("Attempting to smash Dusk.");
                SpriteItem rockHammer = Inventory.getItems("Rock hammer").first();
                DirectInput.sendItemUseOn(rockHammer, dusk);
                delay(450, 600);
                delayWhileMoving(1200, 1200);
                delay(1050, 1200);
                return true;
            }
            return false;
        }

        public boolean checkDuskSpecial(Bot bot) {
            Coordinate pPos = bot.getCombatVariables().getPPos();
            int[][] collisionFlags = bot.getCombatVariables().getCollisionFlags();
            ArrayList<Coordinate> ring = new ArrayList<>(pPos.getArea().grow(1, 1).getSurroundingCoordinates());

            int flags;
            int count = 0;
            Coordinate dest = null;
            for (Coordinate c : ring) {
                flags = collisionFlags[c.getSceneOffset().getX()][c.getSceneOffset().getY()];
                if (checkDanger(flags, 29)) {
                    count++;
                } else {
                    dest = c;
                }
            }

            if (dest != null && count >= 14) {
                log.info("Attempting to escape dusk special.");
                DirectInput.sendMovement(dest);
                delay(250, 300);
                delayWhileMoving(250, 300);
                delay(1250, 1300);
                return true;
            }
            return false;
        }
    };

    public abstract boolean setEvent(Bot bot, Player player);
}
