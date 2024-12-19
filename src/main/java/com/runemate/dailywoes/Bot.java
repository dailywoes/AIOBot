package com.runemate.dailywoes;

import com.runemate.dailywoes.aiobot.Data.*;
import com.runemate.dailywoes.aiobot.Data.Variables.*;
import com.runemate.dailywoes.aiobot.Debug.DebugListener;
import com.runemate.dailywoes.aiobot.Debug.DebugVariables;
import com.runemate.dailywoes.aiobot.Listeners.*;
import com.runemate.dailywoes.aiobot.Listeners.Combat.GameObjectManager;
import com.runemate.dailywoes.aiobot.Listeners.Combat.ProjectileManager;
import com.runemate.dailywoes.aiobot.Listeners.Combat.SpotAnimationManager;
import com.runemate.dailywoes.aiobot.UI.*;
import com.runemate.dailywoes.aiobot.UI.bosses.BossesController;
import com.runemate.dailywoes.aiobot.UI.consumables.ConsumablesController;
import com.runemate.dailywoes.aiobot.UI.equipment.EquipmentController;
import com.runemate.dailywoes.aiobot.UI.general.GeneralController;
import com.runemate.dailywoes.aiobot.UI.instructions.InstructionsController;
import com.runemate.dailywoes.aiobot.UI.traversal.TraversalController;
import com.runemate.dailywoes.aiobot.Utils.CombatPathing;
//Comment these lines out before RELEASE.
import com.runemate.dailywoes.aiobot.Debug.Overlay;
//Comment these lines out before RELEASE.
import com.runemate.dailywoes.aiobot.Debug.OverlayRenderSource;
import com.runemate.dailywoes.aiobot.Debug.RenderTarget;
import com.runemate.dailywoes.aiobot.Utils.Utils;
import com.runemate.game.api.client.ClientUI;
import com.runemate.game.api.client.embeddable.EmbeddableUI;
import com.runemate.game.api.hybrid.Environment;
import com.runemate.game.api.script.framework.listeners.MenuInteractionListener;
import com.runemate.game.api.script.framework.tree.TreeBot;
import javafx.application.Platform;
import javafx.beans.property.SimpleObjectProperty;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.log4j.Log4j2;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

@Log4j2
@Getter
@Setter
public abstract class Bot extends TreeBot implements EmbeddableUI, MenuInteractionListener, OverlayRenderSource {
    private NearbyPlayerListener nearbyPlayerListener = new NearbyPlayerListener(this);
    private SlayerListener slayerListener = new SlayerListener(this);
    private CombatListener combatListener = new CombatListener(this);
    private CannonListener cannonListener = new CannonListener(this);
    private ThrallListener thrallListener = new ThrallListener(this);
    private DebugListener debugListener = new DebugListener(this);
    private StuckListener stuckListener = new StuckListener(this);
    private RunListener runListener = new RunListener(this);

    private SpotAnimationManager spotAnimationManager = new SpotAnimationManager(this);
    private GameObjectManager gameObjectManager = new GameObjectManager(this);
    private ProjectileManager projectileManager = new ProjectileManager(this);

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
        Utils.attachListeners(this);
        log.info("Variant is: {}", this.getMetadata().getVariantName());
        if (Environment.isDevMode()) {
            Platform.runLater(() -> {
                try {
                    //Comment these lines out before RELEASE.
                    var overlay = new Overlay(this);
                    overlay.show();
                    //Comment these lines out before RELEASE.
                } catch (Exception e) {
                    log.warn("Error adding one of the additional panels", e);
                }
            });
        }
    }

    @Override
    public void onStop(String reason) {
        Utils.removeListeners(this);
        if(getUI().getSessionTime() != null) getUI().getSessionTime().stop();
        if (!Environment.isDevMode()) {
            ClientUI.showAlert("Thanks for using " + getMetadata().getName() + "!");
        }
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
        //todo implement this IMPLEMENT WHAT?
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
        return getDebugVariables().getRenderables();
    }

    @Override
    public Collection<String> texts() {
        return getDebugVariables().getTexts();
    }
}
