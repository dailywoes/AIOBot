package com.runemate.dailywoes.aiobot.Pathing;

import com.runemate.dailywoes.aiobot.BotStates.SlayerStates.SlayerStates;

import com.runemate.dailywoes.Bot;
import com.runemate.dailywoes.aiobot.Data.GameData.ItemsData;
import com.runemate.game.api.hybrid.entities.Player;
import com.runemate.game.api.hybrid.local.hud.interfaces.SpriteItem;
import com.runemate.game.api.hybrid.local.hud.interfaces.Inventory;
import com.runemate.game.api.hybrid.input.direct.DirectInput;
import com.runemate.game.api.hybrid.input.direct.MenuAction;
import com.runemate.game.api.hybrid.region.Players;
import com.runemate.game.api.script.framework.tree.LeafTask;
import com.runemate.dailywoes.aiobot.Data.GameData.GameObjectsData;
import com.runemate.game.api.hybrid.entities.GameObject;
import com.runemate.game.api.hybrid.local.Camera;
import lombok.extern.log4j.Log4j2;

import java.util.regex.Pattern;

import static com.runemate.dailywoes.aiobot.Utils.Utils.*;

@Log4j2
public class HandleObject extends LeafTask {
    private final Bot bot;
    private final String objectAction;
    private final String objectName;
    private ItemsData.Item objectItem;

    public HandleObject(Bot bot) {
        objectAction = GameObjectsData.getGameObject(bot.getPathingVariables().getObstacles().get(0)).getAction(bot);
        objectName = GameObjectsData.getGameObject(bot.getPathingVariables().getObstacles().get(0)).getFullName();
        this.bot = bot;
        if (objectAction.equals("Use-Item")) {
            objectItem = GameObjectsData.getGameObject(bot.getPathingVariables().getObstacles().get(0)).getItem(bot);
        }

    }

    @Override
    public void execute() {
        Player player = Players.getLocal();
        String obstacle = bot.getPathingVariables().getObstacles().get(0);
        GameObject object;
        if (GameObjectsData.getGameObject(obstacle).isInstanced()) {
            String objectName = GameObjectsData.getGameObject(obstacle).getFullName();
            object = com.runemate.game.api.hybrid.region.GameObjects.newQuery().names(Pattern.compile(objectName)).within(player.getArea().grow(20, 20)).results().nearest();
        } else {
            String[] objectCoords = GameObjectsData.getGameObject(bot.getPathingVariables().getObstacles().get(0)).getCoordinates().split(", ");
            object = com.runemate.game.api.hybrid.region.GameObjects.newQuery().names(Pattern.compile(objectName)).within(createNewArea(objectCoords, 5)).results().nearestTo(createNewCoordinate(objectCoords));
        }
        if (object != null) {
            if (object.isVisible()) {
                if (objectAction.equals("Use-Item")) {
                    SpriteItem item = Inventory.getItems(objectItem.getFullName()).first();
                    if (item != null) {
                        if(bot.getCombatVariables().getDICounter() >= bot.getConfig().DI_COUNTER_THRESHOLD) return;
                        handleUseItemRetries(object, item, 0);
                    }
                } else {
                    if (object.getDefinition() != null) {
                        if(bot.getCombatVariables().getDICounter() >= bot.getConfig().DI_COUNTER_THRESHOLD) return;
                        if (object.getDefinition().getActions().contains("Close")) {
                            processAction(bot, "No action needed", objectAction, objectName);
                        } else {
                            if(bot.getCombatVariables().getDICounter() >= bot.getConfig().DI_COUNTER_THRESHOLD) return;
                            handleObjectRetries(object, 0);
                        }
                    }
                }
            } else {
                Camera.turnTo(object);
            }
        } else {
            bot.getSlayerVariables().setState(SlayerStates.PATHING_SETUP);
            log.info("Unable to find " + objectName);
            retry(bot, "Unable to find " + objectName);
        }
    }

    public void handleUseItemRetries(GameObject object, SpriteItem item, int retry){
        if (retry >= 3) return;
        DirectInput.sendItemUseOn(item, object);
        if(!processAction(bot, "Using item", objectItem.getFullName(), objectName)){
            handleUseItemRetries(object, item, retry + 1);
        }
    }

    public void handleObjectRetries(GameObject object, int retry){
        if (retry >= 3) return;
        DirectInput.send(MenuAction.forGameObject(object, objectAction));
        if(!processAction(bot, "Doing action", objectAction, objectName)){
            handleObjectRetries(object, retry + 1);
        }
    }
}
