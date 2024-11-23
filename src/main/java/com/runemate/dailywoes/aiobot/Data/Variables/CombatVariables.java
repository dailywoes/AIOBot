package com.runemate.dailywoes.aiobot.Data.Variables;

import com.runemate.dailywoes.aiobot.Data.SettingsData.AttackStyles.AttackStyles;
import com.runemate.dailywoes.Bot;
import com.runemate.dailywoes.aiobot.Data.Monster;
import com.runemate.game.api.hybrid.Scene;
import com.runemate.game.api.hybrid.entities.GameObject;
import com.runemate.game.api.hybrid.entities.GroundItem;
import com.runemate.game.api.hybrid.entities.Npc;
import com.runemate.game.api.hybrid.entities.Projectile;
import com.runemate.game.api.hybrid.local.Spell;
import com.runemate.game.api.hybrid.location.Area;
import com.runemate.game.api.hybrid.location.Coordinate;
import com.runemate.game.api.hybrid.region.Players;
import com.runemate.game.api.hybrid.util.collections.Pair;
import com.runemate.game.api.script.framework.listeners.events.ProjectileLaunchEvent;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.log4j.Log4j2;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

@Getter
@Setter
@Log4j2
public class CombatVariables {

    private ArrayList<Integer> attackPriority = new ArrayList<>();
    private ArrayList<Integer> prayerPriority = new ArrayList<>();
    private ArrayList<Coordinate> pathCoords = new ArrayList<>();
    private ArrayList<String> equipment = new ArrayList<>();

    private ArrayList<Coordinate> sceneCoords = new ArrayList<>();
    private int[][] collisionFlags = new int[104][104];
    private Area sceneBoundaries;
    private Coordinate sceneBase;

    private ArrayList<Monster> monsters = new ArrayList<>();
    private ArrayList<Monster> deadMonsters = new ArrayList<>();
    private ArrayList<Monster> stuckMonsters = new ArrayList<>();
    private ArrayList<Coordinate> occupied = new ArrayList<>();
    private ArrayList<Coordinate> meleeOccupied = new ArrayList<>();
    private ArrayList<GameObject> eventObjects = new ArrayList<>();

    private long timer = 0;


    private boolean priorityOverride = false;
    private boolean pendingAttack = false;
    private boolean pendingAction = false;
    private boolean CombatLoop = false;
    private boolean combat = false;

    private boolean combatEventMsgToggle = false;
    private boolean combatEventToggle = false;

    //DEBUG
    private boolean idle = false;

    private boolean bankSupplies = false;
    private boolean offTicking = false;
    private boolean attacked = false;
    private boolean singleStep = false;
    private boolean arrived = false;
    private boolean delayedAOE = false;
    private boolean superior = false;
    private boolean switching = true;
    private boolean waveStart = false;
    private boolean firstFreeze = false;
    private boolean prefight = true;
    private boolean toggle = false;
    private boolean isSwitchingPillars = false;
    private boolean north = false;
    private boolean east = false;
    private boolean south = false;
    private boolean west = false;
    private int waiting;
    private int DICounter;
    private int DISpell;
    private int DIAttack;
    private int DIMovement;
    private int DIEquipment;
    private int DIConsumable;
    private int attackAttempt;
    private boolean ignoreNibblers;

    private boolean consumablesListener = false;

    private int meleeDivineCooldown = 0;
    private int rangeDivineCooldown = 0;
    private int heartCooldown = 0;
    private int curBrewCount = 0;
    private int curRestoreCount = 0;
    private int brewCount = 0;
    private boolean restore = false;

    private AttackStyles style;

    private Monster offTickingMonster;
    private Coordinate offTickingDestination;
    private Coordinate eventDestination;
    private GameObject eventObject;

    private Npc areaAttackMonster;
    private int freezeTargetID;
    private Monster target;

    private boolean combatEvent = false;
    private int combatEventTicks = -1;
    private boolean flinching = false;
    private boolean walkUnder = false;
    private int flinchingTicks = -1;
    private boolean durationEvent = false;
    private int durationTicks = -1;
    private boolean stallingEvent = false;
    private int stallingTicks = -1;

    //Inferno Spawns
    private List<Pair<Integer, Integer>> spawns = new ArrayList<>(List.of(
            new Pair<>(2258, 5353),//1
            new Pair<>(2279, 5353),//2
            new Pair<>(2260, 5347),//3
            new Pair<>(2280, 5346),//4
            new Pair<>(2273, 5341),//5
            new Pair<>(2262, 5335),//6
            new Pair<>(2280, 5333),//7
            new Pair<>(2258, 5330),//8
            new Pair<>(2272, 5330) //9
    ));

    private Pair<Integer, Integer> kelvino = new Pair<>(58, 59);
    private Pair<Integer, Integer> magic = new Pair<>(70, 58);

    private ArrayList<Integer> mage = new ArrayList<>();
    private ArrayList<Integer> range = new ArrayList<>();
    private ArrayList<Integer> melee = new ArrayList<>();
    private ArrayList<Integer> blob = new ArrayList<>();
    private ArrayList<Integer> bat = new ArrayList<>();

    private int waveTicks = 0;

    private int combatEventCase = 0;
    private int bossPhase = 0;
    private int eventCounter = 0;
    private int attackCounter = 0;
    private int eventStep = 0;
    private int areaAttackId = 0;
    private int spotType = 0;

    private ArrayList<Projectile> dangerousProjectiles = new ArrayList<>();
    private int projectileType = 0;

    private Area projectilePrefArea = null;
    private int gameObjectType = 0;
    private int attackAngle = 0;

    private Coordinate pPos;

    private Spell eventSpell;
    private Monster eventTarget;

    private GroundItem loot;
    //todo event object for dusk/dawn

    private Coordinate nNTile;
    private Coordinate n2Tile;
    private Coordinate n3Tile;
    private Coordinate nWTile;
    private Coordinate NWBatTile;
    private Coordinate SEBatTile;
    private Coordinate nibTile;
    private Coordinate e1Tile;
    private Coordinate e2Tile;
    private Coordinate e3Tile;
    private Coordinate w1Tile;
    private Coordinate w2Tile;
    private Coordinate w3Tile;
    private Coordinate n52Tile;
    private Coordinate e62Tile;
    private Coordinate e72Tile;
    private Coordinate e82Tile;
    private Coordinate w62Tile;
    private Coordinate c33Tile;


    int nnCount;
    int n2Count;
    int nwCount;
    int e2Count;
    int w1Count;
    int w2Count;
    int n52Count;
    int e62Count;
    int w62Count;
    int c33Count;
    int posCount;
    int posCountRange;
    int c33CountRange;

    public void setIdle(Boolean idle) {
        if (isIdle() && !idle) {
            log.info("Turning idle off.");
        } else if (!isIdle() && idle) {
            log.info("Turning idle on.");
        }
        this.idle = idle;
    }

    public void resetScene(Bot bot) {
        bot.getCombatVariables().setCollisionFlags(Scene.getCollisionFlags(Players.getLocal().getPosition().getPlane()));
        bot.getCombatVariables().setSceneCoords(new ArrayList<>(Scene.getArea().getCoordinates()));
        bot.getCombatVariables().setSceneBoundaries(Scene.getArea());
        bot.getCombatVariables().setSceneBase(Scene.getBase());
    }
}
