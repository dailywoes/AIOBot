package com.runemate.dailywoes.aiobot.Combat;

import com.runemate.dailywoes.aiobot.Data.Bosses;
import com.runemate.dailywoes.aiobot.Data.GameData.GameObjectsData;
import com.runemate.dailywoes.Bot;
import com.runemate.dailywoes.aiobot.Utils.PathingUtils;
import com.runemate.dailywoes.aiobot.Utils.Utils;

import com.runemate.game.api.hybrid.input.direct.DirectInput;
import com.runemate.game.api.hybrid.input.direct.MenuAction;
import com.runemate.game.api.hybrid.location.Coordinate;
import com.runemate.game.api.script.framework.tree.LeafTask;
import com.runemate.game.api.hybrid.entities.GameObject;
import com.runemate.game.api.hybrid.region.GameObjects;
import com.runemate.game.api.hybrid.entities.Player;
import lombok.AllArgsConstructor;
import lombok.extern.log4j.Log4j2;

import java.util.Objects;
import java.util.regex.Pattern;

import static com.runemate.dailywoes.aiobot.Utils.Utils.*;

@Log4j2
@AllArgsConstructor
public class StartFight extends LeafTask {
    private final Bot bot;
    private final Player player;
    private final String obstacle;

    @Override
    public void execute() {
        log.info("Doing starting action.");
        int obstacleType = PathingUtils.isNpcOrObjectOrCoord(obstacle);
        if (obstacleType == -1) {
            log.info("Walking to " + obstacle);
            Coordinate start = Utils.createNewCoordinate(obstacle.split(", "));
            if (!Objects.equals(player.getServerPosition(), start)) {
                if(bot.getCombatVariables().getDICounter() >= bot.getConfig().DI_COUNTER_THRESHOLD) return;
                DirectInput.sendMovement(start);
                if(bot.getSlayerVariables().getBoss() == Bosses.TZKAL_ZUK){
                    delay(300, 450);
                }else{
                    delay(750, 1000);
                    delayWhileMoving(750, 1000);
                }
            }
        } else if (obstacleType == 1) {
            log.info("Using " + obstacle);
            String objectName = GameObjectsData.getGameObject(obstacle).getFullName();
            String objectAction = GameObjectsData.getGameObject(obstacle).getAction(bot);
            GameObject object = GameObjects.newQuery().names(Pattern.compile(objectName)).actions(objectAction).within(player.getArea().grow(20, 20)).results().nearest();
            if (object == null) {
                objectAction = GameObjectsData.getGameObject(obstacle).getBackupAction();
                object = GameObjects.newQuery().names(Pattern.compile(objectName)).actions(objectAction).within(player.getArea().grow(20, 20)).results().nearest();
            }
            if (object != null && object.getActiveDefinition() != null) {
                if (!object.getActiveDefinition().getActions().contains(objectAction)) {
                    objectAction = GameObjectsData.getGameObject(obstacle).getBackupAction();
                }
                if(bot.getCombatVariables().getDICounter() >= bot.getConfig().DI_COUNTER_THRESHOLD) return;
                DirectInput.send(MenuAction.forGameObject(object, objectAction));
                delay(750, 1000);
                delayWhileMoving(750, 1000);
                delayWhileIdle(100, 100);
                delayWhileNotIdle(750, 1000);
            } else {
                if(bot.getCombatVariables().getDICounter() >= bot.getConfig().DI_COUNTER_THRESHOLD) return;
                Coordinate moveForward = new Coordinate(player.getServerPosition().getX(), player.getServerPosition().getY() + 5, player.getServerPosition().getPlane());
                DirectInput.sendMovement(moveForward);
                delay(750, 1000);
            }
        }
    }
}
