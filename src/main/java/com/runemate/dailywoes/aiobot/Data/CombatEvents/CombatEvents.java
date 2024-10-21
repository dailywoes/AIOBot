package com.runemate.dailywoes.aiobot.Data.CombatEvents;

import com.runemate.dailywoes.aiobot.Data.AttackStyles;
import com.runemate.dailywoes.aiobot.Data.Monster;
import com.runemate.dailywoes.aiobot.Data.SpellsData;
import com.runemate.dailywoes.Bot;
import com.runemate.game.api.hybrid.entities.GameObject;
import com.runemate.game.api.hybrid.entities.Npc;
import com.runemate.game.api.hybrid.entities.Player;
import com.runemate.game.api.hybrid.input.direct.DirectInput;
import com.runemate.game.api.hybrid.input.direct.MenuAction;
import com.runemate.game.api.hybrid.local.Skill;
import com.runemate.game.api.hybrid.location.Area;
import com.runemate.game.api.hybrid.location.Coordinate;
import com.runemate.game.api.hybrid.location.navigation.Traversal;
import com.runemate.game.api.hybrid.queries.results.LocatableEntityQueryResults;
import com.runemate.game.api.hybrid.region.GameObjects;
import com.runemate.game.api.hybrid.region.Npcs;
import com.runemate.game.api.hybrid.region.Players;
import com.runemate.game.api.hybrid.util.calculations.Distance;
import com.runemate.game.api.osrs.local.SpecialAttack;
import lombok.extern.log4j.Log4j2;

import java.util.*;

import static com.runemate.dailywoes.aiobot.Data.GameObjectsData.*;
import static com.runemate.dailywoes.aiobot.Data.MonstersData.CERBERUS;
import static com.runemate.dailywoes.aiobot.Data.MonstersData.ZOMBIFIED_SPAWN;
import static com.runemate.dailywoes.aiobot.Utils.CombatUtils.*;
import static com.runemate.dailywoes.aiobot.Utils.EventUtils.*;
import static com.runemate.dailywoes.aiobot.Utils.PathingUtils.checkCoordinateForDanger;
import static com.runemate.dailywoes.aiobot.Utils.Utils.*;
import static com.runemate.game.api.osrs.local.hud.interfaces.Magic.CRUMBLE_UNDEAD;

@Log4j2
public enum CombatEvents {

    OFF_TICKING {
        public boolean setEvent(Bot bot, Player player) {
            log.info("OFFTICKING Event.");
            if(bot.getCombatVariables().getOffTickingDestination() != null && bot.getCombatVariables().isOffTicking()){
                if(!Objects.equals(player.getServerPosition(), bot.getCombatVariables().getOffTickingDestination())){
                    DirectInput.sendMovement(bot.getCombatVariables().getOffTickingDestination());
                    return true;
                }else if(bot.getCombatVariables().getOffTickingMonster().getTicks() >= 0){
                    bot.getCombatVariables().setCombatEventCase(0);
                    bot.getCombatVariables().setCombatEvent(true);
                    return true;
                }else{
                    bot.getCombatVariables().setOffTickingDestination(null);
                    bot.getCombatVariables().setOffTicking(false);
                    return false;
                }
            }
            return false;
        }
    },

    OFF_TICKING_WITH_RANGE {
        public boolean setEvent(Bot bot, Player player) {
            log.info("OFFTICKING Event.");
            if(bot.getCombatVariables().getOffTickingDestination() != null && bot.getCombatVariables().isOffTicking()){
                if(!Objects.equals(player.getServerPosition(), bot.getCombatVariables().getOffTickingDestination())){
                    DirectInput.sendMovement(bot.getCombatVariables().getOffTickingDestination());
                    return true;
                }else{
                    bot.getCombatVariables().setOffTickingDestination(null);
                    bot.getCombatVariables().setOffTicking(false);
                    return false;
                }
            }
            return false;
        }
    },

    PATHING {
        public boolean setEvent(Bot bot, Player player) {
            log.info("PATHING Event.");
            if(bot.getCombatVariables().getEventDestination() != null){
                if(!Objects.equals(player.getServerPosition(), bot.getCombatVariables().getEventDestination())){
                    regularPath(bot, player, bot.getCombatVariables().getEventDestination(), true, true);
                    return true;
                }else{
                    bot.getCombatVariables().setEventDestination(null);
                    return false;
                }
            }
            return false;
        }
    },

    YT_HURKOT_CLUMPED {
        public boolean setEvent(Bot bot, Player player) {
            List<Monster> monsters = new ArrayList<>(bot.getCombatVariables().getMonsters().stream().filter((m) -> m != null && m.getMonster() != null && !m.isIgnore() && m.isAlive()).toList());
            List<Monster> healers = new ArrayList<>(monsters.stream().filter((m) -> m != null && m.getMonster() != null && yt_hurKot.test(m)).toList());
            Npc target = null;
            SpellsData spell;

            if(healers.size() != 0){
                boolean heal = false;
                for(Monster m : healers) {
                    Coordinate mPos = m.getCurrentPos();
                    Area mArea = mPos.getArea().grow(1, 1);
                    if(healers.stream().filter((healer) -> mArea.contains(healer.getCurrentPos())).toList().size() >= 2) {
                        heal = true;
                    }
                }

                if(heal){
                    for(Monster m : healers) {
                        Area mArea = m.getCurrentPos().getArea();
                        if(monsterHasLOS(bot, m, mArea, Players.getLocal().getServerPosition())){
                            target = m.getMonster();
                            break;
                        }
                    }

                    if(target == null){
                        bot.getCombatVariables().setCombatEvent(false);
                        return false;
                    }

                    spell = SpellsData.BLOOD_BARRAGE;
                    if(Skill.MAGIC.getCurrentLevel() < spell.getSkillReq()) spell = SpellsData.BLOOD_BURST;

                    areWeUsingEventEquipment(bot, AttackStyles.NIBBLER_FREEZE, false);
                    if(SpecialAttack.isActivated()) SpecialAttack.deactivate();
//                    if(Skill.MAGIC.getCurrentLevel() < spell.getSkillReq()){
//                        String p = getPrayerPotion(bot);
//                        BooleanSupplier condition = () -> Skill.MAGIC.getCurrentLevel() < spell.getSkillReq();
//                        checkPotion(bot, condition, true, p, "Drink");
//                    }
                    prepEventConditions(bot, 2, false);
                    bot.getCombatVariables().setEventSpell(spell.getSpell());
                    bot.getCombatVariables().setEventTarget(target);
                    return true;
                }else{
                    bot.getCombatVariables().setCombatEventToggle(false);
                    bot.getCombatVariables().setCombatEvent(false);
                    return false;
                }
            }else{
                bot.getCombatVariables().setCombatEventToggle(false);
                bot.getCombatVariables().setCombatEvent(false);
                return false;
            }
        }
    },

    WALK_IN_RANGE_EVENT {
        public boolean setEvent(Bot bot, Player player) {
            prepEventDestination(bot, bot.getCombatVariables().getEventDestination());
            if (!Objects.equals(player.getServerPosition(), bot.getCombatVariables().getEventDestination())) {
                prepEventConditions(bot, 1, false);
                return true;
            } else {
                bot.getCombatVariables().setCombatEventToggle(false);
                bot.getCombatVariables().setCombatEvent(false);
                bot.getCombatVariables().setOffTicking(false);
                bot.getCombatVariables().setEventStep(0);
                return false;
            }
        }
    },

    HYDRA_P1 {
        public boolean setEvent(Bot bot, Player player) {
            if (bot.getCombatVariables().getEventStep() == 0) {
                GameObject o = GameObjects.newQuery().names(CHEMICAL_VENT_RED.getFullName()).results().first();
                if (o != null && o.getPosition() != null) {
                    setType1Event(bot, player, o.getPosition(), 6, 0, 0, false, null);
                }
            } else if (bot.getCombatVariables().getEventStep() == 1) {
                GameObject o = GameObjects.newQuery().names(CHEMICAL_VENT_GREEN.getFullName()).results().first();
                if (o != null && o.getPosition() != null) {
                    Runnable additional = () -> bot.getCombatVariables().setEventStep(2);
                    setType1Event(bot, player, o.getPosition(), 0, 0, 0, true, additional);
                }
            } else if (bot.getCombatVariables().getEventStep() == 2) {
                GameObject o = GameObjects.newQuery().names(CHEMICAL_VENT_GREEN.getFullName()).results().first();
                if (o != null && o.getPosition() != null) {
                    setType1Event(bot, player, o.getPosition(), 2, 5, 0, true, null);
                }
            }
            return false;
        }
    },

    HYDRA_P2 {
        public boolean setEvent(Bot bot, Player player) {
            if (bot.getCombatVariables().getEventStep() == 0 || bot.getCombatVariables().getEventStep() == 1) {
                GameObject o = GameObjects.newQuery().names(CHEMICAL_VENT_GREEN.getFullName()).results().first();
                if (o != null && o.getPosition() != null) {
                    Runnable additional = () -> {
                        if (bot.getCombatVariables().getSpotType() == 4) {
                            bot.getCombatVariables().setEventStep(2);
                        }
                    };
                    setType1Event(bot, player, o.getPosition(), -1, 6, 0, false, additional);
                }
            } else if (bot.getCombatVariables().getEventStep() == 2) {
                GameObject o = GameObjects.newQuery().names(CHEMICAL_VENT_GREEN.getFullName()).results().first();
                if (o != null && o.getPosition() != null) {
                    Runnable additional = () -> {
                        bot.getCombatVariables().setCombatEvent(true);
                        bot.getCombatVariables().setEventStep(3);
                        delay(250, 300);
                    };
                    setType1Event(bot, player, o.getPosition(), 1, 6, 0, false, additional);
                }
            } else if (bot.getCombatVariables().getEventStep() == 3) {
                GameObject o = GameObjects.newQuery().names(CHEMICAL_VENT_BLUE.getFullName()).results().first();
                if (o != null && o.getPosition() != null) {
                    Runnable additional = () -> {
                        bot.getCombatVariables().setCombatEvent(true);
                        bot.getCombatVariables().setEventStep(4);
                        delay(250, 300);
                    };
                    setType1Event(bot, player, o.getPosition(), -4, 6, 0, false, additional);
                }
            } else if (bot.getCombatVariables().getEventStep() == 4) {
                GameObject o = GameObjects.newQuery().names(CHEMICAL_VENT_BLUE.getFullName()).results().first();
                if (o != null && o.getPosition() != null) {
                    setType1Event(bot, player, o.getPosition(), -4, 1, 0, false, null);
                }
            }
            return false;
        }
    },

    HYDRA_P3 {
        public boolean setEvent(Bot bot, Player player) {
            List<Monster> monsters = new ArrayList<>(bot.getCombatVariables().getMonsters().stream().filter((m) -> m != null && m.getMonster() != null && !m.isIgnore() && m.isAlive()).toList());
            GameObject o = GameObjects.newQuery().names(CHEMICAL_VENT_BLUE.getFullName()).results().first();
            if (bot.getCombatVariables().getEventCounter() == 3) {
                delay(99, 100);
                bot.getCombatVariables().setEventStep(3);
            }
            if (o != null && o.getPosition() != null) {
                if (bot.getCombatVariables().getEventStep() == 0) {
                    setType1Event(bot, player, o.getPosition(), -5, 0, 0, true, null);
                } else if (bot.getCombatVariables().getEventStep() == 1) {
                    Runnable additional = () -> {
                        Npc monster = monsters.get(0).getMonster();
                        if (monster != null && monster.getServerPosition() != null) {
                            if (monster.getServerPosition().getX() >= o.getPosition().getX()) {
                                bot.getCombatVariables().setEventStep(2);
                            }
                        }
                    };
                    setType1Event(bot, player, o.getPosition(), -2, 2, 0, false, additional);
                } else if (bot.getCombatVariables().getEventStep() == 2) {
                    setType1Event(bot, player, o.getPosition(), 2, -1, 0, false, null);
                } else if (bot.getCombatVariables().getEventStep() == 3) {
                    setType1Event(bot, player, o.getPosition(), 1, -2, 0, false, null);
                }
            }
            return false;
        }
    },

    HYDRA_P4 {
        public boolean setEvent(Bot bot, Player player) {
            GameObject o = GameObjects.newQuery().names(CHEMICAL_VENT_BLUE.getFullName()).results().first();
            if (o != null && o.getPosition() != null) {
                if (bot.getCombatVariables().getEventStep() == 0) {
                    setType1Event(bot, player, o.getPosition(), 0, -1, 0, true, null);
                }
            }
            return false;
        }
    },

    CERBERUS_GHOST {
        public boolean setEvent(Bot bot, Player player) {
            List<Monster> monsters = new ArrayList<>(bot.getCombatVariables().getMonsters().stream().filter((m) -> m != null && m.getMonster() != null && !m.isIgnore() && m.isAlive()).toList());
            Monster cerberus = null;

            for (Monster m : monsters) {
                if (Objects.equals(CERBERUS.getFullName(), m.getName())) {
                    cerberus = m;
                }
            }
            //case 1
//                Npc mMelee = Npcs.newQuery().names(SUMMONED_SOUL.getName()).ids(5869).results().first();
//                Npc mRange = Npcs.newQuery().names(SUMMONED_SOUL.getName()).ids(5867).results().first();
//                Npc mMagic = Npcs.newQuery().names(SUMMONED_SOUL.getName()).ids(5868).results().first();
            if (bot.getCombatVariables().getDurationTicks() < 5) {
                bot.getCombatVariables().setEventStep(2);
            }
            if (bot.getCombatVariables().getDurationTicks() < 3) {
                bot.getCombatVariables().setEventStep(3);
            }
            if (bot.getCombatVariables().getDurationTicks() < 1) {
                bot.getCombatVariables().setEventStep(4);
            }
            if (bot.getCombatVariables().getEventStep() != 0 && bot.getCombatVariables().getEventStep() < 4) {
                LocatableEntityQueryResults<Npc> ghosts = Npcs.newQuery().names("Summoned Soul").results();
                if (cerberus != null && !ghosts.isEmpty()) {
                    ghosts.sortByDistanceFrom(new Coordinate(ghosts.get(0).getPosition().getX() - 10, ghosts.get(0).getPosition().getY(), ghosts.get(0).getPosition().getPlane()));
                    if (ghosts.get(bot.getCombatVariables().getEventStep() - 1).getId() == 5869) {
                        //set melee
                        cerberus.setAlternate(1);
                    } else if (ghosts.get(bot.getCombatVariables().getEventStep() - 1).getId() == 5867) {
                        //set range
                        cerberus.setAlternate(2);
                    } else if (ghosts.get(bot.getCombatVariables().getEventStep() - 1).getId() == 5868) {
                        //set magic
                        cerberus.setAlternate(0);
                    }
                }
            }
            return false;
        }
    },

    VORKATH_KITING {
        public boolean setEvent(Bot bot, Player player) {
            GameObject o = GameObjects.newQuery().names(EXIT_VORKATH.getFullName()).actions("Escape").results().nearest();
            if (o != null && o.getPosition() != null) {
                int[][] collisionFlags = bot.getCombatVariables().getCollisionFlags();
                for (int x = 0; x < 104; x++) {
                    for (int y = 0; y < 104; y++) {
                        if (((collisionFlags[x][y] >> 27) & 1) == 1) {
                            return false;
                        }
                    }
                }
                Coordinate pos;
                //Coordinate posLeft;
                //Coordinate posRight;
                if(bot.getConfig().DRAGON_STYLE.equals("MELEE")){
                    pos = new Coordinate(o.getPosition().getX(), o.getPosition().getY() + 8, o.getPosition().getPlane());
                    //posLeft = new Coordinate(o.getPosition().getX() - 1, o.getPosition().getY() + 8, o.getPosition().getPlane());
                    //posRight = new Coordinate(o.getPosition().getX() + 1, o.getPosition().getY() + 8, o.getPosition().getPlane());
                }else{
                    pos = new Coordinate(o.getPosition().getX(), o.getPosition().getY() + 4, o.getPosition().getPlane());
                    //posLeft = new Coordinate(o.getPosition().getX() - 1, o.getPosition().getY() + 4, o.getPosition().getPlane());
                    //posRight = new Coordinate(o.getPosition().getX() + 1, o.getPosition().getY() + 4, o.getPosition().getPlane());
                }
                if(!Objects.equals(player.getServerPosition(), pos)){
                    regularPath(bot, player, pos, false, false);
                }
//                if(!Objects.equals(player.getServerPosition(), posLeft)){
//                    regularPath(bot, player, posLeft, false, false);
//                }else if(!Objects.equals(player.getServerPosition(), posRight)){
//                    regularPath(bot, player, posRight, false, false);
//                }
            }
            return false;
        }
    },

    VORKATH_WALKING {
        public boolean setEvent(Bot bot, Player player) {
            List<Monster> monsters = new ArrayList<>(bot.getCombatVariables().getMonsters().stream().filter(vorkath).toList());
            GameObject o = GameObjects.newQuery().names(EXIT_VORKATH.getFullName()).actions("Escape").results().nearest();
            if (o != null && o.getPosition() != null) {
                if (bot.getCombatVariables().getDurationTicks() > 1) {
                    bot.getCombatVariables().setSingleStep(true);
                    bot.getRunListener().setActive(false);
                    if (Traversal.isRunEnabled()) {
                        Traversal.toggleRun();
                    }
                    Coordinate backStep = null;
                    Coordinate attackStep = null;
                    List<Coordinate> options = new ArrayList<>();
                    for(int x = 0; x <= 3; x++){
                        Coordinate c1;
                        Coordinate c2;
                        if(bot.getConfig().DRAGON_STYLE.equals("MELEE")){
                            c1 = new Coordinate(o.getPosition().getX() + x, o.getPosition().getY() + 7, o.getPosition().getPlane());
                            c2 = new Coordinate(o.getPosition().getX() + x, o.getPosition().getY() + 8, o.getPosition().getPlane());
                        }else{
                            c1 = new Coordinate(o.getPosition().getX() + x, o.getPosition().getY() + 1, o.getPosition().getPlane());
                            c2 = new Coordinate(o.getPosition().getX() + x, o.getPosition().getY() + 2, o.getPosition().getPlane());
                        }
                        if(!checkCoordinateForDanger(bot, c1) && !checkCoordinateForDanger(bot, c2)){
                            backStep = c1;
                            attackStep = c2;
                            break;
                        }
                        if(x != 0){
                            if(bot.getConfig().DRAGON_STYLE.equals("MELEE")){
                                c1 = new Coordinate(o.getPosition().getX() - x, o.getPosition().getY() + 7, o.getPosition().getPlane());
                                c2 = new Coordinate(o.getPosition().getX() - x, o.getPosition().getY() + 8, o.getPosition().getPlane());
                            }else{
                                c1 = new Coordinate(o.getPosition().getX() - x, o.getPosition().getY() + 1, o.getPosition().getPlane());
                                c2 = new Coordinate(o.getPosition().getX() - x, o.getPosition().getY() + 2, o.getPosition().getPlane());
                            }
                            if(!checkCoordinateForDanger(bot, c1) && !checkCoordinateForDanger(bot, c2)){
                                backStep = c1;
                                attackStep = c2;
                                break;
                            }
                        }
                    }
                    if (bot.getCombatVariables().getEventStep() == 2 || bot.getCombatVariables().getEventStep() == 3) {
                        if(backStep != null && attackStep != null){
                            if (Objects.equals(player.getServerPosition(), backStep)) {
                                if(
                                        player.getServerPosition().getX() == attackStep.getX() &&
                                        bot.getCombatVariables().getDIAttack() == 0 &&
                                        Skill.CONSTITUTION.getCurrentLevel() >= 50
                                ){
                                    DirectInput.send(MenuAction.forNpc(monsters.get(0).getMonster(), "Attack"));
                                    delayUntilTarget(monsters.get(0).getMonster(), 0, 100);
                                    if(monsters.get(0).getMonster().equals(player.getTarget())){
                                        bot.getCombatVariables().setDIAttack(getWeaponAttackSpeed());
                                    }
                                }else{
                                    regularPath(bot, player, attackStep, false, false);
                                }
                            }else{
                                regularPath(bot, player, backStep, false, false);
                            }
                        }else{
                            Coordinate eventPos;
                            if(bot.getConfig().DRAGON_STYLE.equals("MELEE")){
                                eventPos = bot.getCombatVariables().getEventStep() == 2 ?
                                        new Coordinate(o.getPosition().getX() + 3, o.getPosition().getY() + 7, o.getPosition().getPlane()) :
                                        new Coordinate(o.getPosition().getX() - 3, o.getPosition().getY() + 7, o.getPosition().getPlane())
                                ;
                            }else{
                                eventPos = bot.getCombatVariables().getEventStep() == 2 ?
                                        new Coordinate(o.getPosition().getX() + 3, o.getPosition().getY() + 1, o.getPosition().getPlane()) :
                                        new Coordinate(o.getPosition().getX() - 3, o.getPosition().getY() + 1, o.getPosition().getPlane())
                                ;
                            }
                            if (Distance.between(player.getServerPosition(), eventPos) < 3) {
                                if(bot.getCombatVariables().getEventStep() == 2){
                                    bot.getCombatVariables().setEventStep(3);
                                }else{
                                    bot.getCombatVariables().setEventStep(2);
                                }
                            }
                            regularPath(bot, player, eventPos, false, false);
                        }
                    }
                } else {
                    bot.getCombatVariables().setSingleStep(false);
                    bot.getRunListener().setActive(true);
                    if (!Traversal.isRunEnabled()) {
                        Traversal.toggleRun();
                    }
                    Coordinate eventPos;
                    if(bot.getConfig().DRAGON_STYLE.equals("MELEE")){
                        eventPos = new Coordinate(o.getPosition().getX(), o.getPosition().getY() + 8, o.getPosition().getPlane());
                    }else{
                        eventPos = new Coordinate(o.getPosition().getX(), o.getPosition().getY() + 4, o.getPosition().getPlane());
                    }
                    regularPath(bot, player, eventPos, false, false);
                    bot.getCombatVariables().setEventStep(0);
                }
            }
            return false;
        }
    },

    VORKATH_FREEZE {
        public boolean setEvent(Bot bot, Player player) {
            if(bot.getCombatVariables().getDICounter() >= bot.getConfig().DI_COUNTER_THRESHOLD) return false;
            if (player != null && player.getTarget() != null) {
                DirectInput.sendMovement(bot.getCombatVariables().getPPos());
                delay(45, 50);
            }

            Npc zombified_spawn = Npcs.newQuery().names(ZOMBIFIED_SPAWN.getFullName()).results().first();

            prepEventConditions(bot, 2, false);
            if (zombified_spawn != null) {
                bot.getCombatVariables().setTarget(null);
                bot.getCombatVariables().setEventSpell(CRUMBLE_UNDEAD);
                bot.getCombatVariables().setEventTarget(zombified_spawn);
            } else {
                bot.getCombatVariables().setCombatEventToggle(false);
                bot.getCombatVariables().setCombatEvent(false);
            }
            return false;
        }
    },

    VORKATH_FIREBALL {
        public boolean setEvent(Bot bot, Player player) {
            GameObject o = GameObjects.newQuery().names(EXIT_VORKATH.getFullName()).actions("Escape").results().nearest();
            if (o != null && o.getPosition() != null) {
                Random random = new Random();
                Coordinate eventPos;
                if (random.nextBoolean()) {
                    eventPos = new Coordinate(bot.getCombatVariables().getPPos().getX() + 2, bot.getCombatVariables().getPPos().getY(), bot.getCombatVariables().getPPos().getPlane());
                } else {
                    eventPos = new Coordinate(bot.getCombatVariables().getPPos().getX() - 2, bot.getCombatVariables().getPPos().getY(), bot.getCombatVariables().getPPos().getPlane());
                }
                Runnable additional = () -> bot.getCombatVariables().setEventStep(0);
                setType1Event(bot, player, eventPos, 0, 0, 0, false, additional);
            }
            return false;
        }
    },

    ADAMANT_POISON {
        public boolean setEvent(Bot bot, Player player) {
            if (bot.getCombatVariables().getProjectileType() == 5) {
                Runnable additional = () -> bot.getCombatVariables().setEventStep(0);
                setType1Event(bot, player, bot.getCombatVariables().getEventDestination(), 0, 0, 0, false, additional);
            } else {
                bot.getCombatVariables().setCombatEventToggle(false);
                bot.getCombatVariables().setCombatEvent(false);
                bot.getCombatVariables().setEventStep(0);
            }
            return false;
        }
    };

    //TODO RUNE DRAGONS

    public abstract boolean setEvent(Bot bot, Player player);
}
