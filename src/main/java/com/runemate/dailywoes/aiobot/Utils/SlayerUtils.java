package com.runemate.dailywoes.aiobot.Utils;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.module.SimpleModule;
import com.runemate.dailywoes.aiobot.BotStates.PathingStates.PathingStates;
import com.runemate.dailywoes.aiobot.BotStates.SlayerStates.SlayerStates;
import com.runemate.dailywoes.aiobot.Data.*;
import com.runemate.dailywoes.aiobot.Data.GameData.GameObjectsData;
import com.runemate.dailywoes.aiobot.Data.GameData.NPCsData;
import com.runemate.dailywoes.aiobot.Data.SettingsData.AttackStyles.AttackStyles;
import com.runemate.dailywoes.aiobot.Data.SlayerData.SlayerMaster;
import com.runemate.dailywoes.aiobot.Data.SlayerData.SlayerTask;
import com.runemate.dailywoes.Bot;
import com.runemate.game.api.client.ClientUI;
import com.runemate.game.api.hybrid.Environment;
import com.runemate.game.api.hybrid.entities.GameObject;
import com.runemate.game.api.hybrid.entities.Npc;
import com.runemate.game.api.hybrid.entities.Player;
import com.runemate.game.api.hybrid.input.direct.DirectInput;
import com.runemate.game.api.hybrid.local.Skill;
import com.runemate.game.api.hybrid.local.Varps;
import com.runemate.game.api.hybrid.location.Area;
import com.runemate.game.api.hybrid.region.GameObjects;
import com.runemate.game.api.hybrid.region.Npcs;
import com.runemate.game.api.hybrid.region.Players;
import com.runemate.game.api.hybrid.util.collections.Pair;
import lombok.extern.log4j.Log4j2;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.*;
import java.util.regex.Pattern;

import static com.runemate.dailywoes.aiobot.Utils.CombatUtils.disablePrayers;
import static com.runemate.dailywoes.aiobot.Utils.CombatUtils.getEquipmentByStyle;
import static com.runemate.dailywoes.aiobot.Utils.EquipmentUtils.checkForIllegalEquipmentItems;
import static com.runemate.dailywoes.aiobot.Utils.PathingUtils.checkObstacleRequirements;
import static com.runemate.dailywoes.aiobot.Utils.PathingUtils.isNpcOrObjectOrCoord;
import static com.runemate.dailywoes.aiobot.Utils.Utils.*;

@Log4j2
public class SlayerUtils {

    public static String[] getMasterParameters(Bot bot, String master) {
        log.info("Slayer master is " + master);
        String fileName = "slayerMasters.json";
        return getParametersFromJson(fileName, master);
    }

    public static String lookupTaskIndex(SlayerMonsters monster, SlayerLocations location) {
        String idMonster = String.format("%03d", monster.getTaskID());
        String idLocation = (location != null) ? String.format("%02d", location.getLocationID()) : "00";
        return idLocation + idMonster;
    }

    public static String[] getTaskParameters(Bot bot, String index) {
        String fileName = "slayerTasks.json";
        log.info("Slayer task index is " + index);
        log.info(getParametersFromJson(fileName, "4578"));
        if(index.equals("00025") && bot.getConfig().VORKATH) return getParametersFromJson(fileName, "4578");
        if(index.equals("00027") && bot.getConfig().KING_BLACK_DRAGON) return getParametersFromJson(fileName, "4563");
        if(index.equals("00031") && Skill.SLAYER.getBaseLevel() >= 91 && bot.getConfig().CERBERUS) return getParametersFromJson(fileName, "4575");
        if(index.equals("06031") && Skill.SLAYER.getBaseLevel() >= 91 && bot.getConfig().CERBERUS) return getParametersFromJson(fileName, "4575");
        if(index.equals("00035") && bot.getConfig().DAGANNOTH_KINGS) return getParametersFromJson(fileName, "4560");
        if(index.equals("15035") && bot.getConfig().DAGANNOTH_KINGS) return getParametersFromJson(fileName, "4560");
        if(index.equals("00046") && Skill.SLAYER.getBaseLevel() >= 75 && bot.getConfig().GROTESQUE_GUARDIANS) return getParametersFromJson(fileName, "4577");
        if(index.equals("26046") && Skill.SLAYER.getBaseLevel() >= 75 && bot.getConfig().GROTESQUE_GUARDIANS) return getParametersFromJson(fileName, "4577");
        if(index.equals("00053") && bot.getConfig().KALPHITE_QUEEN) return getParametersFromJson(fileName, "4562");
        if(index.equals("11053") && bot.getConfig().KALPHITE_QUEEN) return getParametersFromJson(fileName, "4562");
        if(index.equals("00092") && Skill.SLAYER.getBaseLevel() >= 87 && bot.getConfig().KRAKEN) return getParametersFromJson(fileName, "4573");
        if(index.equals("13092") && Skill.SLAYER.getBaseLevel() >= 87 && bot.getConfig().KRAKEN) return getParametersFromJson(fileName, "4573");
        if(index.equals("00095") && Skill.SLAYER.getBaseLevel() >= 93 && bot.getConfig().THERMONUCLEAR_SMOKE_DEVIL) return getParametersFromJson(fileName, "4574");
        if(index.equals("19095") && Skill.SLAYER.getBaseLevel() >= 93 && bot.getConfig().THERMONUCLEAR_SMOKE_DEVIL) return getParametersFromJson(fileName, "4574");
        if(index.equals("00113") && Skill.SLAYER.getBaseLevel() >= 95 && bot.getConfig().ALCHEMICAL_HYDRA) return getParametersFromJson(fileName, "4579");
        if(index.equals("03113") && Skill.SLAYER.getBaseLevel() >= 95 && bot.getConfig().ALCHEMICAL_HYDRA) return getParametersFromJson(fileName, "4579");
        return getParametersFromJson(fileName, index);
    }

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
            bot.getSlayerVariables().setState(SlayerStates.PATHING_SETUP);
        }

    }

    public static void startSlaying(Bot bot) {
        bot.resetCombatVariables();
        resetSlayerPriorities(bot);
        activateSlayerListeners(bot);
        deactivateDangerListener(bot);
        bot.getCombatVariables().resetScene(bot);
        bot.getSlayerVariables().setState(SlayerStates.SLAYING);
        bot.getCombatVariables().setEquipment(new ArrayList<>(List.of(getEquipmentByStyle(bot))));
        EquipmentUtils.doWeNeedToChangeEquipment(bot, false);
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
        if (!Objects.equals(monster, SlayerMonsters.BOSSES)) {
            task = lookUpRegularTask(monster, location);
        } else {
            task = lookUpBossTask();
        }
        return SlayerUtils.getTaskParameters(bot, task);
    }

    public static String[] lookupDefinedTaskParameters(Bot bot) {
        return SlayerUtils.getTaskParameters(bot, bot.getParams()[0]);
    }

    public static void lookupMasterParameters(Bot bot) {
        setMasterParameters(bot, SlayerUtils.getMasterParameters(bot, NPCsData.getNPC(bot.getConfig().SLAYER_MASTER).getName()));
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
            Objects.requireNonNull(Environment.getBot()).pause();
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
            String task = SlayerUtils.lookupTaskIndex(monster, location);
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
                if (Objects.equals(convertName(b.getName()), bot.getSlayerVariables().getTask().getMonster())) {
                    bot.getSlayerVariables().setBoss(b);
                    bot.getSlayerVariables().setBossTask(true);
                }
            }
        }
        //For boss tasks proper
        if (bot.getSlayerVariables().getBoss() == null) {
            if (Objects.equals(SlayerMonsters.lookupMonster(), SlayerMonsters.BOSSES)) {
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
        style = AttackStyles.valueOf(bot.getSlayerVariables().getTask().getStyle());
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
        return Objects.equals("Y", bot.getSlayerVariables().getTask().getSkip());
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
            //DirectInput.sendMovement(taskLocation.getCenter());
            Utils.delay(600, 1200);
        }
    }

    public static Area getTheTaskArea(Bot bot) {
        Area taskLocation = null;
        String destination = bot.getSlayerVariables().getTask().getDestination();
        log.info("Destination is: " + destination);
        int destinationType = isNpcOrObjectOrCoord(destination);
        if (destinationType == -1) {
            log.info("Destination is NOT instanced.");
            taskLocation = createNewArea(destination.split(", "), 25);
        } else if (destinationType == 1) {
            log.info("Destination is instanced.");
            GameObject object = GameObjects.newQuery().names(GameObjectsData.getGameObject(destination).getFullName()).results().nearest();
            if (object != null) {
                if (object.getPosition() != null) {
                    taskLocation = object.getPosition().getArea().grow(50, 50);
                }
            }
        }
        return taskLocation;
    }

    public static boolean checkIfWeAreAtMaster(Bot bot) {
        String npcName = NPCsData.getNPC(bot.getConfig().SLAYER_MASTER).getFullName();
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
        log.info("Slayer master parameters are: " + Arrays.toString(masterParameters));
        bot.getSlayerVariables().setMaster(new SlayerMaster(bot, masterParameters));
        log.info("Slayer master parameters are " + Arrays.toString(masterParameters));
    }

    public static void setTaskParameters(Bot bot, String[] taskParameters) {
        log.info("Task params are: " + Arrays.toString(taskParameters));
        checkObstacleRequirements(bot, taskParameters, bot.getSlayerVariables().getItemIndex());
        bot.getSlayerVariables().setTask(new SlayerTask(bot, taskParameters));
        log.info("Slayer monster parameters are " + Arrays.toString(taskParameters));
    }

    public static String[] getParametersFromJson(String fileName, String key) {
        ObjectMapper objectMapper = new ObjectMapper();
        String data = InterfaceUtils.loadCommonData(fileName);
        try {
            JsonNode rootNode = objectMapper.readTree(data);
            JsonNode arrayNode = rootNode.path(key);
            if (arrayNode.isArray()) {
                String[] taskParameters = new String[arrayNode.size()];
                for (int i = 0; i < arrayNode.size(); i++) {
                    taskParameters[i] = arrayNode.get(i).asText();
                }
                return taskParameters;
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return new String[]{};
    }

    public static <T> Map<String, T> getAndMapContentsFromJson(String fileName, TypeReference<HashMap<String,T>> typeRef) {
        HashMap<String, T> map = new HashMap<>();
        ObjectMapper objectMapper = new ObjectMapper();
        String data = InterfaceUtils.loadCommonData(fileName);
        //log.info("Data is: {}", data);
        try {
            map = objectMapper.readValue(
                    new ByteArrayInputStream(data.getBytes("UTF-8")),
                    typeRef
            );
        } catch (Exception e) {
            log.info("Error reading JSON file.");
            log.info("Error is: {}", e.getMessage());
        }
        //log.info("Map contents are: {}", map);
        return map;
    }

    public static void resetSlayerPriorities(Bot bot) {
        if (bot.getSlayerVariables().isBossTask()) {
            ArrayList<Integer> attackPriority = new ArrayList<>();
            ArrayList<Integer> prayerPriority = new ArrayList<>();
            for (int i : Bosses.valueOf(bot.getSlayerVariables().getTask().getMonster()).getAttackPriority()) {
                attackPriority.add(i);
            }
            for (int i : Bosses.valueOf(bot.getSlayerVariables().getTask().getMonster()).getPrayerPriority()) {
                prayerPriority.add(i);
            }
            bot.getCombatVariables().setAttackPriority(attackPriority);
            bot.getCombatVariables().setPrayerPriority(prayerPriority);
//            log.info("Attack priority is: " + bot.getCombatVariables().getAttackPriority());
//            log.info("Prayer priority is: " + bot.getCombatVariables().getPrayerPriority());
        }
    }
}
