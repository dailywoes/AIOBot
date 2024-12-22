package com.runemate.dailywoes.aiobot.Utils;

import com.runemate.dailywoes.Bot;
import com.runemate.dailywoes.aiobot.Data.*;
import com.runemate.dailywoes.aiobot.Data.GameData.*;
import com.runemate.dailywoes.aiobot.Data.SettingsData.AttackStyles.AttackStyles;
import com.runemate.dailywoes.scripts.*;
import com.runemate.game.api.hybrid.entities.GameObject;
import com.runemate.game.api.hybrid.entities.Npc;
import com.runemate.game.api.hybrid.entities.Player;
import com.runemate.game.api.hybrid.entities.definitions.ItemDefinition;
import com.runemate.game.api.hybrid.entities.definitions.NpcDefinition;
import com.runemate.game.api.hybrid.entities.status.CombatGauge;
import com.runemate.game.api.hybrid.input.direct.DirectInput;
import com.runemate.game.api.hybrid.input.direct.MenuAction;
import com.runemate.game.api.hybrid.local.Camera;
import com.runemate.game.api.hybrid.local.Skill;
import com.runemate.game.api.hybrid.local.hud.interfaces.Equipment;
import com.runemate.game.api.hybrid.local.hud.interfaces.SpriteItem;
import com.runemate.game.api.hybrid.location.Area;
import com.runemate.game.api.hybrid.location.Coordinate;
import com.runemate.game.api.hybrid.region.Players;
import com.runemate.game.api.hybrid.util.calculations.Distance;
import com.runemate.game.api.osrs.local.hud.interfaces.Prayer;
import com.runemate.game.api.script.Execution;
import lombok.extern.log4j.Log4j2;

import java.util.*;
import java.util.function.Predicate;

import static com.runemate.dailywoes.aiobot.Data.CombatEvents.CombatEvents.*;
import static com.runemate.dailywoes.aiobot.Data.CombatEvents.GrotesqueGuardiansEvents.*;
import static com.runemate.dailywoes.aiobot.Data.CombatEvents.InfernoEvents.*;
import static com.runemate.dailywoes.aiobot.Utils.EquipmentUtils.*;
import static com.runemate.dailywoes.aiobot.Utils.PathingUtils.*;
import static com.runemate.dailywoes.aiobot.Utils.Utils.*;

@Log4j2
public class CombatUtils {

    public static final int MULTI_COMBAT_VARBIT = 4605;
    public static final int MULTI_COMBAT_VALUE = 1;

    public static Monster findNearestMonster(Player player, List<Monster> monsters) {
        Monster nearest = null;
        try {
            nearest = monsters.stream()
                    .min((m1, m2) -> Double.compare(
                            Objects.requireNonNull(m1.getNpc().getPosition()).distanceTo(player.getPosition()),
                            Objects.requireNonNull(m2.getNpc().getPosition()).distanceTo(player.getPosition())
                    )).orElse(null);
        } catch(NullPointerException ignored){}
        return nearest;
    }

    public static List<Monster> getAvailableMonsters(Bot bot) {
        List<Monster> monsters = new ArrayList<>(bot.getCombatVariables().getMonsters());
        return monsters.stream().filter(CombatUtils::isValidMonster).toList();
    }

    public static List<Monster> getAvailableTaskMonsters(Bot bot) {
        return getAvailableMonsters(bot).stream()
                .filter((m) ->
                        bot.getCombatVariables()
                        .getPrayerPriority()
                        .contains(m.getId())
                ).toList();
    }

    public static List<Monster> getAvailableMonstersTargetingPlayer(Bot bot, Player player) {
        log.info("available monsters are: {}", getAvailableMonsters(bot));
        return getAvailableMonsters(bot).stream()
                .filter((m) -> m.getNpc().getTarget() != null
                        && m.getNpc().getTarget().equals(player))
                .toList();
    }

    public static List<Monster> getAvailableMonstersTargetingNobody(Bot bot) {
        log.info("available monsters are: {}", getAvailableMonsters(bot));
        return getAvailableMonsters(bot).stream()
                .filter((m) -> m.getNpc().getTarget() == null)
                .toList();
    }

    public static List<Monster> getAggressiveMonsters(Bot bot, List<Monster> monsters) {
        log.info("available monsters are: {}", getAvailableMonsters(bot));
        return monsters.stream()
                .filter((m) -> m.getMonster().isAggressive())
                .toList();
    }

    public static List<Monster> getNearbySlayerMonsters(Bot bot, List<Monster> monsters){
        String slayerMonsterLocation = bot.getSlayerVariables().getTask().getLocation();
        String slayerMonsterKey = bot.getSlayerVariables().getTask().getMonster();

        SlayerMonsterData.SlayerMonster slayerMonster = SlayerMonsterData.getMonster(slayerMonsterKey);
//
//        log.info("Slayer monster is: {}", slayerMonster);
//        log.info("Slayer monster full name is: {}", slayerMonster.getName(slayerMonsterLocation));

        return monsters.stream().filter((monster) ->
                Objects.equals(
                        monster.getMonster().getName(),
                        slayerMonster.getName(slayerMonsterLocation)
                )
        ).toList();
    }

    public static boolean isValidMonster(Monster m) {
        return m != null &&
                m.getNpc() != null &&
                m.getNpc().getName() != null &&
                m.getNpc().getLevel() != -1 &&
                m.getMonster() != null &&
                !m.getIgnore() &&
                m.isAlive();
    }

    public static boolean isNibbler(Monster monster) {
        return monster.getId() == 7691;
    }

    public static Coordinate vorkathPosByStyle(Bot bot, Coordinate c) {
        int offset = bot.getConfig().DRAGON_STYLE.equals("MELEE") ? 8 : 4;
        return new Coordinate(c.getX(), c.getY() + offset, c.getPlane());
    }

    public static Area getMonsterArea(Monster monster) {
        if(monster == null) return null;

        Coordinate mPos = monster.getNpc().getServerPosition();
        return getMonsterAreaFromPos(monster, mPos);
    }

    public static Area getMonsterArea(Monster monster, Coordinate mPos) {
        if(monster == null) return null;

        return getMonsterAreaFromPos(monster, mPos);
    }

    public static Area getMonsterAreaFromPos(Monster monster, Coordinate mPos) {
        NpcDefinition mDef = monster.getNpc().getActiveDefinition();
        String mName = monster.getName();

        if (mDef == null || mName == null || mPos == null) return null;

        int mLength = monster.getLength();
        return returnMonsterArea(mPos, mLength);
    }

    public static Area returnMonsterArea(Coordinate mPos, int length){
        if(length == 1) return new Area.Rectangular(mPos);
        return new Area.Rectangular(mPos, createNewCoordinate(new String[]{
                Integer.toString(mPos.getX() + length - 1),
                Integer.toString(mPos.getY() + length - 1),
                Integer.toString(mPos.getPlane())}));
    }

    public static Monster createNewMonster(Npc newMonster) throws NullPointerException{
        MonstersData.Monster mData = MonstersData.getMonster(convertName(newMonster.getName()));
        Monster m = new Monster();
        m.setTicks(-1);
        m.setLOS(true);
        m.setAlive(true);
        m.setMoving(false);
        m.setMonster(mData);
        m.setNpc(newMonster);
        m.setDoubleAttack(false);
        m.setPrayerOverride(null);
        m.setId(newMonster.getId());
        m.setArea(getMonsterArea(m));
        m.setName(newMonster.getName());
        m.setIndex(newMonster.getIndex());
        m.setNextPos(newMonster.getServerPosition());
        m.setCurrentPos(newMonster.getServerPosition());
        m.setLength(newMonster.getDefinition().getAreaEdgeLength());

        m.setTagged(false);
        //TODO tag
        //m.setTag(mData.isTag());
        m.setTag(false);

        m.setHp(m.getNpc().getActiveDefinition().getCombatLevels().get(Skill.CONSTITUTION));
        return m;
    }

//    public static boolean monsterHasLOS(Bot bot, Monster monster, Area mArea, Coordinate dest) {
//        Coordinate mSearch = findMonsterSearchCoordinate(bot, monster, mArea, dest);
//        return hasLOS(bot, mSearch, dest);
//    }
//
//    public static boolean hasLOS(Bot bot, Coordinate mSearch, Coordinate dest) {
//        //if(!(dest.getX() == 3186 && dest.getY() == 3434)) return false;
//
//        int[][] collisionFlags = bot.getCombatVariables().getCollisionFlags();
//
//        ArrayList<Coordinate> path = new ArrayList<>();
//
//        int dX = dest.getX() - mSearch.getX();
//        int dY = dest.getY() - mSearch.getY();
//        int x = mSearch.getX();
//        int y = mSearch.getY();
//        int p = 2*dY - dX;
//
//
////        log.info("start: " + mSearch);
////        log.info("dest: " + dest);
//
//        //path.add(mSearch);
//        while(x<dest.getX()) {
//            if(p>=0) {
//                path.add(new Coordinate(x, y, dest.getPlane()));
//                y = y + 1;
//                p = p + (2*dY) - (2*dX);
//            } else {
//                path.add(new Coordinate(x, y, dest.getPlane()));
//                p = p + (2*dY);
//            }
//            x = x + 1;
//        }
//        if(!path.contains(mSearch)) path.add(0, mSearch);
//        path.add(dest);
//
//        log.info(path);
//
//
//        for(Coordinate c : path){
//            if(path.indexOf(c) == path.size() - 1) break;
//            Coordinate next = path.get(path.indexOf(c) + 1);
//            int xDif = c.getX() - next.getX();
//            int yDif = c.getY() - next.getY();
//
//            int direction = -1;
//            if(xDif == -1 && yDif ==  1) direction = 0;
//            if(xDif ==  0 && yDif ==  1) direction = 1;
//            if(xDif ==  1 && yDif ==  1) direction = 2;
//            if(xDif ==  1 && yDif ==  0) direction = 3;
//            if(xDif ==  1 && yDif == -1) direction = 4;
//            if(xDif ==  0 && yDif == -1) direction = 5;
//            if(xDif == -1 && yDif == -1) direction = 6;
//            if(xDif == -1 && yDif ==  0) direction = 7;
//
////            log.info("Next X: " + next.getX());
////            log.info("Next Y: " + next.getY());
////            log.info("Direction: " + direction);
//
//            if(direction != -1){
//                int flags = collisionFlags[next.getSceneOffset().getX()][next.getSceneOffset().getY()];
//                //if(!checkTraversible(new Coordinate(curX, curY, z), direction, flags)) return false;
//                if(!checkLineOfSight(next, direction, flags, collisionFlags)) return false;
//            }
//        }
//        return true;
//    }

    public static boolean monsterHasLOS(Bot bot, Monster monster, Area mArea, Coordinate dest) {
        Coordinate mSearch = findMonsterSearchCoordinate(bot, monster, mArea, dest);
        return hasLOS(bot, mSearch, dest);
    }

    public static boolean hasLOS(Bot bot, Coordinate mSearch, Coordinate dest) {
        int[][] collisionFlags = bot.getCombatVariables().getCollisionFlags();

        //if(!(dest.getX() >= mSearch.getX() && dest.getY() >= mSearch.getY())) return false;

        LineOfSight LOS = new LineOfSight(
                mSearch.getX(), mSearch.getY(),
                dest.getX(), dest.getY(),
                dest.getPlane()
        );

        return LOS.hasLineOfSight(collisionFlags);
    }

    public static Coordinate findMonsterSearchCoordinate(Bot bot, Monster monster, Area mArea, Coordinate pPos) {
        MonsterBounds bounds = getMonsterBounds(monster, mArea);
        int z = monster.getCurrentPos().getPlane();
        int pX = pPos.getX();
        int pY = pPos.getY();

        // Monster directly north/south of player
        Integer searchX = getAlignedX(mArea, pX);
        if(searchX != null) return new Coordinate(searchX, pY > bounds.maxY ? bounds.maxY : bounds.minY, z);

        // Monster directly east/west of player
        Integer searchY = getAlignedY(mArea, pY);
        if(searchY != null) return new Coordinate(pX > bounds.maxX ? bounds.maxX : bounds.minX, searchY, z);

        // Monster at diagonal
        return getDiagonalSearchCoordinate(bounds, pX, pY, z);
    }

    private static MonsterBounds getMonsterBounds(Monster monster, Area mArea) {
        int minX = Integer.MAX_VALUE;
        int minY = Integer.MAX_VALUE;

        for (Coordinate c : mArea.getCoordinates()) {
            minX = Math.min(minX, c.getX());
            minY = Math.min(minY, c.getY());
        }

        int l = monster.getLength();
        return new MonsterBounds(minX, minY, minX + l - 1, minY + l - 1);
    }

    private static Integer getAlignedX(Area mArea, int pX) {
        try{
            return mArea.getCoordinates().stream()
                    .filter(c -> c.getX() == pX)
                    .findFirst()
                    .orElseThrow(() -> new IllegalStateException("No matching coordinate found"))
                    .getX();
        }catch(IllegalStateException e){
            return null;
        }
    }

    private static Integer getAlignedY(Area mArea, int pY) {
        try{
            return mArea.getCoordinates().stream()
                    .filter(c -> c.getY() == pY)
                    .findFirst()
                    .orElseThrow(() -> new IllegalStateException("No matching coordinate found"))
                    .getY();
        }catch(IllegalStateException e){
            return null;
        }
    }

    private record MonsterBounds(int minX, int minY, int maxX, int maxY) {}

    private static Coordinate getDiagonalSearchCoordinate(MonsterBounds bounds, int pX, int pY, int z) {
        int searchX;
        int searchY;

        if (pX < bounds.minX && pY > bounds.maxY) {
            // Northwest
            searchX = bounds.minX;
            searchY = bounds.maxY;
        } else if (pX > bounds.maxX && pY > bounds.maxY) {
            // Northeast
            searchX = bounds.maxX;
            searchY = bounds.maxY;
        } else if (pX > bounds.maxX && pY < bounds.minY) {
            // Southeast
            searchX = bounds.maxX;
            searchY = bounds.minY;
        } else {
            // Southwest
            searchX = bounds.minX;
            searchY = bounds.minY;
        }

        return new Coordinate(searchX, searchY, z);
    }


    public static boolean attackPriority(Bot bot, Player player, boolean inLOS, boolean inRange){
        List<Monster> monsters = getAvailableMonsters(bot);
        if (monsters.isEmpty()) return false;

        log.info("Possible targets is: {}", monsters.toArray());

        Monster highestPriorityTarget = findHighestPriorityTarget(bot, player, monsters, inLOS, inRange);
        if (highestPriorityTarget == null) return false;

        log.info("Highest priority target is: {}", highestPriorityTarget);

        bot.getCombatVariables().setTarget(highestPriorityTarget);
        return isTargetValid(highestPriorityTarget);
    }

    private static boolean isTargetValid(Monster target) {
        return target.getNpc().getServerPosition() != null &&
                (target.getNpc().getServerPosition().isReachable() || usingRangeWeapon() || usingMagicWeapon());
    }

    private static Monster findHighestPriorityTarget(Bot bot, Player player, List<Monster> monsters, boolean inLOS, boolean inRange) {
        Monster currentTarget = bot.getCombatVariables().getTarget();

        for (Monster potentialTarget : monsters) {
            //log.info("Checking potential target: {}", potentialTarget.toString());
            //Is the monster a priority target
            if (!isPriorityTarget(bot, potentialTarget)) continue;

            //log.info("Monster is a priority target");

            //Do we care about LOS and does the monster have LOS
            if (!isTargetInSight(potentialTarget, inLOS)) continue;

            //log.info("Monster has LOS");

            //Do we care about being in range and are we in range
            if(!isTargetInRange(potentialTarget, player, inRange)) continue;

            //log.info("Monster is in range");

            currentTarget = updateTargetIfBetter(bot, player, currentTarget, potentialTarget);
            //log.info("After checking, new target is: {}", currentTarget.toString());
        }

        return currentTarget;
    }

    private static Monster updateTargetIfBetter(Bot bot, Player player, Monster currentTarget, Monster newTarget) {
        if (!isValidMonster(currentTarget)) return newTarget;

        int currentPriority = bot.getCombatVariables().getAttackPriority().indexOf(currentTarget.getId());
        int newPriority = bot.getCombatVariables().getAttackPriority().indexOf(newTarget.getId());

        log.info("current target: {}, new possible target: {}", currentTarget.getName(), newTarget.getName());

        if (newPriority < currentPriority) {
            return newTarget;
        }

        if (Objects.equals(newTarget.getName(), currentTarget.getName())) {
            if(isCloserTarget(player, newTarget, currentTarget)) return newTarget;
        }

        return currentTarget;
    }


    private static boolean isCloserTarget(Player player, Monster newTarget, Monster currentTarget) {
        return Distance.between(player.getServerPosition(), newTarget.getCurrentPos()) <
                Distance.between(player.getServerPosition(), currentTarget.getNpc().getServerPosition());
    }

    //Is the monster a priority target
    private static boolean isPriorityTarget(Bot bot, Monster monster) {
        if(monster == null) return false;
        return bot.getCombatVariables().getAttackPriority().contains(monster.getId());
    }

    //Are we in range of the monster and have LOS of the monster
    private static boolean isTargetInRange(Monster monster, Player player, Boolean inRange) {
        if(!inRange) return true;

        if(monster.getArea() == null || monster.getArea().getArea() == null) return false;
        return isCoordinateInArea(monster.getArea(), player.getServerPosition(), getWeaponRange());
    }

    //Do we care about LOS and does the monster have LOS
    private static boolean isTargetInSight(Monster monster, Boolean inLOS){
        return !inLOS || monster.isLOS();
    }

    //Are we using a range weapon
    public static boolean usingRangeWeapon(){
        SpriteItem weapon = Equipment.getItemIn(Equipment.Slot.WEAPON);
        if(weapon == null) return false;
        if(weapon.getDefinition() == null) return false;

        return ItemsData.getItem(convertName(weapon.getDefinition().getName())).isRangeWeapon();
    }

    //Are we using a mage weapon
    public static boolean usingMagicWeapon(){
        SpriteItem weapon = Equipment.getItemIn(Equipment.Slot.WEAPON);
        if(weapon == null) return false;
        if(weapon.getDefinition() == null) return false;

        return ItemsData.getItem(convertName(weapon.getDefinition().getName())).isMagicWeapon();
    }

    public static String getAttackPotion(Bot bot) {
        if(bot.getConfig().MELEE_POTION == null) return "";
        return Objects.equals(bot.getConfig().MELEE_POTION, "SUPER_SET") ? "SUPER_ATTACK" : bot.getConfig().MELEE_POTION;
    }

    public static String getStrengthPotion(Bot bot) {
        if(bot.getConfig().MELEE_POTION == null) return "";
        return Objects.equals(bot.getConfig().MELEE_POTION, "SUPER_SET") ? "SUPER_STRENGTH" : bot.getConfig().MELEE_POTION;
    }

    public static String getDefencePotion(Bot bot) {
        if(bot.getConfig().MELEE_POTION == null) return "";
        return Objects.equals(bot.getConfig().MELEE_POTION, "SUPER_SET") ? "SUPER_DEFENCE" : bot.getConfig().MELEE_POTION;
    }

    public static String getRangedPotion(Bot bot) {
        if(bot.getConfig().RANGE_POTION == null) return "";
        return bot.getConfig().RANGE_POTION;
    }

    public static String getMagicPotion(Bot bot) {
        if(bot.getConfig().MAGIC_POTION == null) return "";
        return bot.getConfig().MAGIC_POTION;
    }

    public static String getPrayerPotion(Bot bot) {
        if(bot.getConfig().RESTORE_POTION == null) return "";
        return bot.getConfig().RESTORE_POTION;
    }

    public static String getAntipoisonPotion(Bot bot) {
        if(bot.getConfig().ANTIPOISON_POTION == null) return "";
        return bot.getConfig().ANTIPOISON_POTION;
    }

    public static String getAntifirePotion(Bot bot) {
        if(bot.getConfig().ANTIFIRE_POTION == null) return "";
        return bot.getConfig().ANTIFIRE_POTION;
    }

    public static String getEnergyPotion(Bot bot) {
        if(bot.getConfig().ENERGY_POTION == null) return "";
        return bot.getConfig().ENERGY_POTION;
    }

    //TODO CLEAN THIS UP
    public static void checkForSameTickDangers(Bot bot, Player player, Area safeArea){
        //TODO?
        List<Monster> monsters = new ArrayList<>(bot.getCombatVariables().getMonsters().stream().filter((m) -> m != null && m.getMonster() != null && !m.getIgnore() && m.isAlive() && !jal_nib.test(m) && !jal_mejRah.test(m) && !jal_ak_mini.test(m)).toList());
        List<Monster> dangerousMonsters = new ArrayList<>();
        for (Monster monster : monsters) {
            if (monster.getMonster() == null) continue;

            int monsterTicks = monster.getTicks();
            if (monster.getId() == 7693 && monsterTicks >= 3) {
                monsterTicks = monsterTicks - 3;
            }

            //TODO clean this up lol
            if (monsterTicks <= 1) continue;
            if (monsterTicks >= 3) continue;
            if (!monster.getMonster().isDangerous()) continue;

            int monsterAttackRange = monster.getAttackRange();
            if (monsterAttackRange <= 4) {
                if (monsterNotInReach(bot, monster, monsterAttackRange)) continue;
            }

            //Does monster have LOS
            if (!monster.isLOS()) continue;
            dangerousMonsters.add(monster);
        }

        if (dangerousMonsters.size() <= 1) {
            bot.getCombatVariables().setCombatEvent(false);
            return;
        }

        log.info("dangerousMonsters is: {}", dangerousMonsters);

        Coordinate occupiedInRange = null;
        List<Coordinate> occupied = new ArrayList<>(getMonsterOccupiedCoordinates(dangerousMonsters, false));
        for (Coordinate c : occupied) {
            if (Players.getLocal().getServerPosition().getArea().grow(5, 5).contains(c)) {
                occupiedInRange = c;
            }
        }

        if (occupiedInRange == null) {
            bot.getCombatVariables().setCombatEvent(false);
            return;
        }


        Monster nearest = null;
        for (Monster monster : dangerousMonsters) {
            if (monster.getArea().contains(occupiedInRange)) {
                nearest = monster;
            }
        }

        if (nearest == null) {
            bot.getCombatVariables().setCombatEvent(false);
            return;
        }

        Area mArea = getMonsterArea(nearest);

        if (mArea == null) {
            bot.getCombatVariables().setCombatEvent(false);
            return;
        }

        Coordinate safeTile = mArea.getCenter();
        if(!safeArea.contains(safeTile)){
            for(Coordinate c : mArea.getCoordinates()){
                if(safeArea.contains(c)) safeTile = c;
            }
        }
        if(!safeArea.contains(safeTile)){
            bot.getCombatVariables().setCombatEventToggle(false);
            bot.getCombatVariables().setCombatEvent(false);
            bot.getCombatVariables().setEventStep(0);
        }
        else if (!Objects.equals(player.getServerPosition(), safeTile)) {
            log.info("offticking event!");
            bot.getCombatVariables().setOffTicking(true);
            bot.getCombatVariables().setOffTickingMonster(nearest);
            bot.getCombatVariables().setOffTickingDestination(safeTile);
        } else {
            bot.getCombatVariables().setCombatEventToggle(false);
            bot.getCombatVariables().setCombatEvent(false);
            bot.getCombatVariables().setEventStep(0);
        }
    }


//    public static void checkJadChallengesEvents(CombatBot bot, Player player) {
//        List<Monster> monsters = new ArrayList<>(bot.getCombatVariables().getMonsters2().stream().filter((m) -> m.getMonster() != null && m.isAlive()).toList());
//        if (bot.getSlayerVariables().getBoss() == Bosses.JALTOK_JAD) {
//            if(monsters.stream().anyMatch(yt_hurKot)){
//                log.info("Checking for YT_HURKOT_CLUMPED Event.");
//                if(YT_HURKOT_CLUMPED.setEvent(bot, player)) return;
//            }
//        }
//    }

    public static void checkGrotesqueGuardiansEvents(Bot bot, Player player) {
        List<Monster> monsters = CombatUtils.getAvailableMonsters(bot);
        if(monsters.stream().anyMatch(dawnP1)) {
            P1_POSITION.setEvent(bot, player);
        } else if (monsters.stream().anyMatch(dawnP3)) {
            log.info("Checking for DAWN_P3 Event.");
            DAWN_P3.setEvent(bot, player);
        } else if (monsters.stream().anyMatch(duskP4)) {
            log.info("Checking for DUSK_P4 Event.");
            DUSK_P4.setEvent(bot, player);
        }
//        log.info("Checking for OFF_TICKING Event.");
//        checkForSameTickDangers(bot, player, player.getServerPosition().getArea().grow(10, 10));
//
//        log.info("Checking for OFF_TICKING Event.");
//        OFF_TICKING.setEvent(bot, player);
    }



    public static void checkVorkathEvents(Bot bot, Player player) {
        List<Monster> monsters = CombatUtils.getAvailableMonsters(bot);
        if (monsters.stream().anyMatch(vorkath) && bot.getCombatVariables().getEventStep() == 1) {
            log.info("VORKATH_FREEZE Event");
            //TODO
            //VORKATH_FREEZE.setEvent(bot, player);
        } else if (monsters.stream().anyMatch(vorkath) && (bot.getCombatVariables().getEventStep() == 2 || bot.getCombatVariables().getEventStep() == 3)) {
            log.info("VORKATH_WALKING Event");
            VORKATH_WALKING.setEvent(bot, player);
        }else{
            log.info("VORKATH_START Event");
            VORKATH_KITING.setEvent(bot, player);
            noCombatEvent(bot);
        }
    }

    public static void checkCerberusEvents(Bot bot, Player player) {
        List<Monster> monsters = CombatUtils.getAvailableMonsters(bot);
        if (monsters.stream().anyMatch(cerberus)) {
            log.info("Checking for CERBERUS_GHOST Event.");
            CERBERUS_GHOST.setEvent(bot, player);
        }
    }

    public static void checkHydraEvents(Bot bot, Player player) {
        List<Monster> monsters = CombatUtils.getAvailableMonsters(bot);
        if (monsters.stream().anyMatch(hydraP1)) {
            log.info("Checking for HYDRA_P1 Event.");
            HYDRA_P1.setEvent(bot, player);
        } else if (monsters.stream().anyMatch(hydraP2)) {
            log.info("Checking for HYDRA_P2 Event.");
            HYDRA_P2.setEvent(bot, player);
        } else if (monsters.stream().anyMatch(hydraP3)) {
            log.info("Checking for HYDRA_P3 Event.");
            HYDRA_P3.setEvent(bot, player);
        } else if (monsters.stream().anyMatch(hydraP4)) {
            log.info("Checking for HYDRA_P4 Event.");
            HYDRA_P4.setEvent(bot, player);
        }
    }

    public static void checkForCombatEvents(Bot bot, Player player) {
        bot.getCombatVariables().setPriorityOverride(false);
        if (!bot.getCombatVariables().isCombatEventToggle()) {
            if(bot instanceof DailySlayer){
                if(Objects.equals(bot.getSlayerVariables().getBoss().getKey(), "CERBERUS")){
                    checkCerberusEvents(bot, player);
                }else if(Objects.equals(bot.getSlayerVariables().getBoss().getKey(), "ALCHEMICAL_HYDRA")){
                    checkHydraEvents(bot, player);
                }else if(Objects.equals(bot.getSlayerVariables().getBoss().getKey(), "GROTESQUE_GUARDIANS")){
                    checkGrotesqueGuardiansEvents(bot, player);
                }else if(Objects.equals(bot.getSlayerVariables().getBoss().getKey(), "VORKATH")){
                    checkVorkathEvents(bot, player);
                }else if(Objects.equals(bot.getSlayerVariables().getBoss().getKey(), "TZTOK_JAD")){
                    //checkFightCavesEvents(bot, player);
                }else if(Objects.equals(bot.getSlayerVariables().getBoss().getKey(), "TZKAL_ZUK")){
                    checkInfernoEvents(bot, player);
                }
            }else if(bot instanceof DailyGrotesqueGuardians){
                checkGrotesqueGuardiansEvents(bot, player);
            }else if(bot instanceof DailyVorkath){
                checkVorkathEvents(bot, player);
            }else if(bot instanceof DailyFightCaves){
                //checkFightCavesEvents(bot, player);
            }else if(bot instanceof DailyInferno){
                checkInfernoEvents(bot, player);
            }else if(bot instanceof DailyJadChallenges){
                //checkJadChallengesEvents(bot, player);
            }
        } else {
            noCombatEvent(bot);
        }
    }

    public static final Predicate<Monster> jal_nib = m -> (m.getId() == 7691);
    public static final Predicate<Monster> jal_ak = m -> (m.getId() == 7693);

    public static final Predicate<Monster> jal_ak_mini_no_mager = m -> (m.getId() == 7695 || m.getId() == 7696);
    public static final Predicate<Monster> jal_ak_mini = m -> (m.getId() == 7694 || m.getId() == 7695 || m.getId() == 7696);
    public static final Predicate<Monster> jal_mejRah = m -> (m.getId() == 7692);
    public static final Predicate<Monster> jal_imKot = m -> (m.getId() == 7697);
    public static final Predicate<Monster> jal_xil = m -> (m.getId() == 7698 || m.getId() == 7702);
    public static final Predicate<Monster> jal_zek = m -> (m.getId() == 7699 || m.getId() == 7703);
    public static final Predicate<Monster> yt_hurKot = m -> (m.getId() == 3128 || m.getId() == 7701 || m.getId() == 7705);
    public static final Predicate<Monster> tztok_jad = m -> (m.getId() == 3127);
    public static final Predicate<Monster> jaltok_jad = m -> (m.getId() == 7700 || m.getId() == 7704 || m.getId() == 10623);

    //TOP ONE IS FOR TESTING
    //public static List<Integer> dangerousWaves = new ArrayList<>(Arrays.asList(1, 2, 4, 5, 6, 14, 15, 23, 24, 28, 29, 30, 31));
    //public static List<Integer> dangerousWaves = new ArrayList<>(Arrays.asList(1, 2, 4, 5, 6, 7, 9, 10, 11, 12, 13, 14, 15, 16, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55));


    //public static List<Integer> easy_nibblers = new ArrayList<>(Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 16, 18, 19, 20, 33, 34, 35, 36, 37, 38));
    public static final List<Integer> easy_nibblers = new ArrayList<>(Arrays.asList(2, 3, 4, 7, 8, 9, 10, 16, 17, 18, 19, 20, 33, 34, 35, 66));
    public static List<Integer> medium_nibblers = new ArrayList<>(Arrays.asList(5, 6, 10, 11, 12, 25, 26, 27, 36, 37, 42));
    public static final List<Integer> hard_nibblers = new ArrayList<>(Arrays.asList(13, 14, 15, 21, 22, 23, 24, 28, 29, 30, 31, 32, 38, 39, 40, 41, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, 62, 63, 64, 65));

    public static final Predicate<Monster> dawnP1 = m -> m.getId() == 7852;
    public static final Predicate<Monster> duskP2 = m -> (m.getId() == 7882);
    public static final Predicate<Monster> dawnP3 = m -> m.getId() == 7884;
    public static final Predicate<Monster> duskP4 = m -> (m.getId() == 7855 || m.getId() == 7887 || m.getId() == 7888 || m.getId() == 7889);
    public static final Predicate<Monster> cerberus = m -> m.getId() == 5862;
    public static final Predicate<Monster> hydraP1 = m -> m.getId() == 8615;
    public static final Predicate<Monster> hydraP2 = m -> m.getId() == 8619;
    public static final Predicate<Monster> hydraP3 = m -> m.getId() == 8620;
    public static final Predicate<Monster> hydraP4 = m -> m.getId() == 8621;
    public static final Predicate<Monster> vorkath = m -> m.getId() == 8061;
    public static final Predicate<Monster> adamant = m -> m.getId() == 8030;
    static final Predicate<Monster> rune = m -> m.getId() == 8031;
    static final Predicate<Monster> zombified_spawn = m -> m.getId() == 8063;
    static final Predicate<Monster> tekton = m -> m.getId() == 7542 || m.getId() == 7544;
    static final Predicate<Monster> tekton_walking = m -> m.getId() == 7541 || m.getId() == 7543;
    static final Predicate<Monster> tekton_anvil = m -> m.getId() == 7540 || m.getId() == 7545;
    //7543??

    public static boolean areWeNotUsingCorrectEquipment(Bot bot, Player player, Monster monster, boolean singleItemEquip) {
        checkStyles(bot, monster.getName(), monster.getId());

        if(!EquipmentUtils.doWeNeedToChangeEquipment(bot, false)) return true;
        return !getMissingEquipment(bot, bot.getCombatVariables().getEquipment()).isEmpty();
    }

    public static boolean areWeNotUsingEventEquipment(Bot bot, AttackStyles style, boolean singleItemEquip) {
        if (!Objects.equals(bot.getCombatVariables().getStyle(), style)) {
            bot.getCombatVariables().setStyle(style);
            bot.getCombatVariables().setEquipment(new ArrayList<>(List.of(getEquipmentByStyle(bot))));
        }

        if(!EquipmentUtils.doWeNeedToChangeEquipment(bot, singleItemEquip)) return true;
        return !getMissingEquipment(bot, bot.getCombatVariables().getEquipment()).isEmpty();
    }

    public static void checkStyles(Bot bot, String monsterName, int monsterId) {
        log.info("Checking combat style for {}", monsterName);
        if (monsterName == null) return;

        AttackStyles monsterWeakness = getMonsterWeakness(bot, monsterName, monsterId);
        updateCombatStyleIfNeeded(bot, monsterWeakness);
    }

    private static AttackStyles getMonsterWeakness(Bot bot, String monsterName, int monsterId) {
        return MonstersData.getMonster(convertName(monsterName)).getWeakness(bot, monsterId);
    }

    private static void updateCombatStyleIfNeeded(Bot bot, AttackStyles monsterWeakness) {
        if (monsterWeakness == null) return;

        if (!Objects.equals(bot.getCombatVariables().getStyle(), monsterWeakness)) {
            log.info("Setting combat style to {}", monsterWeakness);
            bot.getCombatVariables().setStyle(monsterWeakness);
            bot.getCombatVariables().setEquipment(new ArrayList<>(List.of(getEquipmentByStyle(bot))));
        }
    }

    public static boolean checkIfAlreadyAttacking(Player player, Monster monster){
        if (monster == null || !monster.getNpc().isValid()) return false;
        if(player == null) return false;

        Npc pTarget = (Npc) player.getTarget();
        return pTarget != null && pTarget.getIndex() == monster.getIndex();
    }

    public static void attackingFlow(Bot bot, Player player, Monster monster) throws NullPointerException {
        if (bot.getCombatVariables().isPendingAction()) return;
        if (bot.getCombatVariables().isPendingAttack()) return;
        if (checkIfAlreadyAttacking(player, monster)) return;

        Area mArea = getMonsterArea(monster);
        String mName = monster.getName();
        if (mName == null || mArea == null) return;

        //TODO come back to this
        //if (MonstersData.getMonster(convertName(mName)).getIgnore()) return;

        CombatGauge healthBar = monster.getNpc().getHealthGauge();
        if (healthBar != null && healthBar.getCurrentWidth() == 0) return;

        if(areWeNotUsingCorrectEquipment(bot, player, monster, false)) return;

        //TODO BELOW THIS SHOULD NEVER FIRE DURING INFERNO WAVES? NEEDS TESTING?
        //If attacking will move us, we should walk into range first
        if(bot.getSlayerVariables().isBossTask()){
            Area AttackArea = mArea.getArea().grow(getWeaponRange(), getWeaponRange());
            if(!AttackArea.contains(player)){
                walkToNearestSafeCoordinate(bot, AttackArea, mArea);
                return;
            }
        }

        activateCombat(bot, monster);

        //If flinching
        if (bot.getCombatVariables().isFlinching()) walkUnderMonster(bot, player, monster.getArea(), false);
        //If attacking
        if (!bot.getCombatVariables().isFlinching()) attackMonster(bot, monster);

        //Wait an entire tick to flinch
        if (!Execution.delayUntil(() -> monster.equals(player.getTarget()), 600)) {
            return;
        }

//        //If flinch-able, flinch.
//        if (monster.getName() != null && monster.getFlinch())
//            flinchMonster(bot, player, monster);

        //If flinching
        if (bot.getCombatVariables().isFlinching()) walkUnderMonster(bot, player, monster.getArea(), true);
    }

    public static boolean monsterNotInReach(Bot bot, Monster monster, int monsterAttackRange) {
        Coordinate playerPosition = Players.getLocal().getServerPosition();

        // Check current position
        if (isCoordinateInArea(monster.getArea(), playerPosition, monsterAttackRange)) {
            return false;
        }

        // Check next position
        Area nextPositionArea = getMonsterArea(monster, monster.getNextPos());
        if (isCoordinateInArea(nextPositionArea, playerPosition, monsterAttackRange)) {
            return false;
        }

        // Check predicted next-next position
        Coordinate nextNextPosition = getMonstersNextNextPos(bot, monster, false);
        if (Objects.equals(monster.getCurrentPos(), nextNextPosition)) {
            return true;
        }

        Area nextNextArea = getMonsterArea(monster, nextNextPosition);
        return !isCoordinateInArea(nextNextArea, playerPosition, monsterAttackRange);
    }

    public static boolean isCoordinateInArea(Area area, Coordinate position, int range) {
        if (area == null || area.getArea() == null) return false;
        return area.getArea().grow(range, range).contains(position);
    }

    private static boolean exceedsDIThreshold(Bot bot) {
        return bot.getCombatVariables().getDICounter() >= bot.getConfig().DI_COUNTER_THRESHOLD;
    }

    public static int getWeaponRange() {
        SpriteItem weapon = Equipment.getItemIn(Equipment.Slot.WEAPON);
        if(weapon == null || weapon.getDefinition() == null) return 0;
        return ItemsData.getItem(convertName(weapon.getDefinition().getName())).getAttackRange();
    }

    public static int getWeaponAttackSpeed() {
        SpriteItem weapon = Equipment.getItemIn(Equipment.Slot.WEAPON);
        if(weapon == null || weapon.getDefinition() == null) return 0;
        return ItemsData.getItem(convertName(weapon.getDefinition().getName())).getAttackSpeed();
    }

    public static void walkUnderMonster(Bot bot, Player player, Area monsterArea, boolean start) {
        if (bot.getCombatVariables().getDICounter() >= bot.getConfig().DI_COUNTER_THRESHOLD) return;
        if (Objects.equals(player.getServerPosition(), monsterArea.getCenter())) return;
        if (bot.getCombatVariables().getDIMovement() > 0) return;

        if (start) delayWhileWaitingForAttackAnimation(200, 250);
        DirectInput.sendMovement(monsterArea.getCenter());
        delayWhileNotIdle(80, 100);
    }

    public static void attackMonster(Bot bot, Monster monster) {
        if (!monster.getNpc().isVisible()) Camera.turnTo(monster.getNpc());
        if (exceedsDIThreshold(bot)) return;

        performAttack(bot, monster);
    }

    private static void performAttack(Bot bot, Monster monster) {
        log.info("Attacking: {}", monster);

        DirectInput.send(MenuAction.forNpc(monster.getNpc(),
                isKraken(monster) ? "Disturb" : "Attack"));
        bot.getCombatVariables().setPendingAttack(true);
    }

    private static boolean isKraken(Monster monster) {
        return Objects.equals(monster.getName(), "Cave Kraken");
    }

    public static void flinchMonster(Bot bot, Player player, Npc monster) {
        if (!monster.equals(player.getTarget())) return;
        if (!player.equals(monster.getTarget())) return;

        bot.getCombatVariables().setAttacked(true);
        bot.getCombatVariables().setFlinching(true);
    }

    public static void enablePrayers(Bot bot, ArrayList<Prayer> prayers) {
        //log.info("Prayers are: " + prayers);
        prayers.forEach(prayer -> {
            bot.getCombatVariables().setDICounter(bot.getCombatVariables().getDICounter() + 1);
            DirectInput.send(MenuAction.forInterfaceComponent(prayer.getComponent(), 0));
            Execution.delay(10, 25);
        });
    }

    public static void disablePrayers(Bot bot) {
        Prayer.getActivePrayers().forEach(prayer -> {
            bot.getCombatVariables().setDICounter(bot.getCombatVariables().getDICounter() + 1);
            DirectInput.send(MenuAction.forInterfaceComponent(prayer.getComponent(), 0));
            Execution.delay(10, 25);
        });
    }

    public static void enableNewPrayers(ArrayList<Prayer> prayers) {
        ArrayList<Prayer> currentPrayers = new ArrayList<>(Prayer.getActivePrayers());
        prayers.forEach(prayer -> {
            if (!currentPrayers.contains(prayer)) {
                DirectInput.send(MenuAction.forInterfaceComponent(prayer.getComponent(), 0));
                Execution.delay(10, 25);
            }
        });
    }

    public static void interruptCombatEvent(Bot bot) {
        bot.getCombatVariables().setPendingAction(true);
        bot.getCombatVariables().setTarget(null);
        bot.getCombatVariables().setEventStep(1);

        Player player = Players.getLocal();
        if (player != null) {
            bot.getCombatVariables().setEventDestination(player.getServerPosition());
        }
    }

    public static void noCombatEvent(Bot bot){
        bot.getCombatVariables().setCombatEventToggle(false);
        bot.getCombatVariables().setPendingAction(false);
        bot.getCombatVariables().setCombatEvent(false);
        bot.getCombatVariables().setOffTicking(false);
        bot.getCombatVariables().setArrived(false);
        bot.getCombatVariables().setEventStep(0);
    }

    public static boolean safeHealOrNibblersCheck(List<Monster> monsters, boolean unique){
        List<Monster> filteredMonsters = new ArrayList<>(monsters.stream().filter((m) -> m.getMonster() != null && (jal_ak.test(m) || jal_imKot.test(m) || jal_xil.test(m) || jal_zek.test(m))).toList());
        //List<Monster> filteredDeadlyMonsters = new ArrayList<>(monsters.stream().filter((m) -> m.getMonster() != null && (jal_xil.test(m) || jal_zek.test(m))).toList());
        int filteredMonstersCount = 0;
        int filteredDeadlyMonstersCount = 0;
        int blob = 0;
        int mage = 0;
        int range = 0;
        int melee = 0;
        if(unique){
            for(Monster m : filteredMonsters){
                if(jal_ak.test(m)) blob = 1;
                if(jal_imKot.test(m)) melee = 1;
                if(jal_xil.test(m)) range = 1;
                if(jal_zek.test(m)) mage = 1;
            }
        }else{
            for(Monster m : filteredMonsters){
                if(jal_ak.test(m)) blob = blob + 1;
                if(jal_imKot.test(m)) melee = melee + 1;
                if(jal_xil.test(m)) range = range + 1;
                if(jal_zek.test(m)) mage = mage + 1;
            }
        }
        filteredMonstersCount = blob + melee + range + mage;
        //filteredMonstersCount = blob + range + mage;
//        blob = 0;
//        mage = 0;
//        range = 0;
//        //melee = 0;
//        for(Monster m : filteredMonsters){
//            if(jal_ak.test(m)) blob = 1;
//            //if(jal_imKot.test(m)) melee = 1;
//            if(jal_xil.test(m)) range = 1;
//            if(jal_zek.test(m)) mage = 1;
//        }
//        filteredDeadlyMonstersCount = blob + melee + range + mage;
        return filteredMonstersCount < 2;
    }

    public static boolean regularPath(Bot bot, Player player, Coordinate safeTile, boolean delayNextMovement, boolean ignoreMonsters){
        if(bot.getCombatVariables().getDICounter() >= bot.getConfig().DI_COUNTER_THRESHOLD) return true;
        bot.getCombatVariables().setDICounter(bot.getCombatVariables().getDICounter() + 1);
        if(bot.getCombatVariables().getDIMovement() > 0) return true;
        bot.getCombatVariables().setEventDestination(safeTile);
        bot.getCombatVariables().setPriorityOverride(false);
        bot.getCombatVariables().setCombatEvent(true);
        bot.getCombatVariables().setCombatEventCase(0);

        if(delayNextMovement){
            bot.getCombatVariables().setDIAttack(1);
            if(Distance.between(player, safeTile) > 2) delayNextMovement = false;
        }

        log.info("regular pathing");
        if(bot.getCombatVariables().getEventDestination() != null && !Objects.equals(player.getServerPosition(), bot.getCombatVariables().getEventDestination())){
            log.info("not at destination yet");
            PathingUtils.generateAndWalkPath(bot, player.getServerPosition(), bot.getCombatVariables().getEventDestination(), delayNextMovement, ignoreMonsters);
            return true;
        }else if(bot.getCombatVariables().getEventDestination() != null && Objects.equals(player.getServerPosition(), bot.getCombatVariables().getEventDestination())){
            log.info("at destination");
            bot.getCombatVariables().setEventDestination(null);
            return true;
        }else{
            log.info("generating pathing");
            bot.getCombatVariables().setEventDestination(safeTile);
            PathingUtils.generateAndWalkPath(bot, player.getServerPosition(), bot.getCombatVariables().getEventDestination(), delayNextMovement, ignoreMonsters);
            return true;
        }
    }

    public static void configureInfernoTileInformation(Bot bot, Player player, GameObject nPillar, List<Monster> filteredMonsters, List<Monster> meleeMonsters){
        int plane = Players.getLocal().getServerPosition().getPlane();
        bot.getCombatVariables().setNWTile(Coordinate.instance(new Coordinate(2273, 5354, plane)));
        bot.getCombatVariables().setNNTile(Coordinate.instance(new Coordinate(2274, 5355, plane)));
        bot.getCombatVariables().setN2Tile(Coordinate.instance(new Coordinate(2275, 5354, plane)));
        bot.getCombatVariables().setN3Tile(Coordinate.instance(new Coordinate(2276, 5354, plane)));
        bot.getCombatVariables().setNWBatTile(Coordinate.instance(new Coordinate(2273, 5355, plane)));
        bot.getCombatVariables().setNibTile(Coordinate.instance(new Coordinate(2274, 5358, plane)));
        bot.getCombatVariables().setE1Tile(Coordinate.instance(new Coordinate(2277, 5353, plane)));
        bot.getCombatVariables().setE2Tile(Coordinate.instance(new Coordinate(2277, 5352, plane)));
        bot.getCombatVariables().setE3Tile(Coordinate.instance(new Coordinate(2277, 5351, plane)));
        bot.getCombatVariables().setSEBatTile(Coordinate.instance(new Coordinate(2278, 5350, plane)));
        bot.getCombatVariables().setW1Tile(Coordinate.instance(new Coordinate(2273, 5353, plane)));
        bot.getCombatVariables().setW2Tile(Coordinate.instance(new Coordinate(2273, 5352, plane)));
        bot.getCombatVariables().setW3Tile(Coordinate.instance(new Coordinate(2273, 5351, plane)));
        bot.getCombatVariables().setN52Tile(Coordinate.instance(new Coordinate(2275, 5358, plane)));
        bot.getCombatVariables().setE62Tile(Coordinate.instance(new Coordinate(2282, 5352, plane)));
        bot.getCombatVariables().setE72Tile(Coordinate.instance(new Coordinate(2283, 5352, plane)));
        bot.getCombatVariables().setE82Tile(Coordinate.instance(new Coordinate(2284, 5352, plane)));
        bot.getCombatVariables().setW62Tile(Coordinate.instance(new Coordinate(2268, 5352, plane)));
        bot.getCombatVariables().setC33Tile(Coordinate.instance(new Coordinate(2271, 5348, plane)));
    }

    //INFERNO STUFF BELOW HERE

    public static void configureInfernoDirectionalFlags(Bot bot, Player player, GameObject nPillar, List<Monster> filteredMonsters, List<Monster> meleeMonsters) {
        initializeDirectionalFlags(bot);
        setOccupiedCoordinates(bot, filteredMonsters, meleeMonsters);
        checkDirectionalWalls(bot, nPillar);
    }

    private static void setOccupiedCoordinates(Bot bot, List<Monster> filteredMonsters, List<Monster> meleeMonsters) {
        bot.getCombatVariables().setOccupied(new ArrayList<>(getMonsterOccupiedCoordinates(filteredMonsters, false)));
        bot.getCombatVariables().setMeleeOccupied(new ArrayList<>(getMonsterOccupiedCoordinates(meleeMonsters, false)));
    }

    private static void initializeDirectionalFlags(Bot bot) {
        bot.getCombatVariables().setNorth(false);
        bot.getCombatVariables().setEast(false);
        bot.getCombatVariables().setSouth(false);
        bot.getCombatVariables().setWest(false);
    }

    private static void checkDirectionalWalls(Bot bot, GameObject nPillar) {
        for (Coordinate c : bot.getCombatVariables().getMeleeOccupied()) {
            if (isCoordinateInNorthWall(c, nPillar)) {
                bot.getCombatVariables().setNorth(true);
            }
        }
        for (Coordinate c : bot.getCombatVariables().getOccupied()) {
            if (isCoordinateInEastWall(c, nPillar)) {
                bot.getCombatVariables().setEast(true);
            }
            if (isCoordinateInSouthWall(c, nPillar)) {
                bot.getCombatVariables().setSouth(true);
            }
            if (isCoordinateInWestWall(c, nPillar)) {
                bot.getCombatVariables().setWest(true);
            }
            if (isCoordinateInNorthWestCorner(c, nPillar) &&
                    !bot.getCombatVariables().getMeleeOccupied().contains(c)) {
                bot.getCombatVariables().setNorth(false);
            }
        }
    }

    private static boolean isCoordinateInNorthWall(Coordinate c, GameObject nPillar) {
        if(nPillar.getPosition() == null) return false;
        return c.getX() >= nPillar.getPosition().getX() - 1 &&
                c.getX() <= nPillar.getPosition().getX() + 2 &&
                c.getY() >= nPillar.getPosition().getY() + 4;
    }

    private static boolean isCoordinateInEastWall(Coordinate c, GameObject nPillar) {
        if(nPillar.getPosition() == null) return false;
        return c.getY() >= nPillar.getPosition().getY() &&
                c.getY() <= nPillar.getPosition().getY() + 2 &&
                c.getX() >= nPillar.getPosition().getX() + 3;
    }

    private static boolean isCoordinateInSouthWall(Coordinate c, GameObject nPillar) {
        if(nPillar.getPosition() == null) return false;
        return c.getX() >= nPillar.getPosition().getX() &&
                c.getX() <= nPillar.getPosition().getX() + 2 &&
                c.getY() <= nPillar.getPosition().getY() - 1;
    }

    private static boolean isCoordinateInWestWall(Coordinate c, GameObject nPillar) {
        if(nPillar.getPosition() == null) return false;
        return c.getY() >= nPillar.getPosition().getY() &&
                c.getY() <= nPillar.getPosition().getY() + 2 &&
                c.getX() <= nPillar.getPosition().getX() - 1;
    }

    private static boolean isCoordinateInNorthWestCorner(Coordinate c, GameObject nPillar) {
        if(nPillar.getPosition() == null) return false;
        return c.getX() >= nPillar.getPosition().getX() - 2 &&
                c.getX() <= nPillar.getPosition().getX() &&
                c.getY() >= nPillar.getPosition().getY() + 1;
    }

    public static Prayer getBuffPrayer(Bot bot) {
        SpriteItem weapon = Equipment.getItemIn(Equipment.Slot.WEAPON);
        if (weapon != null) {
            ItemDefinition wDef = weapon.getDefinition();
            if (wDef != null) {
                if (ItemsData.getItem(convertName(wDef.getName())).isRangeWeapon()) {
                    return bot.getConfig().RANGE_PRAYER;
                } else if (ItemsData.getItem(convertName(wDef.getName())).isMagicWeapon()) {
                    return bot.getConfig().MAGIC_PRAYER;
                } else if (ItemsData.getItem(convertName(wDef.getName())).isMeleeWeapon()) {
                    return bot.getConfig().MELEE_PRAYER;
                }
            }
        }
        return null;
    }
}
