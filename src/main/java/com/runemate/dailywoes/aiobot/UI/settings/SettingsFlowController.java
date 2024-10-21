package com.runemate.dailywoes.aiobot.UI.settings;

import com.runemate.dailywoes.aiobot.BotStates.MainStates.MainStates;
import com.runemate.dailywoes.aiobot.BotStates.SlayerStates.SlayerStates;
import com.runemate.dailywoes.Bot;
import com.runemate.dailywoes.aiobot.UI.UserInterface;
import com.runemate.dailywoes.aiobot.UI.SettingsBox;
import javafx.beans.binding.Bindings;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import lombok.Getter;
import lombok.extern.log4j.Log4j2;

import static com.runemate.dailywoes.aiobot.Utils.InterfaceUtils.onDiscord;

@Log4j2
public class SettingsFlowController extends SettingsFlowView {
    @Getter
    Bot bot;
    @Getter
    UserInterface root;

    public SettingsFlowController(Bot bot, UserInterface root) {
        super(root);
        this.bot = bot;
        this.root = root;
        applyActions();
    }

    private void applyActions() {
        getNodes().getDiscordButton().setOnMouseClicked((a) -> onDiscord());
        getNodes().getNext().setOnAction(onNext());
        getNodes().getPrev().setOnAction(onPrev());
        getNodes().getStart().textProperty().bind(Bindings.when(getRoot().getIsBotStarted()).then("Update Settings")
                .otherwise("Apply Settings & Start"));
        getNodes().getStart().onActionProperty().bind(Bindings.when(getRoot().getIsBotStarted()).then(onUpdate()).otherwise(onStart()));
    }

    private EventHandler<ActionEvent> onStart() {
        return (a) -> {
            applySettingsAndStart();
            getRoot().saveSettings();
        };
    }

    private EventHandler<ActionEvent> onUpdate() {
        return (a) -> {
            updateSettings();
            getRoot().saveSettings();
        };
    }

    private EventHandler<ActionEvent> onNext() {
        return (a) -> {
            int i = getProps().getPaneIndex().get();
            getProps().getPaneIndex().setValue((i + 1));
        };
    }

    private EventHandler<ActionEvent> onPrev() {
        return (a) -> {
            int i = getProps().getPaneIndex().get();
            getProps().getPaneIndex().setValue((i - 1));
        };
    }

    public void addChildren() {
        getProps().getPaneMap().clear();
        for (SettingsBox box : getProps().getSettingsBoxes()) {
            getProps().getPaneMap().put(getProps().getPaneMap().size(), box);
        }
        getNodes().getDisplayPane().getChildren().clear();
        getNodes().getDisplayPane().getChildren().add(getProps().getPaneMap().get(0));
    }

    public void addSettings(SettingsBox... settings) {
        if (settings != null) {
            getProps().getSettingsBoxes().addAll(settings);
            addChildren();
        } else {
            addChildren();
        }
    }

    private void applySettingsAndStart() {
        getRoot().applySettingsAndStart();
        if (bot instanceof Bot) {
            ((Bot) bot).getSlayerVariables().setState(SlayerStates.SLAYING_SETUP);
            ((Bot) bot).getGeneralVariables().setState(MainStates.SETTINGS);
            ((Bot) bot).getGeneralVariables().setPaused(false);
        }
        bot.setStart(true);
    }

    private void updateSettings() {
        getRoot().updateSettings();
        if (bot instanceof Bot) {
            ((Bot) bot).getSlayerVariables().setState(SlayerStates.SLAYING_SETUP);
            ((Bot) bot).getGeneralVariables().setState(MainStates.SETTINGS);
            ((Bot) bot).getGeneralVariables().setPaused(false);
        }
    }
}
