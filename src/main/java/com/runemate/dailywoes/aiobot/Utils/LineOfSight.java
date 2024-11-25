package com.runemate.dailywoes.aiobot.Utils;

import com.runemate.game.api.hybrid.location.Coordinate;

import java.util.Objects;

import static com.runemate.dailywoes.aiobot.Utils.PathingUtils.checkLineOfSight;

public class LineOfSight {
    private final int pX, pY, mX, mY, z;
    private final int run;
    private final int rise;
    private final int xDir, yDir;
    private final double xOffset, yOffset;

    public LineOfSight(int pX, int pY, int mX, int mY, int z) {
        this.pX = pX;
        this.pY = pY;
        this.mX = mX;
        this.mY = mY;
        this.z = z;

        this.run = mX - pX;
        this.rise = mY - pY;
        this.xDir = run < 0 ? -1 : 1;
        this.yDir = rise < 0 ? -1 : 1;

        this.xOffset = calculateOffset(true);
        this.yOffset = calculateOffset(false);
    }

    public boolean hasLineOfSight(int[][] collisionFlags) {
        Coordinate curCoord = null;

        for(double i = 0.0; i <= (double) Math.max(Math.abs(rise), Math.abs(run)); i = i + 0.1) {
            Coordinate newCoord = calculateNewCoordinate(i);

            if(!Objects.equals(curCoord, newCoord)) {
                if(!checkLineOfSightStep(curCoord, newCoord, collisionFlags)) {
                    return false;
                }
                curCoord = newCoord;
            }
        }
        return true;
    }

    private double calculateOffset(boolean X) {
        if(Math.abs(run) < Math.abs(rise) && rise > 0) return X ? 0.5 : 1.0;
        if(Math.abs(run) < Math.abs(rise) && rise < 0) return X ? 0.5 : 0.0;
        if(Math.abs(run) > Math.abs(rise) && run > 0) return X ? 1.0 : 0.5;
        if(Math.abs(run) > Math.abs(rise) && run < 0) return X ? 0.0 : 0.5;
        if(Math.abs(run) == Math.abs(rise) && run > 0) return X ? 0.5 : 1.0;
        if(Math.abs(run) == Math.abs(rise) && run < 0) return X ? 0.5 : 0.0;
        return 0.0;
    }

    private Coordinate calculateNewCoordinate(double i) {
        int curX, curY;

        if(Math.abs(run) > Math.abs(rise)) {
            if(run == 0) {
                curX = (int)(pX + xOffset);
                curY = (int)((i*yDir) + pY + yOffset);
            } else {
                curX = (int)((Math.round((i*xDir) * 100000d) / 100000d) + pX + xOffset);
                curY = (int)((Math.round((i*yDir) * (((double)Math.abs(rise))/((double)Math.abs(run)))) * 100000d) / 100000d + pY + yOffset);
            }
        } else if(Math.abs(rise) > Math.abs(run)) {
            if(run == 0) {
                curX = (int)(pX + xOffset);
                curY = (int)(Math.round((i*yDir) * 100000d) / 100000d + pY + yOffset);
            } else {
                curX = (int)((Math.round((i*xDir) * (((double)Math.abs(run))/((double)Math.abs(rise)))) * 100000d) / 100000d + pX + xOffset);
                curY = (int)(Math.round((i*yDir) * 100000d) / 100000d + pY + yOffset);
            }
        } else {
            curX = (int)(Math.round((i*xDir) * 100000d) / 100000d + pX + xOffset);
            curY = (int)(Math.round((i*yDir) * 100000d) / 100000d + pY + yOffset);
        }

        return new Coordinate(curX, curY, z);
    }

    private boolean checkLineOfSightStep(Coordinate prevCoord, Coordinate newCoord, int[][] collisionFlags) {
        if(prevCoord == null) return true;

        Coordinate[] directions = getDirections(newCoord);
        int direction = getDirection(directions, prevCoord);

        if(direction != -1) {
            int flags = collisionFlags[newCoord.getSceneOffset().getX()][newCoord.getSceneOffset().getY()];
            return checkLineOfSight(newCoord, direction, flags, collisionFlags);
        }
        return true;
    }

    private int getDirection(Coordinate[] directions, Coordinate prevCoord) {
        for(int i = 0; i < directions.length; i++) {
            if(Objects.equals(directions[i], prevCoord)) {
                return i;
            }
        }
        return -1;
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
}