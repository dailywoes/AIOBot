package com.runemate.dailywoes.aiobot.UI.bosses;

import com.runemate.dailywoes.Bot;
import com.runemate.game.api.hybrid.Environment;
import lombok.extern.log4j.Log4j2;

import java.util.ArrayList;
import java.util.List;

@Log4j2
public class BossesController extends BossesView {
    final BossesData data = new BossesData();
    final Bot bot;

    public BossesController() {
        bot = (Bot) Environment.getBot();
    }

    public void applySettings() {
        updateSettings();
    }

    @Override
    public void updateSettings() {
        data.setKalphite(getProps().getKalphite().getValue());
        data.setKbd(getProps().getKbd().getValue());
        data.setKings(getProps().getKings().getValue());
        data.setVorkath(getProps().getVorkath().getValue());
        data.setGrotesque(getProps().getGrotesque().getValue());
        data.setKraken(getProps().getKraken().getValue());
        data.setCerberus(getProps().getCerberus().getValue());
        data.setThermy(getProps().getThermy().getValue());
        data.setHydra(getProps().getHydra().getValue());

        bot.getConfig().setKALPHITE_QUEEN(getProps().getKalphite().getValue());
        bot.getConfig().setKING_BLACK_DRAGON(getProps().getKbd().getValue());
        bot.getConfig().setDAGANNOTH_KINGS(getProps().getKings().getValue());
        bot.getConfig().setVORKATH(getProps().getVorkath().getValue());
        bot.getConfig().setGROTESQUE_GUARDIANS(getProps().getGrotesque().getValue());
        bot.getConfig().setKRAKEN(getProps().getKraken().getValue());
        bot.getConfig().setCERBERUS(getProps().getCerberus().getValue());
        bot.getConfig().setTHERMONUCLEAR_SMOKE_DEVIL(getProps().getThermy().getValue());
        bot.getConfig().setALCHEMICAL_HYDRA(getProps().getHydra().getValue());
    }

    public List<String> saveSettings() {
        List<String> settings = new ArrayList<>();
        settings.add("Boss Settings");
        settings.add("kalphite:" + data.kalphite);
        settings.add("kbd:" + data.kbd);
        settings.add("kings:" + data.kings);
        settings.add("vorkath:" + data.vorkath);
        settings.add("grotesque:" + data.grotesque);
        settings.add("kraken:" + data.kraken);
        settings.add("cerberus:" + data.cerberus);
        settings.add("thermy:" + data.thermy);
        settings.add("hydra:" + data.hydra);
        settings.add(" ");

        return settings;
    }

    public void loadSettings(List<String> settings) {
        List<String> bossSettings = new ArrayList<>();
        boolean flag = false;
        for(String s : settings){
            if(flag){
                bossSettings.add(s);
            }
            if(s.equals("Boss Settings")){
                flag = true;
            }
            if(flag && s.equals(" ")){
                break;
            }
        }

        if(bossSettings.size() == 0) return;

        getProps().getKalphite().setValue(Boolean.valueOf(bossSettings.get(0).split(":")[1]));
        getProps().getKbd().setValue(Boolean.valueOf(bossSettings.get(1).split(":")[1]));
        getProps().getKings().setValue(Boolean.valueOf(bossSettings.get(2).split(":")[1]));
        getProps().getVorkath().setValue(Boolean.valueOf(bossSettings.get(3).split(":")[1]));
        getProps().getGrotesque().setValue(Boolean.valueOf(bossSettings.get(4).split(":")[1]));
        getProps().getKraken().setValue(Boolean.valueOf(bossSettings.get(5).split(":")[1]));
        getProps().getCerberus().setValue(Boolean.valueOf(bossSettings.get(6).split(":")[1]));
        getProps().getThermy().setValue(Boolean.valueOf(bossSettings.get(7).split(":")[1]));
        getProps().getHydra().setValue(Boolean.valueOf(bossSettings.get(8).split(":")[1]));
    }
}
