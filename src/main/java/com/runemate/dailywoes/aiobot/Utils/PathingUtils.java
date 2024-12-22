package com.runemate.dailywoes.aiobot.Utils;

import com.runemate.dailywoes.aiobot.BotStates.PathingStates.PathingStates;
import com.runemate.dailywoes.aiobot.Data.*;
import com.runemate.dailywoes.Bot;
import com.runemate.dailywoes.aiobot.Data.GameData.GameObjectsData;
import com.runemate.dailywoes.aiobot.Data.GameData.NPCsData;
import com.runemate.game.api.hybrid.entities.GameObject;
import com.runemate.game.api.hybrid.entities.Player;
import com.runemate.game.api.hybrid.input.direct.DirectInput;
import com.runemate.game.api.hybrid.local.hud.interfaces.Equipment;
import com.runemate.game.api.hybrid.location.Area;
import com.runemate.game.api.hybrid.location.Coordinate;
import com.runemate.game.api.hybrid.location.navigation.Path;
import com.runemate.game.api.hybrid.region.Players;
import com.runemate.game.api.hybrid.util.calculations.Distance;
import com.runemate.pathfinder.Pathfinder;
import com.runemate.pathfinder.data.Portal;
import com.runemate.pathfinder.model.POH;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.log4j.Log4j2;

import java.util.*;
import java.util.function.Predicate;
import java.util.regex.Pattern;
import java.util.stream.Stream;

import static com.runemate.dailywoes.aiobot.Utils.CombatUtils.findMonsterSearchCoordinate;
import static com.runemate.dailywoes.aiobot.Utils.CombatUtils.getMonsterArea;
import static com.runemate.dailywoes.aiobot.Utils.SlayerUtils.bankTask;
import static com.runemate.dailywoes.aiobot.Utils.Utils.*;

@Getter
@Setter
@Log4j2
public class PathingUtils {

    public static void walkToCoordinate(Bot bot, Coordinate location) {
        if (bot.getPathingVariables().getPath() != null) {
            if(bot.getPathingVariables().getPath().getNext() == null) {
                bot.getPathingVariables().resetPath();
                log.info("Resetting path");
            }else{
                log.info("path is valid: " + bot.getPathingVariables().getPath().isValid());
                bot.getPathingVariables().getPath().step();
                log.info("Taking step");
                delay(750, 1000);
            }
        } else {
            String teleport;

            if(bot.getGeneralVariables().getPathingState() == PathingStates.DONE){
                teleport = bot.getSlayerVariables().getMaster().getTeleport();
            }else{
                teleport = bot.getSlayerVariables().getTask().getTeleport();
            }

            log.info("Teleport is: {}", teleport);
            if(teleport.equals("FAIRY")){
                if(bot.getBankVariables().getAdditionalItems().contains("DRAMEN_STAFF")) {
                    log.info("We need to equip fairy ring staff");
                    EquipmentUtils.equipFairyRingStaff(bot);
                }else{
                    bankTask(bot);
                }
            }

            log.info("Building path");
            bot.getPathingVariables().setPath(buildPathing(bot, location, teleport));
            //TODO error catch?
        }
    }

    public static List<Coordinate> getMonsterOccupiedCoordinates(List<Monster> monsters, boolean nextPos){
        List<Coordinate> occupied = new ArrayList<>();

        for(Monster m : monsters){
            if(m.getMonster() == null) continue;
            Area mArea = nextPos ? getMonsterArea(m, m.getNextPos()) : getMonsterArea(m);

            if(mArea == null) continue;
            occupied.addAll(mArea.getCoordinates());
        }
        return occupied;
    }

    public static boolean monsterAreaWithinRegion(Monster m, Predicate<Coordinate> conditional){
        Area mArea = getMonsterArea(m);

        if(mArea == null) return false;

        for(Coordinate c : mArea.getCoordinates()){
            if(conditional.test(c)) return true;
        }

        return false;
    }

    public static Coordinate monsterCanAndWillMove(Bot bot, Monster monster, Coordinate mPos, int length, int xDif, int yDif){
        List<Monster> monsters = new ArrayList<>(bot.getCombatVariables().getMonsters().stream().filter((m) -> m != null && m.getMonster() != null && !m.getIgnore() && m.isAlive()).toList());
        List<Monster> filteredMonsters = new ArrayList<>(monsters.stream().filter((m) -> m != monster).toList());
        filteredMonsters.removeIf(m -> m.getHp() == 0);
        filteredMonsters.removeIf(m -> !m.isAlive());

        List<Coordinate> occupied = new ArrayList<>(getMonsterOccupiedCoordinates(filteredMonsters, false));
        int[][] collisionFlags = bot.getCombatVariables().getCollisionFlags();

        if(Math.abs(xDif) > 1) xDif = xDif/Math.abs(xDif);
        if(Math.abs(yDif) > 1) yDif = yDif/Math.abs(yDif);

        List<Coordinate> xSide = new ArrayList<>();
        List<Coordinate> ySide = new ArrayList<>();

        if(xDif > 0){
            for(int i = 0; i < length; i++){
                xSide.add(new Coordinate(mPos.getX() + length - 1, mPos.getY() + i, mPos.getPlane()));
            }
        }else if(xDif < 0){
            for(int i = 0; i < length; i++){
                xSide.add(new Coordinate(mPos.getX(), mPos.getY() + i, mPos.getPlane()));
            }
        }

        if(yDif > 0){
            for(int i = 0; i < length; i++){
                ySide.add(new Coordinate(mPos.getX() + i, mPos.getY() + length - 1, mPos.getPlane()));
            }
        }else if(yDif < 0){
            for(int i = 0; i < length; i++){
                ySide.add(new Coordinate(mPos.getX() + i, mPos.getY(), mPos.getPlane()));
            }
        }

        boolean moveX = true;
        boolean moveDX = true;
        if(xDif != 0){
            int direction;
            if(xDif == 1){
                direction = 3;
            }else{
                direction = 7;
            }
            for(Coordinate c : xSide) {
                Coordinate c2 = new Coordinate(c.getX() + xDif, c.getY(), c.getPlane());

                int flags = collisionFlags[c2.getSceneOffset().getX()][c2.getSceneOffset().getY()];
                if (!checkTraversible(c2, direction, flags, collisionFlags, true)){
                    if(!(yDif < 0 && c2.getY() == mPos.getY() + length - 1 || yDif > 0 && c2.getY() == mPos.getY())){
                        moveDX = false;
                    }
                    moveX = false;
                }
                if (occupied.contains(c2)){
                    if(!(yDif < 0 && c2.getY() == mPos.getY() + length - 1 || yDif > 0 && c2.getY() == mPos.getY())){
                        moveDX = false;
                    }
                    moveX = false;
                }
            }
        }else{
            moveX = false;
        }

        boolean moveY = true;
        boolean moveDY = true;
        if(yDif != 0){
            int direction;
            if(yDif == 1){
                direction = 1;
            }else{
                direction = 5;
            }
            for(Coordinate c : ySide) {
                Coordinate c2 = new Coordinate(c.getX(), c.getY() + yDif, c.getPlane());
                int flags = collisionFlags[c2.getSceneOffset().getX()][c2.getSceneOffset().getY()];
                if (!checkTraversible(c2, direction, flags, collisionFlags, true)){
                    if(!(xDif < 0 && c2.getX() == mPos.getX() + length - 1 || xDif > 0 && c2.getX() == mPos.getX())){
                        moveDY = false;
                    }
                    moveY = false;
                }
                if (occupied.contains(c2)){
                    if(!(xDif < 0 && c2.getX() == mPos.getX() + length - 1 || xDif > 0 && c2.getX() == mPos.getX())){
                        moveDY = false;
                    }
                    moveY = false;
                }
            }
        }else{
            moveY = false;
        }

        int direction = -1;
        if(xDif == -1 && yDif == 1){
            direction = 0;
        }else if(xDif == 1 && yDif == 1){
            direction = 2;
        }else if(xDif == 1 && yDif == -1){
            direction = 4;
        }else if(xDif == -1 && yDif == -1){
            direction = 6;
        }

        boolean moveD = true;
        if(xDif != 0 && yDif != 0){
            if(direction == -1){
                moveD = false;
            }else{
                Coordinate diagonal = new Coordinate(mPos.getX() + xDif, mPos.getY() + yDif, mPos.getPlane());

                int flags = collisionFlags[diagonal.getSceneOffset().getX()][diagonal.getSceneOffset().getY()];
                if (!checkTraversible(diagonal, direction, flags, collisionFlags, true)) moveD = false;
                Coordinate ns;
                Coordinate ew;
                if(direction == 0){
                    ns = new Coordinate(diagonal.getX() + 1, diagonal.getY(), diagonal.getPlane());
                    ew = new Coordinate(diagonal.getX(), diagonal.getY() - 1, diagonal.getPlane());
                }else if(direction == 6){
                    ns = new Coordinate(diagonal.getX(), diagonal.getY() + 1, diagonal.getPlane());
                    ew = new Coordinate(diagonal.getX() + 1, diagonal.getY(), diagonal.getPlane());
                }
                else if(direction == 2){
                    ns = new Coordinate(diagonal.getX() - 1, diagonal.getY(), diagonal.getPlane());
                    ew = new Coordinate(diagonal.getX(), diagonal.getY() - 1, diagonal.getPlane());
                }else {
                    ns = new Coordinate(diagonal.getX(), diagonal.getY() + 1, diagonal.getPlane());
                    ew = new Coordinate(diagonal.getX() - 1, diagonal.getY(), diagonal.getPlane());
                }
                if (occupied.contains(diagonal) || occupied.contains(ns) || occupied.contains(ew)) moveD = false;
            }
        }else{
            moveD = false;
        }

        boolean insideXBounds = false;
        for(Coordinate c : ySide){
            if(c.getX() == Players.getLocal().getServerPosition().getX()){
                insideXBounds = true;
            }
        }

        //log.info("yDif: " + yDif);

//        log.info("moveDX: " + moveDX);
//        log.info("moveDY: " + moveDY);
//        log.info("insideXBounds: " + insideXBounds);
        if(moveDX && moveDY && moveD){
            Coordinate nextPos = new Coordinate(mPos.getX() + xDif, mPos.getY() + yDif, mPos.getPlane());
            if(getMonsterArea(monster, nextPos).contains(Players.getLocal().getServerPosition())){
                //log.info("Moving diagonal would put us under the monster, so Monster will move left-right");
                monster.setStuck(false);
                return new Coordinate(mPos.getX() + xDif, mPos.getY(), mPos.getPlane());
            }else{
                //log.info("Monster will move diagonal");
                monster.setStuck(false);
                return new Coordinate(mPos.getX() + xDif, mPos.getY() + yDif, mPos.getPlane());
            }
        }else if(moveX && !moveY){
            Coordinate nextPos = new Coordinate(mPos.getX() + xDif, mPos.getY(), mPos.getPlane());
            if(getMonsterArea(monster, nextPos).contains(Players.getLocal().getServerPosition())){
                //log.info("Moving left-right would put us under the monster, so Monster won't move");
                return mPos;
            }else{
                //log.info("Monster will move left-right");
                monster.setStuck(false);
                return new Coordinate(mPos.getX() + xDif, mPos.getY(), mPos.getPlane());
            }
        }else if(!moveX && moveY){
            Coordinate nextPos = new Coordinate(mPos.getX(), mPos.getY() + yDif, mPos.getPlane());

            //log.info("xDif is: " + xDif);
            //log.info("yDif is: " + yDif);
            Coordinate pNS = new Coordinate(Players.getLocal().getServerPosition().getX(), Players.getLocal().getServerPosition().getY() - yDif, mPos.getPlane());
            Coordinate pEW = new Coordinate(Players.getLocal().getServerPosition().getX() - xDif, Players.getLocal().getServerPosition().getY(), mPos.getPlane());
            Coordinate pDiag = new Coordinate(Players.getLocal().getServerPosition().getX() - xDif, Players.getLocal().getServerPosition().getY() - yDif, mPos.getPlane());

            if(getMonsterArea(monster, nextPos).contains(Players.getLocal().getServerPosition())){
                //log.info("Moving up-down would put us under the monster, so Monster won't move");
                return mPos;
            }else if(monster.getArea().contains(pDiag) && !monster.getArea().contains(pNS) && !monster.getArea().contains(pEW)) {
                //log.info("Monster likely corner trapped, so Monster won't move");
                monster.setStuck(true);
                return mPos;
            }else{
                //log.info("Monster will move up-down");
                monster.setStuck(false);
                return new Coordinate(mPos.getX(), mPos.getY() + yDif, mPos.getPlane());
            }
        }else{
            //log.info("Monster wont move");
            //monster.setStuck(true);
            return mPos;
        }
    }

    public static Path buildPathing(Bot bot, Coordinate location, String teleport) {
        Pathfinder pathfinder = Pathfinder.create(bot);
        log.info("Building Pathfinder Path to {}", location.toString());
        //log.info("bot.getConfig().isHOUSE_FAIRY_RING(): " + bot.getConfig().isHOUSE_FAIRY_RING());
        POH poh;
        Portal portal;
        try{
            if(!bot.getConfig().isUSING_HOUSE()) throw new Exception();
            if(teleport.equals("KOUREND_CASTLE")) teleport = "KOUREND";
            portal = Portal.valueOf(teleport);
            poh = POH.builder()
                    .mountedGlory(bot.getConfig().isHOUSE_GLORY())
                    .mountedXericsTalisman(bot.getConfig().isHOUSE_XERICS())
                    .mountedDigsitePendant(bot.getConfig().isHOUSE_DIGSITE())
                    .spiritTree(bot.getConfig().isHOUSE_SPIRIT_TREE())
                    //TODO case for elite diary completed
                    .fairyRing(bot.getConfig().isHOUSE_FAIRY_RING() && Equipment.containsAnyOf("Dramen staff", "Lunar staff"))
                    .nexusPortal(portal)
                    .portal(portal)
                    .build();
            log.info("Teleport portal is: {}", portal);
        }catch(Exception e){
            poh = POH.builder()
                    .mountedGlory(bot.getConfig().isHOUSE_GLORY())
                    .mountedXericsTalisman(bot.getConfig().isHOUSE_XERICS())
                    .mountedDigsitePendant(bot.getConfig().isHOUSE_DIGSITE())
                    .spiritTree(bot.getConfig().isHOUSE_SPIRIT_TREE())
                    //TODO case for elite diary completed
                    .fairyRing(bot.getConfig().isHOUSE_FAIRY_RING() && Equipment.containsAnyOf("Dramen staff", "Lunar staff"))
                    .build();
            log.info("Teleport portal is null");
        }
        return pathfinder.pathBuilder()
                .enableMinigameTeleports(false)
                .destination(location)
                .preferAccuracy()
                .poh(poh)
                .findPath();
    }

    public static String[] checkObstacleRequirements(Bot bot, String[] params, int index) {
        ArrayList<String> obstacles = new ArrayList<>(Arrays.asList(params).subList(index, params.length));
        ArrayList<String> pathingItems = new ArrayList<>();
        ArrayList<Integer> pathingItemsCount = new ArrayList<>();
        for (String s : new ArrayList<>(Arrays.asList(params).subList(index, params.length))) {
            if (isNpcOrObjectOrCoord(s) == 1) {
                if (GameObjectsData.getGameObject(s).getItem(bot) != null) {
                    String item = GameObjectsData.getGameObject(s).getItem(bot).getKey();
                    log.info("Adding {} to required Items.", item);
                    if (pathingItems.contains(item)) {
                        pathingItemsCount.set(pathingItems.indexOf(item), pathingItemsCount.get(pathingItems.indexOf(item)) + 1);
                    } else {
                        pathingItems.add(item);
                        pathingItemsCount.add(1);
                    }
                }
//                if (GameObjectsData.valueOf(s).getCondition() != null) {
//                    String skill = Skill.valueOf(GameObjectsData.valueOf(s).getCondition().split(", ")[0]).name();
//                    int cur = Skill.valueOf(GameObjectsData.valueOf(s).getCondition().split(", ")[0]).getBaseLevel();
//                    int req = Integer.parseInt(GameObjectsData.valueOf(s).getCondition().split(", ")[1]);
//                    if (req > cur) {
//                        log.info("Missing level " + req + " " + skill);
//                        obstacles.remove(s);
//                    }
//                }
            }
        }
        for (int i = 0; i < pathingItems.size(); i++) {
            if (!bot.getBankVariables().getAdditionalItems().contains(pathingItems.get(i))) {
                bot.getBankVariables().addAdditionalItems(new ArrayList<>(List.of(pathingItems.get(i))));
                bot.getBankVariables().addAdditionalItemsQtys(new ArrayList<>(List.of(pathingItemsCount.get(i))));
            }
        }
        return Stream.concat((new ArrayList<>(Arrays.asList(params).subList(0, index))).stream(), obstacles.stream()).toList().toArray(new String[0]);
    }


    public static void setMasterPathing(Bot bot) {
        setPathing(
                bot,
                bot.getSlayerVariables().getMaster().getDestination(),
                new ArrayList<>()
        );
    }

    public static void setTaskPathing(Bot bot) {
        setPathing(
                bot,
                bot.getSlayerVariables().getTask().getDestination(),
                new ArrayList<>(Arrays.asList(bot.getSlayerVariables().getTask().getObstacles()))
        );
    }

    public static void setBankPathing(Bot bot) {
        setPathing(
                bot,
                bot.getGeneralVariables().getBankParameters()[1],
                new ArrayList<>(Arrays.asList(bot.getGeneralVariables().getBankParameters()).subList(2, bot.getGeneralVariables().getBankParameters().length))
        );
    }

    public static void setTeleportPathing(Bot bot) {
        setPathing(
                bot,
                bot.getGeneralVariables().getTeleportParameters()[0],
                new ArrayList<>(Arrays.asList(bot.getGeneralVariables().getTeleportParameters()).subList(1, bot.getGeneralVariables().getTeleportParameters().length))
        );
    }

    public static void setPathing(Bot bot, String destination, ArrayList<String> obstacles) {
        log.info("Destination is: {}", String.join(",", destination));
        bot.getPathingVariables().setDestination(destination.split(", "));
        bot.getPathingVariables().setDestinationType(isNpcOrObjectOrCoord(destination));
        setObstaclesAndTypes(bot, obstacles);
    }

    public static void setObstaclesAndTypes(Bot bot, ArrayList<String> obstacles) {
        log.info("Obstacles are: {}", String.join(",", obstacles));
        ArrayList<Integer> obstacleTypes = new ArrayList<>();
        for (String obstacle : obstacles) {
            obstacleTypes.add(isNpcOrObjectOrCoord(obstacle));
        }
        bot.getPathingVariables().setObstacles(obstacles);
        bot.getPathingVariables().setObstacleTypes(obstacleTypes);
    }

    public static boolean checkNextInstanceObject(Bot bot, String objectName, String var3) {
        log.info("Checking next object");
        Player player = Players.getLocal();
        if (player != null) {
            delay(250, 500);
            delayWhileMoving(250, 500);
            delay(1200, 1500);
            GameObject object = com.runemate.game.api.hybrid.region.GameObjects.newQuery().names(Pattern.compile(objectName)).results().nearest();
            if (object != null && object.getArea() != null) {
                log.info("I see the next object");
                ArrayList<Coordinate> surrCoords = new ArrayList<>(object.getArea().getSurroundingCoordinates());
                for (int x = 0; x < 10; x++) {
                    for (Coordinate c : surrCoords) {
                        if (c.isReachable()) {
                            bot.getPathingVariables().removeObstacle();
                            delayWhileMoving(100, 150);
                            delayWhileNotIdle(100, 150);
                            log.info("Removing {} from obstacles", var3);
                        }
                    }
                    delayWhileNotIdle(200, 250);
                }
            }else{
                return false;
            }
        }
        return true;
    }

    public static boolean checkNextCoord(Bot bot, String[] coords, String var3) {
        Coordinate obstacle;
        if (coords != null) {
            Player player = Players.getLocal();
            if (player != null && player.getServerPosition().getPlane() != Integer.parseInt(coords[2])) {
                log.info("Waiting to complete action.");
                delayWhileOnDifferentPlane(200, 250, Integer.parseInt(coords[2]));
            }
            log.info("Checking if next obstacle is reachable.");
            obstacle = new Coordinate(Integer.parseInt(coords[0]), Integer.parseInt(coords[1]), Integer.parseInt(coords[2]));
            Path nextPath;
            for (int x = 0; x < 10; x++) {
                nextPath = buildPathing(bot, obstacle, null);
                if (nextPath != null) {
                    bot.getPathingVariables().removeObstacle();
                    delayWhileMoving(100, 150);
                    delayWhileNotIdle(100, 150);
                    log.info("Removing {} from obstacles.", var3);
                    break;
                }
                delayWhileNotIdle(200, 250);
            }
        }
        return true;
    }

    public static int isNpcOrObjectOrCoord(String s) {
        if (s.contains(", ")) {
            return -1;
        }
        for (Map.Entry<String, GameObjectsData.GameObject> entry : GameObjectsData.getGameObjectsMap().entrySet()) {
            if (entry.getValue().getKey().equalsIgnoreCase(s)) {
                return 1;
            }
        }
        for (Map.Entry<String, NPCsData.NPC> entry : NPCsData.getNpcsMap().entrySet()) {
            if (entry.getValue().getKey().equalsIgnoreCase(s)) {
                return 2;
            }
        }
        return 0;
    }

    public static String[] getObstacleCoord(Bot bot, String obstacle, int i) {
        switch (i) {
            case -1 -> {
                return obstacle.split(", ");
            }
            case 1 -> {
                return GameObjectsData.getGameObject(obstacle).getCoordinates().split(", ");
            }
            case 2 -> {
                return NPCsData.getNPC(obstacle).getCoordinates().split(", ");
            }
            default -> {
                log.info("Unknown obstacle type.");
                retry(bot, "Unknown obstacle type.");
                return null;
            }
        }
    }

    public static void setPathingListeners(Bot bot) {
        if (bot.getGeneralVariables().getPathingState() != PathingStates.BANK) {
            activateRunListener(bot);
            //activateDangerListener(bot);
        } else {
            deactivateRunListener(bot);
        }
    }

    public static void generateAndWalkPath(Bot bot, Coordinate start, Coordinate goal, boolean delay, boolean ignoreMonsters) {
        if(bot.getCombatVariables().getDICounter() >= bot.getConfig().DI_COUNTER_THRESHOLD) return;
        if(bot.getCombatVariables().getDIMovement() > 0) return;
        CombatPathing path = new CombatPathing(bot);

        bot.getCombatVariables().setPathCoords(path.generatePath(start, goal, true, ignoreMonsters));

        if (bot.getCombatVariables().getPathCoords() != null && !bot.getCombatVariables().getPathCoords().isEmpty()) {
            if (start.equals(bot.getCombatVariables().getPathCoords().get(0))) {
                bot.getCombatVariables().getPathCoords().remove(0);
            }
            if (bot.getCombatVariables().getPathCoords() != null && !bot.getCombatVariables().getPathCoords().isEmpty()) {
                if(bot.getCombatVariables().getDICounter() >= bot.getConfig().DI_COUNTER_THRESHOLD) return;
                DirectInput.sendMovement(bot.getCombatVariables().getPathCoords().get(0));
                bot.getCombatListener().checkPlayerFuturePos(bot.getCombatVariables().getPathCoords().get(0));
                bot.getCombatVariables().setDIMovement(delay ? 2 : 1);
            }
        }
    }

    public static Coordinate nearestSafeCoordinateAroundDestination(Bot bot, Coordinate dest) {
        Coordinate nearest;
        if(bot.getSlayerVariables().getBoss() != null && Objects.equals(bot.getSlayerVariables().getBoss().getKey(), "VORKATH")){
            Coordinate pPos = Players.getLocal().getServerPosition();
            if(Coordinate.uninstance(pPos).getX() <= 2270){
                return new Coordinate(pPos.getX() + 4, pPos.getY(), pPos.getPlane());
            }else if(Coordinate.uninstance(pPos).getX() >= 2274){
                return new Coordinate(pPos.getX() - 4, pPos.getY(), pPos.getPlane());
            }
        }
        ArrayList<Coordinate> options = new ArrayList<>(dest.getArea().grow(5, 5).getCoordinates());
        nearest = nearestSafeCoordinate(bot, options);
        return nearest;
    }

    public static Coordinate nearestSafeCoordinate(Bot bot, ArrayList<Coordinate> options) {
        int[][] collisionFlags = bot.getCombatVariables().getCollisionFlags();
        Area sceneBoundaries = bot.getCombatVariables().getSceneBoundaries();

        Coordinate nearest = null;
        //Collections.shuffle(options);
        for (Coordinate c : options) {
            int flags = collisionFlags[c.getSceneOffset().getX()][c.getSceneOffset().getY()];
            //log.info("Checking tile: " + c);
            if (sceneBoundaries.contains(c) && c.isReachable() && !checkDangers(flags)) {
                if (Distance.between(c, bot.getCombatVariables().getPPos()) <
                        Distance.between(nearest, bot.getCombatVariables().getPPos())) {
                    nearest = c;
                }
            }
        }
        //log.info("nearest safe is:" + nearest);
        return nearest;
    }

    public static Coordinate nearestCoordinate(Bot bot, ArrayList<Coordinate> options) {
        Coordinate nearest = null;
        for (Coordinate c : options) {
            if (Distance.between(c, bot.getCombatVariables().getPPos()) <
                    Distance.between(nearest, bot.getCombatVariables().getPPos())) {
                nearest = c;
            }
        }
        return nearest;
    }

    public static boolean isDestinationValid(Bot bot) {
        Coordinate goal = bot.getCombatVariables().getEventDestination();

        if (goal == null) return false;
        int[][] collisionFlags = bot.getCombatVariables().getCollisionFlags();
        int flags = collisionFlags[goal.getSceneOffset().getX()][goal.getSceneOffset().getY()];

        return checkDangers(flags);
    }

    public static void walkToNearestSafeCoordinate(Bot bot, Area targetArea, Area dangerArea){
        if(bot.getCombatVariables().getDIMovement() > 0) return;
        ArrayList<Coordinate> targetCoords = new ArrayList<>(targetArea.getCoordinates());
        ArrayList<Coordinate> dangerCoords = new ArrayList<>(dangerArea.getCoordinates());
        targetCoords.removeAll(dangerCoords);
        Coordinate safe = nearestSafeCoordinate(bot, targetCoords);
        log.info("safe tile is: {}", safe);
        if (safe == null){
            targetCoords = new ArrayList<>(targetArea.getArea().grow(1, 1).getCoordinates());
            targetCoords.removeAll(dangerCoords);
            safe = nearestSafeCoordinate(bot, targetCoords);
        }
        bot.getCombatVariables().setEventDestination(safe);
        PathingUtils.generateAndWalkPath(bot, Players.getLocal().getServerPosition(), bot.getCombatVariables().getEventDestination(), false, false);
    }

    public static void adjustDestination(Bot bot) {
        Coordinate goal = bot.getCombatVariables().getEventDestination();

        if (goal == null) {
            Coordinate pPos = bot.getCombatVariables().getPPos();
            goal = nearestSafeCoordinateAroundDestination(bot, pPos);
        }
        bot.getCombatVariables().setEventDestination(goal);
    }

    public static boolean checkDangers(int flags) {
        //We don't check 25 as that tells us a monster is there, not that we need to move
        for (int type = 26; type <= 29; type++) {
            if (((flags >> type) & 1) == 1) {
                //log.info("type is: " + type);
                return true;
            }
        }
        return ((flags >> 8) & 1) == 1;
    }

    public static boolean checkDanger(int flags, int type) {
        return ((flags >> type) & 1) == 1;
    }

    public static boolean checkCoordinateForDanger(Bot bot, Coordinate c) throws IndexOutOfBoundsException {
        int[][] collisionFlags = bot.getCombatVariables().getCollisionFlags();
        int flags = collisionFlags[c.getSceneOffset().getX()][c.getSceneOffset().getY()];
        return checkDangers(flags);
    }


    public static ArrayList<Coordinate> findAreaAdjacentCoords(Coordinate c, Area m, int l) {
        int swX = c.getX();
        int swY = c.getY();
        int swZ = c.getPlane();
        ArrayList<Coordinate> adjacent = (ArrayList<Coordinate>) m.getArea().getSurroundingCoordinates();
        removeCorners(swX, swY, swZ, l, adjacent);
        return adjacent;
    }

    private static void removeCorners(int targetX, int targetY, int targetZ, int targetSize, ArrayList<Coordinate> adjacent) {
        adjacent.remove(new Coordinate(targetX - 1, targetY - 1, targetZ));
        adjacent.remove(new Coordinate(targetX - 1, targetY + targetSize, targetZ));
        adjacent.remove(new Coordinate(targetX + targetSize, targetY - 1, targetZ));
        adjacent.remove(new Coordinate(targetX + targetSize, targetY + targetSize, targetZ));
    }

    public final static Comparator<Monster> compareDistanceToPlayer = (m1, m2) -> {
        Double y1 = Distance.between(Players.getLocal(), m1.getNpc());
        Double y2 = Distance.between(Players.getLocal(), m2.getNpc());
        return Double.compare(y1, y2);
    };

    public final static Comparator<GameObject> compareYPositionsDesc = (i1, i2) -> {
        Integer y1 = i1.getPosition().getY();
        Integer y2 = i2.getPosition().getY();
        return y2.compareTo(y1);
    };

    public final static Comparator<GameObject> compareYPositions = (i1, i2) -> {
        Integer y1 = i1.getPosition().getY();
        Integer y2 = i2.getPosition().getY();
        return y1.compareTo(y2);
    };

    public final static Comparator<GameObject> compareXPositions = (i1, i2) -> {
        Integer x1 = i1.getPosition().getX();
        Integer x2 = i2.getPosition().getX();
        return x1.compareTo(x2);
    };

    // 0, 1, 2, 3, 4, 5, 6, 7, 8
    //nw, n,ne, e,se, s,sw, w, o
    public static boolean checkTraversible(Coordinate c, int direction, int flags, int[][] collisionFlags, boolean monster) {
        if((((flags >> 8) & 1) == 1)) return false;
        return checkCollisionFlagsForLOSandMovement(c, direction, flags, collisionFlags, monster, false, false, false);
    }

    public static boolean checkLineOfSight(Coordinate c, int direction, int flags, int[][] collisionFlags, boolean diag, boolean flag) {
        if((((flags >> 17) & 1) == 1)) return false;
        return checkCollisionFlagsForLOSandMovement(c, direction, flags, collisionFlags, false, true, diag, flag);
    }

    public static boolean checkCollisionFlagsForLOSandMovement(Coordinate c, int direction, int flags, int[][] collisionFlags, boolean monster, boolean LOS, boolean diag, boolean flag) {
        int diagonal_flag_ns = 0;
        int diagonal_flag_ew = 0;
        int direction_ns = 0;
        int direction_ew = 0;

//        if(flag) log.info("LOS dir 0: " + (((flags >> (0 + 9)) & 1) == 1));
//        if(flag) log.info("LOS dir 1: " + (((flags >> (1 + 9)) & 1) == 1));
//        if(flag) log.info("LOS dir 2: " + (((flags >> (2 + 9)) & 1) == 1));
//        if(flag) log.info("LOS dir 3: " + (((flags >> (3 + 9)) & 1) == 1));
//        if(flag) log.info("LOS dir 4: " + (((flags >> (4 + 9)) & 1) == 1));
//        if(flag) log.info("LOS dir 5: " + (((flags >> (5 + 9)) & 1) == 1));
//        if(flag) log.info("LOS dir 6: " + (((flags >> (6 + 9)) & 1) == 1));
//        if(flag) log.info("LOS dir 7: " + (((flags >> (7 + 9)) & 1) == 1));

        if(!monster){
            if(direction == 0){
                direction_ns = 1;
                direction_ew = 7;
                diagonal_flag_ns = collisionFlags[c.getSceneOffset().getX()][c.getSceneOffset().getY() + 1];
                diagonal_flag_ew = collisionFlags[c.getSceneOffset().getX() - 1][c.getSceneOffset().getY()];
            }else if(direction == 2){
                direction_ns = 1;
                direction_ew = 3;
                diagonal_flag_ns = collisionFlags[c.getSceneOffset().getX()][c.getSceneOffset().getY() + 1];
                diagonal_flag_ew = collisionFlags[c.getSceneOffset().getX() + 1][c.getSceneOffset().getY()];
            }else if(direction == 4){
                direction_ns = 5;
                direction_ew = 3;
                diagonal_flag_ns = collisionFlags[c.getSceneOffset().getX()][c.getSceneOffset().getY() - 1];
                diagonal_flag_ew = collisionFlags[c.getSceneOffset().getX() + 1][c.getSceneOffset().getY()];
            }else if(direction == 6){
                direction_ns = 5;
                direction_ew = 7;
                diagonal_flag_ns = collisionFlags[c.getSceneOffset().getX()][c.getSceneOffset().getY() - 1];
                diagonal_flag_ew = collisionFlags[c.getSceneOffset().getX() - 1][c.getSceneOffset().getY()];
            }
        }

//        if(flag) log.info("LOS NS dir 0: " + (((diagonal_flag_ns >> (0 + 9)) & 1) == 1));
//        if(flag) log.info("LOS NS dir 1: " + (((diagonal_flag_ns >> (1 + 9)) & 1) == 1));
//        if(flag) log.info("LOS NS dir 2: " + (((diagonal_flag_ns >> (2 + 9)) & 1) == 1));
//        if(flag) log.info("LOS NS dir 3: " + (((diagonal_flag_ns >> (3 + 9)) & 1) == 1));
//        if(flag) log.info("LOS NS dir 4: " + (((diagonal_flag_ns >> (4 + 9)) & 1) == 1));
//        if(flag) log.info("LOS NS dir 5: " + (((diagonal_flag_ns >> (5 + 9)) & 1) == 1));
//        if(flag) log.info("LOS NS dir 6: " + (((diagonal_flag_ns >> (6 + 9)) & 1) == 1));
//        if(flag) log.info("LOS NS dir 7: " + (((diagonal_flag_ns >> (7 + 9)) & 1) == 1));

//        if(flag) log.info("LOS EW dir 0: " + (((diagonal_flag_ew >> (0 + 9)) & 1) == 1));
//        if(flag) log.info("LOS EW dir 1: " + (((diagonal_flag_ew >> (1 + 9)) & 1) == 1));
//        if(flag) log.info("LOS EW dir 2: " + (((diagonal_flag_ew >> (2 + 9)) & 1) == 1));
//        if(flag) log.info("LOS EW dir 3: " + (((diagonal_flag_ew >> (3 + 9)) & 1) == 1));
//        if(flag) log.info("LOS EW dir 4: " + (((diagonal_flag_ew >> (4 + 9)) & 1) == 1));
//        if(flag) log.info("LOS EW dir 5: " + (((diagonal_flag_ew >> (5 + 9)) & 1) == 1));
//        if(flag) log.info("LOS EW dir 6: " + (((diagonal_flag_ew >> (6 + 9)) & 1) == 1));
//        if(flag) log.info("LOS EW dir 7: " + (((diagonal_flag_ew >> (7 + 9)) & 1) == 1));
//        if(flag) log.info("LOS EW dir 8: " + (((diagonal_flag_ew >> (8 + 9)) & 1) == 1));


        //log.info("flags: " + flags);
//        if(LOS){
//            if((direction % 2 == 0) && (
//                    (((flags >> (direction_ns + 9)) & 1) == 1) || (((diagonal_flag_ns >> 17) & 1) == 1)
//            )) return false;
//            if((((flags >> (direction + 9)) & 1) == 1) || (((flags >> 17) & 1) == 1)) return false;
//            return true;
////        }else if(LOS){
////            if((direction % 2 == 0) && (
////                    ((((flags >> (direction_ns + 9)) & 1) == 1) || (((diagonal_flag_ns >> 17) & 1) == 1)) &&
////                            ((((flags >> (direction_ew + 9)) & 1) == 1) || (((diagonal_flag_ew >> 17) & 1) == 1))
////            )) return false;
////            if((((flags >> (direction + 9)) & 1) == 1) || (((flags >> 17) & 1) == 1)) return false;
////            return true;
//        if(flag) log.info("flag: " + flags);
//        if(flag) log.info("diagonal_flag_ns: " + diagonal_flag_ns);
//        if(flag) log.info("direction_ns: " + direction_ns);
//        if(flag) log.info("diagonal_flag_ew: " + diagonal_flag_ew);
//        if(flag) log.info("direction_ew: " + direction_ew);

        if(LOS && diag){
            if((direction % 2 == 0) && (
                    (((diagonal_flag_ns >> (direction_ew + 9)) & 1) == 1) || (((diagonal_flag_ns >> 17) & 1) == 1)
            )) return false;
            if((direction % 2 == 0) && (
                    (((flags >> (direction_ns + 9)) & 1) == 1) || (((flags >> 17) & 1) == 1)
            )) return false;
            if((((flags >> (direction + 9)) & 1) == 1) || (((flags >> 17) & 1) == 1)) return false;
            return true;
        }
        else if(LOS){
            if((direction % 2 == 0) && (
                    ((((diagonal_flag_ns >> (direction_ew + 9)) & 1) == 1) || (((diagonal_flag_ns >> 17) & 1) == 1)) ||
                    ((((diagonal_flag_ew >> (direction_ns + 9)) & 1) == 1) || (((diagonal_flag_ew >> 17) & 1) == 1))
            )) return false;
            if((direction % 2 == 0) && (
                    ((((flags >> (direction_ns + 9)) & 1) == 1) || (((flags >> 17) & 1) == 1)) ||
                    ((((flags >> (direction_ew + 9)) & 1) == 1) || (((flags >> 17) & 1) == 1))
            )) return false;
            if((((flags >> (direction + 9)) & 1) == 1) || (((flags >> 17) & 1) == 1)) return false;
            return true;
        }
        else{
            if((direction % 2 == 0) && (
                    (((diagonal_flag_ns >> direction_ns) & 1) == 1) || (((diagonal_flag_ns >> 8) & 1) == 1) &&
                    (((diagonal_flag_ew >> direction_ew) & 1) == 1) || (((diagonal_flag_ew >> 8) & 1) == 1)
            )) return false;
            if((((flags >> direction) & 1) == 1) || (((flags >> 8) & 1) == 1)) return false;
            return true;
        }
    }

    public static Coordinate getMonstersNextNextPos(Bot bot, Monster monster, boolean debug) {
        Coordinate pPos = Players.getLocal().getServerPosition();
        if (monster.getArea().contains(pPos)) return monster.getCurrentPos();

        Area mArea = monster.getArea();
        int monsterAttackRange = monster.getAttackRange();
        Area mAttackArea = mArea.getArea().grow(monsterAttackRange, monsterAttackRange);
        if(monsterAttackRange == 1){
            if(monster.isLOS() && findAreaAdjacentCoords(monster.getCurrentPos(), monster.getArea(), monster.getLength()).contains(pPos)) {
                return monster.getCurrentPos();
            }
        }else{
            if (monster.isLOS() && mAttackArea.contains(pPos)){
                return monster.getCurrentPos();
            }
        }

        Coordinate mPos = monster.getNextPos();
        CombatPathing path = new CombatPathing(bot);
        Coordinate mSearch = findMonsterSearchCoordinate(bot, monster, mArea, pPos);
        ArrayList<Coordinate> mPath = path.generatePath(mSearch, Players.getLocal().getServerPosition(), false, false);

        if (mPath != null && !mPath.isEmpty()) {
            int xMonsterPPosDif = (pPos.getX() - mPos.getX());
            int yMonsterPPosDif = (pPos.getY() - mPos.getY());
            int xMonsterDif = xMonsterPPosDif == 0 ? 0 : xMonsterPPosDif / Math.abs(xMonsterPPosDif);
            int yMonsterDif = yMonsterPPosDif == 0 ? 0 : yMonsterPPosDif / Math.abs(yMonsterPPosDif);
            int l = monster.getLength();
            mPath.remove(0);

            if(!mPath.isEmpty() && !Objects.equals(monster.getCurrentPos(), monster.getNextPos())){
                return monsterCanAndWillMove(bot, monster, monster.getNextPos(), l, xMonsterDif, yMonsterDif);
            }
        }
        return monster.getCurrentPos();
    }
}
