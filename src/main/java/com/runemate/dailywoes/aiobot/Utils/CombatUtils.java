package com.runemate.dailywoes.aiobot.Utils;

import com.runemate.dailywoes.Bot;
import com.runemate.dailywoes.aiobot.Data.*;
import com.runemate.dailywoes.aiobot.Data.GameData.*;
import com.runemate.dailywoes.aiobot.Data.Monster;
import com.runemate.dailywoes.aiobot.Data.SettingsData.AttackStyles.AttackStyles;
import com.runemate.dailywoes.scripts.*;
import com.runemate.game.api.hybrid.entities.GameObject;
import com.runemate.game.api.hybrid.entities.Npc;
import com.runemate.game.api.hybrid.entities.Player;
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
import com.runemate.game.api.hybrid.region.GameObjects;
import com.runemate.game.api.hybrid.region.Npcs;
import com.runemate.game.api.hybrid.region.Players;
import com.runemate.game.api.hybrid.util.calculations.Distance;
import com.runemate.game.api.osrs.local.hud.interfaces.Prayer;
import com.runemate.game.api.script.Execution;
import lombok.extern.log4j.Log4j2;
import org.jetbrains.annotations.NotNull;

import java.util.*;
import java.util.function.Predicate;

import static com.runemate.dailywoes.aiobot.Data.CombatEvents.CombatEvents.*;
import static com.runemate.dailywoes.aiobot.Data.CombatEvents.GrotesqueGuardiansEvents.*;
import static com.runemate.dailywoes.aiobot.Data.CombatEvents.InfernoEvents.*;
import static com.runemate.dailywoes.aiobot.Data.CombatEvents.TzKalZukEvents.FOLLOW_ZUK_SHIELD;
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

    public static List<Monster> getAvailableMonstersTargetingPlayer(Bot bot, Player player) {
        List<Monster> monsters = new ArrayList<>(bot.getCombatVariables().getMonsters());
        log.info("size of available monsters is: {}", monsters.size());
        return monsters.stream()
                .filter((m) -> m.getNpc().getTarget() != null
                        && m.getNpc().getTarget().equals(player))
                .toList();
    }

    public static List<Monster> getAvailableMonstersTargetingNobody(Bot bot) {
        return getAvailableMonsters(bot).stream()
                .filter((m) -> m.getNpc().getTarget() == null)
                .toList();
    }

    public static List<Monster> getNearbySlayerMonsters(Bot bot, List<Monster> monsters){
        SlayerMonsters sm = SlayerMonsters.valueOf(bot.getSlayerVariables().getTask().getMonster());
        log.info("Slayer monster is: " + sm);
        log.info("Slayer monster full name is: " + sm.getFullName(bot.getSlayerVariables().getTask().getLocation()));
        return monsters.stream().filter((m) ->
                Objects.equals(
                        m.getMonster().getFullName(),
                        sm.getFullName(bot.getSlayerVariables().getTask().getLocation()))
        ).toList();
    }

    public static List<Monster> getReachableMonsters(Bot bot, List<Monster> monsters) {
        return monsters.stream().filter(CombatUtils::isTargetValid).toList();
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

    public static Coordinate vorkathPosByStyle(Bot bot, GameObject o) {
        Coordinate eventPos;
        if(bot.getConfig().DRAGON_STYLE.equals("MELEE")){
            eventPos = new Coordinate(o.getPosition().getX(), o.getPosition().getY() + 8, o.getPosition().getPlane());
        }else{
            eventPos = new Coordinate(o.getPosition().getX(), o.getPosition().getY() + 4, o.getPosition().getPlane());
        }
        return eventPos;
    }

    public static String[] getEquipmentByStyle(Bot bot) {
        if (bot.getCombatVariables().getStyle() == null) {
            bot.getCombatVariables().setStyle(AttackStyles.MELEE);
        }
        return switch (bot.getCombatVariables().getStyle()) {
            case MELEE -> {
                bot.getBankVariables().setMelee(true);
                yield bot.getConfig().MELEE_EQUIPMENT;
            }
            case RANGE -> {
                bot.getBankVariables().setRange(true);
                yield bot.getConfig().RANGE_EQUIPMENT;
            }
            case MAGIC -> {
                bot.getBankVariables().setMagic(true);
                yield bot.getConfig().MAGIC_EQUIPMENT;
            }
            case KALPHITE -> {
                bot.getBankVariables().setMelee(true);
                yield bot.getConfig().KALPHITE_EQUIPMENT;
            }
            case KALPHITE_QUEEN_P1 -> {
                bot.getBankVariables().setMelee(true);
                yield bot.getConfig().KALPHITE_QUEEN_P1_EQUIPMENT;
            }
            case KALPHITE_QUEEN_P2 -> {
                bot.getBankVariables().setRange(true);
                yield bot.getConfig().KALPHITE_QUEEN_P2_EQUIPMENT;
            }
            case DRAGON -> {
                if(bot.getConfig().DRAGON_STYLE.equals("MELEE")){
                    bot.getBankVariables().setMelee(true);
                }else{
                    bot.getBankVariables().setRange(true);
                }
                yield bot.getConfig().DRAGON_EQUIPMENT;
            }
            case DAGANNOTH_SUPREME -> {
                bot.getBankVariables().setMelee(true);
                yield bot.getConfig().DAGANNOTH_SUPREME_EQUIPMENT;
            }
            case DAGANNOTH_PRIME -> {
                bot.getBankVariables().setRange(true);
                yield bot.getConfig().DAGANNOTH_PRIME_EQUIPMENT;
            }
            case DAGANNOTH_REX -> {
                bot.getBankVariables().setMagic(true);
                yield bot.getConfig().DAGANNOTH_REX_EQUIPMENT;
            }
            case DUSK -> {
                bot.getBankVariables().setMelee(true);
                yield bot.getConfig().DUSK_EQUIPMENT;
            }
            case DAWN -> {
                bot.getBankVariables().setRange(true);
                yield bot.getConfig().DAWN_EQUIPMENT;
            }
            case VORKATH -> {
                if(bot.getConfig().DRAGON_STYLE.equals("MELEE")){
                    bot.getBankVariables().setMelee(true);
                }else{
                    bot.getBankVariables().setRange(true);
                }
                yield bot.getConfig().VORKATH_EQUIPMENT;
            }
            case KRAKEN -> {
                bot.getBankVariables().setMagic(true);
                yield bot.getConfig().KRAKEN_EQUIPMENT;
            }
            case CERBERUS -> {
                bot.getBankVariables().setMelee(true);
                yield bot.getConfig().CERBERUS_EQUIPMENT;
            }
            case THERMY -> {
                bot.getBankVariables().setMelee(true);
                yield bot.getConfig().THERMY_EQUIPMENT;
            }
            case HYDRA -> {
                bot.getBankVariables().setRange(true);
                yield bot.getConfig().HYDRA_EQUIPMENT;
            }
            case FIGHT_CAVES -> {
                bot.getBankVariables().setRange(true);
                yield bot.getConfig().FIGHT_CAVES_EQUIPMENT;
            }
            case INFERNO -> {
                bot.getBankVariables().setRange(true);
                yield bot.getConfig().INFERNO_EQUIPMENT;
            }
            case NIBBLER_FREEZE -> {
                bot.getBankVariables().setMagic(true);
                yield bot.getConfig().NIBBLER_FREEZE_EQUIPMENT;
            }
            case INFERNO_DEFENSIVE -> {
                bot.getBankVariables().setMagic(true);
                yield bot.getConfig().INFERNO_DEFENSIVE_EQUIPMENT;
            }
            case INFERNO_HYBRID -> {
                bot.getBankVariables().setMagic(true);
                yield bot.getConfig().INFERNO_HYBRID_EQUIPMENT;
            }
            case TEKTON -> {
                bot.getBankVariables().setMelee(true);
                yield bot.getConfig().TEKTON_EQUIPMENT;
            }
        };
    }

    public static Prayer getMonsterAlternatePrayer(Bot bot, Monster monster, int alternate) {
        Prayer prayer;
        if (alternate == 1) {
            prayer = monster.getMonster().getAlternatePrayerStyle(true);
        } else if (alternate == 2) {
            prayer = monster.getMonster().getAlternatePrayerStyle(false);
        } else {
            prayer = monster.getMonster().getPrayerStyle(bot, monster.getId());
        }
        return prayer;
    }

    public static Area getMonsterArea(Monster monster) {
        if(monster == null) return null;

        Coordinate mPos = monster.getNpc().getServerPosition();
        if (mPos == null) return null;

        int mLength = monster.getLength();
        return returnMonsterArea(mPos, mLength);
    }

    public static Area getMonsterArea(Npc monster) {
        if(monster == null) return null;

        NpcDefinition mDef = monster.getActiveDefinition();
        String mName = monster.getName();

        if (mDef == null || mName == null) return null;
        Coordinate mPos = monster.getServerPosition();
        if (mPos == null) return null;

        int mLength = mDef.getAreaEdgeLength();
        return returnMonsterArea(mPos, mLength);
    }

    public static Area getMonsterArea(Monster monster, Coordinate mPos) {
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
        m.setDelay(false);
        m.setMoving(false);
        m.setMonster(mData);
        m.setNpc(newMonster);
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
        m.setTag(true);

        m.setHp(m.getNpc().getActiveDefinition().getCombatLevels().get(Skill.CONSTITUTION));
        return m;
    }

    public static boolean monsterHasLOS(Bot bot, Monster monster, Area mArea, Coordinate dest) {
        //log.info("mArea is: " + mArea);
        Coordinate mSearch = findMonsterSearchCoordinate(bot, monster, mArea, dest);
        int[][] collisionFlags = bot.getCombatVariables().getCollisionFlags();

        int pX = dest.getX();
        int pY = dest.getY();
        int mX = mSearch.getX();
        int mY = mSearch.getY();
        int z = mSearch.getPlane();

        int curX = pX;
        int curY = pY;

        int run = mX - pX;
        int rise = mY - pY;

        int xDir = run < 0 ? -1 : 1;
        int yDir = rise < 0 ? -1 : 1;
//
//        log.info("Monster: " + monster.getName());
//        log.info("Monster search: " + mSearch);
//        log.info("Player X: " + pX);
//        log.info("Player Y: " + pY);
//        log.info("monster X: " + mX);
//        log.info("monster Y: " + mY);

        double xOffset = 0;
        double yOffset = 0;

        if(Math.abs(run) < Math.abs(rise) && rise > 0){
            xOffset = 0.5;
            yOffset = 1.0;
        }
        else if(Math.abs(run) < Math.abs(rise) && rise < 0){
            xOffset = 0.5;
            yOffset = 0.0;
        }
        else if(Math.abs(run) > Math.abs(rise) && run > 0){
            xOffset = 1.0;
            yOffset = 0.5;
        }
        else if(Math.abs(run) > Math.abs(rise) && run < 0){
            xOffset = 0.0;
            yOffset = 0.5;
        }
        else if(Math.abs(run) == Math.abs(rise) && run > 0){
            xOffset = 0.5;
            yOffset = 1.0;
        }
        else if(Math.abs(run) == Math.abs(rise) && run < 0){
            xOffset = 0.5;
            yOffset = 0.0;
        }

//        log.info("X offset is: " + xOffset);
//        log.info("Y offset is: " + yOffset);

        Coordinate curCoord = null;
        for(double i = 0.0; i <= (double) Math.max(Math.abs(rise), Math.abs(run)); i = i + 0.1){

            if(Math.abs(run) > Math.abs(rise)){
                if(run == 0){
                    curX = (int) (((double) pX) + xOffset);
                    curY = (int) ((i*yDir) + ((double) pY) + yOffset);
                }else{
                    curX = (int) (((double)Math.round((i*xDir) * 100000d) / 100000d) + ((double) pX) + xOffset);
                    curY = (int) ((((double)Math.round((i*yDir) * (((double)Math.abs(rise))/((double)Math.abs(run)))) * 100000d) / 100000d) + ((double) pY) + yOffset);
                }
            }else if(Math.abs(rise) > Math.abs(run)){
                if(run == 0){
                    curX = (int) (((double) pX) + xOffset);
                    curY = (int) (((double)Math.round((i*yDir) * 100000d) / 100000d) + ((double) pY) + yOffset);
                }else{
                    curX = (int) ((((double)Math.round((i*xDir) * (((double)Math.abs(run))/((double)Math.abs(rise)))) * 100000d) / 100000d) + ((double) pX) + xOffset);
                    curY = (int) (((double)Math.round((i*yDir) * 100000d) / 100000d) + ((double) pY) + yOffset);
                }
            }else{
                curX = (int) (((double)Math.round((i*xDir) * 100000d) / 100000d) + pX + xOffset);
                curY = (int) (((double)Math.round((i*yDir) * 100000d) / 100000d) + pY + yOffset);
            }

            if(!Objects.equals(curCoord, new Coordinate(curX, curY, z))){

                Coordinate[] directions = new Coordinate[8];
                directions[0] = new Coordinate(curX - 1, curY + 1, z);
                directions[1] = new Coordinate(curX, curY + 1, z);
                directions[2] = new Coordinate(curX + 1, curY + 1, z);
                directions[3] = new Coordinate(curX + 1, curY, z);
                directions[4] = new Coordinate(curX + 1, curY - 1, z);
                directions[5] = new Coordinate(curX, curY - 1, z);
                directions[6] = new Coordinate(curX - 1, curY - 1, z);
                directions[7] = new Coordinate(curX - 1, curY, z);

                int direction = -1;

                for(int index = 0; index < directions.length; index++){
                    if(Objects.equals(directions[index], curCoord)){
                        direction = index;
                    }
                }

                curCoord = new Coordinate(curX, curY, z);

//                log.info("Cur X: " + curX);
//                log.info("Cur Y: " + curY);
//                log.info("Direction: " + direction);

                if(direction != -1){
                    int flags = collisionFlags[curCoord.getSceneOffset().getX()][curCoord.getSceneOffset().getY()];
                    //if(!checkTraversible(new Coordinate(curX, curY, z), direction, flags)) return false;
                    if(!checkLineOfSight(new Coordinate(curX, curY, z), direction, flags, collisionFlags)) return false;
                }
            }
        }
        return true;
    }

    public static Coordinate findMonsterSearchCoordinate(Bot bot, Monster monster, Area mArea, Coordinate pPos) {
        MonsterBounds bounds = getMonsterBounds(monster, mArea);
        int z = monster.getCurrentPos().getPlane();
        int pX = pPos.getX();
        int pY = pPos.getY();

        // Monster directly north/south of player
        if (isMonsterAlignedVertically(mArea, pX)) {
            int searchX = mArea.getCoordinates().stream()
                    .filter(c -> c.getX() == pX)
                    .findFirst().get().getX();

            return new Coordinate(searchX, pY > bounds.maxY ? bounds.maxY : bounds.minY, z);
        }

        // Monster directly east/west of player
        if (isMonsterAlignedHorizontally(mArea, pY)) {
            int searchY = mArea.getCoordinates().stream()
                    .filter(c -> c.getY() == pY)
                    .findFirst().get().getY();

            return new Coordinate(pX > bounds.maxX ? bounds.maxX : bounds.minX, searchY, z);
        }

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

    private static boolean isMonsterAlignedVertically(Area mArea, int pX) {
        return mArea.getCoordinates().stream().anyMatch(c -> c.getX() == pX);
    }

    private static boolean isMonsterAlignedHorizontally(Area mArea, int pY) {
        return mArea.getCoordinates().stream().anyMatch(c -> c.getY() == pY);
    }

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

    private static class MonsterBounds {
        final int minX, minY, maxX, maxY;

        MonsterBounds(int minX, int minY, int maxX, int maxY) {
            this.minX = minX;
            this.minY = minY;
            this.maxX = maxX;
            this.maxY = maxY;
        }
    }

    public static boolean attackPriority(Bot bot, Player player, boolean inLOS, boolean inRange){
        List<Monster> monsters = getAvailableMonsters(bot);
        if (monsters.isEmpty()) return false;

        Monster currentTarget = findHighestPriorityTarget(bot, player, monsters, inLOS, inRange);
        if (currentTarget == null) return false;

        bot.getCombatVariables().setTarget(currentTarget);
        return isTargetValid(currentTarget);
    }

    private static boolean isTargetValid(Monster target) {
        return target.getNpc().getServerPosition() != null &&
                (target.getNpc().getServerPosition().isReachable() || usingRangeWeapon());
    }

    private static Monster findHighestPriorityTarget(Bot bot, Player player, List<Monster> monsters, boolean inLOS, boolean inRange) {
        Monster currentTarget = bot.getCombatVariables().getTarget();

        for (Monster potentialTarget : monsters) {
            //Is the monster a priority target
            if (!isPriorityTarget(bot, potentialTarget)) continue;

            //Do we care about LOS and does the monster have LOS
            if (!isTargetInSight(potentialTarget, inLOS)) continue;

            //Do we care about being in range and are we in range
            if(!isTargetInRange(potentialTarget, player, inRange)) continue;

            currentTarget = updateTargetIfBetter(bot, player, currentTarget, potentialTarget);
        }

        return currentTarget;
    }

    private static Monster updateTargetIfBetter(Bot bot, Player player, Monster currentTarget, Monster newTarget) {
        if (!isValidMonster(currentTarget)) return newTarget;

        int currentPriority = bot.getCombatVariables().getAttackPriority().indexOf(currentTarget.getId());
        int newPriority = bot.getCombatVariables().getAttackPriority().indexOf(newTarget.getId());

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
        if(monster.getArea() == null || monster.getArea().getArea() == null) return false;
        Area nTargetArea = monster.getArea().getArea().grow(getWeaponRange(), getWeaponRange());
        return !inRange || nTargetArea.contains(player);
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

    public static String getAntifirePotion(@NotNull Bot bot) {
        if(bot.getConfig().ANTIFIRE_POTION == null) return "";
        return bot.getConfig().ANTIFIRE_POTION;
    }

    public static String getEnergyPotion(Bot bot) {
        if(bot.getConfig().ENERGY_POTION == null) return "";
        return bot.getConfig().ENERGY_POTION;
    }

    public static int checkInfernoStartingCase(Bot bot, Player player) {
        //Actual special case 1 (both W)
        if(
                (bot.getCombatVariables().getMage().contains(1) && bot.getCombatVariables().getRange().contains(3)) ||
                (bot.getCombatVariables().getRange().contains(1) && bot.getCombatVariables().getMage().contains(3))
        ){
            if(bot.getCombatVariables().getEventCounter() <= 66) return 1;
        }
        //Actual special case 2 (Pillar Stack SW)
        else if(
                (bot.getCombatVariables().getMage().contains(6) && (bot.getCombatVariables().getRange().contains(8) || bot.getCombatVariables().getRange().contains(9))) ||
                (bot.getCombatVariables().getRange().contains(6) && (bot.getCombatVariables().getMage().contains(8) || bot.getCombatVariables().getMage().contains(9)))
        ){
            if(bot.getCombatVariables().getEventCounter() <= 66) return 2;
        }
        //Actual special case 3 (Pillar Stack S)
        else if(
                (bot.getCombatVariables().getMage().contains(5) && (bot.getCombatVariables().getRange().contains(6) || bot.getCombatVariables().getRange().contains(7) || bot.getCombatVariables().getRange().contains(8) || bot.getCombatVariables().getRange().contains(9))) ||
                (bot.getCombatVariables().getRange().contains(5) && (bot.getCombatVariables().getMage().contains(6) || bot.getCombatVariables().getMage().contains(7) || bot.getCombatVariables().getMage().contains(8) || bot.getCombatVariables().getMage().contains(9)))
        ){
            if(bot.getCombatVariables().getEventCounter() <= 66) return 3;
        }
        //Actual special case 4 (W and E safely stand on W)
        else if(
                ((bot.getCombatVariables().getMage().contains(1) || bot.getCombatVariables().getMage().contains(3)) && (bot.getCombatVariables().getRange().contains(2) || bot.getCombatVariables().getRange().contains(4))) ||
                ((bot.getCombatVariables().getRange().contains(1) || bot.getCombatVariables().getRange().contains(3)) && (bot.getCombatVariables().getMage().contains(2) || bot.getCombatVariables().getMage().contains(4)))
        ){
            if(bot.getCombatVariables().getEventCounter() <= 66) return 4;
        }
        //Actual special case 5 (Will not pillar stack if we hide at N2)
        else if(
                ((bot.getCombatVariables().getMage().contains(7)) && (bot.getCombatVariables().getRange().contains(6) || bot.getCombatVariables().getRange().contains(8))) ||
                ((bot.getCombatVariables().getRange().contains(7)) && (bot.getCombatVariables().getMage().contains(6) || bot.getCombatVariables().getMage().contains(8))) ||
                ((bot.getCombatVariables().getMage().contains(9)) && (bot.getCombatVariables().getRange().contains(8))) ||
                ((bot.getCombatVariables().getRange().contains(9)) && (bot.getCombatVariables().getMage().contains(8)))
        ){
            if(bot.getCombatVariables().getEventCounter() <= 66) return 5;
        }
        //Test special case 1 (both W)
        else if(
                (bot.getCombatVariables().getMage().contains(1) && bot.getCombatVariables().getBlob().contains(3)) ||
                        (bot.getCombatVariables().getBlob().contains(1) && bot.getCombatVariables().getMage().contains(3))
        ){
            if(bot.getCombatVariables().getEventCounter() <= 49) return 1;
        }
        //Test special case 2 (Pillar Stack SW)
        else if(
                (bot.getCombatVariables().getBlob().contains(6) && (bot.getCombatVariables().getMage().contains(8) || bot.getCombatVariables().getMage().contains(9))) ||
                        (bot.getCombatVariables().getMage().contains(6) && (bot.getCombatVariables().getBlob().contains(8) || bot.getCombatVariables().getBlob().contains(9)))
        ){
            if(bot.getCombatVariables().getEventCounter() <= 49) return 2;
        }
        //Test special case 3 (Pillar Stack S)
        else if(
                (bot.getCombatVariables().getBlob().contains(5) && (bot.getCombatVariables().getMage().contains(6) || bot.getCombatVariables().getMage().contains(7) || bot.getCombatVariables().getMage().contains(8) || bot.getCombatVariables().getMage().contains(9))) ||
                        (bot.getCombatVariables().getMage().contains(5) && (bot.getCombatVariables().getBlob().contains(6) || bot.getCombatVariables().getBlob().contains(7) || bot.getCombatVariables().getBlob().contains(8) || bot.getCombatVariables().getBlob().contains(9)))
        ){
            if(bot.getCombatVariables().getEventCounter() <= 49) return 3;
        }
        //Test special case 4 (W and E safely stand on W)
        else if(
                ((bot.getCombatVariables().getMage().contains(1) || bot.getCombatVariables().getMage().contains(3)) && (bot.getCombatVariables().getBlob().contains(2) || bot.getCombatVariables().getBlob().contains(4))) ||
                        ((bot.getCombatVariables().getBlob().contains(1) || bot.getCombatVariables().getBlob().contains(3)) && (bot.getCombatVariables().getMage().contains(2) || bot.getCombatVariables().getMage().contains(4)))
        ){
            if(bot.getCombatVariables().getEventCounter() <= 49) return 4;
        }
        //Actual special case 5 (Will not pillar stack if we hide at N2)
        else if(
                ((bot.getCombatVariables().getMage().contains(7)) && (bot.getCombatVariables().getBlob().contains(6) || bot.getCombatVariables().getBlob().contains(8))) ||
                ((bot.getCombatVariables().getBlob().contains(7)) && (bot.getCombatVariables().getMage().contains(6) || bot.getCombatVariables().getMage().contains(8))) ||
                ((bot.getCombatVariables().getMage().contains(9)) && (bot.getCombatVariables().getBlob().contains(8))) ||
                ((bot.getCombatVariables().getBlob().contains(9)) && (bot.getCombatVariables().getMage().contains(8)))
        ){
            if(bot.getCombatVariables().getEventCounter() <= 49) return 5;
        }
        //Test special case 1 (both W)
        else if(
                (bot.getCombatVariables().getRange().contains(1) && bot.getCombatVariables().getBlob().contains(3)) ||
                (bot.getCombatVariables().getBlob().contains(1) && bot.getCombatVariables().getRange().contains(3))
        ){
            if(bot.getCombatVariables().getEventCounter() <= 34) return 1;
        }
        //Test special case 2 (Pillar Stack SW)
        else if(
                (bot.getCombatVariables().getBlob().contains(6) && (bot.getCombatVariables().getRange().contains(8) || bot.getCombatVariables().getRange().contains(9))) ||
                (bot.getCombatVariables().getRange().contains(6) && (bot.getCombatVariables().getBlob().contains(8) || bot.getCombatVariables().getBlob().contains(9)))
        ){
            if(bot.getCombatVariables().getEventCounter() <= 34) return 2;
        }
        //Test special case 3 (Pillar Stack S)
        else if(
                (bot.getCombatVariables().getBlob().contains(5) && (bot.getCombatVariables().getRange().contains(6) || bot.getCombatVariables().getRange().contains(7) || bot.getCombatVariables().getRange().contains(8) || bot.getCombatVariables().getRange().contains(9))) ||
                (bot.getCombatVariables().getRange().contains(5) && (bot.getCombatVariables().getBlob().contains(6) || bot.getCombatVariables().getBlob().contains(7) || bot.getCombatVariables().getBlob().contains(8) || bot.getCombatVariables().getBlob().contains(9)))
        ){
            if(bot.getCombatVariables().getEventCounter() <= 34) return 3;
        }
        //Test special case 4 (W and E safely stand on W)
        else if(
                ((bot.getCombatVariables().getRange().contains(1) || bot.getCombatVariables().getRange().contains(3)) && (bot.getCombatVariables().getBlob().contains(2) || bot.getCombatVariables().getBlob().contains(4))) ||
                ((bot.getCombatVariables().getBlob().contains(1) || bot.getCombatVariables().getBlob().contains(3)) && (bot.getCombatVariables().getRange().contains(2) || bot.getCombatVariables().getRange().contains(4)))
        ){
            if(bot.getCombatVariables().getEventCounter() <= 34) return 4;
        }
        //Actual special case 5 (Will not pillar stack if we hide at N2)
        else if(
                ((bot.getCombatVariables().getRange().contains(7)) && (bot.getCombatVariables().getBlob().contains(6) || bot.getCombatVariables().getBlob().contains(8))) ||
                ((bot.getCombatVariables().getBlob().contains(7)) && (bot.getCombatVariables().getRange().contains(6) || bot.getCombatVariables().getRange().contains(8))) ||
                ((bot.getCombatVariables().getRange().contains(9)) && (bot.getCombatVariables().getBlob().contains(8))) ||
                ((bot.getCombatVariables().getBlob().contains(9)) && (bot.getCombatVariables().getRange().contains(8)))
        ){
            if(bot.getCombatVariables().getEventCounter() <= 34) return 5;
        }
        //Test special case 1 (Both Blobs W)
        else if(
                (bot.getCombatVariables().getBlob().contains(1) && bot.getCombatVariables().getBlob().contains(3))
        ){
            if(bot.getCombatVariables().getEventCounter() <= 18) return 1;
        }
        //Test special case 2 (Pillar Stack SW)
        else if(
                (bot.getCombatVariables().getBlob().contains(6) && (bot.getCombatVariables().getBlob().contains(8) || bot.getCombatVariables().getBlob().contains(9)))
        ){
            if(bot.getCombatVariables().getEventCounter() <= 18) return 2;
        }
        //Test special case 3 (Pillar Stack S)
        else if(
                (bot.getCombatVariables().getBlob().contains(5) && (bot.getCombatVariables().getBlob().contains(6) || bot.getCombatVariables().getBlob().contains(7) || bot.getCombatVariables().getBlob().contains(8) || bot.getCombatVariables().getBlob().contains(9)))
        ){
            if(bot.getCombatVariables().getEventCounter() <= 18) return 3;
        }
        //Test special case 4 (W and E safely stand on W)
        else if(
                ((bot.getCombatVariables().getBlob().contains(1) || bot.getCombatVariables().getBlob().contains(3)) && (bot.getCombatVariables().getBlob().contains(2) || bot.getCombatVariables().getBlob().contains(4)))
        ){
            if(bot.getCombatVariables().getEventCounter() <= 18) return 4;
        }
        //Actual special case 5 (Will not pillar stack if we hide at N2)
        else if(
                ((bot.getCombatVariables().getBlob().contains(7)) && (bot.getCombatVariables().getBlob().contains(6) || bot.getCombatVariables().getBlob().contains(8))) ||
                ((bot.getCombatVariables().getBlob().contains(9)) && (bot.getCombatVariables().getBlob().contains(8)))
        ){
            if(bot.getCombatVariables().getEventCounter() <= 18) return 5;
        }
        else{
            return 0;
        }
        return 0;
    }

    public static void checkInfernoEvents(Bot bot, Player player) {
        List<Monster> monsters = CombatUtils.getAvailableMonsters(bot);
        if (bot.getSlayerVariables().getBoss() == Bosses.TZKAL_ZUK) {
            if(bot.getCombatVariables().getEventCounter() <= 66) {
                GameObject nPillar = GameObjects.newQuery().names(GameObjectsData.getGameObject("INFERNO_PILLAR").getFullName()).within(player.getArea().grow(30, 30))
                        .results().stream().min(compareYPositionsDesc.thenComparing(compareXPositions)).stream().findFirst().orElse(null);
                if (nPillar == null) {
                    bot.getCombatVariables().setCombatEvent(true);
                    return;
                }else{
                    List<Monster> filteredMonsters = new ArrayList<>(bot.getCombatVariables().getMonsters().stream().filter((m) -> m != null && m.getMonster() != null && !jal_nib.test(m) && !m.getIgnore() && m.isAlive()).toList());
                    List<Monster> meleeMonsters = new ArrayList<>(bot.getCombatVariables().getMonsters().stream().filter((m) -> m != null && m.getMonster() != null && jal_imKot.test(m) && !m.getIgnore() && m.isAlive()).toList());

                    configureInfernoTileInformation(bot, player, nPillar, filteredMonsters, meleeMonsters);
                    configureInfernoDirectionalFlags(bot, player, nPillar, filteredMonsters, meleeMonsters);
                }

                //First Freeze at start of waves
                if (bot.getCombatVariables().isWaveStart() || bot.getCombatVariables().isFirstFreeze()) {
                    if (bot.getCombatVariables().isFirstFreeze()) {
                        //TODO
                        //if (JAL_NIB_FIRST_FREEZE.setEvent(bot, player, monsters, nPillar)) return;
                        if (JAL_NIB.setEvent(bot, player, monsters, nPillar)) return;
                    } else {
                        bot.getCombatVariables().setCombatEvent(true);
                        bot.getCombatVariables().setWaveStart(false);
                        return;
                    }
                }

                if (!monsters.isEmpty()) {
                    log.info("Starting Case: " + checkInfernoStartingCase(bot, player) +
                            ", Bat Spawn: " + bot.getCombatVariables().getBat() +
                            ", Blob Spawn: " + bot.getCombatVariables().getBlob() +
                            ", Melee Spawn: " + bot.getCombatVariables().getMelee() +
                            ", Range Spawn: " + bot.getCombatVariables().getRange() +
                            ", Mage Spawn: " + bot.getCombatVariables().getMage()
                    );
                    if(!safeHealOrNibblersCheck(monsters, true)) {
                        if (new ArrayList<>(Arrays.asList(0, 1, 2, 3, 4, 5)).contains(bot.getCombatVariables().getWaveTicks())) {
                            //default case
                            if (checkInfernoStartingCase(bot, player) == 0 || checkInfernoStartingCase(bot, player) == 5) {
                                if (!Objects.equals(Players.getLocal().getServerPosition(), bot.getCombatVariables().getNNTile())) {
                                    if (bot.getCombatVariables().getDICounter() >= bot.getConfig().DI_COUNTER_THRESHOLD)
                                        return;
                                    DirectInput.sendMovement(bot.getCombatVariables().getNNTile());
                                    bot.getCombatVariables().setCombatEventCase(0);
                                    bot.getCombatVariables().setCombatEvent(true);
                                    return;
                                }
                            }
                            //case 1
                            else if (checkInfernoStartingCase(bot, player) == 1) {
                                if(!Objects.equals(player.getServerPosition(), bot.getCombatVariables().getE2Tile()) &&
                                        (player.getServerPosition().getX() < bot.getCombatVariables().getE2Tile().getX() || player.getServerPosition().getY() != bot.getCombatVariables().getE2Tile().getY())){
                                    int[][] collisionFlags = bot.getCombatVariables().getCollisionFlags();
                                    if(((collisionFlags[bot.getCombatVariables().getE2Tile().getSceneOffset().getX()][bot.getCombatVariables().getE2Tile().getSceneOffset().getY()] >> 26) & 1) == 1){
                                        if(((collisionFlags[bot.getCombatVariables().getE62Tile().getSceneOffset().getX()][bot.getCombatVariables().getE62Tile().getSceneOffset().getY()] >> 26) & 1) != 1){
                                            regularPath(bot, player, bot.getCombatVariables().getE62Tile(), true, false);
                                        }else if(((collisionFlags[bot.getCombatVariables().getE72Tile().getSceneOffset().getX()][bot.getCombatVariables().getE72Tile().getSceneOffset().getY()] >> 26) & 1) != 1){
                                            regularPath(bot, player, bot.getCombatVariables().getE72Tile(), true, false);
                                        }else{
                                            regularPath(bot, player, bot.getCombatVariables().getE82Tile(), true, false);
                                        }
                                    }else{
                                        regularPath(bot, player, bot.getCombatVariables().getE2Tile(), true, true);
                                    }
//                                    if (bot.getCombatVariables().getDICounter() >= bot.getConfig().DI_COUNTER_THRESHOLD) return;
//                                    DirectInput.sendMovement(bot.getCombatVariables().getE2Tile());
//                                    bot.getCombatVariables().setCombatEventCase(0);
//                                    bot.getCombatVariables().setCombatEvent(true);
                                    return;
                                }
                            }
                            //case 4
                            else if (checkInfernoStartingCase(bot, player) == 4) {
                                if (!Objects.equals(Players.getLocal().getServerPosition(), bot.getCombatVariables().getW2Tile())) {
                                    if (bot.getCombatVariables().getDICounter() >= bot.getConfig().DI_COUNTER_THRESHOLD)
                                        return;
                                    DirectInput.sendMovement(bot.getCombatVariables().getW2Tile());
                                    bot.getCombatVariables().setCombatEventCase(0);
                                    bot.getCombatVariables().setCombatEvent(true);
                                    return;
                                }
                            }
                            //case 2/3 tick 3 -> 4
                            else if (
                                    (checkInfernoStartingCase(bot, player) == 2 || checkInfernoStartingCase(bot, player) == 3) &&
                                            bot.getCombatVariables().getWaveTicks() == 3
                            ) {
                                if (!Objects.equals(Players.getLocal().getServerPosition(), bot.getCombatVariables().getNWTile())) {
                                    if (bot.getCombatVariables().getDICounter() >= bot.getConfig().DI_COUNTER_THRESHOLD)
                                        return;
                                    DirectInput.sendMovement(bot.getCombatVariables().getNWTile());
                                    bot.getCombatVariables().setCombatEventCase(0);
                                    bot.getCombatVariables().setCombatEvent(true);
                                    return;
                                }
                            }
                            //case 2/3 tick 4 -> 5
                            else if (
                                    (checkInfernoStartingCase(bot, player) == 2 || checkInfernoStartingCase(bot, player) == 3) &&
                                            bot.getCombatVariables().getWaveTicks() == 4
                            ) {
                                if (!Objects.equals(Players.getLocal().getServerPosition(), bot.getCombatVariables().getW2Tile())) {
                                    if (bot.getCombatVariables().getDICounter() >= bot.getConfig().DI_COUNTER_THRESHOLD)
                                        return;
                                    DirectInput.sendMovement(bot.getCombatVariables().getW2Tile());
                                    bot.getCombatVariables().setCombatEventCase(0);
                                    bot.getCombatVariables().setCombatEvent(true);
                                    return;
                                }
                            }
                        }
                    }

                    if((checkInfernoStartingCase(bot, player) == 0 || checkInfernoStartingCase(bot, player) == 1 || checkInfernoStartingCase(bot, player) == 5) && !safeHealOrNibblersCheck(monsters, true)){
                        bot.getCombatVariables().setIgnoreNibblers(true);
                    }
                    if((checkInfernoStartingCase(bot, player) == 0 || checkInfernoStartingCase(bot, player) == 1 || checkInfernoStartingCase(bot, player) == 5) && safeHealOrNibblersCheck(monsters, true)){
                        bot.getCombatVariables().setIgnoreNibblers(false);
                    }

                    //Killing nibblers in case 1 is risky
                    if(checkInfernoStartingCase(bot, player) != 1 || safeHealOrNibblersCheck(monsters, true)){
                        if(monsters.stream().anyMatch((m) -> jal_nib.test(m) && m.isAlive())){
                            //if(!bot.getCombatVariables().isIgnoreNibblers() && monsters.stream().anyMatch((m) -> jal_nib.test(m) && m.isAlive())){
                            if(!new ArrayList<>(Arrays.asList(1, 2, 3, 4, 5)).contains(bot.getCombatVariables().getWaveTicks())){
                                log.info("Checking for JAL_NIB_SAFELY_NORTH_PILLAR Event.");
                                if (JAL_NIB_SAFELY_NORTH_PILLAR.setEvent(bot, player, monsters, nPillar)) return;
                            }

                            log.info("Checking for JAL_NIB Event.");
                            if (JAL_NIB.setEvent(bot, player, monsters, nPillar)) return;
                        }

                        //Handle Nibbler events on case 4 OR after waiting period
                        if((checkInfernoStartingCase(bot, player) == 4 && !(bot.getCombatVariables().getMage().contains(2) || bot.getCombatVariables().getMage().contains(4))) || safeHealOrNibblersCheck(monsters, true) || !new ArrayList<>(Arrays.asList(1, 2, 3, 4, 5)).contains(bot.getCombatVariables().getWaveTicks())){
                            if ((!bot.getCombatVariables().isIgnoreNibblers() && !bot.getCombatVariables().isToggle()) && monsters.stream().anyMatch((m) -> jal_nib.test(m) && m.isAlive())) {
                                if(checkInfernoStartingCase(bot, player) == 2 || checkInfernoStartingCase(bot, player) == 3 || checkInfernoStartingCase(bot, player) == 4 || safeHealOrNibblersCheck(monsters, true)){
                                    log.info("Checking for JAL_NIB_RISKY_SOUTH_PILLAR Event.");
                                    if (JAL_NIB_RISKY_SOUTH_PILLAR.setEvent(bot, player, monsters, nPillar)) return;

                                    log.info("Checking for JAL_NIB_RISKY_WEST_PILLAR Event.");
                                    if (JAL_NIB_RISKY_WEST_PILLAR.setEvent(bot, player, monsters, nPillar)) return;

                                    log.info("Checking for JAL_NIB_SAFELY_SOUTH_PILLAR Event.");
                                    if (JAL_NIB_SAFELY_SOUTH_PILLAR.setEvent(bot, player, monsters, nPillar)) return;

                                    log.info("Checking for JAL_NIB_SAFELY_WEST_PILLAR Event.");
                                    if (JAL_NIB_SAFELY_WEST_PILLAR.setEvent(bot, player, monsters, nPillar)) return;
                                }
                            }
                        }
                    }

                    if(bot.getCombatVariables().getEventDestination() != null && Objects.equals(player.getServerPosition(), bot.getCombatVariables().getEventDestination())){
                        bot.getCombatVariables().setEventDestination(null);
                    }else if(bot.getCombatVariables().getEventDestination() != null && !Objects.equals(player.getServerPosition(), bot.getCombatVariables().getEventDestination())){
                        if(Objects.equals(bot.getCombatVariables().getEventDestination(), bot.getCombatVariables().getE2Tile()) || Objects.equals(bot.getCombatVariables().getEventDestination(), bot.getCombatVariables().getE62Tile())){
                            regularPath(bot, player, bot.getCombatVariables().getEventDestination(), false, false);
                        }else{
                            regularPath(bot, player, bot.getCombatVariables().getEventDestination(), false, true);
                        }
                        return;
                    }


                    if(checkInfernoStartingCase(bot, player) != 4 && new ArrayList<>(Arrays.asList(1, 2, 3, 4, 5)).contains(bot.getCombatVariables().getWaveTicks())){
                        log.info("Checking for HEAL_OFF_ONLY_LOS_OR_LAST_MONSTER Event.");
                        if (HEAL_OFF_ONLY_LOS_OR_LAST_MONSTER.setEvent(bot, player, monsters, nPillar)) return;

                        log.info("Checking for ATTACK_IN_SIGHT Event.");
                        if (ATTACK_IN_SIGHT.setEvent(bot, player, monsters, nPillar)) return;
                        bot.getCombatVariables().setCombatEventCase(0);
                        bot.getCombatVariables().setCombatEvent(true);
                        return;
                    }

                    if((checkInfernoStartingCase(bot, player) == 2 || checkInfernoStartingCase(bot, player) == 3 || checkInfernoStartingCase(bot, player) == 4) && !(bot.getCombatVariables().getMage().contains(2) || bot.getCombatVariables().getMage().contains(4))){
                        Area safeRangeWofN = new Area.Rectangular(
                                new Coordinate(nPillar.getPosition().getX() - 10, nPillar.getPosition().getY(), nPillar.getPosition().getPlane()),
                                new Coordinate(nPillar.getPosition().getX() - 1, nPillar.getPosition().getY() + 2, nPillar.getPosition().getPlane())
                        );

                        if(safeRangeWofN.contains(player)){
                            log.info("Checking for OFF_TICKING W_OF_N Event.");
                            checkForSameTickDangers(bot, player, safeRangeWofN);

                            log.info("Checking for OFF_TICKING Event.");
                            if(OFF_TICKING.setEvent(bot, player)) return;

                            log.info("Checking for ATTACK_FAR_TARGET Event.");
                            if (ATTACK_FAR_TARGET.setEvent(bot, player, monsters, nPillar)) return;
                        }else{
                            log.info("Checking for OFF_TICKING Event.");
                            checkForSameTickDangers(bot, player, player.getServerPosition().getArea().grow(5, 5));

                            log.info("Checking for OFF_TICKING Event.");
                            if (OFF_TICKING.setEvent(bot, player)) return;

                            bot.getCombatVariables().setCombatEventCase(0);
                            bot.getCombatVariables().setCombatEvent(false);
                            //regularPath(bot, player, nearestCoordinate(bot, new ArrayList<>(safeRangeWofN.getCoordinates())), true, false);
                        }
                    }
                    else if(checkInfernoStartingCase(bot, player) == 4 && (bot.getCombatVariables().getMage().contains(2) || bot.getCombatVariables().getMage().contains(4))){

                        if(!Objects.equals(player.getServerPosition(), bot.getCombatVariables().getE2Tile()) &&
                                (player.getServerPosition().getX() < bot.getCombatVariables().getE2Tile().getX() || player.getServerPosition().getY() != bot.getCombatVariables().getE2Tile().getY())){
                                //!Objects.equals(player.getServerPosition(), bot.getCombatVariables().getE61Tile())){
                            int[][] collisionFlags = bot.getCombatVariables().getCollisionFlags();
                            if(((collisionFlags[bot.getCombatVariables().getE2Tile().getSceneOffset().getX()][bot.getCombatVariables().getE2Tile().getSceneOffset().getY()] >> 26) & 1) == 1){
                                if(((collisionFlags[bot.getCombatVariables().getE62Tile().getSceneOffset().getX()][bot.getCombatVariables().getE62Tile().getSceneOffset().getY()] >> 26) & 1) != 1){
                                    regularPath(bot, player, bot.getCombatVariables().getE62Tile(), true, false);
                                }else if(((collisionFlags[bot.getCombatVariables().getE72Tile().getSceneOffset().getX()][bot.getCombatVariables().getE72Tile().getSceneOffset().getY()] >> 26) & 1) != 1){
                                    regularPath(bot, player, bot.getCombatVariables().getE72Tile(), true, false);
                                }else{
                                    regularPath(bot, player, bot.getCombatVariables().getE82Tile(), true, false);
                                }
                            }else{
                                regularPath(bot, player, bot.getCombatVariables().getE2Tile(), true, false);
                            }
                            return;
                        }

                        if(bot.getCombatVariables().getDIMovement() > 0){
                            bot.getCombatVariables().setCombatEventCase(0);
                            bot.getCombatVariables().setCombatEvent(true);
                        }else{
                            log.info("Checking for HEAL_OFF_ONLY_LOS_OR_LAST_MONSTER Event.");
                            if (HEAL_OFF_ONLY_LOS_OR_LAST_MONSTER.setEvent(bot, player, monsters, nPillar)) return;

                            log.info("Checking for ATTACK_IN_SIGHT Event.");
                            if (ATTACK_IN_SIGHT.setEvent(bot, player, monsters, nPillar)) return;
                        }
                    }

                    if((bot.getCombatVariables().isIgnoreNibblers() || monsters.stream().noneMatch((m) -> jal_nib.test(m) && m.isAlive()))){
                        if(Objects.equals(player.getServerPosition(), bot.getCombatVariables().getNibTile())){
                            regularPath(bot, player, bot.getCombatVariables().getN2Tile(), true, true);
                        }

                        if (monsters.stream().anyMatch((m) -> jal_ak_mini.test(m) && m.isAlive()) || Npcs.newQuery().ids(7694, 7695, 7696).results().stream().toList().size() > 0) {
                            log.info("Checking for MINIS_CLUMPED Event.");
                            if (JAL_AK_MINI_CLUMPED.setEvent(bot, player, monsters, nPillar)) return;
                        }

                        Area safeRange = new Area.Rectangular(
                                new Coordinate(nPillar.getPosition().getX() - 12, nPillar.getPosition().getY(), nPillar.getPosition().getPlane()),
                                new Coordinate(nPillar.getPosition().getX() - 1, nPillar.getPosition().getY() + 4, nPillar.getPosition().getPlane())
                        );

                        if(safeRange.contains(player.getServerPosition())){
                            log.info("Checking for IN_DANGER Event.");
                            if(IN_DANGER.setEvent(bot, player, monsters, nPillar)) return;
                        }

                        if(monsters.size() == 1){
                            log.info("case 1");
                            if(bot.getCombatVariables().isSouth()){
                                log.info("Checking for MONSTERS_SOUTH_OR_WEST_OF_NORTH_PILLAR_POSITIONING Event.");
                                if (MONSTERS_SOUTH_OR_WEST_OF_NORTH_PILLAR_POSITIONING.setEvent(bot, player, monsters, nPillar)) return;

                                if (bot.getCombatVariables().isSouth() || bot.getCombatVariables().isNorth()) {
                                    log.info("Checking for MONSTERS_SOUTH_OF_NORTH_PILLAR_PEEK Event.");
                                    if (!bot.getCombatVariables().isPriorityOverride() && MONSTERS_SOUTH_OF_NORTH_PILLAR_PEEK.setEvent(bot, player, monsters, nPillar)) return;
                                }
                                if (bot.getCombatVariables().isSouth() || bot.getCombatVariables().isNorth()) {
                                    log.info("Checking for MONSTERS_SOUTH_OF_NORTH_PILLAR_ATTACK Event.");
                                    if (!bot.getCombatVariables().isPriorityOverride() && MONSTERS_SOUTH_OF_NORTH_PILLAR_ATTACK.setEvent(bot, player, monsters, nPillar)) return;
                                }
                            }else if(
                                    (monsters.get(0).getCurrentPos().getX() >= nPillar.getPosition().getX() + 3 ||
                                    (monsters.get(0).getCurrentPos().getX() <= nPillar.getPosition().getX() - 1 &&
                                     monsters.get(0).getCurrentPos().getX() >= nPillar.getPosition().getX() - 4)) &&
                                     monsters.get(0).getCurrentPos().getY() >= nPillar.getPosition().getY()
                            ){
                                log.info("case 2");
                                //Is north is a fix for melee as last monster
                                if(!bot.getCombatVariables().isNorth() && !Objects.equals(player.getServerPosition(), bot.getCombatVariables().getN2Tile())){
                                    regularPath(bot, player, bot.getCombatVariables().getN2Tile(), true, true);
                                    return;
                                }else{
                                    if(bot.getCombatVariables().getDIMovement() > 0){
                                        bot.getCombatVariables().setCombatEventCase(0);
                                        bot.getCombatVariables().setCombatEvent(true);
                                    }else{
                                        log.info("Checking for HEAL_OFF_ONLY_LOS_OR_LAST_MONSTER Event.");
                                        if (HEAL_OFF_ONLY_LOS_OR_LAST_MONSTER.setEvent(bot, player, monsters, nPillar)) return;

                                        log.info("Checking for ATTACK_IN_SIGHT Event.");
                                        if (ATTACK_IN_SIGHT.setEvent(bot, player, monsters, nPillar)) return;
                                    }
                                }
                            }else if((monsters.get(0).getCurrentPos().getX() <= nPillar.getPosition().getX() - 4)){
                                log.info("case 3");
                                if(!Objects.equals(player.getServerPosition(), bot.getCombatVariables().getE2Tile()) &&
                                        (player.getServerPosition().getX() < bot.getCombatVariables().getE2Tile().getX() || player.getServerPosition().getY() != bot.getCombatVariables().getE2Tile().getY())){
                                        //!Objects.equals(player.getServerPosition(), bot.getCombatVariables().getE62Tile())){
                                    int[][] collisionFlags = bot.getCombatVariables().getCollisionFlags();
                                    if(((collisionFlags[bot.getCombatVariables().getE2Tile().getSceneOffset().getX()][bot.getCombatVariables().getE2Tile().getSceneOffset().getY()] >> 26) & 1) == 1){
                                        if(((collisionFlags[bot.getCombatVariables().getE62Tile().getSceneOffset().getX()][bot.getCombatVariables().getE62Tile().getSceneOffset().getY()] >> 26) & 1) != 1){
                                            regularPath(bot, player, bot.getCombatVariables().getE62Tile(), true, false);
                                        }else if(((collisionFlags[bot.getCombatVariables().getE72Tile().getSceneOffset().getX()][bot.getCombatVariables().getE72Tile().getSceneOffset().getY()] >> 26) & 1) != 1){
                                            regularPath(bot, player, bot.getCombatVariables().getE72Tile(), true, false);
                                        }else{
                                            regularPath(bot, player, bot.getCombatVariables().getE82Tile(), true, false);
                                        }
                                    }else{
                                        regularPath(bot, player, bot.getCombatVariables().getE2Tile(), true, false);
                                    }
                                    return;
                                }else{
                                    bot.getCombatVariables().setCombatEventCase(0);
                                    bot.getCombatVariables().setCombatEvent(true);
                                    return;
                                }
                            }
                        }else{
                            //log.info("Checking if we're in north area");
                            Area northArea = new Area.Rectangular(
                                    new Coordinate(nPillar.getPosition().getX(), nPillar.getPosition().getY() + 3, nPillar.getPosition().getPlane()),
                                    new Coordinate(nPillar.getPosition().getX() + 2, nPillar.getPosition().getY() + 7, nPillar.getPosition().getPlane())
                            );

                            if(northArea.contains(player) && bot.getCombatVariables().isNorth()) {
                                Area safeRangeNofN = new Area.Rectangular(
                                        new Coordinate(nPillar.getPosition().getX(), nPillar.getPosition().getY() + 3, nPillar.getPosition().getPlane()),
                                        new Coordinate(nPillar.getPosition().getX() + 2, nPillar.getPosition().getY() + 4, nPillar.getPosition().getPlane())
                                );

                                log.info("Checking for OFF_TICKING N_OF_N Event.");
                                checkForSameTickDangers(bot, player, safeRangeNofN);

                                log.info("Checking for OFF_TICKING Event.");
                                if(OFF_TICKING.setEvent(bot, player)) return;

                                log.info("this should fire if melee goes north");
                                if (!Objects.equals(player.getServerPosition(), bot.getCombatVariables().getN2Tile())) {
                                    regularPath(bot, player, bot.getCombatVariables().getN2Tile(), true, true);
                                    return;
                                } else {
                                    if(bot.getCombatVariables().getDIMovement() > 0){
                                        bot.getCombatVariables().setCombatEventCase(0);
                                        bot.getCombatVariables().setCombatEvent(true);
                                    }else{
                                        log.info("Checking for HEAL_OFF_ONLY_LOS_OR_LAST_MONSTER Event.");
                                        if (HEAL_OFF_ONLY_LOS_OR_LAST_MONSTER.setEvent(bot, player, monsters, nPillar)) return;

                                        log.info("Checking for ATTACK_IN_SIGHT Event.");
                                        if (ATTACK_IN_SIGHT.setEvent(bot, player, monsters, nPillar)) return;
                                    }
                                }
                            }

                            //Fix east position when meleer is north of us
                            if(player.getServerPosition().getX() == bot.getCombatVariables().getE2Tile().getX() && bot.getCombatVariables().isNorth()) {
                                log.info("Checking for HEAL_OFF_ONLY_LOS_OR_LAST_MONSTER Event.");
                                if (HEAL_OFF_ONLY_LOS_OR_LAST_MONSTER.setEvent(bot, player, monsters, nPillar)) return;

                                log.info("Checking for ATTACK_IN_SIGHT Event.");
                                if (ATTACK_IN_SIGHT.setEvent(bot, player, monsters, nPillar)) return;
                            }

                            if(bot.getCombatVariables().isWest()){
                                log.info("Checking for MAGER_PRIORITY_SOUTH_AND_WEST Event.");
                                if (PRIORITY_SOUTH_AND_WEST.setEvent(bot, player, monsters, nPillar)) return;
                            }

                            if(bot.getCombatVariables().isEast()){
                                log.info("Checking for MAGER_PRIORITY_SOUTH_AND_EAST Event.");
                                if (PRIORITY_SOUTH_AND_EAST.setEvent(bot, player, monsters, nPillar)) return;
                            }

                            if(!bot.getCombatVariables().isWest() && !bot.getCombatVariables().isEast()){
                                log.info("Checking for MAGER_PRIORITY_TWO_SOUTH_OF_NORTH_PILLAR Event.");
                                if (PRIORITY_TWO_SOUTH_OF_NORTH_PILLAR.setEvent(bot, player, monsters, nPillar)) return;
                            }

                            if(checkInfernoStartingCase(bot, player) != 3){
                                log.info("Checking for MOVE_TO_SAFER_TILE Event.");
                                if (MOVE_TO_SAFER_TILE.setEvent(bot, player, monsters, nPillar)) return;
                            }

                            if(bot.getCombatVariables().getDIMovement() > 0){
                                bot.getCombatVariables().setCombatEventCase(0);
                                bot.getCombatVariables().setCombatEvent(true);
                            }else{
                                log.info("Checking for HEAL_OFF_ONLY_LOS_OR_LAST_MONSTER Event.");
                                if (HEAL_OFF_ONLY_LOS_OR_LAST_MONSTER.setEvent(bot, player, monsters, nPillar)) return;

                                log.info("Checking for ATTACK_IN_SIGHT Event.");
                                if (ATTACK_IN_SIGHT.setEvent(bot, player, monsters, nPillar)) return;
                            }

                            if(checkInfernoStartingCase(bot, player) == 0 || checkInfernoStartingCase(bot, player) == 5 || safeHealOrNibblersCheck(monsters, true)){
                                log.info("Checking for MONSTERS_SOUTH_OR_WEST_OF_NORTH_PILLAR_POSITIONING Event.");
                                if (MONSTERS_SOUTH_OR_WEST_OF_NORTH_PILLAR_POSITIONING.setEvent(bot, player, monsters, nPillar)) return;

                                if(checkInfernoStartingCase(bot, player) == 5 && !bot.getCombatVariables().getMage().isEmpty() && !bot.getCombatVariables().getRange().isEmpty()){
                                    ArrayList<Monster> deadlyMonsters = new ArrayList<>(monsters.stream().filter((m) ->jal_zek.test(m) || jal_xil.test(m)).toList());
                                    for(Monster m : deadlyMonsters){
                                        if((jal_zek.test(m) && m.getCurrentPos().getX() < nPillar.getPosition().getX() - 4) ||
                                                (jal_xil.test(m) && m.getCurrentPos().getX() < nPillar.getPosition().getX() - 3)){
                                            log.info("Checking for HEAL_OFF_ONLY_LOS_OR_LAST_MONSTER Event.");
                                            if (HEAL_OFF_ONLY_LOS_OR_LAST_MONSTER.setEvent(bot, player, monsters, nPillar)) return;

                                            log.info("Checking for ATTACK_IN_SIGHT Event.");
                                            if (ATTACK_IN_SIGHT.setEvent(bot, player, monsters, nPillar)) return;

                                            bot.getCombatVariables().setCombatEventCase(0);
                                            bot.getCombatVariables().setCombatEvent(true);
                                        }
                                    }
                                }

                                if (!bot.getCombatVariables().isEast() && !bot.getCombatVariables().isWest() && bot.getCombatVariables().isSouth()){
                                    log.info("Checking for MONSTERS_SOUTH_OF_NORTH_PILLAR_PEEK Event.");
                                    if (!bot.getCombatVariables().isPriorityOverride() && MONSTERS_SOUTH_OF_NORTH_PILLAR_PEEK.setEvent(bot, player, monsters, nPillar)) return;

                                    log.info("Checking for MONSTERS_SOUTH_OF_NORTH_PILLAR_ATTACK Event.");
                                    if (!bot.getCombatVariables().isPriorityOverride() && MONSTERS_SOUTH_OF_NORTH_PILLAR_ATTACK.setEvent(bot, player, monsters, nPillar)) return;
                                }
                            }
                        }
                    }

                    if(bot.getCombatVariables().getDIMovement() == 0 && (checkInfernoStartingCase(bot, player) == 2 || checkInfernoStartingCase(bot, player) == 3 || safeHealOrNibblersCheck(monsters, true))){
                        log.info("Checking for OFF_TICKING Event.");
                        checkForSameTickDangers(bot, player, player.getServerPosition().getArea().grow(5, 5));

                        log.info("Checking for OFF_TICKING Event.");
                        if (OFF_TICKING.setEvent(bot, player)) return;

                        if(bot.getCombatVariables().getDIMovement() > 0 || bot.getCombatVariables().getDIEquipment() > 0){
                            bot.getCombatVariables().setCombatEventCase(0);
                            bot.getCombatVariables().setCombatEvent(true);
                        }else {
                            bot.getCombatVariables().setCombatEventCase(0);
                            bot.getCombatVariables().setCombatEvent(false);
                        }
                    }else{
                        bot.getCombatVariables().setCombatEventCase(0);
                        bot.getCombatVariables().setCombatEvent(true);
                    }
                }
            } else if(bot.getCombatVariables().getEventCounter() == 67 || bot.getCombatVariables().getEventCounter() == 68){
                noCombatEvent(bot);
            } else if(bot.getCombatVariables().getEventCounter() == 69){
                log.info("Checking for FOLLOW_ZUK_SHIELD_EVENT Event.");
                if (FOLLOW_ZUK_SHIELD.setEvent(bot, player, monsters)) return;
            }
        }
    }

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

        log.info("dangerousMonsters is: " + dangerousMonsters);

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

    public static void checkSlayerEvents(Bot bot, Player player) {
        List<Monster> monsters = CombatUtils.getAvailableMonsters(bot);
//        if (monsters.stream().anyMatch(adamant)) {
//            log.info("ADAMANT_POISON Event");
//            ADAMANT_POISON.setEvent(bot, player);
//        }
        //Rune Dragon event
//            else if(monsters.stream().anyMatch(rune) && ( bot.getCombatVariables().getProjectileType() == 5)){
//                RUNE_LIGHTNING.setEvent(bot, player);
//            }
    }

    public static void checkGrotesqueGuardiansEvents(Bot bot, Player player) {
        List<Monster> monsters = CombatUtils.getAvailableMonsters(bot);
        if(monsters.stream().anyMatch(dawnP1)) {
            P1_POSITION.setEvent(bot, player);
        } else if (monsters.stream().anyMatch(dawnP3)) {
            log.info("Checking for DAWN_P3 Event.");
            DAWN_P3.setEvent(bot, player);
        } else if (monsters.stream().anyMatch(dusk)) {
            log.info("Checking for DUSK_EVENTS Event.");
            DUSK_EVENTS.setEvent(bot, player);
        }
        log.info("Checking for OFF_TICKING Event.");
        checkForSameTickDangers(bot, player, player.getServerPosition().getArea().grow(10, 10));

        log.info("Checking for OFF_TICKING Event.");
        OFF_TICKING.setEvent(bot, player);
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
            bot.getCombatVariables().setCombatEventToggle(false);
            bot.getCombatVariables().setPendingAction(false);
            bot.getCombatVariables().setCombatEvent(false);
            bot.getCombatVariables().setOffTicking(false);
            //bot.getCombatVariables().setSwitching(true);
            bot.getCombatVariables().setArrived(false);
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
                checkSlayerEvents(bot, player);
                checkCerberusEvents(bot, player);
                checkGrotesqueGuardiansEvents(bot, player);
                checkCerberusEvents(bot, player);
                checkHydraEvents(bot, player);
                //checkFightCavesEvents(bot, player);
                checkInfernoEvents(bot, player);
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
            bot.getCombatVariables().setCombatEventToggle(false);
            bot.getCombatVariables().setPendingAction(false);
            bot.getCombatVariables().setCombatEvent(false);
            bot.getCombatVariables().setOffTicking(false);
            //bot.getCombatVariables().setSwitching(true);
            bot.getCombatVariables().setArrived(false);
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
    public static final Predicate<Monster> duskP2 = m -> (m.getId() == 7855);
    public static final Predicate<Monster> dawnP3 = m -> m.getId() == 7884;
    public static final Predicate<Monster> dusk = m -> (m.getId() == 7851 || m.getId() == 7887 || m.getId() == 7888 || m.getId() == 7889);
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

    public static boolean areWeUsingCorrectEquipment(Bot bot, Player player, Monster monster, boolean singleItemEquip) {
        checkStyles(bot, monster.getName(), monster.getId());
        log.info("style is: " + bot.getCombatVariables().getStyle());
        if(!EquipmentUtils.doWeNeedToChangeEquipment(bot, false)) return false;
        return getMissingEquipment(bot, bot.getCombatVariables().getEquipment()).isEmpty();
    }

    public static boolean areWeUsingEventEquipment(Bot bot, AttackStyles style, boolean singleItemEquip) {
        if (!Objects.equals(bot.getCombatVariables().getStyle(), style)) {
            bot.getCombatVariables().setStyle(style);
            bot.getCombatVariables().setEquipment(new ArrayList<>(List.of(getEquipmentByStyle(bot))));
        }
        if(!EquipmentUtils.doWeNeedToChangeEquipment(bot, singleItemEquip)) return false;
        return getMissingEquipment(bot, bot.getCombatVariables().getEquipment()).isEmpty();
    }

    public static void checkStyles(Bot bot, String mName, int id) {
        log.info("Checking combat style for " + mName);
        if (mName != null) {
            AttackStyles mWeakness = MonstersData.getMonster(convertName(mName)).getWeakness(bot, id);
            log.info("Monster weakness is: " + mWeakness);
            if (mWeakness != null) {
                if (!Objects.equals(bot.getCombatVariables().getStyle(), mWeakness)) {
                    log.info("Setting combat style to " + mWeakness);
                    bot.getCombatVariables().setStyle(mWeakness);
                    bot.getCombatVariables().setEquipment(new ArrayList<>(List.of(getEquipmentByStyle(bot))));
                }
            }else{

            }
        }
    }

    public static boolean checkIfAlreadyAttacking(Bot bot, Player player, Monster monster){
        if(player == null) return true;
        if (monster == null || !monster.getNpc().isValid()) return true;

        log.info("Did we even do this");

        Npc pTarget = (Npc) player.getTarget();
        return pTarget != null && pTarget.getIndex() == monster.getIndex();
    }

    public static void attackingFlow(Bot bot, Player player, Monster monster) throws NullPointerException {
        if (bot.getCombatVariables().isPendingAction()) return;
        if (bot.getCombatVariables().isPendingAttack()) return;
        if (checkIfAlreadyAttacking(bot, player, monster)) return;

        Area mArea = getMonsterArea(monster);
        String mName = monster.getName();
        if (mName == null || mArea == null) return;

        log.info("we made it here 1");

        //TODO come back to this
        //if (MonstersData.getMonster(convertName(mName)).getIgnore()) return;

        CombatGauge healthBar = monster.getNpc().getHealthGauge();
        if (healthBar != null && healthBar.getCurrentWidth() == 0) return;

//        if(Magic.getAutocastingSpell() != null){
//            //if(!areWeUsingEventEquipment(bot, AttackStyles.NIBBLER_FREEZE, false)) return;
//        }else{
//
//        }
        if(!areWeUsingCorrectEquipment(bot, player, monster, false)) return;

        log.info("We made it here 2");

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

    public static boolean monsterNotInReach(Bot bot, Monster monster, int monsterAttackRange){
        Coordinate pPos = Players.getLocal().getServerPosition();

        Area mArea = monster.getArea().getArea().grow(monsterAttackRange, monsterAttackRange);

        if(mArea.contains(pPos)) return false;

        mArea = CombatUtils.getMonsterArea(monster, monster.getNextPos());

        //log.info("pPos = " + pPos);
        //log.info("mArea = " + mArea);

        mArea = mArea.getArea().grow(monsterAttackRange, monsterAttackRange);

        //log.info("mArea with range = " + mArea);

        if(!mArea.contains(pPos)){
            Coordinate mNextNextPos = getMonstersNextNextPos(bot, monster, false);

            if(Objects.equals(monster.getCurrentPos(), mNextNextPos)){
                log.info("monsters doesnt move");
            }else{
                log.info("monsters next next position is = " + mNextNextPos);
            }

            mArea = CombatUtils.getMonsterArea(monster, mNextNextPos);
            //log.info("mArea = " + mArea);
            mArea = mArea.getArea().grow(monsterAttackRange, monsterAttackRange);
            //log.info("mArea with range = " + mArea);

        }
        return !mArea.contains(pPos);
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
        if(bot.getCombatVariables().getDICounter() >= bot.getConfig().DI_COUNTER_THRESHOLD) return;
        if(bot.getCombatVariables().getDIMovement() > 0) return;
        if (!Objects.equals(player.getServerPosition(), monsterArea.getCenter())) {
            if (start) delayWhileWaitingForAttackAnimation(200, 250);
            DirectInput.sendMovement(monsterArea.getCenter());
            delayWhileNotIdle(80, 100);
        }
    }

    public static void attackMonster(Bot bot, Monster monster) {
        if(bot.getCombatVariables().getDICounter() >= bot.getConfig().DI_COUNTER_THRESHOLD) return;

        if (!monster.getNpc().isVisible()) Camera.turnTo(monster.getNpc());
        //if(bot.getCombatVariables().getDIMovement() == 0) return;
        log.info("Attacking: " + monster);

        //TODO fix
        if (Objects.equals(monster.getName(), "Cave Kraken")) {
            DirectInput.send(MenuAction.forNpc(monster.getNpc(), "Disturb"));
            delayWhileIdle(150, 200);
        } else {
            DirectInput.send(MenuAction.forNpc(monster.getNpc(), "Attack"));
            //delayUntilTarget(monster, 150, 200);
            bot.getCombatVariables().setPendingAttack(true);
        }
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

    public static void noCombatEvent(Bot bot){
        bot.getCombatVariables().setCombatEventToggle(false);
        bot.getCombatVariables().setPendingAction(false);
        bot.getCombatVariables().setCombatEvent(false);
        bot.getCombatVariables().setOffTicking(false);
        bot.getCombatVariables().setArrived(false);
    }

    public static int checkInfernoLineOfSightDangers(Bot bot, List<Monster> filteredMonsters, Coordinate view, boolean inRangeOfThem, boolean deadly, boolean unique){
        int blob = 0;
        int mage = 0;
        int range = 0;
        int melee = 0;
        int blobTicks = 0;
        int blobCount = 0;
        int mageTicks = 0;
        int mageCount = 0;
        int rangeTicks = 0;
        int rangeCount = 0;
        int meleeTicks = 0;
        int meleeCount = 0;
        for(Monster m : filteredMonsters) {
            Area mArea = m.getArea();
            int monsterAttackRange = m.getAttackRange();
            Area mAttackArea = mArea.getArea().grow(monsterAttackRange, monsterAttackRange);
            if(inRangeOfThem){
                if(monsterAttackRange == 1){
                    if(!m.getArea().contains(Players.getLocal().getServerPosition())){
                        if(m.isLOS() && !findAreaAdjacentCoords(m.getCurrentPos(), m.getArea(), m.getLength()).contains(Players.getLocal().getServerPosition())) {
                            continue;
                        }
                    }
                }
            }else{
                if(monsterAttackRange == 1){
                    if(m.getArea().contains(Players.getLocal().getServerPosition())){
                        if(jal_imKot.test(m)){
                            melee      = 1;
                            meleeCount = unique ? 1 : meleeCount + 1;
                            meleeTicks = m.getTicks();
                        }
                    }
                }
            }
            if(monsterAttackRange > 1){
                if (m.isLOS() && !mAttackArea.contains(Players.getLocal().getServerPosition())){
                    continue;
                }
            }

            if(monsterHasLOS(bot, m, mArea, view)){
                if(jal_ak.test(m)){
                    blob      = 1;
                    blobCount = unique ? 1 : blobCount + 1;
                    blobTicks = m.getTicks();
                }
                if(jal_imKot.test(m)){
                    melee      = 1;
                    meleeCount = unique ? 1 : meleeCount + 1;
                    meleeTicks = m.getTicks();
                }
                if(jal_xil.test(m)){
                    range      = 1;
                    rangeCount = unique ? 1 : rangeCount + 1;
                    rangeTicks = m.getTicks();
                }
                if(jal_zek.test(m)){
                    mage      = 1;
                    mageCount = unique ? 1 : mageCount + 1;
                    mageTicks = m.getTicks();
                }
            }
        }
        //if(deadly && (mage + range) > 1) return 999;
        if(blob + melee + range + mage == 1) return 1;
        if(mageTicks > 0 && rangeTicks > 0 && mageTicks == rangeTicks) return 999;
        return blobCount + meleeCount + rangeCount + mageCount;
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
}
