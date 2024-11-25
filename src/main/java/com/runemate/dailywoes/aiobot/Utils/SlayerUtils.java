package com.runemate.dailywoes.aiobot.Utils;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.runemate.dailywoes.aiobot.BotStates.PathingStates.PathingStates;
import com.runemate.dailywoes.aiobot.BotStates.SlayerStates.SlayerStates;
import com.runemate.dailywoes.aiobot.Data.GameData.*;
import com.runemate.dailywoes.aiobot.Data.SettingsData.AttackStyles.AttackStyles;
import com.runemate.dailywoes.aiobot.Data.SlayerData.SlayerMaster;
import com.runemate.dailywoes.aiobot.Data.SlayerData.SlayerTask;
import com.runemate.dailywoes.Bot;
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

import static com.runemate.dailywoes.aiobot.Data.GameData.BossesData.isReplacedBoss;
import static com.runemate.dailywoes.aiobot.Utils.CombatUtils.disablePrayers;
import static com.runemate.dailywoes.aiobot.Utils.EquipmentUtils.*;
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

    public static String lookupTaskIndex(SlayerMonsterData.SlayerMonster monster, SlayerLocationData.SlayerLocation location) {
        String idMonster = String.format("%03d", monster.getTaskId());
        String idLocation = (location != null) ? String.format("%02d", location.getLocationId()) : "00";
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
            bot.getGeneralVariables().setPathingState(PathingStates.BANK);
            bot.getSlayerVariables().setState(SlayerStates.BANKING);
        }else{
            bot.getGeneralVariables().setPathingState(PathingStates.BANK);
            bot.getSlayerVariables().setState(SlayerStates.PATHING_SETUP);
        }

    }

    public static void startSlaying(Bot bot) {
        bot.resetCombatVariables();
        SlayerUtils.setStyle(bot);
        resetSlayerPriorities(bot);
        activateSlayerListeners(bot);
        bot.getCombatVariables().resetScene(bot);
        ItemUtils.setTaskEquipmentAndInventoryParameters(bot);
        bot.getSlayerVariables().setState(SlayerStates.SLAYING);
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
        bot.resetCombatVariables();
        isReplacedBoss(bot);
    }

    public static String[] lookupSlayerTaskParameters(Bot bot) {
        log.info("Looking up slayer monster.");
        SlayerMonsterData.SlayerMonster monster = SlayerMonsterData.loadMonster();
        SlayerLocationData.SlayerLocation location = SlayerLocationData.loadLocation();
        String task;

        if (!Objects.equals(Objects.requireNonNull(monster).getKey(), "BOSSES")) {
            task = lookUpTaskKey(monster, location);
        } else {
            task = lookUpBossTaskKey(bot);
        }

        if(task == null) return new String[]{};
        log.info("Slayer task is: #{}", task);
        return SlayerUtils.getTaskParameters(bot, task);
    }

    public static String[] lookupDefinedTaskParameters(Bot bot) {
        return SlayerUtils.getTaskParameters(bot, bot.getParams()[0]);
    }

    public static void lookupMasterParameters(Bot bot) {
        setMasterParameters(bot, SlayerUtils.getMasterParameters(bot, NPCsData.getNPC(bot.getConfig().SLAYER_MASTER).getKey()));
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

        if(getEquipmentByStyle(bot) != null) return true;
        if(!checkIfEquipmentIsEmpty(bot)) return true;

        String errorMessage = "No equipment set for " + bot.getCombatVariables().getStyle() + " style.";
        handleErrorMessage(bot, errorMessage);

        bot.getSlayerVariables().setState(SlayerStates.SLAYING_SETUP);
        return false;
    }

    public static boolean checkIfEquipmentIsEmpty(Bot bot) {
        return Arrays.toString(getEquipmentByStyle(bot))
                .replaceAll(", ", "")
                .replace("[", "")
                .replace("]", "")
                .isEmpty();
    }

    public static String lookUpTaskKey(SlayerMonsterData.SlayerMonster monster, SlayerLocationData.SlayerLocation location) {
        if (monster == null) return null;

        log.info("Slayer monster is {}", monster.getName());
        if (location != null) {
            log.info("Slayer location is {}", location.getName());
        } else {
            log.info("No slayer location set.");
        }

        return SlayerUtils.lookupTaskIndex(monster, location);
    }

    public static String lookUpBossTaskKey(Bot bot) {
        BossesData.Boss boss = BossesData.getBoss(bot);
        if(boss == null) return null;

        return String.valueOf(boss.getTaskId());
    }

    public static void setStyle(Bot bot) {
        AttackStyles style = AttackStyles.valueOf(bot.getSlayerVariables().getTask().getStyle());
        bot.getCombatVariables().setStyle(style);

        log.info("Slayer task style is: {}", bot.getCombatVariables().getStyle());
    }

    public static final int SLAYER_QUANTITY_VARBIT = 394;

    public static boolean checkTask(Bot bot) {
        return Varps.getAt(SLAYER_QUANTITY_VARBIT).getValue() == 0;
    }

    public static boolean checkSkip(Bot bot) {
        return Objects.equals("Y", bot.getSlayerVariables().getTask().getSkip());
    }

    public static void activateSlayerListeners(Bot bot) {
        activateSlayerListener(bot);
        activateCombatListener(bot);
        activateThrallListener(bot);
        activateRunListener(bot);
    }

    public static void deactivateSlayerListeners(Bot bot) {
        bot.getCombatVariables().setAttacked(false);
        bot.getCombatVariables().setPrefight(true);
        bot.getCombatVariables().setTarget(null);
        deactivateSlayerListener(bot);
        deactivateCombatListener(bot);
        deactivateCannonListener(bot);
        deactivateThrallListener(bot);
        deactivateRunListener(bot);
        deactivateCombat(bot);
        disablePrayers(bot);
    }

    public static void resetTaskPosition(Bot bot) {
        Area taskLocation = getTheTaskArea(bot);
        if (taskLocation != null) {
            if(bot.getCombatVariables().getDICounter() >= bot.getConfig().DI_COUNTER_THRESHOLD) return;
            log.info("Problem finding nearest monster, going to start position.");
            DirectInput.sendMovement(taskLocation.getCenter());
            Utils.delay(600, 1200);
        }
    }

    public static Area getTheTaskArea(Bot bot) {
        Area taskLocation = null;
        String destination = bot.getSlayerVariables().getTask().getDestination();
        log.info("Destination is: {}", destination);
        int destinationType = isNpcOrObjectOrCoord(destination);
        if (destinationType == -1) {
            log.info("Destination is NOT instanced.");
            taskLocation = createNewArea(destination.split(", "), 25);
        } else if (destinationType == 1) {
            log.info("Destination is instanced.");
            GameObject object = GameObjects.newQuery().names(GameObjectsData.getGameObject(destination).getName()).results().nearest();
            if (object != null) {
                if (object.getPosition() != null) {
                    taskLocation = object.getPosition().getArea().grow(50, 50);
                }
            }
        }
        return taskLocation;
    }

    public static boolean checkIfWeAreAtMaster(Bot bot) {
        String npcName = NPCsData.getNPC(bot.getConfig().SLAYER_MASTER).getName();
        Npc npc = Npcs.newQuery().names(Pattern.compile(npcName)).results().first();
        return npc != null && npc.getServerPosition() != null && npc.getServerPosition().isReachable();
    }

    public static boolean checkIfWeAreAtDestination(Bot bot) {
        log.info("Checking if we are at the task location.");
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
        bot.getSlayerVariables().setMaster(new SlayerMaster(bot, masterParameters));
        log.info("Slayer master parameters are: {}", Arrays.toString(masterParameters));
    }

    public static void setTaskParameters(Bot bot, String[] taskParameters) {
        checkObstacleRequirements(bot, taskParameters, bot.getSlayerVariables().getItemIndex());
        bot.getSlayerVariables().setTask(new SlayerTask(bot, taskParameters));
        log.info("Slayer task parameters are {}", Arrays.toString(taskParameters));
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
            for (int i : bot.getSlayerVariables().getBoss().getAttackPriority()) {
                attackPriority.add(i);
            }
            for (int i : bot.getSlayerVariables().getBoss().getPrayerPriority()) {
                prayerPriority.add(i);
            }
            bot.getCombatVariables().setAttackPriority(attackPriority);
            bot.getCombatVariables().setPrayerPriority(prayerPriority);
//            log.info("Attack priority is: " + bot.getCombatVariables().getAttackPriority());
//            log.info("Prayer priority is: " + bot.getCombatVariables().getPrayerPriority());
        }
    }
}
