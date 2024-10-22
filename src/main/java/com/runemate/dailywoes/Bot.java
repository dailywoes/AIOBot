package com.runemate.dailywoes;

import com.runemate.dailywoes.aiobot.Data.*;
import com.runemate.dailywoes.aiobot.Data.Variables.*;
import com.runemate.dailywoes.aiobot.Listeners.*;
import com.runemate.dailywoes.aiobot.UI.SettingsBox;
import com.runemate.dailywoes.aiobot.UI.UserInterface;
import com.runemate.dailywoes.aiobot.UI.bosses.BossesController;
import com.runemate.dailywoes.aiobot.UI.consumables.ConsumablesController;
import com.runemate.dailywoes.aiobot.UI.equipment.EquipmentController;
import com.runemate.dailywoes.aiobot.UI.general.GeneralController;
import com.runemate.dailywoes.aiobot.UI.instructions.InstructionsController;
import com.runemate.dailywoes.aiobot.UI.traversal.TraversalController;
import com.runemate.dailywoes.aiobot.Utils.CombatPathing;
import com.runemate.dailywoes.aiobot.Utils.Overlay;
import com.runemate.dailywoes.aiobot.Utils.OverlayRenderSource;
import com.runemate.dailywoes.aiobot.Utils.RenderTarget;
import com.runemate.game.api.client.ClientUI;
import com.runemate.game.api.client.embeddable.EmbeddableUI;
import com.runemate.game.api.hybrid.Environment;
import com.runemate.game.api.hybrid.region.Players;
import com.runemate.game.api.script.framework.listeners.MenuInteractionListener;
import com.runemate.game.api.script.framework.tree.TreeBot;
import javafx.application.Platform;
import javafx.beans.property.SimpleObjectProperty;
import javafx.scene.paint.Color;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.log4j.Log4j2;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;

@Log4j2
@Getter
@Setter
public abstract class Bot extends TreeBot implements EmbeddableUI, MenuInteractionListener, OverlayRenderSource {
    private NearbyPlayerListener nearbyPlayerListener = new NearbyPlayerListener(this);
    private SlayerListener slayerListener = new SlayerListener(this);
    private CombatListener combatListener = new CombatListener(this);
    private CannonListener cannonListener = new CannonListener(this);
    private ThrallListener thrallListener = new ThrallListener(this);
    private DangerListener dangerListener = new DangerListener(this);
    private DebugListener debugListener = new DebugListener(this);
    private StuckListener stuckListener = new StuckListener(this);
    private RunListener runListener = new RunListener(this);

    private GeneralVariables generalVariables = new GeneralVariables();
    private PathingVariables pathingVariables = new PathingVariables();
    private SlayerVariables slayerVariables = new SlayerVariables();
    private CombatVariables combatVariables = new CombatVariables();
    private DebugVariables debugVariables = new DebugVariables();
    private BankVariables bankVariables = new BankVariables();

    private CombatPathing combatPathing = new CombatPathing(this);
    private final Config config = new Config();
    private String[] params = new String[3];

    private InstructionsController instructions;
    private GeneralController general;
    private ConsumablesController consumables;
    private TraversalController traversal;
    private BossesController bosses;
    private EquipmentController equipment;

    private SimpleObjectProperty interfaceProp;
    private boolean isStart = false;
    private UserInterface ui;

    public Bot() {
        super.setLoopDelay(150, 150);
    }


    @SuppressWarnings({ "unchecked", "rawtypes" })
    @Override
    public SimpleObjectProperty botInterfaceProperty() {
        if (getUI() == null) {
            setUi(new UserInterface(this));
            if (getInterfaceProp() == null) {
                setInterfaceProp(new SimpleObjectProperty<>(getUI()));
            }
        }
        return getInterfaceProp();
    }

    public UserInterface getUI() {
        return ui;
    }

    @Override
    public void onResume() {
        super.onResume();
        if(getUI().getSessionTime() != null && getUI().getSessionTime().isSuspended()){
            getUI().getSessionTime().resume();
        }
    }

    @Override
    public void onPause() {
        super.onPause();
        if(getUI().getSessionTime() != null){
            getUI().getSessionTime().suspend();
        }
    }

    @Override
    public void onStart(String... arguments) {
        setStart(false);
        setEmbeddableUI(this);
        getEventDispatcher().addListener(this);
        log.info("Variant is: " + this.getMetadata().getVariantName());
        if (Environment.isDevMode()) {
            Platform.runLater(() -> {
                try {
                    var overlay = new Overlay(this);
                    overlay.show();
                } catch (Exception e) {
                    log.warn("Error adding one of the additional panels", e);
                }
            });
        }
    }

    public void removeListeners(){

    }

    @Override
    public void onStop(String reason) {
        removeListeners();
        if(getUI().getSessionTime() != null){
            getUI().getSessionTime().stop();
        }
        ClientUI.showAlert("Thanks for using " + getMetadata().getName() + "!");
    }

    public Config getConfig() {
        return null;
    }

    public InstructionsController getInstructions() {
        if(instructions == null)
            instructions = new InstructionsController();
        return instructions;
    }

    public GeneralController getGeneral() {
        if(general == null)
            general = new GeneralController();
        return general;
    }

    public ConsumablesController getConsumables() {
        if(consumables == null)
            consumables = new ConsumablesController();
        return consumables;
    }

    public TraversalController getTraversal() {
        if(traversal == null)
            traversal = new TraversalController();
        return traversal;
    }

    public BossesController getBosses() {
        if(bosses == null)
            bosses = new BossesController();
        return bosses;
    }

    public EquipmentController getEquipment() {
        if(equipment == null)
            equipment = new EquipmentController();
        return equipment;
    }

    public SettingsBox[] setSettingsVBox() {
        List<SettingsBox> boxes = new ArrayList<>();
        //todo implement this
        if(isEnableInstructions())
            boxes.add(getInstructions());
        if(isEnableGeneral())
            boxes.add(getGeneral());
        if(!this.getMetadata().getVariantName().contains("Prayer Helper")){
            if(isEnableConsumables())
                boxes.add(getConsumables());
            if(isEnableTraversal())
                boxes.add(getTraversal());
            if(isEnableBosses())
                boxes.add(getBosses());
            if(isEnableEquipment())
                boxes.add(getEquipment());
        }
        return boxes.toArray(SettingsBox[]::new);
    }

    public abstract String[] instructionsSettings();
    public abstract boolean[] generalSettings();
    public abstract boolean[] consumableSettings();
    public abstract boolean[] traversalSettings();
    public abstract boolean[] bossSettings();
    public abstract boolean[] equipSettings();

    public boolean isEnableInstructions(){
        return true;
    }
    public boolean isEnableGeneral(){
        return true;
    }
    public boolean isEnableConsumables(){
        return true;
    }
    public boolean isEnableTraversal(){
        return true;
    }
    public boolean isEnableBosses(){
        return true;
    }
    public boolean isEnableEquipment() {
        return true;
    }

    public abstract void resetBankVariables();
    public abstract void resetCombatVariables();

    @Override
    public Collection<RenderTarget> renderables() {
//        final var res = new ArrayList<RenderTarget>();
//        log.info("ppos is: " + getDebugVariables().getPPos());
//        res.add(new RenderTarget(getDebugVariables().getPPos(), Color.PURPLE));
        return getDebugVariables().getRenderables();
    }

    @Override
    public Collection<Callable<String>> texts() {
//        final var texts = new ArrayList<Callable<String>>();
//        for(String s : getDebugVariables().getTexts()){
//            texts.add(texts.size(), () -> s);
//        }
//        return texts;
        return Collections.emptyList();
    }
}
