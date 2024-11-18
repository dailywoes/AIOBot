package com.runemate.dailywoes.aiobot.Utils;

import com.runemate.dailywoes.aiobot.Data.*;
import com.runemate.dailywoes.aiobot.Data.GameData.GameObjectsData;
import com.runemate.dailywoes.aiobot.Data.GameData.ItemsData;
import com.runemate.dailywoes.aiobot.Data.GameData.NPCsData;
import com.runemate.dailywoes.aiobot.Listeners.DangerListener;
import com.runemate.dailywoes.aiobot.Listeners.RunListener;
import com.runemate.dailywoes.Bot;
import com.runemate.game.api.client.ClientUI;
import com.runemate.game.api.hybrid.GameEvents;
import com.runemate.game.api.hybrid.RuneScape;
import com.runemate.game.api.hybrid.Scene;
import com.runemate.game.api.hybrid.entities.GameObject;
import com.runemate.game.api.hybrid.entities.GroundItem;
import com.runemate.game.api.hybrid.entities.Npc;
import com.runemate.game.api.hybrid.entities.Player;
import com.runemate.game.api.hybrid.entities.definitions.ItemDefinition;
import com.runemate.game.api.hybrid.input.Keyboard;
import com.runemate.game.api.hybrid.input.direct.DirectInput;
import com.runemate.game.api.hybrid.input.direct.MenuAction;
import com.runemate.game.api.hybrid.local.Skill;
import com.runemate.game.api.hybrid.local.Varbit;
import com.runemate.game.api.hybrid.local.Varbits;
import com.runemate.game.api.hybrid.local.Varps;
import com.runemate.game.api.hybrid.local.hud.interfaces.*;
import com.runemate.game.api.hybrid.location.Area;
import com.runemate.game.api.hybrid.location.Coordinate;
import com.runemate.game.api.hybrid.net.GrandExchange;
import com.runemate.game.api.hybrid.queries.results.LocatableEntityQueryResults;
import com.runemate.game.api.hybrid.queries.results.SpriteItemQueryResults;
import com.runemate.game.api.hybrid.region.GameObjects;
import com.runemate.game.api.hybrid.region.GroundItems;
import com.runemate.game.api.hybrid.region.Players;
import com.runemate.game.api.osrs.local.hud.interfaces.OSRSWorldSelect;
import com.runemate.game.api.osrs.local.hud.interfaces.Prayer;
import com.runemate.game.api.script.Execution;
import jakarta.validation.constraints.Null;
import lombok.extern.log4j.Log4j2;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.*;
import java.util.function.BooleanSupplier;
import java.util.regex.Pattern;

import static com.runemate.dailywoes.aiobot.Utils.PathingUtils.*;
import static com.runemate.dailywoes.aiobot.Utils.SlayerUtils.bankTask;
import static org.apache.commons.lang3.ArrayUtils.contains;

@Log4j2
public class Utils {
    public static void delay(int min, int max) {
        Execution.delayWhile(() -> true, min, max);
    }

    public static void delayWhileIdle(int min, int max) {
        Player player = Players.getLocal();
        if (player != null) {
            //Blocking Animations
            Execution.delayWhile(() -> (player.getAnimationId() == -1), min, max);
        }
    }

    public static void delayWhileAnimating(int min, int max) {
        Player player = Players.getLocal();
        if (player != null) {
            //Blocking Animations
            Execution.delayWhile(() -> (player.getAnimationId() != -1), min, max);
        }
    }

    public static void delayWhileNotIdle(int min, int max) {
        Player player = Players.getLocal();
        if (player != null) {
            //Blocking Animations
            Execution.delayWhile(() -> (player.getAnimationId() != -1) && (player.getAnimationId() != 430) && (player.getAnimationId() != 1156), min, max);
        }
    }

    public static void delayWhileOnDifferentPlane(int min, int max, int plane) {
        Player player = Players.getLocal();
        if (player != null && player.getServerPosition() != null) {
            Execution.delayWhile(() -> (player.getServerPosition().getPlane() != plane), min, max);
        }
    }

    public static void delayUntilTarget(Npc npc, int min, int max) {
        Player player = Players.getLocal();
        if (player != null) {
            Execution.delayWhile(() -> !npc.equals(player.getTarget()), min, max);
        }
    }

    public static void delayWhileWaitingForAttackAnimation(int min, int max) {
        Player player = Players.getLocal();
        if (player != null) {
            Execution.delayWhile(
                    () -> !Animations.getPlayerAttackAnimations().contains(player.getAnimationId()),
                    min, max);
        }
    }

    //LOGOUT WILL CAUSE IT TO GET STUCK
    public static void delayWhileMoving(int min, int max) {
        Player player = Players.getLocal();
        if (player != null) {
            Execution.delayWhile(player::isMoving, () -> RuneScape.isLoggedIn() && player.isMoving(), min, max);
        }
    }

    public static boolean delayWhileNotAtDestination(int min, int max, Coordinate dest) {
        Player player = Players.getLocal();
        if (player != null) {
            return Execution.delayWhile(() -> !Objects.equals(player.getServerPosition(), dest), () -> RuneScape.isLoggedIn() && player.isMoving(), min, max);
        }
        return false;
    }

    public static boolean delayWhileTeleporting(int min, int max) {
        Player player = Players.getLocal();
        Coordinate base = Scene.getBase();
        if (player != null) {
            return Execution.delayUntil(() -> !base.equals(Scene.getBase()), () -> player.getAnimationId() != -1 && player.getAnimationId() != 430 && player.getAnimationId() != 1156, min, max);
        }
        return false;
    }

    public static void delayWhileInInventory(int min, int max, String item) {
        Player player = Players.getLocal();
        if (player != null) {
            Execution.delayWhile(() -> Inventory.contains(item), min, max);
        }
    }

    public static boolean delayWhileNotWearing(int min, int max, String item) {
        Player player = Players.getLocal();
        if (player != null) {
            return Execution.delayWhile(() -> !Equipment.contains(item), min, max);
        }
        return false;
    }

//    public static void activatePrayerListener(CombatBot bot) {
//        if (!bot.getPrayerListener().getActive()) {
//            activateLog(bot, true, "Turning", "prayer listener");
//            bot.getPrayerListener().setActive(true);
//        }
//    }

    public static void activateDefaultPrayer(Bot bot, Prayer prayer) {
        bot.getCombatListener().setPrayers(new ArrayList<>(Collections.singletonList(prayer)));
    }

    public static void activateConsumablesListener(Bot bot) {
        if (!bot.getCombatVariables().isConsumablesListener()) {
            activateLog(bot, true, "Turning", "consumables listener");
            bot.getCombatVariables().setConsumablesListener(true);
        }
    }

    public static void deactivateConsumablesListener(Bot bot) {
        if (bot.getCombatVariables().isConsumablesListener()) {
            activateLog(bot, false, "Turning", "consumables listener");
            bot.getCombatVariables().setConsumablesListener(false);
        }
    }

    public static void activateSlayerListener(Bot bot) {
        if (!bot.getSlayerListener().getActive()) {
            activateLog(bot, true, "Turning", "slayer listener");
            bot.getSlayerListener().setActive(true);
        }
    }

    public static void deactivateSlayerListener(Bot bot) {
        if (bot.getSlayerListener().getActive()) {
            activateLog(bot, false, "Turning", "slayer listener");
            bot.getSlayerListener().setActive(false);
        }
    }

    public static void activateCombatListener(Bot bot) {
        if (!bot.getCombatListener().getActive()) {
            activateLog(bot, true, "Turning", "combat listener");
            bot.getCombatListener().setActive(true);
        }
    }

    public static void deactivateCombatListener(Bot bot) {
        if (bot.getCombatListener().getActive()) {
            activateLog(bot, false, "Turning", "combat listener");
            bot.getCombatListener().setActive(false);
        }
    }

    public static void activatePlayerListener(Bot bot) {
        if (!bot.getNearbyPlayerListener().getActive()) {
            activateLog(bot, true, "Turning", "player listener");
            bot.getNearbyPlayerListener().setActive(true);
        }
    }

    public static void deactivatePlayerListener(Bot bot) {
        if (bot.getNearbyPlayerListener().getActive()) {
            activateLog(bot, false, "Turning", "player listener");
            bot.getNearbyPlayerListener().setActive(false);
        }
    }

    public static Area createNewArea(String[] coords, int radius){
        return new Area.Rectangular(
                new Coordinate(Integer.parseInt(coords[0])-radius, Integer.parseInt(coords[1])+radius, Integer.parseInt(coords[2])),
                new Coordinate(Integer.parseInt(coords[0])+radius, Integer.parseInt(coords[1])-radius, Integer.parseInt(coords[2]))
        );
    }

    public static Coordinate createNewCoordinate(String[] coords){
        return new Coordinate(Integer.parseInt(coords[0]), Integer.parseInt(coords[1]), Integer.parseInt(coords[2]));
    }

    public static void activateCannonListener(Bot bot) {
        GameObject cannon = GameObjects.newQuery().names("Dwarf multicannon").results().first();
        if (bot.getConfig().USING_CANNON && !bot.getSlayerVariables().getTask().getCannon().isEmpty()) {
            if (cannon == null) {
                setupCannon(bot, createNewCoordinate(bot.getSlayerVariables().getTask().getCannon().split(", ")));
            }
        }
        Execution.delay(250, 500);
        log.info("Attempting to fire cannon");
        if (cannon != null) {
            if (cannon.interact("Fire")) {
                Execution.delay(25, 50);
            }
            //else {
            //TODO not firing
            //}
        }
        if (!bot.getCannonListener().getActive()) {
            activateLog(bot, true, "Turning", "cannon listener");
            bot.getCannonListener().setActive(true);
        }
    }

    public static void deactivateCannonListener(Bot bot) {
        if (bot.getCannonListener().getActive()) {
            activateLog(bot, false, "Turning", "cannon listener");
            bot.getCannonListener().setActive(false);
            pickupCannon(bot);
        }
    }

    public static void activateThrallListener(Bot bot) {
        if (bot.getConfig().USING_THRALLS) {
            if (!bot.getThrallListener().getActive()) {
                activateLog(bot, true, "Turning", "thrall listener");
                bot.getThrallListener().setActive(true);
            }
        }
    }

    public static void deactivateThrallListener(Bot bot) {
        if (bot.getConfig().USING_THRALLS) {
            if (bot.getThrallListener().getActive()) {
                activateLog(bot, false, "Turning", "thrall listener");
                bot.getThrallListener().setActive(false);
            }
        }
    }

    public static void activateRunListener(Bot bot) {
        RunListener rl = bot.getRunListener();
        if (!rl.getActive()) {
            activateLog(bot, true, "Turning", "run listener");
            rl.setActive(true);
        }
    }

    public static void deactivateRunListener(Bot bot) {
        RunListener rl = bot.getRunListener();
        if (rl.getActive()) {
            activateLog(bot, false, "Turning", "run listener");
            rl.setActive(false);
        }
    }

    public static void activateDangerListener(Bot bot) {
        DangerListener dl = bot.getDangerListener();
        if (!dl.getActive()) {
            activateLog(bot, true, "Turning", "danger listener");
            dl.setActive(true);
        }
    }

    public static void deactivateDangerListener(Bot bot) {
        DangerListener dl = bot.getDangerListener();
        if (dl.getActive()) {
            activateLog(bot, false, "Turning", "danger listener");
            //bot.getPrayerListener().setPrayers(new ArrayList<>());
            //bot.getPrayerListener().disablePrayers();
            dl.setActive(false);
        }
    }

    public static void activateCombat(Bot bot, Monster monster) {
        activateLog(bot, true, "Turning", "combat");
        bot.getCombatVariables().setTarget(monster);
        bot.getCombatVariables().setCombat(true);
    }

    public static void deactivateCombat(Bot bot) {
        activateLog(bot, false, "Turning", "combat");
        bot.getCombatVariables().setCombat(false);
        bot.getCombatVariables().setTarget(null);
    }


    public static void activateLog(Bot bot, boolean flag, String var1, String var2) {
        if (flag) {
            log.info(var1 + " on " + var2);
        } else {
            log.info(var1 + " off " + var2);
        }
    }

    public static void handleDialog(String[] dialogSteps) {
        if (dialogSteps != null) {
            log.info("Processing dialog.");
            delay(450, 500);
            for (String step : dialogSteps) {
                handleDialogStep(InputKeys.valueOf(step));
            }
        }
    }

    public static void handleDialogStep(InputKeys key) {
        log.info("Skipping conversation.");
        delayWhileIdle(100, 200);
        Keyboard.pressKey(key.getValue());
        delayWhileIdle(1250, 1500);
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

    public static MenuAction getThrallSpell() {
        SpriteItem weapon = Equipment.getItemIn(Equipment.Slot.WEAPON);
        if (weapon != null) {
            ItemDefinition wDef = weapon.getDefinition();
            if (wDef != null) {
                if (ItemsData.getItem(convertName(wDef.getName())).isRangeWeapon()) {
                    return MenuAction.builder().identifier(1).param0(-1).param1(14287039).opcode(57).build();
                } else if (ItemsData.getItem(convertName(wDef.getName())).isMagicWeapon()) {
                    return MenuAction.builder().identifier(1).param0(-1).param1(14287038).opcode(57).build();
                } else if (ItemsData.getItem(convertName(wDef.getName())).isMeleeWeapon()) {
                    return MenuAction.builder().identifier(1).param0(-1).param1(14287040).opcode(57).build();
                }
            }
        }
        return null;
    }

    public static MenuAction getAlchSpell() {
        return MenuAction.builder().identifier(0).param0(-1).param1(14286892).opcode(25).build();
    }

    public static MenuAction getAlchSpellOnItem(SpriteItem i) {
        return MenuAction.builder().identifier(0).param0(i.getIndex()).param1(9764864).opcode(58).build();
    }


    public static void retry(Bot bot, String msg) {
        if (bot.getGeneralVariables().getRetry() < 3) {
            bot.getGeneralVariables().setRetry(bot.getGeneralVariables().getRetry() + 1);
        } else {
            stop(bot, msg);
        }
    }

    public static boolean processAction(Bot bot, String var1, String var2, String var3) {
        log.info(var1 + " " + var2 + " on " + var3);

        checkForAndProcessDialog(bot);

        delay(200, 250);
        delayWhileMoving(200, 250);
        delayWhileAnimating(200, 250);
        delay(5000, 5000);
        bot.getCache().remove("RegionBase");
        bot.getCache().remove("CurrentPlane");

        String nextObstacle = null;
        int nextObstacleType = 0;
        if (bot.getPathingVariables().getObstacles().size() > 1) {
            nextObstacle = bot.getPathingVariables().getObstacles().get(1);
            nextObstacleType = bot.getPathingVariables().getObstacleTypes().get(1);
        } else {
            if (bot.getPathingVariables().getDestination().length == 1) {
                nextObstacle = bot.getPathingVariables().getDestination()[0];
                nextObstacleType = bot.getPathingVariables().getDestinationType();
            } else {
                if(!checkNextCoord(bot, bot.getPathingVariables().getDestination(), var3)) return false;
            }
        }
        if (nextObstacleType == 1 && GameObjectsData.getGameObject(nextObstacle).isInstanced()) {
            delayWhileNotIdle(250, 500);
            String objectName = GameObjectsData.getGameObject(nextObstacle).getFullName();
            log.info("Next object name is:" + objectName);
            return checkNextInstanceObject(bot, objectName, var3);
        } else {
            String[] coords = getObstacleCoord(bot, nextObstacle, nextObstacleType);
            return checkNextCoord(bot, coords, var3);
        }
    }

    private static Logger logger = LogManager.getRootLogger();

    public static void stop(Bot bot, String msg) {
        bot.getEventDispatcher().removeListener(bot.getNearbyPlayerListener());
        bot.getEventDispatcher().removeListener(bot.getDangerListener());
        bot.getEventDispatcher().removeListener(bot.getSlayerListener());
        bot.getEventDispatcher().removeListener(bot.getCombatListener());
        bot.getEventDispatcher().removeListener(bot.getCannonListener());
        bot.getEventDispatcher().removeListener(bot.getThrallListener());
        bot.getEventDispatcher().removeListener(bot.getRunListener());
        bot.stop(msg);
    }

    public static void checkForAndProcessDialog(Bot bot) {
        int option = bot.getPathingVariables().getObstacleTypes().get(0);
        boolean hasDialog = false;
        String[] dialog = null;
        if (option == 1) {
            hasDialog = GameObjectsData.getGameObject(bot.getPathingVariables().getObstacles().get(0)).hasDialog();
            dialog = GameObjectsData.getGameObject(bot.getPathingVariables().getObstacles().get(0)).getDialog();
        } else if (option == 2) {
            hasDialog = NPCsData.getNPC(bot.getPathingVariables().getObstacles().get(0)).hasDialog();
            dialog = NPCsData.getNPC(bot.getPathingVariables().getObstacles().get(0)).getDialog();
        }
        if (dialog != null) {
            if (hasDialog) {
                delayWhileMoving(450, 500);
                handleDialog(dialog);
            }
        }
    }

    public static int getItemID(String item) {
        for (ItemDefinition e : ItemDefinition.loadAll()) {
            if (e.getName().equals(item)) {
                return e.getUnnotedId();
            }
        }
        return 0;
    }

    public static int countFood() {
        int count = 0;
        SpriteItemQueryResults inventoryItems = Inventory.getItems();
        for (SpriteItem i : inventoryItems) {
            ItemDefinition iDef = i.getDefinition();
            if (iDef != null && haveFood(iDef.getName())) {
                count++;
            }
        }
        return count;
    }

    public static boolean haveFood(String p) {
        if(p == null) return true;
        if(p.equals("NONE")) return true;
        if (ItemsData.getItem(convertName(p)).isFood()) {
            return Inventory.contains(p);
        } else {
            return false;
        }
    }

    public static void eatFood(String p) {
        if (Inventory.contains(p)) {
            log.info("Eating " + p);
            SpriteItem food = Inventory.getItems(p).first();
            if (food != null && food.getDefinition() != null) {
                Utils.delay(200, 300);
                if(food.getDefinition().getInventoryActions().contains("Eat")){
                    DirectInput.send(MenuAction.forSpriteItem(food, "Eat"));
                }else{

                }
                Utils.delay(200, 300);
            }
        }
    }

    public static boolean dropFood(Bot bot, String p, String var1) {
        if (Inventory.contains(p)) {
            log.info("Dropping " + var1);
            SpriteItem food = Inventory.getItems(p).first();
            if (food != null) {
                //food.interact("Drop");
                if(bot.getCombatVariables().getDICounter() >= bot.getConfig().DI_COUNTER_THRESHOLD) return false;
                DirectInput.send(MenuAction.forSpriteItem(food, "Drop"));
                Execution.delay(20, 40);
                return true;
            }
        }
        return false;
    }


    public static boolean havePotion(String p) {
        //log.info("does inventory contain: " + p.substring(0, p.length() - 3));
        return Inventory.contains(Pattern.compile(p.substring(0, p.length() - 3)));
    }

    public static boolean checkPotion(Bot bot, BooleanSupplier condition, boolean required, boolean necessary, String p, String action) {
        if (p.isEmpty()) return false;
        String name = ItemsData.getItem(p).getFullName();
        if(name.contains("Divine") && Skill.CONSTITUTION.getCurrentLevel() + 30 <= Skill.CONSTITUTION.getBaseLevel()) return false;
        log.info("Checking if we have {}.", name);
        if (bot.getBankVariables().getPotions().contains(p)) {
            if (condition.getAsBoolean()) {
                if (!havePotion(name) && required) {
                    log.info("Run out of {}, banking immediately.", name);
                    bankTask(bot);
                } if (!havePotion(name) && necessary) {
                    log.info("Run out of {}, banking on next kill.", name);
                    bot.getCombatVariables().setBankSupplies(true);
                } else {
                    log.info("Drinking " + name + ".");
                    bot.getCombatVariables().setDIConsumable(2);
                    useItem(bot, name, name, action);
                }
                return true;
            }
        }
        return false;
    }

    public static void logItemException(Bot bot, IllegalArgumentException e){
        String[] invalidItemTrace = String.valueOf(e).split("\\.");
        log.info("Illegal item not supported: " + invalidItemTrace[invalidItemTrace.length - 1]);
        ClientUI.showAlert(ClientUI.AlertLevel.ERROR, "Error: Illegal item not supported: " + invalidItemTrace[invalidItemTrace.length - 1]);
        stop(bot, "Illegal item not supported: " + invalidItemTrace[invalidItemTrace.length - 1]);
    }

    public static void drinkPotion(Bot bot, String p, String name) {
        String substring = p.substring(0, p.length() - 3);
        if (Inventory.contains(Pattern.compile(substring))) {
            log.info("Drinking " + name + ".");
            SpriteItem potion = Inventory.getItems(Pattern.compile(substring)).first();
            if (potion != null) {
                //potion.click();
                if(bot.getCombatVariables().getDICounter() >= bot.getConfig().DI_COUNTER_THRESHOLD) return;
                DirectInput.send(MenuAction.forSpriteItem(potion, "Drink"));
                //Execution.delay(250, 500);
            }
        }
    }

    public static void useItem(Bot bot, String p, String var1, String var2) {
        String substring = p.substring(0, p.length() - 3);
        if (Inventory.contains(Pattern.compile(substring))) {
            log.info("Using " + var1);
            SpriteItem item = Inventory.getItems(Pattern.compile(substring)).first();
            if (item != null) {
                //item.click();
                if(bot.getCombatVariables().getDICounter() >= bot.getConfig().DI_COUNTER_THRESHOLD) return;
                int doses = 0;
                if(p.contains("Divine")){
                    int dose_1 = Inventory.getQuantity(substring + "(1)");
                    int dose_2 = Inventory.getQuantity(substring + "(2)");
                    int dose_3 = Inventory.getQuantity(substring + "(3)");
                    int dose_4 = Inventory.getQuantity(substring + "(4)");
                    doses = (dose_4 * 4) + (dose_3 * 3) + (dose_2 * 2) + dose_1;
                }
                DirectInput.send(MenuAction.forSpriteItem(item, var2));
                if(p.contains("Divine")){
                    Utils.delay(600, 600);
                    int dose_1 = Inventory.getQuantity(substring + "(1)");
                    int dose_2 = Inventory.getQuantity(substring + "(2)");
                    int dose_3 = Inventory.getQuantity(substring + "(3)");
                    int dose_4 = Inventory.getQuantity(substring + "(4)");
                    int dosesAfter = (dose_4 * 4) + (dose_3 * 3) + (dose_2 * 2) + dose_1;
                    if(doses > dosesAfter){
                        if(p.contains("Divine super")) bot.getCombatVariables().setMeleeDivineCooldown(300);
                        if(p.contains("Divine ranging") || p.contains("Divine bastion")) bot.getCombatVariables().setRangeDivineCooldown(300);
                    }
                }
            }
        }
    }


    public static boolean checkInventory(String i) {
        return Inventory.contains(i);
    }

    public static boolean checkInventoryPattern(String i) {
        return Inventory.contains(Pattern.compile(i));
    }

    public static boolean checkPoison() {
        if (Varps.getAt(102).getValue() > 0) {
            log.info("We are poisoned or venomed.");
            return true;
        } else {
            return false;
        }
    }

    public static boolean checkAntifire() {
        Varbit antifire = Varbits.load(3981);
        Varbit super_antifire = Varbits.load(6101);
        if (antifire != null && antifire.getValue() > 1) {
            return false;
        } else if (super_antifire != null && super_antifire.getValue() > 1) {
            return false;
        } else {
            log.info("Anti-fire protection is expiring.");
            return true;
        }
    }

    public static boolean checkCannon(Bot bot) {
        if (Varps.getAt(3).getValue() > 5) {
            return true;
        } else {
            log.info("Cannon is low on ammo.");
            return false;
        }
    }

    private static int world;

    private static final int[] bad = new int[]{
            301, 308, 316, 326, 335, 345, 371, 372, 379, 380, 381, 382, 383, 384,
            392, 393, 394, 397, 398, 399, 413, 414, 417, 418, 419, 423, 427, 430,
            431, 432, 433, 434, 435, 436, 437, 451, 452, 453, 454, 455, 456, 468,
            469, 475, 476, 483, 497, 498, 499, 500, 501, 502, 530, 537, 539, 540,
            544, 545, 546, 547, 548, 549, 552, 553, 554, 555, 565, 568, 571, 575, 577};

    public static void worldHop(Bot bot) {
        log.info("Attempting to world hop.");
        InterfaceComponent worldButton = Interfaces.newQuery().texts(Pattern.compile("World")).results().first();
        InterfaceComponent loginButton = Interfaces.newQuery().texts(Pattern.compile("Play")).results().first();
        if (worldButton != null && loginButton != null) {
            worldButton.click();
            delayWhileNotIdle(250, 500);
            OSRSWorldSelect.select(worldSelect(bot));
            GameEvents.Universal.LOGIN_HANDLER.enable();
            delayWhileNotIdle(1500, 2000);
            loginButton.click();
            do {
                delayWhileNotIdle(250, 500);
            } while (!RuneScape.isLoggedIn());
        }
    }

    public static int worldSelect(Bot bot) {
        if ((world == 0) || (world == 580)) {
            world = 301;
        }
        for (int x = world + 1; world <= 580; x++) {
            if (!contains(bad, x)) {
                world = x;
                return x;
            }
        }
        log.info("Trouble world hopping.");
        retry(bot, "Trouble world hopping.");
        return worldSelect(bot);
    }


    public static void setupCannon(Bot bot, Coordinate location) {
        log.info("Walking to cannon point: " + location.toString());
        location.click();
        delayWhileNotIdle(750, 1000);
        SpriteItem cannonBase = Inventory.getItems("Cannon base").first();
        if (cannonBase != null) {
            do {
                cannonBase.interact("Set-up");
                delayWhileNotIdle(250, 500);
            } while (Inventory.getItems("Cannon base").first() != null);
            delayWhileInInventory(250, 500, "Cannon furnace");
        }
    }

    public static void pickupCannon(Bot bot) {
        GameObject cannon = GameObjects.newQuery().actions("Pick-up").results().first();
        if (cannon != null) {
            if (Inventory.getEmptySlots() < 4) {
                do {
                    SpriteItem food = Inventory.getItems(ItemsData.getItem(bot.getBankVariables().getHealing()).getFullName()).first();
                    if (food != null) {
                        food.interact("Drop");
                        delayWhileNotIdle(1, 25);
                    }
                } while (Inventory.getEmptySlots() < 4);
            }
            cannon.interact("Pick-up");
            delayWhileNotIdle(250, 500);
        }
    }

    public static String convertName(String name) {
        name = name.replaceAll("(')|(\\.)|(\\^)|(\\$)|(\\?)|(\\\\)|(\\*)+", "");
        name = name.replace("(t)", "");
        String specialCase = name.substring(0, name.length() - 2);
//        log.info("default case: " + name);
//        log.info("special case: " + specialCase);
        return switch (specialCase) {
            case "Ardougne cloak" -> "ARDOUGNE_CLOAK_" + name.substring(name.length() - 1);
            case "Karamja gloves" -> "KARAMJA_GLOVES_" + name.substring(name.length() - 1);
            case "Radas blessing" -> "RADAS_BLESSING_" + name.substring(name.length() - 1);
            case "Varrock armour" -> "VARROCK_ARMOUR_" + name.substring(name.length() - 1);
            case "Fremennik sea boots" -> "FREMENNIK_SEA_BOOTS_" + name.substring(name.length() - 1);
            default -> name.toUpperCase().replace(" ", "_").replace("-", "_")
                    .replace("(", "").replace(")", "").replace("+", "_PLUS")
                    .replaceAll("([0-9])+$", "")
                    //.replaceAll("[0-9()']", "")
                    .replaceAll("(_$)|(_D$)|(_L$)|(_I$)|(_OR$)|(_LOR$)", "");
        };
    }

    public static boolean isThereFoodOnGround(Bot bot, Player player) {
        Area lootRadius = player.getArea().grow(bot.getConfig().LOOT_RADIUS, bot.getConfig().LOOT_RADIUS);
        LocatableEntityQueryResults<GroundItem> items = GroundItems.newQuery().reachable().within(lootRadius).results().sortByDistance();
        if (!items.isEmpty()) {
            for (GroundItem item : items) {
                //todo this is done poorly
                for (Map.Entry<String, ItemsData.Item> i : ItemsData.getItemsMap().entrySet()) {
                    ItemDefinition iDef = item.getDefinition();
                    if (iDef != null) {
                        if (i.getValue().isFood() && Objects.equals(i.getValue().getFullName(), iDef.getName())) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public static boolean isThereLootOnGround(Bot bot, Player player) {
        Area lootRadius = player.getArea().grow(bot.getConfig().LOOT_RADIUS, bot.getConfig().LOOT_RADIUS);
        List<GroundItem> items = GroundItems.newQuery().mine().reachable().within(lootRadius).results().stream().sorted(
                Comparator.comparingInt(i -> {
                    GroundItem item = (GroundItem) i;
                    GrandExchange.Item geItem = null;
                    //TODO Special case for coins
                    //TODO Special case list that are weird, 13474 (big bones?), 995 (coins?),
                    if(item.getId() == 13501) log.info("Weird item: " + item.getDefinition().getName());
                    try{
                        if(item.getId() != 995 && item.getId() != 13474) geItem = GrandExchange.lookup(item.getId());
                    }catch(Exception e){
                        log.info("Weird item: " + item.getDefinition().getName());
                        return 0;
                    }
                    if (geItem == null) {
                        return Integer.MAX_VALUE; //this is for untradables you can instead grab the itemdefinition and use alch price
                    }
                    return geItem.getPrice() * item.getQuantity();
                }).reversed()).toList();
        if (!items.isEmpty()) {
            for (GroundItem item : items) {
                return isItemWorthPickingUp(bot, item);
            }
        }
        return false;
    }

    public static boolean isItemWorthPickingUp(Bot bot, GroundItem groundItem) {
        ItemDefinition iDef = groundItem.getDefinition();
        if (iDef == null) return false;
        try{
            ItemsData.Item item = ItemsData.getItem(convertName(iDef.getName()));

            if (item.isIgnore())    return false;
            if (item.isValue())     return ItemIsWorthPickingUp(bot, groundItem);
            if (item.isRune())      return ItemIsWorthPickingUp(bot, groundItem);
            if (iDef.isNoted())     return ItemIsWorthPickingUp(bot, groundItem);
            if (item.isAlchable())  return ItemIsWorthPickingUp(bot, groundItem);
            if (item.isAmmunition())return ItemIsWorthPickingUp(bot, groundItem);

        }catch (NullPointerException ignored) {}
        return false;
    }

    public static boolean ItemIsWorthPickingUp(Bot bot, GroundItem item) {
        bot.getCombatVariables().setLoot(item);
        return true;
    }
}
