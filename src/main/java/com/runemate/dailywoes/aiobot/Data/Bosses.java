package com.runemate.dailywoes.aiobot.Data;

import com.runemate.dailywoes.Bot;
import com.runemate.dailywoes.aiobot.Data.GameData.GameObjectsData;
import com.runemate.dailywoes.aiobot.Data.GameData.Monster;
import com.runemate.dailywoes.aiobot.Data.SettingsData.AttackStyles.AttackStyles;
import com.runemate.game.api.hybrid.entities.GameObject;
import com.runemate.game.api.hybrid.entities.Npc;
import com.runemate.game.api.hybrid.entities.Player;
import com.runemate.game.api.hybrid.input.direct.DirectInput;
import com.runemate.game.api.hybrid.input.direct.MenuAction;
import com.runemate.game.api.hybrid.local.Varbit;
import com.runemate.game.api.hybrid.local.Varbits;
import com.runemate.game.api.hybrid.local.hud.interfaces.Inventory;
import com.runemate.game.api.hybrid.local.hud.interfaces.SpriteItem;
import com.runemate.game.api.hybrid.location.Area;
import com.runemate.game.api.hybrid.location.Coordinate;
import com.runemate.game.api.hybrid.region.GameObjects;
import com.runemate.game.api.hybrid.region.Npcs;
import com.runemate.game.api.hybrid.region.Players;
import com.runemate.game.api.osrs.local.hud.interfaces.Prayer;
import com.runemate.game.api.script.Execution;
import lombok.extern.log4j.Log4j2;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import static com.runemate.dailywoes.aiobot.BotStates.SlayerStates.SlayerStates.SLAYING_SETUP;
import static com.runemate.dailywoes.aiobot.Utils.CombatUtils.*;
import static com.runemate.dailywoes.aiobot.Utils.PathingUtils.compareXPositions;
import static com.runemate.dailywoes.aiobot.Utils.PathingUtils.compareYPositionsDesc;
import static com.runemate.dailywoes.aiobot.Utils.SlayerUtils.bankTask;
import static com.runemate.dailywoes.aiobot.Utils.Utils.*;

@Log4j2
@SuppressWarnings("DuplicatedCode")
public enum Bosses {
    KREE_ARRA ("Kree'arra", 4556, new int[]{3162, 3165, 3163, 3164}, new int[]{3162, 3165, 3163, 3164}),
    COMMANDER_ZILYANA("Commander Zilyana", 4557, new int[]{}, new int[]{}),
    GENERAL_GRAARDOR("General Graardor", 4558, new int[]{2215, 2217, 2218, 2216}, new int[]{2215, 2217, 2218, 2216}),
    KRIL_TSUTSAROTH("K'ril Tsutsaroth", 4559, new int[]{3129, 3132, 3130, 3131}, new int[]{3129, 3132, 3130, 3131}),
    DAGANNOTH_KINGS("Dagannoth Kings", 4560, new int[]{2266, 2265, 2267}, new int[]{2266, 2265, 2267}),
    GIANT_MOLE("Giant Mole", 4561, new int[]{}, new int[]{}),
    KALPHITE_QUEEN("Kalphite Queen", 4562, new int[]{963, 965}, new int[]{965, 4304, 963, 4303, 959, 962}),
    KING_BLACK_DRAGON("King Black Dragon", 4563, new int[]{239}, new int[]{239}),
    CALLISTO("Callisto", 4564, new int[]{}, new int[]{}),
    VENENATIS("Venenatis", 4565, new int[]{12000, 6610}, new int[]{12000, 6610}),
    SPINDEL("Spindel", 4565, new int[]{12001, 11998}, new int[]{12001, 11998}),
    VET_ION("Vet'ion", 4566, new int[]{6614, 6613, 6612, 6611}, new int[]{6614, 6613, 6612, 6611}),
    CALVARION("Cal'varion", 4566, new int[]{12108, 12107, 11994, 11993}, new int[]{12108, 12107, 11994, 11993}),
    CHAOS_ELEMENTAL("Chaos Elemental", 4567, new int[]{2054}, new int[]{2054}),
    CHAOS_FANATIC("Chaos Fanatic", 4568, new int[]{}, new int[]{}),
    CRAZY_ARCHAEOLOGIST("Crazy archaeologist", 4569, new int[]{}, new int[]{}),
    SCORPIA("Scorpia", 4570, new int[]{}, new int[]{}),
    ZULRAH("Zulrah", 4571, new int[]{}, new int[]{}),
    BARROWS_BROTHERS("Barrows Brothers", 4572, new int[]{}, new int[]{}),
    KRAKEN("Kraken", 4573, new int[]{496, 494}, new int[]{496, 494}),
    THERMONUCLEAR_SMOKE_DEVIL("Thermonuclear smoke devil", 4574, new int[]{499}, new int[]{499}),
    CERBERUS("Cerberus", 4575, new int[]{5862, 5863, 5866}, new int[]{5862, 5863, 5866}),
    ABYSSAL_SIRE("Abyssal Sire", 4576, new int[]{}, new int[]{}),
    GROTESQUE_GUARDIANS("Grotesque Guardians", 4577, new int[]{7889, 7888, 7887, 7886, 7884, 7883, 7882, 7852, 7851}, new int[]{7884, 7883, 7882, 7852, 7851}),
    VORKATH("Vorkath", 4578, new int[]{8061}, new int[]{8061}),
    ALCHEMICAL_HYDRA("Alchemical Hydra", 4579, new int[]{8621, 8622, 8620, 8618, 8619, 8617, 8615, 8616}, new int[]{8621, 8622, 8620, 8618, 8619, 8617, 8615, 8616}),
    SARACHNIS("Sarachnis", 4580, new int[]{8715, 8713, 8714}, new int[]{8715, 8713, 8714}),
    PHANTOM_MUSPAH("Phantom Muspah", 4581, new int[]{}, new int[]{}),
    VARDORVIS("Vardorvis", 4582, new int[]{}, new int[]{}),
    DUKE_SUCELLUS("Duke Sucellus", 4583, new int[]{}, new int[]{}),
    THE_WHISPERER("The Whisperer", 4584, new int[]{}, new int[]{}),
    THE_LEVIATHAN("The Leviathan", 4585, new int[]{}, new int[]{}),
    ////case TZKAL_ZUK              -> new int[]{ jad,  jad,   jad, heal, heal, heal,  heal, mage, mage, rang, rang, blob, Mele, bats, nibb, minb, minb, minb,  zuk};
    //case TZKAL_ZUK                -> new int[]{7700, 7704, 10623, 7701, 7705, 7708, 10624, 7699, 7703, 7698, 7702, 7693, 7697, 7692, 7691, 7694, 7695, 7696, 7706};
    //melee
    TZKAL_ZUK("Tzkal-Zuk", 0, new int[]{7695, 7696, 7694, 7697, 7692, 7699, 7703, 7691, 7708, 7706, 7700, 7704, 10623, 7701, 7705, 10624, 7698, 7702, 7693}, new int[]{7700, 7704, 10623, 7701, 7705, 7708, 10624, 7699, 7703, 7698, 7702, 7697, 7693, 7692, 7694, 7695, 7696, 7691, 7706}),
    //ranged
    //TZKAL_ZUK("Tzkal-Zuk", 0, new int[]{7708, 7706, 7695, 7696, 7694, 7700, 7704, 10623, 7701, 7705, 10624, 7698, 7702, 7692, 7693, 7697, 7699, 7703, 7691}, new int[]{7700, 7704, 10623, 7701, 7705, 7708, 10624, 7699, 7703, 7698, 7702, 7697, 7693, 7692, 7694, 7695, 7696, 7691, 7706}),
    //case TZTOK_JAD                -> new int[]{ jad, mage, mage, mele, mele, rang, rang, rang, rang, blob, blob, blob, blob, blob, bats, bats, bats, bats, heal};
    //case TZTOK_JAD                  -> new int[]{3127, 3125, 3126, 3123, 3124, 2193, 2194, 3121, 3122, 2191, 3120, 2192, 3118, 3119, 2189, 2190, 3116, 3117, 3128};
    TZTOK_JAD("Tztok-Jad", 0, new int[]{3127, 3128, 2189, 2190, 3116, 3117, 2193, 2194, 3121, 3122, 3123, 3124, 2191, 3120, 2192, 3118, 3119, 3125, 3126}, new int[]{3127, 3125, 3126, 3123, 3124, 2193, 2194, 3121, 3122, 2191, 3120, 2192, 3118, 3119, 2189, 2190, 3116, 3117, 3128}),
    JALTOK_JAD("JalTok-Jad", 0, new int[]{7700, 7704, 10623, 7701, 7705, 7708, 10624}, new int[]{7700, 7704, 10623, 7701, 7705, 7708, 10624}),
    SOL_HEREDIT("Sol Heredit", 0, new int[]{}, new int[]{}),
    CHAMBERS_OF_XERIC("Chambers of Xeric", 0, new int[]{}, new int[]{}),
    TEKTON("Tekton", 0, new int[]{7544, 7545, 7543, 7542, 7541, 7540}, new int[]{7544, 7545, 7543, 7542, 7541, 7540}),
    ;

    private final String name;
    private final int taskID;
    private final int[] attackPriority;
    private final int[] prayerPriority;

    Bosses(String name, int taskID, int[] attackPriority, int[] prayerPriority) {
        this.name = name;
        this.taskID = taskID;
        this.attackPriority = attackPriority;
        this.prayerPriority = prayerPriority;
    }

    public static Bosses lookupBoss() {
        Varbit bossType = Varbits.load(4723);
        if (bossType != null) {
            for (Bosses boss : values()) {
                if (boss.getTaskID() == 4555 + bossType.getValue()) {
                    return boss;
                }
            }
        }
        return null;
    }

    public String getName(){
        return name;
    }
    public int getTaskID(){
        return taskID;
    }
    public int[] getAttackPriority(){
        return attackPriority;
    }
    public int[] getPrayerPriority(){
        return prayerPriority;
    }

    public ArrayList<AttackStyles> getAdditionalStyles() {
        return switch (this) {
            case DAGANNOTH_KINGS ->
                    new ArrayList<>(List.of(AttackStyles.DAGANNOTH_SUPREME, AttackStyles.DAGANNOTH_REX));
            case GROTESQUE_GUARDIANS -> new ArrayList<>(List.of(AttackStyles.DUSK));
            case KALPHITE_QUEEN -> new ArrayList<>(List.of(AttackStyles.KALPHITE_QUEEN_P2));
            case TZKAL_ZUK -> new ArrayList<>(List.of(AttackStyles.NIBBLER_FREEZE, AttackStyles.INFERNO_DEFENSIVE));
            default -> null;
        };
    }

    public ArrayList<String> getAdditionalItems() {
        return switch (this) {
            case KALPHITE_QUEEN -> new ArrayList<>(List.of("ANTI_POISON"));
            case KING_BLACK_DRAGON, VORKATH -> new ArrayList<>(List.of("ANTI_POISON", "ANTI_FIRE"));
            case DAGANNOTH_KINGS -> new ArrayList<>(List.of("ANTI_POISON", "RUNE_THROWNAXE", "PET_ROCK"));
            case ALCHEMICAL_HYDRA -> new ArrayList<>(List.of("ANTI_POISON", "BOOTS_OF_STONE"));
            case GROTESQUE_GUARDIANS -> new ArrayList<>(List.of("ROCK_HAMMER"));
            case CHAMBERS_OF_XERIC -> new ArrayList<>(List.of(
                    "TOXIC_BLOWPIPE", "NECKLACE_OF_ANGUISH", "MASORI_BODY_F", "MASORI_CHAPS_F", "BARROWS_GLOVES", "PEGASIAN_BOOTS", "DRAGONFIRE_WARD",
                    "TRIDENT_OF_THE_SWAMP", "OCCULT_NECKLACE", "AHRIMS_ROBETOP", "AHRIMS_ROBESKIRT", "TORMENTED_BRACELET", "ETERNAL_BOOTS", "TOME_OF_FIRE",
                    "DRAGON_HUNTER_CROSSBOW", "DRAGON_WARHAMMER"));
//            case KRAKEN                     -> new ArrayList<>(List.of("ROCK_HAMMER"));
//            case CERBERUS                   -> new ArrayList<>(List.of("ROCK_HAMMER"));
//            case THERMONUCLEAR_SMOKE_DEVIL  -> new ArrayList<>(List.of("ROCK_HAMMER"));
            default -> null;
        };
    }

    //NA for private, kbd, gg, kraken, hydra
    //applicable for kq, cerb, thermy
    public String startingAction(Bot bot) {
        return switch (this) {
            case KALPHITE_QUEEN -> "3476, 9498, 0";
            case KING_BLACK_DRAGON -> checkKingBlackDragonCase(bot);
            //TODO DAG KINGS
            case VORKATH -> checkVorkathCase(bot);
            case GROTESQUE_GUARDIANS -> checkGrotesqueGuardiansCase(bot);
            case KRAKEN -> checkKrakenCase(bot);
            case CERBERUS -> checkCerberusCase(bot);
            case THERMONUCLEAR_SMOKE_DEVIL -> "2364, 9454, 0";
            case ALCHEMICAL_HYDRA -> checkHydraCase(bot);
            //TODO SARACHNIS
            case CHAMBERS_OF_XERIC -> checkChambersCase(bot);
            case TEKTON -> checkTektonCase(bot);
            case TZTOK_JAD -> checkTzTokJadCase(bot);
            case JALTOK_JAD -> checkJadChallengesCase(bot);
            case TZKAL_ZUK -> checkTzKalZukCase(bot);
            case SOL_HEREDIT -> checkSolHereditCase(bot);
            default -> null;
        };
    }

    public void sendStartingActionOn(MenuAction menuAction, String action, String object) {
        log.info("Using " + action + " on " + object);
        DirectInput.send(menuAction);
        delay(250, 500);
        delayWhileMoving(250, 500);
        delayWhileNotIdle(250, 500);
        delay(600, 800);
    }

    public String checkKingBlackDragonCase(Bot bot) {
        Player player = Players.getLocal();
        List<Monster> monsters = new ArrayList<>(bot.getCombatVariables().getMonsters().stream().filter((m) -> m != null && m.getMonster() != null && !m.getIgnore() && m.isAlive()).toList());
        if (monsters.isEmpty()) {
            GameObject o = GameObjects.newQuery().names(GameObjectsData.getGameObject("EXIT_KBD").getFullName()).results().first();
            if (player != null && o != null && o.getPosition() != null) {
                return (bot.getCombatVariables().getPPos().getX()) + ", " + (o.getPosition().getY() + 15) + ", " + bot.getCombatVariables().getPPos().getPlane();
            } else {
                return null;
            }
        }
        return null;
    }

    public String checkVorkathCase(Bot bot) {
        GameObject o = GameObjects.newQuery().names(GameObjectsData.getGameObject("EXIT_VORKATH").getFullName()).actions("Escape").results().nearest();
        Npc n = Npcs.newQuery().names("Vorkath").actions("Poke").results().first();
        if (o != null && o.getPosition() != null) {
            if(bot.getConfig().DRAGON_STYLE.equals("MELEE")){
                return (o.getPosition().getX()) + ", " + (o.getPosition().getY() + 8) + ", " + o.getPosition().getPlane();
            }else{
                return (o.getPosition().getX()) + ", " + (o.getPosition().getY() + 4) + ", " + o.getPosition().getPlane();
            }

        } else if (n != null && n.getPosition() != null) {
            sendStartingActionOn(MenuAction.forNpc(n, "Poke"), "Poke", "Vorkath");
        }
        return null;
    }

    public String checkGrotesqueGuardiansCase(Bot bot) {
        bot.getCombatVariables().resetScene(bot);
        GameObject o = GameObjects.newQuery().names(GameObjectsData.getGameObject("THE_CLOISTER_BELL").getFullName()).results().nearest();
        Npc n = Npcs.newQuery().names("Dusk").results().first();
        areWeUsingEventEquipment(bot, AttackStyles.DAWN, false);
        if (o != null && o.getPosition() != null) {
            if (n != null && n.getPosition() != null) {
                return (o.getPosition().getX() + 2) + ", " + (o.getPosition().getY() - 7) + ", " + o.getPosition().getPlane();
            } else {
                return "THE_CLOISTER_BELL";
            }
        }
        return null;
    }

    public String checkKrakenCase(Bot bot) {
        GameObject o = GameObjects.newQuery().names("Crevice").results().nearest();
        if (o != null) {
            Npc n = Npcs.newQuery().names("Whirlpool").results().nearestTo(o.getPosition());

            if (n != null) {
                SpriteItem explosive = Inventory.getItems("Fishing explosive").first();
                if (explosive != null) {
                    DirectInput.sendItemUseOn(explosive, n);
                    Execution.delayWhile(() -> !Npcs.newQuery().names("Whirlpool").results().isEmpty());
                    DirectInput.sendMovement(bot.getCombatVariables().getPPos());
                    //TODO delay while not in combat?
                    delay(200, 250);
                } else {
                    bankTask(bot);
                }
            }
        }
        return "";
    }

    public String checkCerberusCase(Bot bot) {
        Player player = Players.getLocal();
        List<Monster> monsters = new ArrayList<>(bot.getCombatVariables().getMonsters().stream().filter((m) -> m != null && m.getMonster() != null && !m.getIgnore() && m.isAlive()).toList());
        if (!monsters.isEmpty()) {
            Coordinate mPos = monsters.get(0).getCurrentPos();
            if (player != null && mPos != null) {
                if (mPos.isReachable()) {
                    GameObject o = GameObjects.newQuery().names(GameObjectsData.getGameObject("SOUL_DEVOURER").getFullName()).results().first();
                    if (o != null && o.getPosition() != null) {
                        return (player.getServerPosition().getX()) + ", " + (o.getPosition().getY() - 5) + ", " + o.getPosition().getPlane();
                    } else {
                        return null;
                    }
                } else {
                    GameObject o = GameObjects.newQuery().names(GameObjectsData.getGameObject("EXIT_CERBERUS").getFullName()).results().first();
                    if (o != null && o.getPosition() != null) {
                        if (player.getPosition() != null && player.getPosition().getY() < o.getPosition().getY()) {
                            return "EXIT_CERBERUS";
                        } else {
                            GameObject o2 = GameObjects.newQuery().names(GameObjectsData.getGameObject("SOUL_DEVOURER").getFullName()).results().first();
                            if (o2 != null && o2.getPosition() != null) {
                                return (player.getServerPosition().getX()) + ", " + (o2.getPosition().getY() - 5) + ", " + o2.getPosition().getPlane();
                            } else {
                                return null;
                            }
                        }
                    } else {
                        return null;
                    }
                }
            }
        } else {
            GameObject o = GameObjects.newQuery().names(GameObjectsData.getGameObject("PORTCULLIS_CERBERUS").getFullName()).results().first();
            if (player != null && o != null && o.getPosition() != null) {
                return (player.getServerPosition().getX()) + ", " + (o.getPosition().getY() + 24) + ", " + o.getPosition().getPlane();
            } else {
                return null;
            }
        }
        return null;
    }

    public String checkHydraCase(Bot bot) {
        Player player = Players.getLocal();
        List<Monster> monsters = new ArrayList<>(bot.getCombatVariables().getMonsters().stream().filter((m) -> m != null && m.getMonster() != null && !m.getIgnore() && m.isAlive()).toList());
        if (!monsters.isEmpty()) {
            Coordinate mPos = monsters.get(0).getCurrentPos();
            if (player != null && mPos != null) {
                if (mPos.isReachable()) {
                    GameObject o = GameObjects.newQuery().names(GameObjectsData.getGameObject("CHEMICAL_VENT_RED").getFullName()).results().first();
                    if (o != null && o.getPosition() != null) {
                        return (o.getPosition().getX() + 6) + ", " + (o.getPosition().getY()) + ", " + o.getPosition().getPlane();
                    } else {
                        return null;
                    }
                } else {
                    return "DOOR_ALCHEMICAL_HYDRA";
                }
            }
        } else {
            GameObject object = GameObjects.newQuery().names("Alchemical door").results().first();
            if (player != null && player.getPosition() != null && object != null && object.getPosition() != null) {
                if (player.getPosition().getX() >= object.getPosition().getX()) {
                    GameObject o = GameObjects.newQuery().names(GameObjectsData.getGameObject("CHEMICAL_VENT_RED").getFullName()).results().first();
                    if (o != null && o.getPosition() != null) {
                        return (o.getPosition().getX() + 6) + ", " + (o.getPosition().getY()) + ", " + o.getPosition().getPlane();
                    } else {
                        return null;
                    }
                } else {
                    return "DOOR_ALCHEMICAL_HYDRA";
                }
            }
        }
        return null;
    }

    public String checkChambersCase(Bot bot) {
        Player player = Players.getLocal();
        GameObject exit_stairs = GameObjects.newQuery().names(GameObjectsData.getGameObject("EXIT_COX").getFullName()).results().first();
        GameObject tekton_passage = GameObjects.newQuery().names(GameObjectsData.getGameObject("COX_TEKTON_PASSAGE").getFullName()).within(player.getArea().grow(15, 15)).results().first();
        if (player.getPosition() != null && exit_stairs != null && exit_stairs.getPosition() != null) {
            if (tekton_passage != null) {
                if (player.getPosition().getX() > tekton_passage.getPosition().getX()) {
                    return "COX_TEKTON_PASSAGE";
                } else {
                    delay(750, 1000);
                    bot.getSlayerVariables().setRaidStep(1);
                    bot.getSlayerVariables().setState(SLAYING_SETUP);
                }
            } else {
                return (exit_stairs.getPosition().getX() - 8) + ", " + (exit_stairs.getPosition().getY() + 15) + ", " + exit_stairs.getPosition().getPlane();
            }
        }
        return null;
    }

    public String checkTektonCase(Bot bot) {
        log.info("TEKTON CASE");
        Player player = Players.getLocal();
        GameObject object = GameObjects.newQuery().names(GameObjectsData.getGameObject("COX_TEKTON_PASSAGE").getFullName()).within(player.getArea().grow(15, 15)).results().first();
        GameObject fire = GameObjects.newQuery().names(GameObjectsData.getGameObject("COX_TEKTON_FIRE").getFullName()).within(player.getArea().grow(15, 15)).actions("Cross").results().first();
        if (player.getPosition() != null && object != null && object.getPosition() != null) {
            if (fire != null && player.getPosition().getX() >= fire.getPosition().getX()) {
                if (player.getPosition().getX() > object.getPosition().getX()) {
                    return "COX_TEKTON_PASSAGE";
                } else {
                    return "COX_TEKTON_FIRE";
                }
            } else if (fire != null && player.getPosition().getX() < fire.getPosition().getX()) {
                return (object.getPosition().getX() - 18) + ", " + (object.getPosition().getY() + 2) + ", " + object.getPosition().getPlane();
            } else {
                if (player.getPosition().getX() > object.getPosition().getX()) {
                    return "COX_TEKTON_PASSAGE";
                } else {
                    return (object.getPosition().getX() - 18) + ", " + (object.getPosition().getY() + 2) + ", " + object.getPosition().getPlane();
                }
            }
        }
        return null;
    }

    public String checkTzTokJadCase(Bot bot) {
        log.info("FIGHT CAVES CASE");
        Player player = Players.getLocal();
        bot.getCombatVariables().setWaiting(0);
        bot.getCombatVariables().setEventStep(0);
        bot.getCombatVariables().setToggle(false);

//        Coordinate sceneBase = bot.getCombatVariables().getSceneBase();
//        bot.getCombatVariables().setSceneBoundaries(new Area.Rectangular(
//                new Coordinate(sceneBase.getX()+41, sceneBase.getY()+33, sceneBase.getPlane()),
//                new Coordinate(sceneBase.getX()+41+28, sceneBase.getY()+33+28, sceneBase.getPlane())
//        ));
//
//        GameObject object = GameObjects.newQuery().names(INFERNO_PILLAR.getFullName()).within(player.getArea().grow(25, 25))
//                .results().stream().min(compareYPositionsDesc.thenComparing(compareXPositions)).get();
//
//        if (player.getPosition() != null && object != null && object.getPosition() != null) {
//            return (object.getPosition().getX()) + ", " + (object.getPosition().getY() + 4) + ", " + object.getPosition().getPlane();
//        }

        return null;
    }

    public String checkTzKalZukCase(Bot bot) {
        log.info("INFERNO CASE");

        bot.getCombatVariables().setWaveTicks(0);
//        bot.getCombatVariables().setBat(new ArrayList<>());
//        bot.getCombatVariables().setBlob(new ArrayList<>());
//        bot.getCombatVariables().setMelee(new ArrayList<>());
//        bot.getCombatVariables().setRange(new ArrayList<>());
//        bot.getCombatVariables().setMage(new ArrayList<>());

        Player player = Players.getLocal();
        bot.getCombatVariables().setWaiting(0);
        bot.getCombatVariables().setEventStep(0);
        bot.getCombatVariables().setWest(false);
        bot.getCombatVariables().setSouth(false);
        bot.getCombatVariables().setToggle(false);
        bot.getCombatVariables().setOffTicking(false);
        bot.getCombatVariables().setFreezeTargetID(7691);
        bot.getCombatVariables().setSwitchingPillars(false);
        Coordinate sceneBase = bot.getCombatVariables().getSceneBase();
        bot.getCombatVariables().setSceneBoundaries(new Area.Rectangular(
                new Coordinate(sceneBase.getX()+41, sceneBase.getY()+33, sceneBase.getPlane()),
                new Coordinate(sceneBase.getX()+41+28, sceneBase.getY()+33+28, sceneBase.getPlane())
        ));
        //Melee

        //Range
        GameObject object = GameObjects.newQuery().names(GameObjectsData.getGameObject("INFERNO_PILLAR").getFullName()).within(player.getArea().grow(25, 25))
                .results().stream().min(compareYPositionsDesc.thenComparing(compareXPositions)).get();
        if (player.getPosition() != null && object != null && object.getPosition() != null) {
            Coordinate dest;
            if(!bot.getCombatVariables().isWaveStart()){
                log.info("about to start wave: " + (bot.getCombatVariables().getEventCounter() + 1));
                //if(hard_nibblers.contains(bot.getCombatVariables().getEventCounter() + 1)){
                    dest = new Coordinate(object.getPosition().getX(), object.getPosition().getY() + 4, object.getPosition().getPlane());
                    if(Objects.equals(player.getServerPosition(), dest)){
                        areWeUsingEventEquipment(bot, AttackStyles.NIBBLER_FREEZE, false);
                        //areWeUsingEventEquipment(bot, AttackStyles.INFERNO_HYBRID, false);
                    }else{
                        areWeUsingEventEquipment(bot, AttackStyles.NIBBLER_FREEZE, true);
                        //areWeUsingEventEquipment(bot, AttackStyles.INFERNO_HYBRID, true);
                        return (dest.getX()) + ", " + (dest.getY()) + ", " + dest.getPlane();
                    }
//                }else{
//                    dest = new Coordinate(object.getPosition().getX() - 1, object.getPosition().getY() + 2, object.getPosition().getPlane());
//                    if(Objects.equals(player.getServerPosition(), dest)){
//                        areWeUsingEventEquipment(bot, AttackStyles.NIBBLER_FREEZE, false);
//                    }else{
//                        areWeUsingEventEquipment(bot, AttackStyles.NIBBLER_FREEZE, true);
//                        return (dest.getX()) + ", " + (dest.getY()) + ", " + dest.getPlane();
//                    }
//                }
            }
        }
        return null;
    }

    public String checkJadChallengesCase(Bot bot) {
        log.info("JAD CHALLENGES CASE");
        bot.getCombatVariables().setWaiting(0);
        bot.getCombatVariables().resetScene(bot);
        bot.getCombatVariables().setEventStep(0);
        bot.getCombatVariables().setToggle(false);
        Coordinate sceneBase = bot.getCombatVariables().getSceneBase();
        bot.getCombatVariables().setSceneBoundaries(new Area.Rectangular(
                new Coordinate(sceneBase.getX()+41, sceneBase.getY()+33, sceneBase.getPlane()),
                new Coordinate(sceneBase.getX()+41+28, sceneBase.getY()+33+28, sceneBase.getPlane())
        ));
        return null;
    }

    public String checkSolHereditCase(Bot bot) {
        log.info("COLOSSEUM CASE");
        Player player = Players.getLocal();

        int wave = bot.getCombatVariables().getEventCounter() + 1;
        if (wave <= 33) {
            bot.getCombatListener().setPrayers(new ArrayList<>(List.of(Prayer.PROTECT_FROM_MISSILES)));
        } else if (wave >= 35 && wave <= 66) {
            bot.getCombatListener().setPrayers(new ArrayList<>(List.of(Prayer.PROTECT_FROM_MAGIC)));
        }

        bot.getCombatVariables().setToggle(false);
        bot.getCombatVariables().resetScene(bot);
        bot.getCombatVariables().setEventStep(0);
        bot.getCombatVariables().setFreezeTargetID(7691);

        areWeUsingEventEquipment(bot, AttackStyles.NIBBLER_FREEZE, false);

        Coordinate sceneBase = bot.getCombatVariables().getSceneBase();
        bot.getCombatVariables().setSceneBoundaries(new Area.Rectangular(
                new Coordinate(sceneBase.getX()+41, sceneBase.getY()+33, sceneBase.getPlane()),
                new Coordinate(sceneBase.getX()+41+28, sceneBase.getY()+33+28, sceneBase.getPlane())
        ));

        GameObject object = GameObjects.newQuery().names(GameObjectsData.getGameObject("INFERNO_PILLAR").getFullName()).within(player.getArea().grow(25, 25))
                .results().stream().min(compareYPositionsDesc.thenComparing(compareXPositions)).get();

        if (player.getPosition() != null && object != null && object.getPosition() != null) {
            return (object.getPosition().getX()) + ", " + (object.getPosition().getY() + 4) + ", " + object.getPosition().getPlane();
        }

        return null;
    }
}
