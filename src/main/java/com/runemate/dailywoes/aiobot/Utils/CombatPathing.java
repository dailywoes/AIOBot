package com.runemate.dailywoes.aiobot.Utils;

import com.runemate.dailywoes.Bot;
import com.runemate.game.api.hybrid.location.Coordinate;
import com.runemate.game.api.hybrid.region.Players;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.log4j.Log4j2;

import java.util.ArrayList;
import java.util.Collections;

import static com.runemate.dailywoes.aiobot.Utils.PathingUtils.checkTraversible;

@Getter
@Setter
@Log4j2
public class CombatPathing {
    private Bot bot;

    private ArrayList<Coordinate> checkedCoords = new ArrayList<>();
    private ArrayList<Coordinate> openCoords = new ArrayList<>();
    private ArrayList<Coordinate> pathCoords = new ArrayList<>();
    private ArrayList<Coordinate> shortPath = new ArrayList<>();
    private ArrayList<Coordinate> coords;
    private Coordinate[][] parents;
    private int[][] collisionFlags;
    private boolean[][] checked;


    boolean goalReached = false;
    private Coordinate current;
    private Coordinate start;
    private Coordinate goal;
    private int steps;

    private int xScale;
    private int yScale;

    private boolean player;
    private boolean ignoreMonsters;

    public CombatPathing(Bot bot) {
        this.bot = bot;
    }

    public ArrayList<Coordinate> generatePath(Coordinate current, Coordinate goal, boolean player, boolean ignoreMonsters) {
        if(current == null || goal == null) return null;

        this.ignoreMonsters = ignoreMonsters;
        this.player = player;

        setGoalReached(false);
        setCurrent(current);
        setStart(current);
        setGoal(goal);
        setSteps(0);

        setCostScale();

        return search();
    }

    public ArrayList<Coordinate> search() {
        this.collisionFlags = bot.getCombatVariables().getCollisionFlags();
        this.coords = bot.getCombatVariables().getSceneCoords();
        this.parents = new Coordinate[104][104];
        this.checked = new boolean[104][104];
        checkedCoords.clear();
        openCoords.clear();

//        if(player) log.info("start tile is: " + current);
//        if(player) log.info("goal tile is: " + goal);

        int iterations = 0;
        do {
            iterations++;
            if (steps > 500) return null;
            //log.info("Current tile is: " + current);
            //log.info("Goal tile is: " + goal);

            if (current.equals(goal)) {
                goalReached = true;
                //log.info("Goal reached");
                break;
            }

            checked[current.getSceneOffset().getX()][current.getSceneOffset().getY()] = true;
            checkedCoords.add(current);
            openCoords.remove(current);

            boolean[] directionBlocks1Step = new boolean[8];
            boolean[] directionBlocks2Step = new boolean[16];
            Coordinate[] directions1Step = getDirections1Step();
            Coordinate[] directions2Step = getDirections2Step();

            directionBlocks1Step = check4Cardinals1Step(directions1Step, directionBlocks1Step);
            directionBlocks1Step = check4Diagonals1Step(directions1Step, directionBlocks1Step);

            //below applies if run is enabled
            if (player && !bot.getCombatVariables().isSingleStep()) {
                directionBlocks2Step = check4Cardinals2Step(directions2Step, directionBlocks1Step, directionBlocks2Step);
                directionBlocks2Step = check8Diagonals2Step(directions2Step, directionBlocks1Step, directionBlocks2Step);
                directionBlocks2Step = check4Diagonals2Step(directions2Step, directionBlocks1Step, directionBlocks2Step);
            }

            int bestNodeIndex = 0;
            int bestNodefCost = 99999;

/*            log.info("Coord: " + directions1Step[0] + ", GCost: " + getGCost(directions1Step[0]) + ", HCost: " + getHCost(directions1Step[0]) + ", FCost: " + getFCost(directions1Step[0]));
            log.info("Coord: " + directions1Step[1] + ", GCost: " + getGCost(directions1Step[1]) + ", HCost: " + getHCost(directions1Step[1]) + ", FCost: " + getFCost(directions1Step[1]));
            log.info("Coord: " + directions1Step[2] + ", GCost: " + getGCost(directions1Step[2]) + ", HCost: " + getHCost(directions1Step[2]) + ", FCost: " + getFCost(directions1Step[2]));
            log.info("Coord: " + directions1Step[3] + ", GCost: " + getGCost(directions1Step[3]) + ", HCost: " + getHCost(directions1Step[3]) + ", FCost: " + getFCost(directions1Step[3]));
            log.info("Coord: " + directions1Step[4] + ", GCost: " + getGCost(directions1Step[4]) + ", HCost: " + getHCost(directions1Step[4]) + ", FCost: " + getFCost(directions1Step[4]));
            log.info("Coord: " + directions1Step[5] + ", GCost: " + getGCost(directions1Step[5]) + ", HCost: " + getHCost(directions1Step[5]) + ", FCost: " + getFCost(directions1Step[5]));
            log.info("Coord: " + directions1Step[6] + ", GCost: " + getGCost(directions1Step[6]) + ", HCost: " + getHCost(directions1Step[6]) + ", FCost: " + getFCost(directions1Step[6]));
            log.info("Coord: " + directions1Step[7] + ", GCost: " + getGCost(directions1Step[7]) + ", HCost: " + getHCost(directions1Step[7]) + ", FCost: " + getFCost(directions1Step[7]));*/



            try {
                for (int i = 0; i < openCoords.size(); i++) {
                    int curGCost = getGCost(openCoords.get(i));
                    int curFCost = getFCost(openCoords.get(i));
//                    log.info("cur coord: " + openCoords.get(i));
//                    log.info("cur F cost: " + curFCost);

                    if (curFCost < bestNodefCost) {
                        bestNodeIndex = i;
                        bestNodefCost = curFCost;
                    } else if (curFCost == bestNodefCost) {
                        if (getGCost(openCoords.get(i)) < getGCost(openCoords.get(bestNodeIndex))) {
                            bestNodeIndex = i;
                        }
                    }
                }
                current = openCoords.get(bestNodeIndex);
                //log.info("lowest f cost: " + getFCost(current));
            } catch (IndexOutOfBoundsException e) {
//                log.info(e);
//                ClientUI.showError("Error: Critical error, going to the bank.");
//                SlayerUtils.bankTask(bot);
            }
            steps++;
        } while (!goalReached);
        if(player) log.info("Goal reached");
        return backTrack();
    }

    public void printSurroundingCosts(Coordinate current) {
        int radius = 1;

        for (int j = radius; j >= -radius; j--) {
            String conditions = "\t";
            for (int i = -radius; i <= radius; i++) {
                int xPos = current.getX() + i;
                int yPos = current.getY() + j;

                getFCost(new Coordinate(xPos, yPos, current.getPlane()));

                conditions = conditions.concat("\t[");
                conditions = conditions.concat(
                        getGCost(new Coordinate(xPos, yPos, current.getPlane())) + ", " +
                                getHCost(new Coordinate(xPos, yPos, current.getPlane())) + ", " +
                                getFCost(new Coordinate(xPos, yPos, current.getPlane()))
                );
                conditions = conditions.concat("]");

            }
            log.info(conditions);
        }
    }



    public Coordinate[] getDirections1Step() {
        Coordinate[] directions = new Coordinate[8];
        directions[0] = new Coordinate(current.getX() - 1, current.getY() + 1, current.getPlane());
        directions[1] = new Coordinate(current.getX(), current.getY() + 1, current.getPlane());
        directions[2] = new Coordinate(current.getX() + 1, current.getY() + 1, current.getPlane());
        directions[3] = new Coordinate(current.getX() + 1, current.getY(), current.getPlane());
        directions[4] = new Coordinate(current.getX() + 1, current.getY() - 1, current.getPlane());
        directions[5] = new Coordinate(current.getX(), current.getY() - 1, current.getPlane());
        directions[6] = new Coordinate(current.getX() - 1, current.getY() - 1, current.getPlane());
        directions[7] = new Coordinate(current.getX() - 1, current.getY(), current.getPlane());
        return directions;
    }

    public Coordinate[] getDirections2Step() {
        Coordinate[] directions2 = new Coordinate[16];
        directions2[0] = new Coordinate(current.getX() - 2, current.getY() + 2, current.getPlane());
        directions2[1] = new Coordinate(current.getX() - 1, current.getY() + 2, current.getPlane());
        directions2[2] = new Coordinate(current.getX(), current.getY() + 2, current.getPlane());//n
        directions2[3] = new Coordinate(current.getX() + 1, current.getY() + 2, current.getPlane());
        directions2[4] = new Coordinate(current.getX() + 2, current.getY() + 2, current.getPlane());
        directions2[5] = new Coordinate(current.getX() + 2, current.getY() + 1, current.getPlane());
        directions2[6] = new Coordinate(current.getX() + 2, current.getY(), current.getPlane());//e
        directions2[7] = new Coordinate(current.getX() + 2, current.getY() - 1, current.getPlane());
        directions2[8] = new Coordinate(current.getX() + 2, current.getY() - 2, current.getPlane());
        directions2[9] = new Coordinate(current.getX() + 1, current.getY() - 2, current.getPlane());
        directions2[10] = new Coordinate(current.getX(), current.getY() - 2, current.getPlane());//s
        directions2[11] = new Coordinate(current.getX() - 1, current.getY() - 2, current.getPlane());
        directions2[12] = new Coordinate(current.getX() - 2, current.getY() - 2, current.getPlane());
        directions2[13] = new Coordinate(current.getX() - 2, current.getY() - 1, current.getPlane());
        directions2[14] = new Coordinate(current.getX() - 2, current.getY(), current.getPlane());//w
        directions2[15] = new Coordinate(current.getX() - 2, current.getY() + 1, current.getPlane());
        return directions2;
    }

    public boolean checkCoordinate(Coordinate c, int i) {
        if (c == null) return true;

        int flags = collisionFlags[c.getSceneOffset().getX()][c.getSceneOffset().getY()];
        if (checkTraversible(c, i, flags, collisionFlags, false)) {
            isOpenCoord(c);
            return true;
        } else {
            return false;
        }
    }

    public boolean[] check4Cardinals1Step(Coordinate[] directions1Step, boolean[] directionBlocks1Step) {
        for (int i = 1; i < 8; i = i + 2) {
            directionBlocks1Step[i] = !checkCoordinate(directions1Step[i], i);
        }
        return directionBlocks1Step;
    }

    public boolean[] check4Diagonals1Step(Coordinate[] directions1Step, boolean[] directionBlocks1Step) {
        for (int i = 0; i < 8; i += 2) {
            int adjacentIndex1 = (i == 0) ? 7 : i - 1;
            int adjacentIndex2 = i + 1;
            if (directionBlocks1Step[adjacentIndex1] || directionBlocks1Step[adjacentIndex2]) {
                directionBlocks1Step[i] = true;
                continue;
            }
            directionBlocks1Step[i] = !checkCoordinate(directions1Step[i], i);
        }
        return directionBlocks1Step;
    }

    public boolean[] check4Cardinals2Step(Coordinate[] directions2Step, boolean[] directionBlocks1Step, boolean[] directionBlocks2Step) {
        for (int i = 1; i < 8; i = i + 2) {
            if (directionBlocks1Step[i]) {
                directionBlocks2Step[2 * i] = true;
                continue;
            }
            directionBlocks2Step[2 * i] = !checkCoordinate(directions2Step[2 * i], i);
        }
        return directionBlocks2Step;
    }

    public boolean[] check8Diagonals2Step(Coordinate[] directions2Step, boolean[] directionBlocks1Step, boolean[] directionBlocks2Step) {
        for (int i = 1; i < 8; i++) {
            if (!directionBlocks1Step[i - 1]) {
                directionBlocks2Step[2 * i] = !checkCoordinate(directions2Step[2 * i], i);
                continue;
            }
            if (!directionBlocks1Step[i]) {
                directionBlocks2Step[2 * i] = !checkCoordinate(directions2Step[2 * i], i - 1);
                continue;
            }
            directionBlocks2Step[2 * i] = true;
        }
        return directionBlocks2Step;
    }

    public boolean[] check4Diagonals2Step(Coordinate[] directions2Step, boolean[] directionBlocks1Step, boolean[] directionBlocks2Step) {
        for (int i = 0; i < 16; i += 4) {
            int adjacentIndex1 = (i == 0) ? 15 : i - 1;
            int adjacentIndex2 = i + 1;
            if (directionBlocks2Step[adjacentIndex1] || directionBlocks2Step[adjacentIndex2]) {
                directionBlocks2Step[i] = true;
                continue;
            }
            directionBlocks2Step[i] = !checkCoordinate(directions2Step[i], i / 2);
        }
        return directionBlocks2Step;
    }

    public ArrayList<Coordinate> backTrack() {
        Coordinate current = goal;

        pathCoords.add(goal);

        while (current != null && current != start) {
            current = parents[current.getSceneOffset().getX()][current.getSceneOffset().getY()];
            if (current != null && current != start) {
                pathCoords.add(current);
            }
            //if(player) log.info("Reverse path is: " + pathCoords);
        }

        Collections.reverse(pathCoords);

        if(player){
            int xOffset = pathCoords.get(0).getX() - Players.getLocal().getServerPosition().getX();
            int yOffset = pathCoords.get(0).getY() - Players.getLocal().getServerPosition().getY();

            doWeChangeDirection(1, xOffset, yOffset);
            shortPath.add(pathCoords.get(pathCoords.size() - 1));

            log.info("Initial path is: {}", pathCoords);

            if(!bot.getCombatVariables().isSingleStep()){
                if(Players.getLocal().getServerPosition().getArea().grow(2, 2).contains(goal) && shortPath.size() == 2){
                    shortPath.remove(0);
                }
            }

            log.info("Short path is: {}", shortPath);

            return shortPath;
        }else{
            //log.info("Path is: " + pathCoords);
            return pathCoords;
        }
    }

    public void doWeChangeDirection(int index, int prevXOffset, int prevYOffset) {
        if (index == pathCoords.size()) return;
        int xOffset = pathCoords.get(index).getX() - pathCoords.get(index - 1).getX();
        int yOffset = pathCoords.get(index).getY() - pathCoords.get(index - 1).getY();
        if ((!((prevXOffset == xOffset) && (prevYOffset == yOffset))) ||
                (prevXOffset > 0 && prevYOffset == 0) ||
                (prevXOffset == 0 && prevYOffset > 0)) {
            shortPath.add(pathCoords.get(index - 1));
        }
        doWeChangeDirection(index + 1, xOffset, yOffset);
    }

    public void isOpenCoord(Coordinate c) {
        if (!openCoords.contains(c) && c.isReachable() && !checked[c.getSceneOffset().getX()][c.getSceneOffset().getY()]) {
            parents[c.getSceneOffset().getX()][c.getSceneOffset().getY()] = current;
            openCoords.add(c);
        }
    }

    public void setCostScale() {
        if ((Math.abs(start.getX() - goal.getX()) - Math.abs(start.getY() - goal.getY())) > 0) {
            xScale = 1;
            yScale = 2;
        } else {
            xScale = 2;
            yScale = 1;
        }
    }

    public int getGCost(Coordinate coord) {
        return calculateCost(start, coord);
    }

    public int getHCost(Coordinate coord) {
        return calculateCost(coord, goal);
    }

    private int calculateCost(Coordinate coord, Coordinate goal) {
        int xDistanceToGoal = Math.abs(goal.getX() - coord.getX());
        int yDistanceToGoal = Math.abs(goal.getY() - coord.getY());
        if(xDistanceToGoal == 0){
            return 100 * yDistanceToGoal;
        }
        if(yDistanceToGoal == 0){
            return 100 * xDistanceToGoal;
        }
        if(xDistanceToGoal > yDistanceToGoal){
            int diff = xDistanceToGoal - yDistanceToGoal;
            return (int) ((100 *Math.sqrt(Math.pow(yDistanceToGoal, 2) + Math.pow(yDistanceToGoal, 2))) + (100 * diff));
        }else if(yDistanceToGoal > xDistanceToGoal){
            int diff = yDistanceToGoal - xDistanceToGoal;
            return (int) ((100 *Math.sqrt(Math.pow(xDistanceToGoal, 2) + Math.pow(xDistanceToGoal, 2))) + (100 * diff));
        }else{
            return (int) ((100 *Math.sqrt(Math.pow(xDistanceToGoal, 2) + Math.pow(yDistanceToGoal, 2))));
        }
    }

    public int getICost(Coordinate coord) {
        int flags = collisionFlags[coord.getSceneOffset().getX()][coord.getSceneOffset().getY()];
        if (!ignoreMonsters && PathingUtils.checkDangers(flags)){
            return 10000;
        }
        return 0;
    }

    public int getFCost(Coordinate coord) {
        return (getGCost(coord) + 2 * getHCost(coord) + getICost(coord));
    }
}