package com.runemate.dailywoes.scripts;
import com.runemate.dailywoes.Bot;
import com.runemate.dailywoes.aiobot.GameSettings.ConfigureGameSettings;
import com.runemate.dailywoes.aiobot.Slayer.Slayer;
import com.runemate.dailywoes.aiobot.Utility.DoNothing;
import com.runemate.dailywoes.aiobot.Utils.RenderTarget;
import com.runemate.dailywoes.aiobot.Utils.SlayerUtils;
import com.runemate.game.api.hybrid.region.Players;
import com.runemate.game.api.script.framework.tree.BranchTask;
import com.runemate.game.api.script.framework.tree.TreeTask;
import javafx.scene.paint.Color;
import lombok.extern.log4j.Log4j2;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.concurrent.Callable;

import static com.runemate.dailywoes.aiobot.BotStates.MainStates.MainStates.PRAYER_HELPER;
import static com.runemate.dailywoes.aiobot.BotStates.MainStates.MainStates.SLAYING;
import static com.runemate.dailywoes.aiobot.Utils.SlayerUtils.resetSlayerPriorities;
import static com.runemate.dailywoes.aiobot.Utils.Utils.activateCombatListener;

@Log4j2
public class RootTask<T extends Bot> extends BranchTask {

    private final T bot;

    public int retry;

    public RootTask(T bot) {
        this.bot = bot;
    }

    @Override
    public boolean validate() {
        return !bot.getGeneralVariables().isPaused();
    }

    @Override
    public TreeTask successTask() {
        switch (bot.getGeneralVariables().getState()) {
            case SETTINGS -> {
                if(bot.getMetadata().getVariantName().contains("Prayer Helper")) {
                    bot.getGeneralVariables().setState(SLAYING);
                    return new DoNothing();
                }else{
                    return new ConfigureGameSettings(bot);
                }
            }
            case SLAYING -> {
                if(bot.getMetadata().getVariantName().contains("Prayer Helper")){
                    SlayerUtils.lookupTaskParameters(bot);
                    resetSlayerPriorities(bot);
                    activateCombatListener(bot);
                    bot.getCombatVariables().resetScene(bot);
                    bot.getSlayerVariables().setBossTask(true);
                    bot.getGeneralVariables().setState(PRAYER_HELPER);
                    return new DoNothing();
                }else{
                    return new Slayer(bot);
                }
            }
            case PRAYER_HELPER -> {
                return new DoNothing();
            }
            default -> {
                return new DoNothing();
            }
        }
    }

    @Override
    public TreeTask failureTask() {
        return new DoNothing();
    }
}