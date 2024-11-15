package com.runemate.dailywoes.aiobot.Pathing;

import com.runemate.dailywoes.aiobot.Data.GameData.GameObjectsData;
import com.runemate.dailywoes.Bot;
import com.runemate.dailywoes.aiobot.Utils.PathingUtils;
import com.runemate.game.api.hybrid.entities.GameObject;
import com.runemate.game.api.script.framework.tree.BranchTask;
import com.runemate.game.api.script.framework.tree.TreeTask;
import com.runemate.game.api.hybrid.entities.Player;
import com.runemate.game.api.hybrid.location.Area;
import lombok.extern.log4j.Log4j2;

import java.util.Arrays;
import java.util.regex.Pattern;

import static com.runemate.dailywoes.aiobot.Utils.Utils.createNewArea;

@Log4j2
public class IsRegionObstacle extends BranchTask {
    private final Bot bot;
    private final Player player;
    private Area obstacleArea;
    private int obstacleType;

    public IsRegionObstacle(Bot bot, Player player){
        this.player = player;
        this.bot = bot;
    }
    @Override
    public boolean validate() {
        String obstacle = bot.getPathingVariables().getObstacles().get(0);
        obstacleType = bot.getPathingVariables().getObstacleTypes().get(0);
        log.info("Obstacle type is: " + obstacleType);
        if(obstacleType == 1 && GameObjectsData.getGameObject(obstacle).isInstanced()){
            log.info("Obstacle is instanced");
            String objectName = GameObjectsData.getGameObject(obstacle).getFullName();
            GameObject object = com.runemate.game.api.hybrid.region.GameObjects.newQuery().names(Pattern.compile(objectName)).within(player.getArea().grow(20, 20)).results().nearest();
            if(object != null){
                obstacleArea = object.getArea();
            }else{
                obstacleArea = null;
            }
        }else{
            log.info("Obstacle is NOT instanced");
            String[] obstacleCoord = PathingUtils.getObstacleCoord(bot, obstacle, obstacleType);
            if(obstacleCoord != null){
                log.info("Obstacle coords are: " + Arrays.toString(obstacleCoord));
                obstacleArea = createNewArea(obstacleCoord, 10);
            }else{
                obstacleArea = null;
            }
        }
        return obstacleArea != null && obstacleArea.contains(player);
    }

    @Override
    public TreeTask successTask() {
        log.info("Player is at an obstacle location");
        if(obstacleType == -1) {
            return new HandleCoord(bot);
        }else if(obstacleType == 1){
            return new HandleObject(bot);
        }else{
            return new HandleNPC(bot);
        }
    }

    @Override
    public TreeTask failureTask() {
        log.info("Player is NOT at an obstacle location");
        return new WalkToObstacle(bot);
    }
}