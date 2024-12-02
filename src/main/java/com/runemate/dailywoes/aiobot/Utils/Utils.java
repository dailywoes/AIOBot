package com.runemate.dailywoes.aiobot.Utils;

import com.runemate.dailywoes.aiobot.BotStates.SlayerStates.SlayerStates;
import com.runemate.dailywoes.aiobot.Data.*;
import com.runemate.dailywoes.aiobot.Data.GameData.GameObjectsData;
import com.runemate.dailywoes.aiobot.Data.GameData.ItemsData;
import com.runemate.dailywoes.aiobot.Data.GameData.NPCsData;
import com.runemate.dailywoes.aiobot.Listeners.RunListener;
import com.runemate.dailywoes.Bot;
import com.runemate.game.api.client.ClientUI;
import com.runemate.game.api.hybrid.Environment;
import com.runemate.game.api.hybrid.GameEvents;
import com.runemate.game.api.hybrid.RuneScape;
import com.runemate.game.api.hybrid.Scene;
import com.runemate.game.api.hybrid.entities.GameObject;
import com.runemate.game.api.hybrid.entities.Npc;
import com.runemate.game.api.hybrid.entities.Player;
import com.runemate.game.api.hybrid.entities.SpotAnimation;
import com.runemate.game.api.hybrid.entities.definitions.ItemDefinition;
import com.runemate.game.api.hybrid.input.Keyboard;
import com.runemate.game.api.hybrid.input.direct.DirectInput;
import com.runemate.game.api.hybrid.input.direct.MenuAction;
import com.runemate.game.api.hybrid.local.Varbit;
import com.runemate.game.api.hybrid.local.Varbits;
import com.runemate.game.api.hybrid.local.Varps;
import com.runemate.game.api.hybrid.local.hud.interfaces.*;
import com.runemate.game.api.hybrid.location.Area;
import com.runemate.game.api.hybrid.location.Coordinate;
import com.runemate.game.api.hybrid.queries.results.SpriteItemQueryResults;
import com.runemate.game.api.hybrid.region.GameObjects;
import com.runemate.game.api.hybrid.region.Players;
import com.runemate.game.api.hybrid.region.SpotAnimations;
import com.runemate.game.api.osrs.local.hud.interfaces.OSRSWorldSelect;
import com.runemate.game.api.osrs.local.hud.interfaces.Prayer;
import com.runemate.game.api.script.Execution;
import com.runemate.game.api.script.framework.listeners.events.MessageEvent;
import lombok.extern.log4j.Log4j2;

import java.util.*;
import java.util.function.Predicate;
import java.util.regex.Pattern;

import static com.runemate.dailywoes.aiobot.Utils.CombatUtils.interruptCombatEvent;
import static com.runemate.dailywoes.aiobot.Utils.CombatUtils.noCombatEvent;
import static com.runemate.dailywoes.aiobot.Utils.PathingUtils.*;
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
            //bot.getCombatListener().setActive(true);
        }
    }

    public static void deactivateCombatListener(Bot bot) {
        if (bot.getCombatListener().getActive()) {
            activateLog(bot, false, "Turning", "combat listener");
            //bot.getCombatListener().setActive(false);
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
            log.info("{} on {}", var1, var2);
        } else {
            log.info("{} off {}", var1, var2);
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
        log.info("{} {} on {}", var1, var2, var3);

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
            String objectName = GameObjectsData.getGameObject(nextObstacle).getName();
            log.info("Next object name is:{}", objectName);
            return checkNextInstanceObject(bot, objectName, var3);
        } else {
            String[] coords = getObstacleCoord(bot, nextObstacle, nextObstacleType);
            return checkNextCoord(bot, coords, var3);
        }
    }

    public static void stop(Bot bot, String msg) {
        bot.getEventDispatcher().removeListener(bot.getNearbyPlayerListener());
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
            log.info("Eating {}", p);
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
            log.info("Dropping {}", var1);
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






    public static void logItemException(Bot bot, IllegalArgumentException e){
        String[] invalidItemTrace = String.valueOf(e).split("\\.");
        log.info("Illegal item not supported: {}", invalidItemTrace[invalidItemTrace.length - 1]);
        ClientUI.showAlert(ClientUI.AlertLevel.ERROR, "Error: Illegal item not supported: " + invalidItemTrace[invalidItemTrace.length - 1]);
        stop(bot, "Illegal item not supported: " + invalidItemTrace[invalidItemTrace.length - 1]);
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
        log.info("Walking to cannon point: {}", location.toString());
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
                    SpriteItem food = Inventory.getItems(ItemsData.getItem(bot.getBankVariables().getHealing()).getName()).first();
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
//        log.info("default case: {}", name);
//        log.info("special case: {}", specialCase);
        return switch (specialCase) {
            case "Ardougne cloak" -> "ARDOUGNE_CLOAK_" + name.substring(name.length() - 1);
            case "Karamja gloves" -> "KARAMJA_GLOVES_" + name.substring(name.length() - 1);
            case "Radas blessing" -> "RADAS_BLESSING_" + name.substring(name.length() - 1);
            case "Varrock armour" -> "VARROCK_ARMOUR_" + name.substring(name.length() - 1);
            case "Fremennik sea boots" -> "FREMENNIK_SEA_BOOTS_" + name.substring(name.length() - 1);
            case "Slayer ring (eterna" -> "SLAYER_RING";
            default -> name.toUpperCase().replace(" ", "_").replace("-", "_")
                    .replace("(", "").replace(")", "").replace("+", "_PLUS")
                    .replaceAll("([0-9])+$", "")
                    //.replaceAll("[0-9()']", "")
                    .replaceAll("(_$)|(_D$)|(_L$)|(_I$)|(_OR$)|(_LOR$)", "");
        };
    }

    public static void handleErrorMessage(Bot bot, String errorMessage) {
        log.info(errorMessage);
        ClientUI.showAlert(ClientUI.AlertLevel.WARN, "Error: " + errorMessage);
        bot.getSlayerVariables().setState(SlayerStates.SLAYING_SETUP);
        Objects.requireNonNull(Environment.getBot()).pause();
    }

    public static void logMessageEvent(MessageEvent messageEvent) {
        if (messageEvent.getMessage().contains("received a drop")) {
            log.info("Message is: {}", messageEvent.getMessage().split("received")[1]);
        } else {
            log.info("Message is: {}", messageEvent.getMessage());
        }
    }

    public static boolean isServerMessage(MessageEvent messageEvent) {
        return Objects.equals(messageEvent.getType().toString(), "Server");
    }

    public static void handleServerMessage(Bot bot, String message) {
        if (isDropMessage(message)) {
            handleDropMessage(bot);
        } else if (isWaveMessage(message)) {
            handleWaveMessage(bot, message);
        } else if (isDeathMessage(message)) {
            handleDeathMessage(bot);
        } else if (isHeartMessage(message)) {
            handleHeartMessage(bot);
        } else if (isSuperiorMessage(message)) {
            handleSuperiorMessage(bot);
        } else if (isAmmoMessage(message)) {
            handleAmmoMessage(bot);
        } else {
            handleBossSpecificMessages(bot, message);
        }
    }

    private static void handleBossSpecificMessages(Bot bot, String message) {
        if (Objects.equals(bot.getSlayerVariables().getBoss().getKey(), "GROTESQUE_GUARDIANS")) {
            handleGrotesqueGuardiansMessages(bot, message);
        } else if (Objects.equals(bot.getSlayerVariables().getBoss().getKey(), "ALCHEMICAL_HYDRA")) {
            handleHydraMessages(bot, message);
        } else if (Objects.equals(bot.getSlayerVariables().getBoss().getKey(), "SARACHNIS")) {
            handleSarachnisMessages(bot, message);
        } else if (Objects.equals(bot.getSlayerVariables().getBoss().getKey(), "VORKATH")) {
            if (isVorkathFreezeMessage(message)) {
                handleVorkathFreeze(bot);
            } else if (isVorkathUnfreezeMessage(message)) {
                handleVorkathUnfreeze(bot);
            }
        }
    }

    private static void handleGrotesqueGuardiansMessages(Bot bot, String message) {
        if (message.equals("You absorb the energy sphere.")) {
            bot.getCombatVariables().getEventObjects().remove(
                    GameObjects.newQuery()
                            .provider(() -> bot.getCombatVariables().getEventObjects())
                            .results()
                            .nearest()
            );
        } else if (message.equals("Dusk is defending himself with his wing! He absorbs the attack.")) {
            log.info("Correcting GG P3 mistake.");
            interruptCombatEvent(bot);
        } else if (message.equals("Arghhh!")) {
            log.info("Dusk Ring Attack Incoming");
            bot.getCombatVariables().resetScene(bot);
        }
    }

    private static void handleHydraMessages(Bot bot, String message) {
        if (message.equals("The chemicals neutralise the Alchemical Hydra's defences!")) {
            log.info("Hydra defense event ended.");
            bot.getCombatVariables().setEventStep(1);
        }
    }

    private static void handleSarachnisMessages(Bot bot, String message) {
        if (message.equals("Sarachnis has webbed you in place!")) {
            log.info("Sarachnis event started.");
            bot.getCombatListener().setDurationEvent(6);
        }
    }


    private static boolean isVorkathFreezeMessage(String message) {
        return message.equals("You have been frozen!") ||
                message.equals("The dragon is currently immune to your attacks.");
    }

    private static void handleVorkathFreeze(Bot bot) {
        log.info("Vorkath zombie event started.");
        interruptCombatEvent(bot);
    }

    private static boolean isVorkathUnfreezeMessage(String message) {
        return message.equals("The spawn violently explodes, unfreezing you as it does so.") ||
                message.equals("You become unfrozen as you kill the spawn.");
    }

    private static void handleVorkathUnfreeze(Bot bot) {
        log.info("Vorkath zombie event ended.");
        noCombatEvent(bot);
    }

    private static boolean isDropMessage(String message) {
        return message.contains("received a drop") || message.contains("Wave completed!");
    }

    private static boolean isWaveMessage(String message) {
        return message.contains("Wave:");
    }

    private static boolean isDeathMessage(String message) {
        return message.equals("Oh dear, you are dead!");
    }

    private static boolean isHeartMessage(String message) {
        return message.contains("The heart is still drained of its power.");
    }

    private static boolean isSuperiorMessage(String message) {
        return message.equals("A superior foe has appeared...");
    }

    private static boolean isAmmoMessage(String message) {
        return message.equals("There is no ammo left in your quiver.");
    }

    private static void handleDropMessage(Bot bot) {
        bot.getCombatVariables().setCombatEvent(false);
    }

    private static void handleWaveMessage(Bot bot, String message) {
        bot.getCombatVariables().resetScene(bot);
        log.info("Tracking wave:{}", message.split(" ")[1]);
        bot.getCombatVariables().setEventCounter(Integer.parseInt(message.split(" ")[1]));
    }

    private static void handleDeathMessage(Bot bot) {
        ClientUI.showAlert(ClientUI.AlertLevel.ERROR, "You have died, stopping bot.");
        stop(bot, "You have died, stopping bot.");
    }

    private static void handleHeartMessage(Bot bot) {
        log.info("Saturated heart cooldown");
        bot.getCombatVariables().setHeartCooldown(30);
    }

    private static void handleSuperiorMessage(Bot bot) {
        log.info("Superior creature has spawned");
        bot.getCombatVariables().setSuperior(true);
    }

    private static void handleAmmoMessage(Bot bot) {
        SlayerUtils.bankTask(bot);
        delay(2000, 2500);
        ClientUI.showAlert(ClientUI.AlertLevel.ERROR, "Out of ammunition, stopping bot.");
        stop(bot, "Out of ammunition, stopping bot.");
    }

    public static void attachListeners(Bot bot){
        bot.getEventDispatcher().addListener(bot);
        bot.getEventDispatcher().addListener(bot.getNearbyPlayerListener());
        bot.getEventDispatcher().addListener(bot.getSlayerListener());
        bot.getEventDispatcher().addListener(bot.getCombatListener());
        bot.getEventDispatcher().addListener(bot.getCannonListener());
        bot.getEventDispatcher().addListener(bot.getThrallListener());
        bot.getEventDispatcher().addListener(bot.getDebugListener());
        bot.getEventDispatcher().addListener(bot.getStuckListener());
        bot.getEventDispatcher().addListener(bot.getRunListener());

        bot.getEventDispatcher().addListener(bot.getSpotAnimationManager());
        bot.getEventDispatcher().addListener(bot.getProjectileManager());
        bot.getEventDispatcher().addListener(bot.getGameObjectManager());
    }

    public static void removeListeners(Bot bot){
        bot.getEventDispatcher().removeListener(bot.getNearbyPlayerListener());
        bot.getEventDispatcher().removeListener(bot.getSlayerListener());
        bot.getEventDispatcher().removeListener(bot.getCombatListener());
        bot.getEventDispatcher().removeListener(bot.getCannonListener());
        bot.getEventDispatcher().removeListener(bot.getThrallListener());
        bot.getEventDispatcher().removeListener(bot.getStuckListener());
        bot.getEventDispatcher().removeListener(bot.getDebugListener());
        bot.getEventDispatcher().removeListener(bot.getRunListener());
        bot.getEventDispatcher().removeListener(bot);

        bot.getEventDispatcher().removeListener(bot.getSpotAnimationManager());
        bot.getEventDispatcher().removeListener(bot.getProjectileManager());
        bot.getEventDispatcher().removeListener(bot.getGameObjectManager());
    }

    public static void handleSpotAnimOrObjectFlags(
            Bot bot, Coordinate position, int spotType, boolean add
    ) {
        if (spotType == 1) {
            type1SpotAnimationOrGameObject(bot, position, add);
        } else if (spotType == 2) {
            type2SpotAnimationOrGameObject(bot, position, add);
        }
    }

    public static void type1SpotAnimationOrGameObject(Bot bot, Coordinate position, boolean add) {
        Utils.addOrRemoveCollisionFlags(bot, position, 28, add);
    }

    public static void type2SpotAnimationOrGameObject(Bot bot, Coordinate position, boolean add) {
        Utils.addOrRemoveCollisionFlags(bot, position, 28, add);
        position.getArea().getSurroundingCoordinates()
                .forEach(c -> Utils.addOrRemoveCollisionFlags(bot, c, 29, add));
    }

    public static void addOrRemoveCollisionFlags(Bot bot, Coordinate c, int type, boolean add) {
        if(c == null) return;

        int[][] collisionFlags = bot.getCombatVariables().getCollisionFlags();
        if (add) {
            if (((collisionFlags[c.getSceneOffset().getX()][c.getSceneOffset().getY()] >> type) & 1) == 0) {
                collisionFlags[c.getSceneOffset().getX()][c.getSceneOffset().getY()] += 1 << type;
            }
        } else {
            if (((collisionFlags[c.getSceneOffset().getX()][c.getSceneOffset().getY()] >> type) & 1) == 1) {
                collisionFlags[c.getSceneOffset().getX()][c.getSceneOffset().getY()] -= 1 << type;
            }
        }
        bot.getCombatVariables().setCollisionFlags(collisionFlags);
    }

    public static void clearOldCollisionFlags(Bot bot, int flag){
        int[][] collisionFlags = bot.getCombatVariables().getCollisionFlags();
        Coordinate sceneBase = bot.getCombatVariables().getSceneBase();

        for (int x = 0; x < 104; x++) {
            for (int y = 0; y < 104; y++) {
                Coordinate pos = new Coordinate(sceneBase.getX() + x, sceneBase.getY() + y, sceneBase.getPlane());
                if (((collisionFlags[x][y] >> flag) & 1) == 1) {
                    Utils.addOrRemoveCollisionFlags(bot, pos, flag, false);
                }
            }
        }
    }
}
