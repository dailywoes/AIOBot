package com.runemate.dailywoes.aiobot.Data.SlayerData;

import com.runemate.dailywoes.Bot;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SlayerMaster {
    private String teleport;
    private String master;
    private String destination;

    public SlayerMaster(Bot bot, String[] taskParameters) {
        if (taskParameters[0].equals("SLAYER_RING_OR_TREE")) {
            this.teleport = slayerRing1(bot);
        } else if (taskParameters[0].equals("SLAYER_RING_OR_FAIRY")) {
            this.teleport = slayerRing2(bot);
        } else {
            this.teleport = taskParameters[0];
        }
        this.master = taskParameters[1];
        this.destination = taskParameters[2];
    }

    private static String slayerRing1(Bot bot) {
        return bot.getConfig().SLAYER_RING ? "ETERNAL" : "TREE";
    }

    private static String slayerRing2(Bot bot) {
        return bot.getConfig().SLAYER_RING ? "ETERNAL" : "FAIRY";
    }

}