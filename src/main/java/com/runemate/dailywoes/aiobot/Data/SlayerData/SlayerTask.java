package com.runemate.dailywoes.aiobot.Data.SlayerData;

import com.runemate.dailywoes.Bot;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.log4j.Log4j2;

import java.util.Arrays;
import java.util.List;

@Log4j2
@Getter
@Setter
public class SlayerTask {
    private String teleport;
    private String location;
    private String style;
    private String monster;
    private String item;
    private String cannon;
    private String spell;
    private String skip;
    private String destination;
    private String[] obstacles;

    private List<String> slayerHelmetComponents = List.of(new String[]{"BLACK_MASK", "EAR_MUFFS", "FACE_MASK", "NOSE_PEG", "SPINY_HELMET", "REINFORCED_GOGGLES"});

    public SlayerTask(Bot bot, String[] taskParameters) {
        if(slayerHelmetComponents.contains(taskParameters[4])) taskParameters[4] = getSlayerItem(bot, taskParameters[4]);

        if(taskParameters[0].equals("SLAYER_RING_OR_TREE")) taskParameters[0] = slayerRing1(bot);
        if(taskParameters[0].equals("SLAYER_RING_OR_FAIRY")) taskParameters[0] = slayerRing2(bot);

        if(taskParameters[2].equals("BURSTING")) taskParameters[2] = bStyle(bot);

        if(taskParameters[6].equals("THRALL")) taskParameters[6] = thralls(bot);
        if(taskParameters[6].equals("BURSTING")) taskParameters[6] = bSpell(bot);

        //taskParameters = checkAdditionalObstacles(taskParameters);

        this.teleport = taskParameters[0];
        this.location = taskParameters[1];
        this.style = taskParameters[2];
        this.monster = taskParameters[3];
        this.item = taskParameters[4];
        this.cannon = taskParameters[5];
        this.spell = taskParameters[6];
        this.skip = taskParameters[7];
        this.destination = taskParameters[8];
        this.obstacles = Arrays.copyOfRange(taskParameters, 9, taskParameters.length);
    }

//    public static String[] checkAdditionalObstacles(String[] taskParameters) {
//        if(taskParameters[0].equals("FAIRY") && taskParameters[1].equals("SLAYER_TOWER")){
//            List<String> additionalObstacles = Arrays.asList("DOOR_SLAYER_TOWER_GROUND");
//            ArrayList<String> newTaskParameters = new ArrayList<>(Arrays.asList(Arrays.copyOfRange(taskParameters, 0, 9)));
//
//            log.info("new params: " + Arrays.asList(Arrays.copyOfRange(taskParameters, 0, 9)));
//            log.info("new params: " + newTaskParameters);
//
//            log.info("additionalObstacles params: " + additionalObstacles);
//
//            //Insert new obstacles
//            newTaskParameters.addAll(additionalObstacles);
//
//            //Insert remaining original obstacles
//            newTaskParameters.addAll(Arrays.asList(Arrays.copyOfRange(taskParameters, 9, taskParameters.length)));
//
//            taskParameters = newTaskParameters.toArray(new String[0]);
//        }
//        return taskParameters;
//    }

    private static String getSlayerItem(Bot bot, String item) {
        if (bot.getConfig().SLAYER_HELMET != null) {
            return bot.getConfig().SLAYER_HELMET;
        } else {
            return item;
        }
    }

    private static String thralls(Bot bot) {
        return bot.getConfig().USING_THRALLS ? "THRALL" : "HIGH_ALCHEMY";
    }

    private static String bStyle(Bot bot) {
        return bot.getConfig().BURSTING.equals("NONE") ? "MELEE" : "MAGIC";
    }

    private static String bSpell(Bot bot) {
        return switch (bot.getConfig().BURSTING) {
            case "ICE_BURST" -> "ICE_BURST";
            case "ICE_BARRAGE" -> "ICE_BARRAGE";
            default -> "HIGH_ALCHEMY";
        };
    }

    private static String slayerRing1(Bot bot) {
        return bot.getConfig().SLAYER_RING ? "ETERNAL" : "TREE";
    }

    private static String slayerRing2(Bot bot) {
        return bot.getConfig().SLAYER_RING ? "ETERNAL" : "FAIRY";
    }
}