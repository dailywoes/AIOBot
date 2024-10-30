package com.runemate.dailywoes.aiobot.Utils;

import com.runemate.dailywoes.aiobot.BotStates.PathingStates.PathingStates;
import com.runemate.dailywoes.aiobot.BotStates.SlayerStates.SlayerStates;
import com.runemate.dailywoes.aiobot.Data.*;
import com.runemate.dailywoes.aiobot.Data.SlayerData.SlayerMasters;
import com.runemate.dailywoes.aiobot.Data.SlayerData.SlayerTasks;
import com.runemate.dailywoes.Bot;
import com.runemate.game.api.client.ClientUI;
import com.runemate.game.api.hybrid.Environment;
import com.runemate.game.api.hybrid.entities.GameObject;
import com.runemate.game.api.hybrid.entities.Npc;
import com.runemate.game.api.hybrid.entities.Player;
import com.runemate.game.api.hybrid.input.direct.DirectInput;
import com.runemate.game.api.hybrid.local.Varps;
import com.runemate.game.api.hybrid.location.Area;
import com.runemate.game.api.hybrid.region.Npcs;
import com.runemate.game.api.hybrid.region.Players;
import com.runemate.game.api.hybrid.util.collections.Pair;
import jakarta.validation.constraints.Null;
import lombok.extern.log4j.Log4j2;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.regex.Pattern;

import static com.runemate.dailywoes.aiobot.Utils.CombatUtils.disablePrayers;
import static com.runemate.dailywoes.aiobot.Utils.CombatUtils.getEquipmentByStyle;
import static com.runemate.dailywoes.aiobot.Utils.EquipmentUtils.checkForIllegalEquipmentItems;
import static com.runemate.dailywoes.aiobot.Utils.PathingUtils.checkObstacleRequirements;
import static com.runemate.dailywoes.aiobot.Utils.PathingUtils.isNpcOrObjectOrCoord;
import static com.runemate.dailywoes.aiobot.Utils.Utils.*;

@Log4j2
public class SlayerUtils {

    public static void bankTask(Bot bot) {
        bot.getBankVariables().setDeposit(true);
        delay(1200, 1250);
        deactivateSlayerListeners(bot);
        Pair<GameObject, Npc> bankOptions = BankUtils.getBankOptions();
        if (bankOptions.getLeft() == null && bankOptions.getRight() == null) {
            log.info("Teleporting to go bank.");
            setBankingStates(bot, false);
        }else{
            log.info("Banking.");
            setBankingStates(bot, true);
        }
    }

    public static void setBankingStates(Bot bot, boolean atBank) {
        if(atBank){
            bot.getGeneralVariables().setPathingState(PathingStates.SLAY);
            bot.getSlayerVariables().setState(SlayerStates.BANKING);
        }else{
            bot.getGeneralVariables().setPathingState(PathingStates.BANK);
            bot.getSlayerVariables().setState(SlayerStates.TELEPORT);
        }

    }

    public static void startSlaying(Bot bot) {
        bot.resetCombatVariables();
        deactivateDangerListener(bot);
        resetSlayerPriorities(bot);
        activateSlayerListeners(bot);
        bot.getCombatVariables().resetScene(bot);
        bot.getSlayerVariables().setState(SlayerStates.SLAYING);
    }

    public static void lookupTaskParameters(Bot bot) {
        String[] taskParams;
        if (bot.getParams()[0].equals("0")) {
            taskParams = lookupSlayerTaskParameters(bot);
        } else {
            taskParams = lookupDefinedTaskParameters(bot);
        }
        setTaskParameters(bot, taskParams);
        isBossTask(bot);
    }

    public static String[] lookupSlayerTaskParameters(Bot bot) {
        log.info("Looking up slayer monster.");
        SlayerMonsters monster = SlayerMonsters.lookupMonster();
        SlayerLocations location = SlayerLocations.lookupLocation();
        String task;
        if (!java.util.Objects.equals(monster, SlayerMonsters.BOSSES)) {
            task = lookUpRegularTask(monster, location);
        } else {
            task = lookUpBossTask();
        }
        return SlayerTasks.getTaskParameters(bot, task);
    }

    public static String[] lookupDefinedTaskParameters(Bot bot) {
        return SlayerTasks.getTaskParameters(bot, bot.getParams()[0]);
    }

    public static void lookupMasterParameters(Bot bot) {
        setMasterParameters(bot, SlayerMasters.getMasterParameters(bot, NPCsData.valueOf(bot.getConfig().SLAYER_MASTER)));
    }

    //TODO
//    public static boolean checkIfPotionsAreConfigured(SlayerBossingAIO bot){
//        if(Arrays.toString(CombatgetEquipmentByStyle(bot)).replaceAll(", ", "").replace("[", "").replace("]", "").length() == 0){
//            ClientUI.showAlert(ClientUI.AlertLevel.WARN, "No equipment set for " + bot.getCombatVariables().getStyle() + " style.");
//            log.info("No equipment set for " + bot.getCombatVariables().getStyle() + " style");
//            bot.getSlayerVariables().setState(SLAYING_SETUP);
//            bot.getGeneralVariables().setPaused(true);
//            return false;
//        }
//        return true;
//    }

    public static boolean checkIfEquipmentIsConfigured(Bot bot) {
        setStyle(bot);

        try{
            if(!checkForIllegalEquipmentItems(bot)) return false;
        } catch(NullPointerException e) {
            //TODO for illegal items
            log.warn("Missing equipment loadouts.");
        }

        if (getEquipmentByStyle(bot) == null || Arrays.toString(getEquipmentByStyle(bot)).replaceAll(", ", "").replace("[", "").replace("]", "").length() == 0) {
            ClientUI.showAlert(ClientUI.AlertLevel.WARN, "No equipment set for " + bot.getCombatVariables().getStyle() + " style.");
            log.warn("No equipment set for " + bot.getCombatVariables().getStyle() + " style");
            bot.getSlayerVariables().setState(SlayerStates.SLAYING_SETUP);
            java.util.Objects.requireNonNull(Environment.getBot()).pause();
            return false;
        }

//        if (getEquipmentByStyle(bot) == null || Arrays.toString(getEquipmentByStyle(bot)).replaceAll(", ", "").replace("[", "").replace("]", "").length() == 0) {
//            ClientUI.showAlert(ClientUI.AlertLevel.WARN, "No equipment set for " + bot.getCombatVariables().getStyle() + " style.");
//            log.info("No equipment set for " + bot.getCombatVariables().getStyle() + " style");
//            bot.getSlayerVariables().setState(SlayerStates.SLAYING_SETUP);
//            java.util.Objects.requireNonNull(Environment.getBot()).pause();
//            return false;
//        }
        return true;
    }

    public static String lookUpRegularTask(SlayerMonsters monster, SlayerLocations location) {
        if (monster != null) {
            log.info("Slayer monster is " + monster.getFullName(null));
            if (location != null) {
                log.info("Slayer location is " + location.getLocationName());
            } else {
                log.info("No slayer location set.");
            }
            String task = SlayerTasks.lookupTaskIndex(monster, location);
            log.info("Slayer task is: #" + task);
            return task;
        }
        return null;
    }

    public static String lookUpBossTask() {
        Bosses boss = Bosses.lookupBoss();
        if (boss != null) {
            String task = String.valueOf(boss.getTaskID());
            log.info("Slayer task is: #" + task);
            return task;
        }
        return null;
    }

    public static void isBossTask(Bot bot) {
        //For tasks that are replaced with boss tasks
        for (Bosses b : Bosses.values()) {
            if (b.getName() != null) {
                if (java.util.Objects.equals(convertName(b.getName()), bot.getSlayerVariables().getTaskParameters()[bot.getSlayerVariables().getMonsterIndex()])) {
                    bot.getSlayerVariables().setBoss(b);
                    bot.getSlayerVariables().setBossTask(true);
                }
            }
        }
        //For boss tasks proper
        if (bot.getSlayerVariables().getBoss() == null) {
            if (java.util.Objects.equals(SlayerMonsters.lookupMonster(), SlayerMonsters.BOSSES)) {
                bot.getSlayerVariables().setBoss(Bosses.lookupBoss());
                bot.getSlayerVariables().setBossTask(true);
            } else {
                bot.getSlayerVariables().setBossTask(false);
            }
        }
        log.info("Boss task is: " + bot.getSlayerVariables().isBossTask());
    }

    public static void setStyle(Bot bot) {
        AttackStyles style;
        style = AttackStyles.valueOf(bot.getSlayerVariables().getTaskParameters()[bot.getSlayerVariables().getStyleIndex()]);
        bot.getCombatVariables().setStyle(style);
        log.info("Slayer task style is: " + bot.getCombatVariables().getStyle());
    }

    public static boolean checkTask(Bot bot) {
        if (Varps.getAt(394).getValue() == 0) {
            log.info("Slayer task completed.");
            return true;
        } else {
            return false;
        }
    }

    public static boolean checkSkip(Bot bot) {
        return java.util.Objects.equals("Y", bot.getSlayerVariables().getTaskParameters()[bot.getSlayerVariables().getSkipIndex()]);
    }

    public static void activateSlayerListeners(Bot bot) {
        activateConsumablesListener(bot);
        activateSlayerListener(bot);
        activateCombatListener(bot);
        //activatePlayerListener(bot);
        //activatePrayerListener(bot);
        //activateCannonListener(bot);
        activateThrallListener(bot);
        activateRunListener(bot);
    }

    public static void deactivateSlayerListeners(Bot bot) {
        bot.getCombatVariables().setAttacked(false);
        bot.getCombatVariables().setPrefight(true);
        bot.getCombatVariables().setTarget(null);
        deactivateConsumablesListener(bot);
        deactivateSlayerListener(bot);
        deactivateCombatListener(bot);
        deactivateDangerListener(bot);
        //deactivatePlayerListener(bot);
        //deactivatePrayerListener(bot);
        deactivateCannonListener(bot);
        deactivateThrallListener(bot);
        deactivateRunListener(bot);
        deactivateCombat(bot);
        disablePrayers(bot);
    }

    public static void completeTask(Bot bot) {
        deactivateSlayerListeners(bot);
        bot.getSlayerVariables().setState(SlayerStates.COMPLETED);
    }

    public static void resetTaskPosition(Bot bot) {
        Area taskLocation = getTheTaskArea(bot);
        if (taskLocation != null) {
            if(bot.getCombatVariables().getDICounter() >= bot.getConfig().DI_COUNTER_THRESHOLD) return;
            log.info("Problem finding nearest monster, going to start position.");
            DirectInput.sendMovement(taskLocation.getCenter());
        }
    }

    public static Area getTheTaskArea(Bot bot) {
        Area taskLocation = null;
        String destination = bot.getSlayerVariables().getTaskParameters()[bot.getSlayerVariables().getDestinationIndex()];
        log.info("Destination is: " + destination);
        int destinationType = isNpcOrObjectOrCoord(destination);
        if (destinationType == -1) {
            log.info("Destination is NOT instanced.");
            taskLocation = createNewArea(destination.split(", "), 25);
        } else if (destinationType == 1) {
            log.info("Destination is instanced.");
            GameObject object = com.runemate.game.api.hybrid.region.GameObjects.newQuery().names(GameObjectsData.valueOf(destination).getFullName()).results().nearest();
            if (object != null) {
                if (object.getPosition() != null) {
                    taskLocation = object.getPosition().getArea().grow(50, 50);
                }
            }
        }
        return taskLocation;
    }

    public static boolean checkIfWeAreAtMaster(Bot bot) {
        String npcName = NPCsData.valueOf(bot.getConfig().SLAYER_MASTER).getName();
        Npc npc = Npcs.newQuery().names(Pattern.compile(npcName)).results().first();
        return npc != null && npc.getServerPosition() != null && npc.getServerPosition().isReachable();
    }

    public static boolean checkIfWeAreAtDestination(Bot bot) {
        Area taskLocation = getTheTaskArea(bot);
        Player player = Players.getLocal();
        if (player != null) {
            if (taskLocation == null) {
                log.info("We are NOT at the task location.");
                return false;
            } else if (!taskLocation.contains(player.getServerPosition())) {
                log.info("We are NOT at the task location.");
                return false;
            } else {
                log.info("We are at the task location.");
                return true;
            }
        }
        return false;
    }

    public static void setMasterParameters(Bot bot, String[] masterParameters) {
        bot.getSlayerVariables().setMasterParameters(checkObstacleRequirements(bot, masterParameters, 3));
        log.info("Slayer master parameters are " + Arrays.toString(bot.getSlayerVariables().getMasterParameters()));
    }

    public static void setTaskParameters(Bot bot, String[] taskParameters) {
        bot.getSlayerVariables().setTaskParameters(checkObstacleRequirements(bot, taskParameters, bot.getSlayerVariables().getItemIndex()));
        log.info("Slayer monster parameters are " + Arrays.toString(bot.getSlayerVariables().getTaskParameters()));
    }

    public static void resetSlayerPriorities(Bot bot) {
        if (bot.getSlayerVariables().isBossTask()) {
            ArrayList<Integer> attackPriority = new ArrayList<>();
            ArrayList<Integer> prayerPriority = new ArrayList<>();
            for (int i : Bosses.valueOf(bot.getSlayerVariables().getTaskParameters()[bot.getSlayerVariables().getMonsterIndex()]).getAttackPriority()) {
                attackPriority.add(i);
            }
            for (int i : Bosses.valueOf(bot.getSlayerVariables().getTaskParameters()[bot.getSlayerVariables().getMonsterIndex()]).getPrayerPriority()) {
                prayerPriority.add(i);
            }
            bot.getCombatVariables().setAttackPriority(attackPriority);
            bot.getCombatVariables().setPrayerPriority(prayerPriority);
//            log.info("Attack priority is: " + bot.getCombatVariables().getAttackPriority());
//            log.info("Prayer priority is: " + bot.getCombatVariables().getPrayerPriority());
        }
    }
}
