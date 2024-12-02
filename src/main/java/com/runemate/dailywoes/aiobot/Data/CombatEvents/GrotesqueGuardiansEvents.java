package com.runemate.dailywoes.aiobot.Data.CombatEvents;

import com.runemate.dailywoes.Bot;
import com.runemate.dailywoes.aiobot.Data.GameData.GameObjectsData;
import com.runemate.dailywoes.aiobot.Utils.CombatUtils;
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

import static com.runemate.dailywoes.aiobot.Utils.PathingUtils.*;
import static com.runemate.dailywoes.aiobot.Utils.Utils.delay;
import static com.runemate.dailywoes.aiobot.Utils.Utils.delayWhileMoving;

@Log4j2
public enum GrotesqueGuardiansEvents {

    P1_POSITION {
        @Override
        public void setEvent(Bot bot, Player player) {
            if(bot.getCombatVariables().getDICounter() >= bot.getConfig().DI_COUNTER_THRESHOLD) return;
            GameObject o = GameObjects.newQuery().names(GameObjectsData.getGameObject("THE_CLOISTER_BELL").getName()).results().nearest();
            if(o == null) return;
            Coordinate c = new Coordinate(o.getPosition().getX() + 2, o.getPosition().getY() - 9, o.getPosition().getPlane());
            if(!c.getArea().grow(3, 3).contains(player)){
                PathingUtils.generateAndWalkPath(bot, player.getServerPosition(), c, false, true);
                return;
            }
            bot.getCombatVariables().setCombatEventToggle(false);
            bot.getCombatVariables().setCombatEvent(false);
            bot.getCombatVariables().setEventStep(0);
        }
    },

    DAWN_P3 {
        @Override
        public void setEvent(Bot bot, Player player) {
            if(bot.getCombatVariables().getDICounter() >= bot.getConfig().DI_COUNTER_THRESHOLD) return;
            if (checkDawnHealth()) return;
            if (checkDawnSpheres(bot)) return;
            CombatUtils.noCombatEvent(bot);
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
                    //do {
                        log.info("Attempting to click Energy Sphere.");
                        DirectInput.send(MenuAction.forGameObject(o, "Absorb"));
                        delay(250, 300);
                        delayWhileMoving(250, 300);
                        delay(250, 300);
                        o = GameObjects.newQuery().names("Energy Sphere").results().nearest();
                    //} while (o != null);
                    return true;
                }
            }
            return false;
        }
    },

    DUSK_P4 {
        @Override
        public void setEvent(Bot bot, Player player) {
            if(bot.getCombatVariables().getDICounter() >= bot.getConfig().DI_COUNTER_THRESHOLD) return;
            if (checkDuskSpecial(bot)) return;
            if (checkDuskHealth()) return;
            CombatUtils.noCombatEvent(bot);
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
            if(bot.getCombatVariables().getEventStep() != 1) return false;

            Coordinate pPos = bot.getCombatVariables().getPPos();
            int[][] collisionFlags = bot.getCombatVariables().getCollisionFlags();
            ArrayList<Coordinate> ring = new ArrayList<>(pPos.getArea().grow(16, 16).getCoordinates());

            Coordinate dest = null;
            int flags;

            int minX = 99999;
            int minY = 99999;
            int maxX = 0;
            int maxY = 0;
            for (Coordinate c : ring) {
                flags = collisionFlags[c.getSceneOffset().getX()][c.getSceneOffset().getY()];
                if (checkDanger(flags, 28)) {
                    if(c.getSceneOffset().getX() < minX) minX = c.getSceneOffset().getX();
                    if(c.getSceneOffset().getX() > maxX) maxX = c.getSceneOffset().getX();
                    if(c.getSceneOffset().getY() < minY) minY = c.getSceneOffset().getY();
                    if(c.getSceneOffset().getY() > maxY) maxY = c.getSceneOffset().getY();
                }
            }

            log.info("minX: {}, minY: {}, maxX: {}, maxY: {}", minX, minY, maxX, maxY);

            for (Coordinate c : ring) {
                flags = collisionFlags[c.getSceneOffset().getX()][c.getSceneOffset().getY()];
                if((c.getSceneOffset().getX() == minX || c.getSceneOffset().getX() == maxX)
                && (c.getSceneOffset().getY() > minY && c.getSceneOffset().getY() < maxY)) {
                    if (!checkDanger(flags, 28)) {
                        dest = c;
                    }else {
                        log.info("Not this tile, we should see 11 of these");
                    }
                }else if((c.getSceneOffset().getY() == minY || c.getSceneOffset().getY() == maxY)
                && (c.getSceneOffset().getX() > minX && c.getSceneOffset().getX() < maxX)) {
                    if (!checkDanger(flags, 28)) {
                        dest = c;
                    }else {
                        log.info("Not this tile, we should see 11 of these");
                    }
                }
            }

            if (dest != null) {
                log.info("Attempting to escape dusk special.");
                DirectInput.sendMovement(dest);
                delay(250, 300);
                delayWhileMoving(250, 300);
                delay(1250, 1300);

                bot.getCombatVariables().setEventStep(0);
                return true;
            }
            return false;
        }
    };

    public abstract void setEvent(Bot bot, Player player);
}
