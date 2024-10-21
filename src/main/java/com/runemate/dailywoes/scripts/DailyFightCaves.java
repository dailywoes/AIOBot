package com.runemate.dailywoes.scripts;

import com.runemate.dailywoes.Bot;
import com.runemate.dailywoes.aiobot.Data.*;
import com.runemate.dailywoes.aiobot.Data.Variables.*;
import com.runemate.dailywoes.aiobot.Listeners.*;
import com.runemate.dailywoes.aiobot.Utils.CombatPathing;
import com.runemate.game.api.script.framework.listeners.events.MenuInteractionEvent;
import com.runemate.game.api.script.framework.tree.TreeTask;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.log4j.Log4j2;

@Getter
@Setter
@Log4j2
public class DailyFightCaves extends Bot {
    private NearbyPlayerListener nearbyPlayerListener = new NearbyPlayerListener(this);
    private SlayerListener slayerListener = new SlayerListener(this);
    private CombatListener combatListener = new CombatListener(this);
    private CannonListener cannonListener = new CannonListener(this);
    private ThrallListener thrallListener = new ThrallListener(this);
    private DangerListener dangerListener = new DangerListener(this);
    private StuckListener stuckListener = new StuckListener(this);
    private RunListener runListener = new RunListener(this);

    private GeneralVariables generalVariables = new GeneralVariables();
    private PathingVariables pathingVariables = new PathingVariables();
    private SlayerVariables slayerVariables = new SlayerVariables();
    private CombatVariables combatVariables = new CombatVariables();
    private BankVariables bankVariables = new BankVariables();

    private CombatPathing combatPathing = new CombatPathing(this);
    private final Config config = new Config();

    private String[] params = new String[3];

    @Override
    public void onStart(String... arguments) {
        super.onStart(arguments);

        //Bot task
        //0 is generic (general slayer)
        params[0] = "00901";

        //Bot type
        //0 is all types
        params[1] = "2";

        //Consumables type
        //0 banks when empty
        //1 doesn't bank when empty
        params[2] = "1";

        this.getEventDispatcher().addListener(this);
        this.getEventDispatcher().addListener(getNearbyPlayerListener());
        this.getEventDispatcher().addListener(getDangerListener());
        this.getEventDispatcher().addListener(getSlayerListener());
        this.getEventDispatcher().addListener(getCombatListener());
        this.getEventDispatcher().addListener(getCannonListener());
        this.getEventDispatcher().addListener(getThrallListener());
        this.getEventDispatcher().addListener(getStuckListener());
        this.getEventDispatcher().addListener(getRunListener());
    }

    @Override
    public void removeListeners(){
        this.getEventDispatcher().removeListener(getNearbyPlayerListener());
        this.getEventDispatcher().removeListener(getDangerListener());
        this.getEventDispatcher().removeListener(getSlayerListener());
        this.getEventDispatcher().removeListener(getCombatListener());
        this.getEventDispatcher().removeListener(getCannonListener());
        this.getEventDispatcher().removeListener(getThrallListener());
        this.getEventDispatcher().removeListener(getStuckListener());
        this.getEventDispatcher().removeListener(getRunListener());
    }

    @Override
    public TreeTask createRootTask() {
        return new RootTask<>(this);
    }

    @Override
    public String[] instructionsSettings() {
        if(this.getMetadata().getVariantName().contains("Prayer Helper")){
            return new String[]{
                    """
                This bot version will flick the fight caves perfectly,
                for best results, start it after entering the arena
                but it should be fine anyways.
                
                The minimum stat requirements to use this bot are:
                 -  Prayer level of whatever boost prayers you set
                 -  43 prayer
                 
                \s""",
                    """
                IMPORTANT: Manually casting spells will NOT WORK
                with 1 tick flicking, you MUST set up autocasting.
                
                
                If you want to use a second spell, (like ice barrage
                and also blood barrage), you MUST change your auto-
                cast in between.
                
                \s""",
                    """
                This and all my other bots are in Beta, if you have any errors,
                bugs, or issues, PLEASE send me a msg on Discord PM, @dailywoes, 
                until my discord goes live.
                
                \s""",
            };
        }else{
            return new String[]{
                    """
                The minimum stat requirements to use this bot are:             
                 -  90+ Combats
                 -  96 magic
                 -  43 prayer  
                 
                The other requirements to use this bot are:             
                 -  Slayer Helm or all slayer items in bank
                 -  Potions you've selected in (4) dose
                 -  Fairy Rings + Spirit trees
                \s""",
                    """
                For teleports and traversal:
                 -  Please have runes OR teletabs for Varrock, 
                    Falador, Ardougne, Kourend, and boss teleports 
                    (Like waterbirth)
                    
                If using POH:             
                 -  Please have Teleport to House runes OR teletabs
                    and house portals OR a portal nexus with the 
                    above
                    
                \s""",
                    """
                This and all my other bots are in Beta, if you have any errors, 
                bugs, or issues, PLEASE send me a msg on Discord PM, @dailywoes, 
                until my discord goes live.
                
                If you encounter the "Illegal Item" error, it means you are trying 
                to use an item I don't have in my database, please message me the 
                item so that it can be added!
                
                \s""",
            };
        }
    }

    @Override
    public boolean[] generalSettings() {
        return new boolean[]{
                true,   //bank selection
                true,   //using house
                true,   //bank teleport
                true,   //house teleport

                true,   //melee boost prayer
                true,   //range boost prayer
                true,   //magic boost prayer

                true,   //1t flicking
                false,  //thralls

                false,  //slayer master
                false,  //slayer helmet

                true,   //rune pouch
                false,  //dragon style
                true,    //use teleport tabs

                false    //bank on empty potions
        };
    }

    @Override
    public boolean[] consumableSettings() {
        return new boolean[]{
                false,  //food
                true,   //boss food
                false,  //raid food
                true,   //melee pot
                true,   //range pot
                true,   //magic pot
                true,   //restore pot
                true,   //energy pot
                false,  //antifire pot
                false   //antipoison pot
        };
    }

    @Override
    public boolean[] traversalSettings() {
        return new boolean[] {
                true,   //poh portal nexus
                true,   //poh fairy ring
                false,  //poh spirit tree
                false,  //poh jewellery box
                false,  //eternal slayer ring
                true,   //varrock med
                false,  //desert hard
                true,   //lumby elite
                false,  //karamja elite
                false   //kourend elite
        };
    }

    @Override
    public boolean[] bossSettings(){
        return new boolean[]{
                false,  //kq
                false,  //kbd
                false,  //dag kings
                true,   //vorkath
                false,  //gg
                false,  //kraken
                false,  //cerb
                false,  //thermy
                false   //hydra
        };
    }

    @Override
    public boolean[] equipSettings() {
        return new boolean[] {
                false,  //MELEE
                false,  //RANGE
                false,  //MAGIC
                false,  //KALPHITE
                false,  //KALPHITE QUEEN P1
                false,  //KALPHITE QUEEN P2
                false,  //DRAGON
                false,  //DAGANNOTH SUPREME
                false,  //DAGANNOTH PRIME
                false,  //DAGANNOTH REX
                false,  //DUSK
                false,  //DAWN
                false,  //VORKATH
                false,  //KRAKEN
                false,  //CERBERUS
                false,  //THERMY
                false,  //HYDRA
                true,   //FIGHT CAVES
                false,  //INFERNO
                false,  //NIBBLER FREEZE
                false,  //MELEE FREEZE
                false,  //TEKTON
        };
    }

    @Override
    public boolean isEnableBosses(){
        return false;
    }

    public void resetBankVariables() {
        log.info("Resetting bank variables");
        setBankVariables(new BankVariables());
    }

    public void resetCombatVariables() {
        log.info("Resetting combat variables");
        setCombatVariables(new CombatVariables());
    }

    @Override
    public Config getConfig() {
        return config;
    }

    @Override
    public void onInteraction(MenuInteractionEvent event) {

    }
}