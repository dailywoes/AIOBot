package com.runemate.dailywoes.aiobot.Data.SlayerData;

import com.runemate.dailywoes.Bot;
import lombok.Getter;
import lombok.Setter;

import java.util.Arrays;
import java.util.List;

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
        if(taskParameters[0].equals("SLAYER_RING_OR_TREE")){
            this.teleport = slayerRing1(bot);
        }else if(taskParameters[0].equals("SLAYER_RING_OR_FAIRY")) {
            this.teleport = slayerRing2(bot);
        }else{
            this.teleport = taskParameters[0];
        }
        this.location = taskParameters[1];
        this.style = taskParameters[2].equals("BURSTING") ? bStyle(bot) : taskParameters[2];
        this.monster = taskParameters[3];
        this.item = slayerHelmetComponents.contains(taskParameters[4]) ? getSlayerItem(bot, taskParameters[4]) : taskParameters[4];
        this.cannon = taskParameters[5];
        if(taskParameters[6].equals("THRALL")){
            this.spell = thralls(bot);
        }else if(taskParameters[6].equals("BURSTING")) {
            this.spell = bSpell(bot);
        }else{
            this.spell = taskParameters[6];
        }
        this.skip = taskParameters[7];
        this.destination = taskParameters[8];
        this.obstacles = Arrays.copyOfRange(taskParameters, 9, taskParameters.length);
    }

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