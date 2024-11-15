package com.runemate.dailywoes.aiobot.Pathing;

import com.runemate.dailywoes.Bot;
import com.runemate.dailywoes.aiobot.Utils.PathingUtils;
import com.runemate.dailywoes.aiobot.Data.GameData.GameObjectsData;
import com.runemate.game.api.hybrid.entities.GameObject;
import com.runemate.game.api.hybrid.entities.Player;
import com.runemate.game.api.hybrid.region.Players;
import com.runemate.game.api.script.framework.tree.LeafTask;
import com.runemate.game.api.hybrid.location.Coordinate;

import java.util.regex.Pattern;

public class WalkToObstacle extends LeafTask {
    private final Bot bot;
    private Coordinate obstacleCoord;

    public WalkToObstacle(Bot bot) {
        this.bot = bot;
        Player player = Players.getLocal();
        String obstacle = bot.getPathingVariables().getObstacles().get(0);
        int obstacleType = bot.getPathingVariables().getObstacleTypes().get(0);
        if (obstacleType == 1 && GameObjectsData.getGameObject(obstacle).isInstanced()) {
            String objectName = GameObjectsData.getGameObject(obstacle).getFullName();
            GameObject object = com.runemate.game.api.hybrid.region.GameObjects.newQuery().names(Pattern.compile(objectName)).within(player.getArea().grow(20, 20)).results().nearest();
            if (object != null) {
                obstacleCoord = object.getPosition();
            }
        } else {
            String[] coords = PathingUtils.getObstacleCoord(bot, bot.getPathingVariables().getObstacles().get(0), obstacleType);
            if (coords != null) {
                obstacleCoord = new Coordinate(Integer.parseInt(coords[0]), Integer.parseInt(coords[1]), Integer.parseInt(coords[2]));
            }
        }
    }

    @Override
    public void execute() {
        PathingUtils.walkToCoordinate(bot, obstacleCoord);
    }
}
