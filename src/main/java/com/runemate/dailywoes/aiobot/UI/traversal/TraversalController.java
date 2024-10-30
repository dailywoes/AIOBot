package com.runemate.dailywoes.aiobot.UI.traversal;

import com.runemate.dailywoes.Bot;
import com.runemate.game.api.hybrid.Environment;
import lombok.extern.log4j.Log4j2;

import java.util.ArrayList;
import java.util.List;

@Log4j2
public class TraversalController extends TraversalView {
    final TraversalData data = new TraversalData();
    final Bot bot;

    public TraversalController() {
        bot = (Bot) Environment.getBot();
    }

    public void applySettings() {
        if(!bot.getMetadata().getVariantName().contains("Prayer Helper")){
            data.setPohGlory(getProps().getPohGlory().getValue());
            data.setPohXerics(getProps().getPohXerics().getValue());
            data.setPohDigsite(getProps().getPohDigsite().getValue());
            data.setPohFairyRing(getProps().getPohFairyRing().getValue());
            data.setPohSpiritTree(getProps().getPohSpiritTree().getValue());
            data.setPohPortalNexus(getProps().getPohPortalNexus().getValue());
            data.setPohJewelleryBox(getProps().getPohJewelleryBox().getValue());

            data.setSlayerRing(getProps().getSlayerRing().getValue());

            data.setVarrockMedium(getProps().getVarrockMedium().getValue());
            data.setDesertHard(getProps().getDesertHard().getValue());
            data.setLumbridgeElite(getProps().getLumbridgeElite().getValue());
            data.setKaramjaElite(getProps().getKaramjaElite().getValue());
            data.setKourendElite(getProps().getKourendElite().getValue());

            bot.getConfig().setHOUSE_GLORY(getProps().getPohGlory().getValue());
            bot.getConfig().setHOUSE_XERICS(getProps().getPohXerics().getValue());
            bot.getConfig().setHOUSE_DIGSITE(getProps().getPohDigsite().getValue());
            bot.getConfig().setHOUSE_FAIRY_RING(getProps().getPohFairyRing().getValue());
            bot.getConfig().setHOUSE_SPIRIT_TREE(getProps().getPohSpiritTree().getValue());
            bot.getConfig().setHOUSE_PORTAL_NEXUS(getProps().getPohPortalNexus().getValue());
            bot.getConfig().setHOUSE_JEWELLERY_BOX(getProps().getPohJewelleryBox().getValue());

            bot.getConfig().setSLAYER_RING(getProps().getSlayerRing().getValue());

            bot.getConfig().setDIARY_VARROCK_MEDIUM(getProps().getVarrockMedium().getValue());
            bot.getConfig().setDIARY_DESERT_HARD(getProps().getDesertHard().getValue());
            bot.getConfig().setDIARY_LUMBRIDGE_ELITE(getProps().getLumbridgeElite().getValue());
            bot.getConfig().setDIARY_KARAMJA_ELITE(getProps().getKaramjaElite().getValue());
            bot.getConfig().setDIARY_KOUREND_ELITE(getProps().getKourendElite().getValue());
        }
    }

    @Override
    public void updateSettings() {
        applySettings();
    }

    public List<String> saveSettings() {
        List<String> settings = new ArrayList<>();
        settings.add("Traversal Settings");
        settings.add("pohFairyRing:" + data.pohFairyRing);
        settings.add("pohSpiritTree:" + data.pohSpiritTree);
        settings.add("pohPortalNexus:" + data.pohPortalNexus);
        settings.add("pohJewelleryBox:" + data.pohJewelleryBox);
        settings.add("slayerRing:" + data.slayerRing);
        settings.add("varrockMedium:" + data.varrockMedium);
        settings.add("desertHard:" + data.desertHard);
        settings.add("lumbridgeElite:" + data.lumbridgeElite);
        settings.add("karamjaElite:" + data.karamjaElite);
        settings.add("kourendElite:" + data.kourendElite);
        settings.add("pohGlory:" + data.pohGlory);
        settings.add("pohXerics:" + data.pohXerics);
        settings.add("pohDigsite:" + data.pohDigsite);
        settings.add(" ");
        return settings;
    }

    public void loadSettings(List<String> settings) {
        List<String> traversalSettings = new ArrayList<>();
        boolean flag = false;
        for(String s : settings){
            if(flag){
                traversalSettings.add(s);
            }
            if(s.equals("Traversal Settings")){
                flag = true;
            }
            if(flag && s.equals(" ")){
                break;
            }
        }

        if(traversalSettings.size() == 0) return;

        try {
            getProps().getPohFairyRing().setValue(Boolean.valueOf(traversalSettings.get(0).split(":")[1]));
            getProps().getPohSpiritTree().setValue(Boolean.valueOf(traversalSettings.get(1).split(":")[1]));
            getProps().getPohPortalNexus().setValue(String.valueOf(traversalSettings.get(2).split(":")[1]));
            getProps().getPohJewelleryBox().setValue(String.valueOf(traversalSettings.get(3).split(":")[1]));

            getProps().getSlayerRing().setValue(Boolean.valueOf(traversalSettings.get(4).split(":")[1]));

            getProps().getVarrockMedium().setValue(Boolean.valueOf(traversalSettings.get(5).split(":")[1]));
            getProps().getDesertHard().setValue(Boolean.valueOf(traversalSettings.get(6).split(":")[1]));
            getProps().getLumbridgeElite().setValue(Boolean.valueOf(traversalSettings.get(7).split(":")[1]));
            getProps().getKaramjaElite().setValue(Boolean.valueOf(traversalSettings.get(8).split(":")[1]));
            getProps().getKourendElite().setValue(Boolean.valueOf(traversalSettings.get(9).split(":")[1]));

            getProps().getPohGlory().setValue(Boolean.valueOf(traversalSettings.get(10).split(":")[1]));
            getProps().getPohXerics().setValue(Boolean.valueOf(traversalSettings.get(11).split(":")[1]));
            getProps().getPohDigsite().setValue(Boolean.valueOf(traversalSettings.get(12).split(":")[1]));
        } catch(ArrayIndexOutOfBoundsException e) {
            log.info("We failed to load some traversal settings.");
        }
    }
}
