package com.runemate.dailywoes.aiobot.GameSettings;

import com.runemate.dailywoes.Bot;
import com.runemate.dailywoes.aiobot.Utility.DoNothing;
import com.runemate.game.api.hybrid.input.direct.DirectInput;
import com.runemate.game.api.hybrid.input.direct.MenuAction;
import com.runemate.game.api.hybrid.local.Camera;
import com.runemate.game.api.hybrid.local.House;
import com.runemate.game.api.hybrid.local.Varps;
import com.runemate.game.api.hybrid.local.hud.interfaces.InterfaceComponent;
import com.runemate.game.api.hybrid.local.hud.interfaces.Interfaces;
import com.runemate.game.api.osrs.local.hud.interfaces.ControlPanelTab;
import com.runemate.game.api.osrs.local.hud.interfaces.OptionsTab;
import com.runemate.game.api.script.Execution;
import com.runemate.game.api.script.framework.tree.BranchTask;
import com.runemate.game.api.script.framework.tree.TreeTask;
import lombok.extern.log4j.Log4j2;

import static com.runemate.dailywoes.aiobot.BotStates.MainStates.MainStates.SLAYING;
import static com.runemate.dailywoes.aiobot.Utils.Utils.delay;

@Log4j2
public class ConfigureGameSettings extends BranchTask {
    private final Bot bot;

    public ConfigureGameSettings(Bot bot) {
        this.bot = bot;
    }

    private boolean cameraZoomSet;
    private boolean doorRenderOff;
    private boolean roofRenderOff;
    private boolean alchWarningSet;
    private boolean attackOptionsSet;
    private boolean autoRetaliateOff;

    @Override
    public boolean validate() {
        cameraZoomSet = Camera.getZoomSetting() == 128;
        doorRenderOff = House.Options.isDoNotRenderDoorsOn();
        roofRenderOff = OptionsTab.AllSettings.ALWAYS_HIDE_ROOFS.isEnabled();
        alchWarningSet = alchWarningValue() >= 200000;
        attackOptionsSet = OptionsTab.getNpcAttackOption() == OptionsTab.AttackOption.ALWAYS_RIGHT_CLICK;
        autoRetaliateOff = Varps.getAt(172).getValue() != 0;
        log.info("POH Door Rendering is set: {}", doorRenderOff);
        log.info("Npc attack options set: {}", attackOptionsSet);
        log.info("Auto retaliate set: {}", autoRetaliateOff);
        log.info("Hide roofs is set: {}", roofRenderOff);
        log.info("Alch warning set: {}", alchWarningSet);
        log.info("Camera zoom set: {}", cameraZoomSet);
        return (cameraZoomSet) && (doorRenderOff) && (roofRenderOff) &&
                (alchWarningSet) && (attackOptionsSet) && (autoRetaliateOff);
    }

    @Override
    public TreeTask successTask() {
        OptionsTab.closeAdvancedOptionsMenu();
        delay(300, 600);
        if(!getInventoryInterface().isVisible()) openInventoryInterface();
        bot.getGeneralVariables().setState(SLAYING);
        delay(40, 50);
        return new DoNothing();
    }

    @Override
    public TreeTask failureTask() {
        if (!cameraZoomSet) {
            Camera.setZoomSetting(128, 0);
        } else if (!doorRenderOff) {
            House.Options.setDoNotRenderDoors();
            House.Options.closeTab();
        } else if (!roofRenderOff) {
            OptionsTab.AllSettings.ALWAYS_HIDE_ROOFS.toggle();
            OptionsTab.closeAdvancedOptionsMenu();
        } else if (!alchWarningSet) {
            OptionsTabExtended.AllSettingsPlus alchItemWarningPrice = OptionsTabExtended.AllSettingsPlus.ALCH_ITEM_WARNING_PRICE;
            alchItemWarningPrice.addSettingValue("200000");
            alchItemWarningPrice.toggle();
            Execution.delayUntil(() -> alchWarningValue() >= 200000, 600, 1200);
        } else if (!attackOptionsSet) {
            OptionsTab.setNpcAttackOption(OptionsTab.AttackOption.ALWAYS_RIGHT_CLICK);
        } else if (!autoRetaliateOff) {
            toggleAutoRetaliate();
        }
        return new DoNothing();
    }

    public InterfaceComponent getAutoRetaliateInterface() {
        return Interfaces.newQuery().containers(593).actions("Auto retaliate")
                .types(InterfaceComponent.Type.CONTAINER).results().first();
    }

    public InterfaceComponent getInventoryInterface() {
        return Interfaces.newQuery().containers(149)
                .types(InterfaceComponent.Type.CONTAINER).results().first();
    }

    public void openInventoryInterface() {
        DirectInput.send(MenuAction.builder().identifier(1).param0(-1).param1(10747959).opcode(57).build());
    }

    public void toggleAutoRetaliate() {
        if (ControlPanelTab.COMBAT_OPTIONS.isOpen()) {
            InterfaceComponent component = getAutoRetaliateInterface();
            component.click();
        } else {
            ControlPanelTab.COMBAT_OPTIONS.open();
        }
    }

    public int alchWarningValue() {
        final int value = Varps.getAt(1348).getValue();
        // When untradeable items are set to trigger a warning, the value is Integer.MIN_VALUE + tradeable item value
        if (value < 0) {
            return value - Integer.MIN_VALUE;
        }
        return value;
    }
}
