package com.runemate.dailywoes.aiobot.Data.GameData;

import com.fasterxml.jackson.core.type.TypeReference;
import com.runemate.dailywoes.Bot;
import com.runemate.dailywoes.aiobot.Data.Monster;
import com.runemate.dailywoes.aiobot.Data.SettingsData.AttackStyles.AttackStyles;
import com.runemate.dailywoes.aiobot.Utils.CombatUtils;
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
import lombok.Getter;
import lombok.Setter;
import lombok.extern.log4j.Log4j2;

import java.util.*;

import static com.runemate.dailywoes.aiobot.BotStates.SlayerStates.SlayerStates.SLAYING_SETUP;
import static com.runemate.dailywoes.aiobot.Utils.CombatUtils.areWeNotUsingEventEquipment;
import static com.runemate.dailywoes.aiobot.Utils.PathingUtils.compareXPositions;
import static com.runemate.dailywoes.aiobot.Utils.PathingUtils.compareYPositionsDesc;
import static com.runemate.dailywoes.aiobot.Utils.SlayerUtils.bankTask;
import static com.runemate.dailywoes.aiobot.Utils.SlayerUtils.getAndMapContentsFromJson;
import static com.runemate.dailywoes.aiobot.Utils.Utils.*;
import static com.runemate.dailywoes.aiobot.Utils.Utils.delay;

@Log4j2
public class BossesData {

    public static Map<String, BossesData.Boss> bossesMap;

    public static void loadBosses() {
        bossesMap = new HashMap<>();
        TypeReference<HashMap<String, BossesData.Boss>> typeRef = new TypeReference<>() {};
        bossesMap = getAndMapContentsFromJson("Bosses.json", typeRef);
        for (Map.Entry<String, BossesData.Boss> entry : bossesMap.entrySet()) {
            entry.getValue().setKey(entry.getKey());
        }
    }

    public static BossesData.Boss getBoss(Bot bot) {
        Varbit bossType = Varbits.load(4723);
        if (bossesMap == null) loadBosses();
        if (bossType != null) {
            for (BossesData.Boss boss : bossesMap.values()) {
                if (boss.taskId == 4555 + bossType.getValue()) {
                    bot.getSlayerVariables().setBossTask(true);
                    bot.getSlayerVariables().setBoss(boss);
                }
            }
        }
        return null;
    }

    public static void isReplacedBoss(Bot bot) {
        if (bossesMap == null) loadBosses();
        for (BossesData.Boss boss : bossesMap.values()) {
            if (Objects.equals(boss.getKey(), bot.getSlayerVariables().getTask().getMonster())) {
                bot.getSlayerVariables().setBossTask(true);
                bot.getSlayerVariables().setBoss(boss);
            }
        }
    }

    @Getter
    @Setter
    public static class Boss {
        private String key;
        private String name;

        private int taskId;
        private int[] attackPriority;
        private int[] prayerPriority;

        public ArrayList<AttackStyles> getAdditionalStyles() {
            return switch (this.getKey()) {
                case "DAGANNOTH_KINGS" ->
                        new ArrayList<>(List.of(AttackStyles.DAGANNOTH_SUPREME, AttackStyles.DAGANNOTH_REX));
                case "GROTESQUE_GUARDIANS" -> new ArrayList<>(List.of(AttackStyles.DUSK));
                case "KALPHITE_QUEEN" -> new ArrayList<>(List.of(AttackStyles.KALPHITE_QUEEN_P2));
                case "TZKAL_ZUK" -> new ArrayList<>(List.of(AttackStyles.NIBBLER_FREEZE, AttackStyles.INFERNO_DEFENSIVE));
                default -> null;
            };
        }

        public ArrayList<String> getAdditionalItems() {
            return switch (this.getKey()) {
                case "KALPHITE_QUEEN" -> new ArrayList<>(List.of("ANTI_POISON"));
                case "KING_BLACK_DRAGON", "VORKATH" -> new ArrayList<>(List.of("ANTI_POISON", "ANTI_FIRE"));
                case "DAGANNOTH_KINGS" -> new ArrayList<>(List.of("ANTI_POISON", "RUNE_THROWNAXE", "PET_ROCK"));
                case "ALCHEMICAL_HYDRA" -> new ArrayList<>(List.of("ANTI_POISON", "BOOTS_OF_STONE"));
                case "GROTESQUE_GUARDIANS" -> new ArrayList<>(List.of("ROCK_HAMMER"));
                case "CHAMBERS_OF_XERIC" -> new ArrayList<>(List.of(
                        "TOXIC_BLOWPIPE", "NECKLACE_OF_ANGUISH", "MASORI_BODY_F", "MASORI_CHAPS_F", "BARROWS_GLOVES", "PEGASIAN_BOOTS", "DRAGONFIRE_WARD",
                        "TRIDENT_OF_THE_SWAMP", "OCCULT_NECKLACE", "AHRIMS_ROBETOP", "AHRIMS_ROBESKIRT", "TORMENTED_BRACELET", "ETERNAL_BOOTS", "TOME_OF_FIRE",
                        "DRAGON_HUNTER_CROSSBOW", "DRAGON_WARHAMMER"));
//            case KRAKEN                     -> new ArrayList<>(List.of("ROCK_HAMMER"));
//            case CERBERUS                   -> new ArrayList<>(List.of("ROCK_HAMMER"));
//            case THERMONUCLEAR_SMOKE_DEVIL  -> new ArrayList<>(List.of("ROCK_HAMMER"));
                default -> null;
            };
        }

        public String startingAction(Bot bot) {
            return switch (this.getKey()) {
                case "KALPHITE_QUEEN" -> "3476, 9498, 0";
                case "KING_BLACK_DRAGON" -> checkKingBlackDragonCase(bot);
                //TODO DAG KINGS
                case "VORKATH" -> checkVorkathCase(bot);
                case "GROTESQUE_GUARDIANS" -> checkGrotesqueGuardiansCase(bot);
                case "KRAKEN" -> checkKrakenCase(bot);
                case "CERBERUS" -> checkCerberusCase(bot);
                case "THERMONUCLEAR_SMOKE_DEVIL" -> "2364, 9454, 0";
                case "ALCHEMICAL_HYDRA" -> checkHydraCase(bot);
                //TODO SARACHNIS
                case "CHAMBERS_OF_XERIC" -> checkChambersCase(bot);
                case "TEKTON" -> checkTektonCase(bot);
                case "TZTOK_JAD" -> checkTzTokJadCase(bot);
                case "JALTOK_JAD" -> checkJadChallengesCase(bot);
                case "TZKAL_ZUK" -> checkTzKalZukCase(bot);
                case "SOL_HEREDIT" -> checkSolHereditCase(bot);
                default -> null;
            };
        }
    }

    public static void sendStartingActionOn(MenuAction menuAction, String action, String object) {
        log.info("Using " + action + " on " + object);
        DirectInput.send(menuAction);
        delay(250, 500);
        delayWhileMoving(250, 500);
        delayWhileNotIdle(250, 500);
        delay(600, 800);
    }

    public static String checkKingBlackDragonCase(Bot bot) {
        Player player = Players.getLocal();
        List<Monster> monsters = CombatUtils.getAvailableMonsters(bot);
        if (monsters.isEmpty()) {
            GameObject o = GameObjects.newQuery().names(GameObjectsData.getGameObject("EXIT_KBD").getName()).results().first();
            if (player != null && o != null && o.getPosition() != null) {
                return (bot.getCombatVariables().getPPos().getX()) + ", " + (o.getPosition().getY() + 15) + ", " + bot.getCombatVariables().getPPos().getPlane();
            } else {
                return null;
            }
        }
        return null;
    }

    public static String checkVorkathCase(Bot bot) {
        GameObject o = GameObjects.newQuery().names(GameObjectsData.getGameObject("EXIT_VORKATH").getName()).actions("Escape").results().nearest();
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

    public static String checkGrotesqueGuardiansCase(Bot bot) {
        bot.getCombatVariables().resetScene(bot);
        GameObject o = GameObjects.newQuery().names(GameObjectsData.getGameObject("THE_CLOISTER_BELL").getName()).results().nearest();
        Npc n = Npcs.newQuery().names("Dusk").results().first();
        areWeNotUsingEventEquipment(bot, AttackStyles.DAWN, false);
        if (o != null && o.getPosition() != null) {
            if (n != null && n.getPosition() != null) {
                return (o.getPosition().getX() + 2) + ", " + (o.getPosition().getY() - 7) + ", " + o.getPosition().getPlane();
            } else {
                return "THE_CLOISTER_BELL";
            }
        }
        return null;
    }

    public static String checkKrakenCase(Bot bot) {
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

    public static String checkCerberusCase(Bot bot) {
        Player player = Players.getLocal();
        List<Monster> monsters = CombatUtils.getAvailableMonsters(bot);
        if (!monsters.isEmpty()) {
            Coordinate mPos = monsters.get(0).getCurrentPos();
            if (player != null && mPos != null) {
                if (mPos.isReachable()) {
                    GameObject o = GameObjects.newQuery().names(GameObjectsData.getGameObject("SOUL_DEVOURER").getName()).results().first();
                    if (o != null && o.getPosition() != null) {
                        return (player.getServerPosition().getX()) + ", " + (o.getPosition().getY() - 5) + ", " + o.getPosition().getPlane();
                    } else {
                        return null;
                    }
                } else {
                    GameObject o = GameObjects.newQuery().names(GameObjectsData.getGameObject("EXIT_CERBERUS").getName()).results().first();
                    if (o != null && o.getPosition() != null) {
                        if (player.getPosition() != null && player.getPosition().getY() < o.getPosition().getY()) {
                            return "EXIT_CERBERUS";
                        } else {
                            GameObject o2 = GameObjects.newQuery().names(GameObjectsData.getGameObject("SOUL_DEVOURER").getName()).results().first();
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
            GameObject o = GameObjects.newQuery().names(GameObjectsData.getGameObject("PORTCULLIS_CERBERUS").getName()).results().first();
            if (player != null && o != null && o.getPosition() != null) {
                return (player.getServerPosition().getX()) + ", " + (o.getPosition().getY() + 24) + ", " + o.getPosition().getPlane();
            } else {
                return null;
            }
        }
        return null;
    }

    public static String checkHydraCase(Bot bot) {
        Player player = Players.getLocal();
        List<Monster> monsters = CombatUtils.getAvailableMonsters(bot);
        if (!monsters.isEmpty()) {
            Coordinate mPos = monsters.get(0).getCurrentPos();
            if (player != null && mPos != null) {
                if (mPos.isReachable()) {
                    GameObject o = GameObjects.newQuery().names(GameObjectsData.getGameObject("CHEMICAL_VENT_RED").getName()).results().first();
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
                    GameObject o = GameObjects.newQuery().names(GameObjectsData.getGameObject("CHEMICAL_VENT_RED").getName()).results().first();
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

    public static String checkChambersCase(Bot bot) {
        Player player = Players.getLocal();
        GameObject exit_stairs = GameObjects.newQuery().names(GameObjectsData.getGameObject("EXIT_COX").getName()).results().first();
        GameObject tekton_passage = GameObjects.newQuery().names(GameObjectsData.getGameObject("COX_TEKTON_PASSAGE").getName()).within(player.getArea().grow(15, 15)).results().first();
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

    public static String checkTektonCase(Bot bot) {
        log.info("TEKTON CASE");
        Player player = Players.getLocal();
        GameObject object = GameObjects.newQuery().names(GameObjectsData.getGameObject("COX_TEKTON_PASSAGE").getName()).within(player.getArea().grow(15, 15)).results().first();
        GameObject fire = GameObjects.newQuery().names(GameObjectsData.getGameObject("COX_TEKTON_FIRE").getName()).within(player.getArea().grow(15, 15)).actions("Cross").results().first();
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

    public static String checkTzTokJadCase(Bot bot) {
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

    public static String checkTzKalZukCase(Bot bot) {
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
        GameObject object = GameObjects.newQuery().names(GameObjectsData.getGameObject("INFERNO_PILLAR").getName()).within(player.getArea().grow(25, 25))
                .results().stream().min(compareYPositionsDesc.thenComparing(compareXPositions)).get();
        if (player.getPosition() != null && object != null && object.getPosition() != null) {
            Coordinate dest;
            if(!bot.getCombatVariables().isWaveStart()){
                log.info("about to start wave: " + (bot.getCombatVariables().getEventCounter() + 1));
                //if(hard_nibblers.contains(bot.getCombatVariables().getEventCounter() + 1)){
                dest = new Coordinate(object.getPosition().getX(), object.getPosition().getY() + 4, object.getPosition().getPlane());
                if(Objects.equals(player.getServerPosition(), dest)){
                    areWeNotUsingEventEquipment(bot, AttackStyles.NIBBLER_FREEZE, false);
                    //areWeUsingEventEquipment(bot, AttackStyles.INFERNO_HYBRID, false);
                }else{
                    areWeNotUsingEventEquipment(bot, AttackStyles.NIBBLER_FREEZE, true);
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

    public static String checkJadChallengesCase(Bot bot) {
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

    public static String checkSolHereditCase(Bot bot) {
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

        areWeNotUsingEventEquipment(bot, AttackStyles.NIBBLER_FREEZE, false);

        Coordinate sceneBase = bot.getCombatVariables().getSceneBase();
        bot.getCombatVariables().setSceneBoundaries(new Area.Rectangular(
                new Coordinate(sceneBase.getX()+41, sceneBase.getY()+33, sceneBase.getPlane()),
                new Coordinate(sceneBase.getX()+41+28, sceneBase.getY()+33+28, sceneBase.getPlane())
        ));

        GameObject object = GameObjects.newQuery().names(GameObjectsData.getGameObject("INFERNO_PILLAR").getName()).within(player.getArea().grow(25, 25))
                .results().stream().min(compareYPositionsDesc.thenComparing(compareXPositions)).get();

        if (player.getPosition() != null && object != null && object.getPosition() != null) {
            return (object.getPosition().getX()) + ", " + (object.getPosition().getY() + 4) + ", " + object.getPosition().getPlane();
        }

        return null;
    }
}
