package com.runemate.dailywoes.aiobot.UI;

import com.runemate.dailywoes.Bot;
import com.runemate.dailywoes.aiobot.UI.settings.SettingsFlowController;
import com.runemate.dailywoes.aiobot.Utils.InterfaceUtils;
import javafx.animation.Animation;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.scene.layout.VBox;
import javafx.util.Duration;
import lombok.Getter;
import lombok.extern.log4j.Log4j2;
import org.apache.commons.lang3.time.StopWatch;

import java.util.ArrayList;
import java.util.List;

import static com.runemate.dailywoes.aiobot.Utils.InterfaceUtils.defineRootVBox;

/**
 * @author DarkSage
 * @version 1.0
 **/
@Log4j2
@Getter
public class UserInterface extends VBox {

    @Getter
    final
    Bot bot;
    SettingsBox[] settingsBox;
    SettingsFlowController settingsFlow;
    final BooleanProperty isBotStarted = new SimpleBooleanProperty(false);
    BooleanProperty isPreventStart = new SimpleBooleanProperty(false);

    final Timeline initializer;
    StopWatch sessionTime;

    boolean isSet = false;

    public SettingsFlowController getSettingsFlow() {
        if (settingsFlow == null)
            settingsFlow = new SettingsFlowController(bot, this);
        return settingsFlow;
    }

    public UserInterface(Bot bot) {
        this.bot = bot;
        initializer = initTimerUpdater();
        initializer.play();
        buildPage();
    }

    private Timeline initTimerUpdater() {
        Timeline timeline = new Timeline(new KeyFrame(Duration.millis(500),
                e -> {
                    if (!isSet && bot.getUI() != null) {
                        isSet = true;
                    } else {
                        if (isSet){
                            initializer.stop();
                        }
                    }
                }));
        timeline.setCycleCount(Animation.INDEFINITE);
        return timeline;
    }


    private Timeline sessionTimer() {
        sessionTime = new StopWatch();
        sessionTime.start();
        Timeline clock = new Timeline(new KeyFrame(Duration.millis(500),
                e -> {
                    long ms = sessionTime.getTime();
                    long time = ms / 1000;
                    int s = (int) (time % 60);
                    int m = (int) (time / 60) % 60;
                    int h = (int) (time / 3600) % 60;
            settingsFlow.getProps().getSessionTimer().set(String.format("%02d", h) + ":" + String.format("%02d", m) + ":" + String.format("%02d", s));
                }));
        clock.setCycleCount(Animation.INDEFINITE);
        return clock;
    }


    private void buildPage() {
        defineRootVBox(this);
        getSettingsFlow();
        getChildren().add(getSettingsFlow());
        settingsBox = bot.setSettingsVBox();
        getSettingsFlow().addSettings(settingsBox);
        loadSettings();
    }

    public void applySettingsAndStart() {
        for (SettingsBox b : settingsBox){
            b.applySettings();
        }
        getIsBotStarted().setValue(true);
        sessionTimer().play();
    }

    public void updateSettings() {
        for (SettingsBox b : settingsBox){
            b.updateSettings();
        }
    }

    public void saveSettings() {
        List<String> settings = new ArrayList<>();
        for (SettingsBox b : settingsBox){
            if(b == settingsBox[0]) continue;
            settings.addAll(b.saveSettings());
        }
        if(!bot.getMetadata().getVariantName().contains("Prayer Helper")){
            InterfaceUtils.save(bot, settings);
        }
    }

    public void loadSettings() {
        List<String> settings = InterfaceUtils.load(bot);
        for (SettingsBox b : settingsBox){
            b.loadSettings(settings);
        }
    }
}
