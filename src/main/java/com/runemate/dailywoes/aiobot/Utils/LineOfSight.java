package com.runemate.dailywoes.aiobot.Utils;

import com.runemate.game.api.hybrid.location.Coordinate;
import lombok.extern.log4j.Log4j2;

import java.util.Objects;

import static com.runemate.dailywoes.aiobot.Utils.PathingUtils.checkLineOfSight;

@Log4j2
public class LineOfSight {
    private final int searchX, searchY, destX, destY, z;
    private final int dx, dy, dxAbs, dyAbs, xInc, yInc;
    //private final int dxMin, dyMin;
    private final double xOffset, yOffset;
    private final boolean diag;
    private boolean flag = false;

    public LineOfSight(int searchX, int searchY, int destX, int destY, int z) {
        if(destX == 2483 && destY == 5165) flag = true;

        this.searchX = searchX;
        this.searchY = searchY;
        this.destX = destX;
        this.destY = destY;
        this.z = z;

        this.dx = destX - searchX;
        this.dy = destY - searchY;
        this.dxAbs = Math.abs(dx);
        this.dyAbs = Math.abs(dy);
        this.xInc = dx < 0 ? -1 : 1;
        this.yInc = dy < 0 ? -1 : 1;
        this.xOffset = calculateOffset(true);
        this.yOffset = calculateOffset(false);

        this.diag = dxAbs == dyAbs;
        int gcd = GCD(dx, dy);

        if(flag) log.info("gcd: " + gcd);

//        if(dy >= gcd){
//            this.dxMin = dx/ gcd;
//            this.dyMin = dy/ gcd;
//        }else{
//            this.dxMin = dx;
//            this.dyMin = dy;
//        }
    }

    public int GCD(int a, int b){
        if (b==0) return a;
        return GCD(b,a%b);
    }

    public boolean hasLineOfSight(int[][] collisionFlags) {
//        if(flag) log.info("dy: " + dy);
//        if(flag) log.info("dx: " + dx);
        if(flag) log.info("Start coord is: " + searchX + ", " + searchY);
        if(flag) log.info("Desti Coord is: " + destX + ", " + destY);

        if (dxAbs > dyAbs) {
            if(flag) log.info("x inc");
            double x = searchX;
            double y = searchY;
            double slope = (double) (dy) / (double) (dxAbs);
            Coordinate curTile = new Coordinate((int) (x), (int) (y), z);

//            x = x + xOffset;
//            y = y + yOffset;
            int i = 1;
            if(xOffset == 1){
                Coordinate tile = new Coordinate((int) (x+xOffset), (int) (y+yOffset), z);
                if(flag) log.info("tile: " + tile);
                if(!checkLineOfSightStep(curTile, tile, collisionFlags)) {
                    return false;
                }
                if(flag) log.info("Tile has LOS");
                curTile = tile;

                y = searchY + i*slope;
                i++;
            }
            //int i = 1;
            //while (x != destX){
            while ((xOffset < 1 && x != destX) || (xOffset == 1 && x + xOffset != destX)){

            //do{
                x = x + xInc;
                if(flag) log.info("x: " + x + ", y: " + y);
                if(flag) log.info("x + xOffset: " + (x+xOffset) + ", y + yOffset: " + (y+yOffset));

                Coordinate tile1 = new Coordinate((int) (x+xOffset), (int) (y+yOffset), z);
                if(
                        (curTile.getX() != tile1.getX()) || (curTile.getY() != tile1.getY())
                        //(int)(x+xOffset) != (x+xOffset) || (int)(y+yOffset) != (y+yOffset)
                ){
                    if(flag) log.info("new tile");
                //if((int)(x) != (x) || (int)(y) != (y)){
                    if(flag) log.info("tile1 1: " + tile1);
                    if(!checkLineOfSightStep(curTile, tile1, collisionFlags)) {
                        return false;
                    }
                    if(flag) log.info("Tile has LOS");

                    curTile = tile1;
                }

                y = searchY + i*slope;
                if(flag) log.info("x: " + x + ", y: " + y);
                if(flag) log.info("x + xOffset: " + (x+xOffset) + ", y + yOffset: " + (y+yOffset));

                //if(flag) log.info("(int) (y): " + (int) (y) + ", (y + slope): " + (y + slope) + ", (int) (y + slope): " + (int) (y + slope));

                Coordinate tile2 = new Coordinate((int) (x+xOffset), (int) (y+yOffset), z);
                if(
                        (tile1.getX() != tile2.getX()) || (tile1.getY() != tile2.getY())
                                &&
                        ((int)(x+xOffset) != (x+xOffset) || (int)(y+yOffset) != (y+yOffset))
                ){
                    if(flag) log.info("new tile");
                //if(((y+slope) != (int)(y+slope)) && (int)(y+slope) <= (int)(y)){
                    if(flag) log.info("Coord 2: " + tile2);
                    if(!checkLineOfSightStep(curTile, tile2, collisionFlags)) {
                        return false;
                    }
                    if(flag) log.info("Tile has LOS");

                    curTile = tile2;
                }
                i++;

                //y = y + slope;
            }//while ((xOffset < 1 && x - xOffset != destX) || (xOffset == 1 && x != destX));
        }
        else if(dxAbs < dyAbs) {
            if(flag) log.info("y inc");
            //double x = (searchX << 16) + 0x8000;// + xOffset;
            double x = searchX;
            double y = searchY;
            double slope = (double) (dx) / (double) (dyAbs);
            Coordinate curTile = new Coordinate((int) (x), (int) (y), z);

//            x = x + xOffset;
//            y = y + yOffset;
            int i = 1;
            if(yOffset == 1){
                //y = y + yInc;
                Coordinate tile = new Coordinate((int) (x+xOffset), (int) (y+yOffset), z);
                if(flag) log.info("x: " + x + ", y: " + y);
                if(flag) log.info("tile: " + tile);
                if(!checkLineOfSightStep(curTile, tile, collisionFlags)) {
                    return false;
                }
                if(flag) log.info("Tile has LOS");
                curTile = tile;

                x = searchX + i*slope;
                i++;
            }

            //while (y != destY){
            while ((yOffset < 1 && y != destY) || (yOffset == 1 && y + yOffset != destY)){
            //do{
                y = y + yInc;
                if(flag) log.info("x: " + x + ", y: " + y);
                if(flag) log.info("x + xOffset: " + (x+xOffset) + ", y + yOffset: " + (y+yOffset));

                Coordinate tile1 = new Coordinate((int) (x+xOffset), (int) (y+yOffset), z);
                if(
                        (curTile.getX() != tile1.getX()) || (curTile.getY() != tile1.getY())
                    //(int)(x+xOffset) != (x+xOffset) || (int)(y+yOffset) != (y+yOffset)
                ){
                    if(flag) log.info("new tile");
                //if((int)(x) != (x) || (int)(y) != (y)){
                    if(flag) log.info("tile1 1: " + tile1);
                    if(!checkLineOfSightStep(curTile, tile1, collisionFlags)) {
                        return false;
                    }
                    if(flag) log.info("Tile has LOS");

                    curTile = tile1;
                }

                x = searchX + i*slope;
                if(flag) log.info("x: " + x + ", y: " + y);
                if(flag) log.info("x + xOffset: " + (x+xOffset) + ", y + yOffset: " + (y+yOffset));

                Coordinate tile2 = new Coordinate((int) (x+xOffset), (int) (y+yOffset), z);
                if(
                        (tile1.getX() != tile2.getX()) || (tile1.getY() != tile2.getY())
                                &&
                        ((int)(x+xOffset) != (x+xOffset) || (int)(y+yOffset) != (y+yOffset))
                ){
                    if(flag) log.info("new tile");
                //if(((x+slope) != (int)(x+slope)) && (int)(x+slope) <= (int)(x)){
                    if(flag) log.info("Coord 2: " + tile2);
                    if(!checkLineOfSightStep(curTile, tile2, collisionFlags)) {
                        return false;
                    }
                    if(flag) log.info("Tile has LOS");

                    curTile = tile2;
                }
                i++;

                //x = x + slope;
            }//while ((yOffset < 1 && y - yOffset != destY) || (yOffset == 1 && y != destY));
        }
        else{
            if(flag) log.info("y inc");
            //double x = (searchX << 16) + 0x8000;// + xOffset;
            double x = searchX;
            double y = searchY;
            double slope = (double) (dx) / (double) (dyAbs);
            Coordinate curTile = new Coordinate((int) (x), (int) (y), z);

            x = x + xOffset;
            y = y + yOffset;
            int i = 0;
            while ((yOffset < 1 && y - yOffset != destY) || (yOffset == 1 && y != destY)){
                if(yOffset != 1 || i != 0) y = y + yInc;

                Coordinate tile1 = new Coordinate((int) (x), (int) (y), z);
                if(flag) log.info("tile1 1: " + tile1);
                if((int)(x) != (x) || (int)(y) != (y)){
                    if(!checkLineOfSightStep(curTile, tile1, collisionFlags)) {
                        return false;
                    }
                    if(flag) log.info("Tile has LOS");

                    curTile = tile1;
                }

                Coordinate tile2 = new Coordinate(((int) (x + slope)), (int) (y), z);
                if(flag) log.info("Coord 2: " + tile2);
                if(((x+slope) != (int)(x+slope)) && !checkLineOfSightStep(curTile, tile2, collisionFlags)) {
                    return false;
                }
                if(flag) log.info("Tile has LOS");

                curTile = tile2;

                x = x + slope;
                i++;
            }
        }
        return true;
    }

    private boolean checkLineOfSightStep(Coordinate prevCoord, Coordinate newCoord, int[][] collisionFlags) {
        if(prevCoord == null) return true;

        if(flag) log.info("prev tile: " + prevCoord + ", new tile: " + newCoord + ", diag: " + diag);

        Coordinate[] directions = getDirections(newCoord);
        int direction = getDirection(directions, prevCoord);

        if(flag) log.info("Direction is: " + direction);

        if(direction != -1) {
            int flags = collisionFlags[newCoord.getSceneOffset().getX()][newCoord.getSceneOffset().getY()];
            if(flag) log.info("flags is: " + flags);
            return checkLineOfSight(newCoord, direction, flags, collisionFlags, diag, flag);
        }
        return true;
    }

    private Coordinate[] getDirections(Coordinate coord) {
        return new Coordinate[] {
                new Coordinate(coord.getX() - 1, coord.getY() + 1, z),
                new Coordinate(coord.getX(), coord.getY() + 1, z),
                new Coordinate(coord.getX() + 1, coord.getY() + 1, z),
                new Coordinate(coord.getX() + 1, coord.getY(), z),
                new Coordinate(coord.getX() + 1, coord.getY() - 1, z),
                new Coordinate(coord.getX(), coord.getY() - 1, z),
                new Coordinate(coord.getX() - 1, coord.getY() - 1, z),
                new Coordinate(coord.getX() - 1, coord.getY(), z)
        };
    }

    private int getDirection(Coordinate[] directions, Coordinate prevCoord) {
        for(int i = 0; i < directions.length; i++) {
            if(Objects.equals(directions[i], prevCoord)) {
                return i;
            }
        }
        return -1;
    }

    private double calculateOffset(boolean X) {
        if(dxAbs < dyAbs && dy > 0) return X ? 0.5 : 1.0;
        if(dxAbs < dyAbs && dy < 0) return X ? 0.5 : 0.0;
        if(dxAbs > dyAbs && dx > 0) return X ? 1.0 : 0.5;
        if(dxAbs > dyAbs && dx < 0) return X ? 0.0 : 0.5;
        if(dxAbs == dyAbs) return 0.5;
//        if(dxAbs == dyAbs && dx > 0 && dy > 0) return 1.0;
//        if(dxAbs == dyAbs && dx < 0 && dy > 0) return X ? 0 : 1.0;
//        if(dxAbs == dyAbs && dx > 0 && dy < 0) return X ? 1.0 : 0;
//        if(dxAbs == dyAbs && dx < 0 && dy < 0) return 0;
        return 0.0;
    }
}