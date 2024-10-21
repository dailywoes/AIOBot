package com.runemate.dailywoes.aiobot.Listeners;

import com.runemate.dailywoes.aiobot.Data.*;
import com.runemate.dailywoes.Bot;
import com.runemate.dailywoes.aiobot.Utils.*;
import com.runemate.game.api.client.ClientUI;
import com.runemate.game.api.hybrid.Environment;
import com.runemate.game.api.hybrid.entities.*;
import com.runemate.game.api.hybrid.input.direct.DirectInput;
import com.runemate.game.api.hybrid.input.direct.MenuAction;
import com.runemate.game.api.hybrid.local.Skill;
import com.runemate.game.api.hybrid.local.Spell;
import com.runemate.game.api.hybrid.local.Varps;
import com.runemate.game.api.hybrid.local.hud.interfaces.*;
import com.runemate.game.api.hybrid.location.Area;
import com.runemate.game.api.hybrid.location.Coordinate;
import com.runemate.game.api.hybrid.location.navigation.Traversal;
import com.runemate.game.api.hybrid.region.GameObjects;
import com.runemate.game.api.hybrid.region.Npcs;
import com.runemate.game.api.hybrid.region.Players;
import com.runemate.game.api.hybrid.region.SpotAnimations;
import com.runemate.game.api.hybrid.util.calculations.Distance;
import com.runemate.game.api.hybrid.util.collections.Pair;
import com.runemate.game.api.osrs.local.SpecialAttack;
import com.runemate.game.api.osrs.local.hud.interfaces.Magic;
import com.runemate.game.api.osrs.local.hud.interfaces.Prayer;
import com.runemate.game.api.script.Execution;
import com.runemate.game.api.script.framework.AbstractBot;
import com.runemate.game.api.script.framework.listeners.*;
import com.runemate.game.api.script.framework.listeners.events.*;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.log4j.Log4j2;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.BooleanSupplier;
import java.util.stream.Stream;

import static com.runemate.dailywoes.aiobot.Utils.CombatUtils.*;
import static com.runemate.dailywoes.aiobot.Utils.PathingUtils.*;
import static com.runemate.dailywoes.aiobot.Utils.SlayerUtils.bankTask;
import static com.runemate.dailywoes.aiobot.Utils.Utils.*;

@Getter
@Setter
@Log4j2
public class CombatListener implements EngineListener, PlayerListener, NpcListener, GameObjectListener, ChatboxListener, SpotAnimationListener, ProjectileListener, SkillListener {
    private final Bot bot;
    private boolean isActive = false;

    public CombatListener(Bot bot) {
        this.bot = bot;
    }

    private boolean debug = false;

    private Npc target;
    private Npc prayerTarget;
    private Npc backupPrayerTarget;
    private int localTileWidth = 25;
    private int lastBossHpPercent = 100;

    public void addOrRemoveCollisionFlags(Coordinate c, int type, boolean add) {
        int[][] collisionFlags = bot.getCombatVariables().getCollisionFlags();
        if (add) {
            if (((collisionFlags[c.getSceneOffset().getX()][c.getSceneOffset().getY()] >> type) & 1) == 0) {
                collisionFlags[c.getSceneOffset().getX()][c.getSceneOffset().getY()] += 1 << type;
            }
        } else {
            if (((collisionFlags[c.getSceneOffset().getX()][c.getSceneOffset().getY()] >> type) & 1) == 1) {
                collisionFlags[c.getSceneOffset().getX()][c.getSceneOffset().getY()] -= 1 << type;
            }
        }
        bot.getCombatVariables().setCollisionFlags(collisionFlags);
    }

    public void onProjectileLaunched(ProjectileLaunchEvent event) {
        //log.info("PROJECTILE ANIMATION:" + event + " going towards " + event.getProjectile().getTarget());
        try{
            if (event.getProjectile().getDefinition() != null) {
//            if(     event.getProjectile().getDefinition().getId() == 1441 ||
//                    event.getProjectile().getDefinition().getId() == 1437){
//                log.info("Dawn Energy Sphere Attack.");
//            } else
                if (event.getProjectile().getDefinition().getId() == 395) {
                    log.info("Vorkath zombie event started.");
                    DirectInput.sendMovement(bot.getCombatVariables().getPPos());
                    bot.getCombatVariables().setPendingAction(true);
                    bot.getCombatVariables().setTarget(null);
                    bot.getCombatVariables().setEventStep(1);
                }
                if (event.getProjectile().getDefinition().getId() == 1481) {
                    log.info("Vorkath Fireball Attack.");
                    bot.getCombatVariables().setEventStep(0);
                    bot.getCombatVariables().setProjectileType(1);
                } else if (event.getProjectile().getDefinition().getId() == 660) {
                    log.info("Tekton Fireball Attack.");
                    // bot.getCombatVariables().setEventStep(4);
                    bot.getCombatVariables().setProjectileType(1);
                } else if (event.getProjectile().getDefinition().getId() == 1486) {
                    //TODO something like this for the marble attack? if I can
                    if (bot.getCombatVariables().getPPos().getArea().grow(3, 3).contains(event.getProjectile().getPosition())) {
                        log.info("Adamant Dragon Poison Attack.");
                        bot.getCombatVariables().setProjectileType(5);
                    } else {
                        bot.getCombatVariables().setProjectileType(0);
                    }
                } else {
                    bot.getCombatVariables().setProjectileType(0);
                }

                if (bot.getCombatVariables().getProjectileType() == 1) {
                    type1Proj(bot.getCombatVariables().getPPos(), true);
                } else if (bot.getCombatVariables().getProjectileType() == 5) {

                }
            }
        }catch(Exception e){
            log.info("We caught an error in onProjectileLaunched");
        }
    }

    public void type1Proj(Coordinate pPos, boolean add) {
        List<Coordinate> surrCoords = pPos.getArea().grow(1, 1).getCoordinates();
        for (Coordinate c : surrCoords) {
            addOrRemoveCollisionFlags(c, 27, add);
        }
        if(add){
            walkToNearestSafeCoordinate(bot, pPos.getArea().grow(1, 1));
        }
    }

    public void onGameObjectSpawned(GameObjectSpawnEvent event) {
        if (debug) log.info("GAMEOBJECT SPAWNED: id:" + event.getEventObject().getId() + " " + event);
        try{
            if (event.getEventObject().getId() == 31686 ||
                    event.getEventObject().getId() == 31687 ||
                    event.getEventObject().getId() == 31688
            ) {
                log.info("Dawn Energy Sphere object spawned.");
                bot.getCombatVariables().getEventObjects().add(event.getEventObject());
                bot.getCombatVariables().setGameObjectType(1);
                bot.getCombatVariables().setEventStep(1);
            }
            if (event.getEventObject().getId() == 32000) {
                log.info("Vorkath Acid object spawned.");
                bot.getCombatVariables().getEventObjects().add(event.getEventObject());
                bot.getCombatVariables().setGameObjectType(1);
            }
            if (bot.getCombatVariables().getGameObjectType() == 1) {
                if (event.getPosition() != null) {
                    type1GameObjectOrSpotAnimation(event.getPosition(), true);
                }
            }
        }catch(Exception e){
            log.info("We caught an error in onGameObjectSpawned");
        }
    }

    public void onGameObjectDespawned(GameObjectDespawnEvent event) {
        if (debug) log.info("GAMEOBJECT DESPAWNED: id:" + event.getEventObject().getId() + " " + event);
        try{
            if (event.getEventObject().getId() == 31686 ||
                    event.getEventObject().getId() == 31687 ||
                    event.getEventObject().getId() == 31688
            ) {
                log.info("Dawn Energy Sphere object despawned.");
                bot.getCombatVariables().getEventObjects().remove(event.getEventObject());
                bot.getCombatVariables().setGameObjectType(1);
            }
            if (event.getEventObject().getId() == 32000) {
                log.info("Vorkath Acid object despawned.");
                bot.getCombatVariables().getEventObjects().remove(event.getEventObject());
                bot.getCombatVariables().setGameObjectType(1);
            }
            if (bot.getCombatVariables().getGameObjectType() == 1) {
                if (event.getPosition() != null) {
                    type1GameObjectOrSpotAnimation(event.getPosition(), false);
                }
            }
        }catch(Exception e){
            log.info("We caught an error in onGameObjectDespawned");
        }
    }

    public void type1GameObjectOrSpotAnimation(Coordinate c, boolean add) {
        addOrRemoveCollisionFlags(c, 28, add);
    }

    public void onSpotAnimationSpawned(SpotAnimationSpawnEvent event) {
        log.info("SPOT ANIMATION:" + event);
        try{
            switch (event.getSpotAnimation().getId()) {
                //  case  131   -> {log.info("Vorkath Poison Attack");          bot.getCombatVariables().setSpotType(1);}
                case 1246 -> {
                    log.info("Cerberus Fire Attack");
                    bot.getCombatVariables().setSpotType(1);
                }
                case 1416 -> {
                    log.info("Grotesque_Guardians P3 Attack");
                    bot.getCombatVariables().setSpotType(1);
                }
                case 1424 -> {
                    log.info("Grotesque_Guardians P3 Attack");
                    bot.getCombatVariables().setSpotType(1);
                }
                case 1434 -> {
                    log.info("Dusk P4 Ring Attack");
                    bot.getCombatVariables().setSpotType(2);
                }
                case 1436 -> {
                    log.info("Dusk P2 Rock Attack");
                    bot.getCombatVariables().setSpotType(1);
                }
                case 1446 -> {
                    log.info("Dawn Marble Attack");
                    bot.getCombatVariables().setSpotType(1);
                }
                case 1447 -> {
                    log.info("Dawn Marble Attack");
                    bot.getCombatVariables().setSpotType(1);
                }
                case 1448 -> {
                    log.info("Dawn Marble Attack");
                    bot.getCombatVariables().setSpotType(1);
                }
                case 1645 -> {
                    log.info("Hydra Poison Attack");
                    bot.getCombatVariables().setSpotType(1);
                }
                case 1666 -> {
                    log.info("Hydra Lightning Attack");
                    bot.getCombatVariables().setSpotType(2);
                }
                case 1668 -> {
                    log.info("Hydra Flame Attack");
                    bot.getCombatVariables().setSpotType(2);
                }
            }
            if (bot.getCombatVariables().getSpotType() == 1) {
                type2GameObjectOrSpotAnimation(event.getPosition(), true);
            } else if (bot.getCombatVariables().getSpotType() == 2) {
                type1GameObjectOrSpotAnimation(event.getPosition(), true);
            } else if (bot.getCombatVariables().getSpotType() == 3) {
                type1GameObjectOrSpotAnimation(event.getPosition(), true);
            }
        }catch(Exception e){
            log.info("We caught an error in onSpotAnimationSpawned");
        }
    }

    public void type2GameObjectOrSpotAnimation(Coordinate sPos, boolean add) {
        addOrRemoveCollisionFlags(sPos, 28, add);
        List<Coordinate> areaCoords = sPos.getArea().getSurroundingCoordinates();
        for (Coordinate c : areaCoords) {
            addOrRemoveCollisionFlags(c, 29, add);
        }
    }

    @Override
    public void onPlayerAnimationChanged(AnimationEvent event) {
        //if (debug)
        //log.info("animation id: " + event.getAnimationId() + " - source id: " + event.getSource().toString());
        List<Monster> monsters = new ArrayList<>(bot.getCombatVariables().getMonsters().stream().filter((m) -> m != null && m.getMonster() != null && m.isAlive()).toList());
        if(Animations.getPlayerAttackAnimations().contains(Players.getLocal().getAnimationId())){
            for(Monster monster : monsters){
                if(monster.getIndex() != bot.getCombatVariables().getTarget().getIndex()) continue;
                if (monster.isTag() && MonstersData.valueOf(convertName(bot.getCombatVariables().getTarget().getName())).getTag()) monster.setTag(false);
            }
        }
    }

    @Override
    public void onNpcAnimationChanged(AnimationEvent event) {
        log.info("animation id: " + event.getAnimationId() + " - source id: " + event.getSource().toString());
        try{
            List<Monster> monsters = new ArrayList<>(bot.getCombatVariables().getMonsters().stream().filter((m) -> m != null && m.getMonster() != null && m.isAlive()).toList());
            Npc source = (Npc) event.getSource();
            for (Monster monster : monsters) {
                if (!source.equals(monster.getMonster())) continue;
                String name = convertName(monster.getName());
                isAOEAttack(monster, event.getAnimationId());
                isDelayedAttack(name, monsters.indexOf(monster), event.getAnimationId());
                isSpecialAttack(name, monsters.indexOf(monster), event.getAnimationId());
                isAlternatingAttack(name, monsters.indexOf(monster), event.getAnimationId());
                resetAttackTicks(name, monsters.indexOf(monster), event.getAnimationId());
//                List<Integer> importantAttacks = new ArrayList<>(Arrays.asList(7604, 7605, 7610, 7611, 7612));
//                if(importantAttacks.contains(event.getAnimationId())){
//                    checkPrayerPriority(false);
//                }
            }
        }catch(Exception e){
            log.info("We caught an error in onNpcAnimationChanged");
        }
    }

    public void checkPlayerFuturePos(Coordinate futurePos) {
        log.info("we're about to move, seeing if monster moves");
        checkForLOS(true, true, futurePos, false);
        log.info("Checking prayer priority");
        checkPrayerPriority(true, true, futurePos);
    }

    @Override
    public void onPlayerMoved(PlayerMovementEvent event) {
        try {
            if (bot.getSlayerVariables().isBossTask()) {
                log.info("we moved, seeing if monster moves");
                checkForLOS(true, false, null, false);
                checkMonstersPos();
                checkMonstersNextPos(true);
                checkMonstersNextPosBlocked();
                checkForLOS(true, false, null, true);
                log.info("Checking prayer priority");
                checkPrayerPriority(true, false, null);
            }
        }catch(Exception e){
            log.info("We caught an error in onPlayerMoved");
        }
    }

    @Override
    public void onPlayerHitsplat(HitsplatEvent event){
        if(event.getHitsplat().getDamage() != 0){
            log.info("I TOOK DAMAGE");
        }
    }

    @Override
    public void onNpcSpawned(NpcSpawnedEvent event) {
        log.info("Npc spawned: " + event.getNpc().getName());
        if(event.getNpc() == null || event.getNpc().getName() == null || event.getNpc().getName().equals("null")) return;
        List<Monster> monsters = new ArrayList<>(bot.getCombatVariables().getMonsters().stream().filter((m) -> m != null && m.getMonster() != null && !m.isAlive()).toList());
        List<Monster> deadMonsters = new ArrayList<>(bot.getCombatVariables().getDeadMonsters().stream().filter((m) -> m != null && m.getMonster() != null && !m.isAlive()).toList());
        for(Monster monster : monsters){
            if(monster.getIndex() == event.getNpc().getIndex()) monster.setAlive(true);
        }
        for(Monster monster : deadMonsters){
            if(monster.getIndex() == event.getNpc().getIndex()) monster.setAlive(true);
        }
        if(Objects.equals(convertName(event.getNpc().getName()), "JAL_NIB")){
            bot.getCombatVariables().setWaveStart(true);
            bot.getCombatVariables().setFirstFreeze(true);
        }

        int spawn = bot.getCombatVariables().getSpawns().indexOf(new Pair<>(
                Coordinate.uninstance(event.getNpc().getServerPosition()).getX(),
                Coordinate.uninstance(event.getNpc().getServerPosition()).getY()
        ));
        if(spawn == -1) return;
        log.info(event.getNpc().getName() + " spawned at x position " + Coordinate.uninstance(event.getNpc().getServerPosition()).getX() + ", y position " + Coordinate.uninstance(event.getNpc().getServerPosition()).getY());
        log.info(event.getNpc().getName() + " spawned at position " + (spawn + 1));
        if(Objects.equals(convertName(event.getNpc().getName()), "JAL_MEJRAH")){
            bot.getCombatVariables().getBat().add(spawn + 1);
        }else if(Objects.equals(convertName(event.getNpc().getName()), "JAL_AK")){
            bot.getCombatVariables().getBlob().add(spawn + 1);
        }else if(Objects.equals(convertName(event.getNpc().getName()), "JAL_IMKOT")){
            bot.getCombatVariables().getMelee().add(spawn + 1);
        }else if(Objects.equals(convertName(event.getNpc().getName()), "JAL_XIL")){
            bot.getCombatVariables().getRange().add(spawn + 1);
        }else if(Objects.equals(convertName(event.getNpc().getName()), "JAL_ZEK")){
            bot.getCombatVariables().getMage().add(spawn + 1);
        }
    }

    @Override
    public void onNpcHitsplat(HitsplatEvent event) {
        List<Monster> monsters = new ArrayList<>(bot.getCombatVariables().getMonsters().stream().filter((m) -> m != null && m.getMonster() != null && m.isAlive() && !jal_zek.test(m)).toList());
        if(event.getHitsplat().getDamage() == 0) return;
        int sourceIndex = ((Npc) event.getSource()).getIndex();
        for (Monster monster : monsters) {
            if (sourceIndex != monster.getIndex()) continue;
            if (monster.isTag()) monster.setTag(false);

            int hit = event.getHitsplat().getDamage();
            int monsterHp = monster.getMonster().getActiveDefinition().getCombatLevels().get(Skill.CONSTITUTION);
            if(monsterHp - hit == 0.0){
                monsterDeathEvent(monster);
                //bot.getCombatVariables().setIgnoreNibblers(false);
            }else{
//                CombatGauge hpBar = monster.getMonster().getHealthGauge();
//                if(hpBar != null){
//                    int hp = hpBar.getPercent() * monster.getMonster().getActiveDefinition().getCombatLevels().get(Skill.CONSTITUTION) / 100;
//                    log.info("Monster tracked hp: " + monster.getHp());
//                    log.info("Monster actual hp: " + hp);
//                }
                int monsterCurrentHp = monster.getHp();
                monster.setHp(monsterCurrentHp-hit);
                if(monsterCurrentHp - hit == 0.0){
                    monsterDeathEvent(monster);
                    //bot.getCombatVariables().setIgnoreNibblers(false);
                }
            }
        }
    }

    public void monsterDeathEvent(Monster monster){
        log.info(monster.getName() + " has died.");
        if(Objects.equals(convertName(monster.getName()), "JAL_MEJRAH")){
            bot.getCombatVariables().getBat().clear();
        }else if(Objects.equals(convertName(monster.getName()), "JAL_AK")){
            bot.getCombatVariables().getBlob().clear();
        }else if(Objects.equals(convertName(monster.getName()), "JAL_IMKOT")){
            bot.getCombatVariables().getMelee().clear();
        }else if(Objects.equals(convertName(monster.getName()), "JAL_XIL")){
            bot.getCombatVariables().getRange().clear();
        }else if(Objects.equals(convertName(monster.getName()), "JAL_ZEK")){
            bot.getCombatVariables().getMage().clear();
        }
        bot.getCombatVariables().setWalkUnder(false);
        bot.getCombatVariables().setAttacked(false);
        bot.getCombatVariables().setTarget(null);
        delayActionsOnJalAkDeath(monster);
        monster.setAlive(false);
    }

    public void delayActionsOnJalAkDeath(Monster monster){
        if(Objects.equals(convertName(monster.getName()), "JAL_AK")
        ){
            //areWeUsingEventEquipment(bot, AttackStyles.NIBBLER_FREEZE, false);
            bot.getCombatVariables().setTimer(System.currentTimeMillis());
        }
    }

    public void delayActionsOnNpcDeath(){
        List<Monster> monsters = new ArrayList<>(bot.getCombatVariables().getMonsters().stream().filter((m) -> m != null && m.getMonster() != null && m.isAlive()).toList());
        //Continue to next event if we can attack something
        for (Monster monster : monsters) {
            if (!monster.isLOS()) continue;

            Area safeRange = Players.getLocal().getArea().grow(5, 5);
            Area mArea = getMonsterArea(monster);
            if(mArea == null) continue;

            for(Coordinate c : mArea.getCoordinates()){
                if(safeRange.contains(c)) return;
            }
        }
        if(monsters.size() != 1) bot.getCombatVariables().setTimer(System.currentTimeMillis());
    }

    public void resetAttackTicks(String name, int i, int animationId) {
        if (MonstersData.valueOf(name).getAttackIds().contains(animationId)) {
            if(animationId == 7601){
                bot.getCombatVariables().getMonsters().get(i).setTicks(MonstersData.valueOf(convertName(name)).getAttackSpeed() + 5);
            }if(animationId == 7611){
                bot.getCombatVariables().getMonsters().get(i).setTicks(MonstersData.valueOf(convertName(name)).getAttackSpeed() + 4);
            }else{
                bot.getCombatVariables().getMonsters().get(i).setTicks(MonstersData.valueOf(convertName(name)).getAttackSpeed());
            }
            bot.getCombatVariables().getMonsters().get(i).setPrayerOverride(null);
        }
        else if (bot.getCombatVariables().getMonsters().get(i).getTicks() == 0 && MonstersData.valueOf(name).getFlinchId() == animationId) {
            bot.getCombatVariables().getMonsters().get(i).setTicks(MonstersData.valueOf(convertName(name)).getAttackSpeed());
            bot.getCombatVariables().getMonsters().get(i).setPrayerOverride(null);
            bot.getCombatVariables().getMonsters().get(i).setDelay(false);
        }
    }

    public boolean isAOEAttack(Monster monster, int animationId) {
        if (Animations.isAnimationAOEAttack(animationId)) {
            if (animationId == 7802) {
                log.info("Dusk Charge Attack.");
                bot.getCombatVariables().setDelayedAOE(true);
                return true;
            } else if (animationId == 7482 || animationId == 7483 || animationId == 7484 || animationId == 7492 || animationId == 7493 || animationId == 7494) {
                log.info("Tekton Sword Attack.");
                bot.getCombatVariables().setEventStep(1);
                bot.getCombatVariables().setCombatEvent(true);
                bot.getCombatVariables().setAttackAngle(monster.getMonster().getOrientationAsAngle());
            }
        }
        return false;
    }

    public boolean isDelayedAttack(String name, int i, int animationId) {
        if ((animationId == 2656) || (animationId == 7592)) {
            log.info("Jad Mage Attack.");
            bot.getCombatVariables().getMonsters().get(i).setAlternate(1);
            return true;
        } else if ((animationId == 2652) || (animationId == 7593)) {
            log.info("Jad Range Attack.");
            bot.getCombatVariables().getMonsters().get(i).setAlternate(2);
            return true;
        }
        return false;
    }

    public void isSpecialAttack(String name, int index, int animationId) {
        switch (animationId) {
            case 4494 -> {
                log.info("Cerberus Ghost Attack");
                bot.getCombatVariables().setEventStep(1);
                setDurationEvent(15);
            }
            //  case 8529   -> {log.info("No idea what attack");}
            //  case 8530   -> {log.info("No idea what attack");}
            case 8238 -> {
                log.info("No idea what attack");
                bot.getCombatVariables().setEventStep(0);
                bot.getCombatVariables().setEventCounter(0);
            }
            case 8245 -> {
                log.info("No idea what attack");
                bot.getCombatVariables().setEventStep(0);
                bot.getCombatVariables().setEventCounter(0);
            }
            case 8248 -> {
                log.info("Hydra Fire Attack");
                bot.getCombatVariables().setEventCounter(bot.getCombatVariables().getEventCounter() + 1);
            }
            case 7957 -> {
                log.info("Vorkath Barrage Attack");
                bot.getCombatVariables().setEventStep(2);
                setDurationEvent(30);
            }
        }
    }

    public void isAlternatingAttack(String name, int i, int animationId) {
        switch (animationId) {
            case 7581 -> {if (Objects.equals(name, "JAL_AK")) log.info("Jal-Ak Mage Attack");}
            case 7583 -> {if (Objects.equals(name, "JAL_AK")) log.info("Jal-Ak Range Attack");}
            case 7797 -> {
                log.info("Dusk P4 Melee Attack");
                bot.getCombatVariables().getMonsters().get(i).setAlternate(2);
            }
            case 7801 -> {
                log.info("Dusk P4 Range Attack");
                bot.getCombatVariables().getMonsters().get(i).setAlternate(1);
            }
            case 8235, 8242, 8249, 8255 -> {
                log.info("Hydra Range Attack");
                bot.getCombatVariables().getMonsters().get(i).setAlternate(2);
            }
            case 8236, 8243, 8250, 8256 -> {
                log.info("Hydra Mage Attack");
                bot.getCombatVariables().getMonsters().get(i).setAlternate(1);
            }
            case 9111, 9112, 9113 -> {
                log.info("Hydra Alternating Attack");
                if (bot.getCombatVariables().getMonsters().get(i).getAlternate() == 1) {
                    bot.getCombatVariables().getMonsters().get(i).setAlternate(2);
                } else if (bot.getCombatVariables().getMonsters().get(i).getAlternate() == 2) {
                    bot.getCombatVariables().getMonsters().get(i).setAlternate(1);
                }
            }
        }
    }

    public void onExperienceGained(final SkillEvent event) {
        List<Monster> monsters = new ArrayList<>(bot.getCombatVariables().getMonsters().stream().filter((m) -> m != null && m.getMonster() != null && m.isAlive()).toList());
        if(event.getSkill() != Skill.RANGED && event.getSkill() != Skill.MAGIC) return;
        Monster target = monsters.stream().filter((m) -> Objects.equals(m.getMonster(), Players.getLocal().getTarget())).toList().get(0);
        if(target == null) return;
        //log.info("target is: " + target);
        //log.info("target hp is: " + target.getHp());
        if(event.getSkill() == Skill.RANGED){
            if(event.getChange() / 4 == target.getHp()){
                log.info("target died");
                target.setIgnore(true);
                //monsterDeathEvent(target);
            }
        }else{
            if(target.getId() == 7691){
                int totalHp = 0;
                List<Monster> nibblers = new ArrayList<>(bot.getCombatVariables().getMonsters().stream().filter((m) -> m != null && m.getMonster() != null && m.isAlive() && jal_nib.test(m)).toList());
                for(Monster m : nibblers){
                    totalHp = totalHp + m.getHp();
                }
                if(event.getChange() / 1.33 == totalHp){
                    for(Monster m : nibblers){
                        log.info("target died");
                        target.setIgnore(true);
                        //monsterDeathEvent(m);
                    }
                }
            }else{
                if(event.getChange() / 1.33 == target.getHp()){
                    log.info("target died");
                    target.setIgnore(true);
                    //monsterDeathEvent(target);
                }
            }
        }
    }

    public void onNpcDeath(DeathEvent event) {
        try {
            List<Monster> monsters = new ArrayList<>(bot.getCombatVariables().getMonsters().stream().filter((m) -> m != null && m.getMonster() != null && m.isAlive()).toList());
            int sourceIndex = ((Npc) event.getSource()).getIndex();
            for (Monster monster : monsters) {
                if (sourceIndex != monster.getIndex()) continue;
                monsterDeathEvent(monster);
                //bot.getCombatVariables().setIgnoreNibblers(false);
                if(bot.getSlayerVariables().isBossTask()) {
                    if (!Objects.equals(convertName(monster.getName()), "JAL_NIB")) {
                        checkForLOS(false, false, null, false);
                        checkMonstersPos();
                        checkMonstersNextPos(false);
                        checkMonstersNextPosBlocked();
                        checkForLOS(false, false, null, true);
                        checkPrayerPriority(false, false, null);
                        //checkLOSCounterStatus(false);
                    }
                }
            }
        }catch(Exception e){
            log.info("We caught an error in onNpcDeath");
        }
    }

    private ArrayList<Prayer> prayers = new ArrayList<>();

    Spell spell;

    public void activatePrayers() {
        if(bot.getSlayerVariables().getBoss() == Bosses.TZTOK_JAD && bot.getCombatVariables().getMonsters().size() == 0){
            int wave = bot.getCombatVariables().getEventCounter();
            if(wave != 0){
                if(wave <= 6 || (wave >= 15 && wave <= 21)){
                    bot.getCombatListener().setPrayers(new ArrayList<>(List.of(Prayer.PROTECT_FROM_MELEE)));
                }else if(wave <= 30){
                    bot.getCombatListener().setPrayers(new ArrayList<>(List.of(Prayer.PROTECT_FROM_MISSILES)));
                } else{
                    bot.getCombatListener().setPrayers(new ArrayList<>(List.of(Prayer.PROTECT_FROM_MAGIC)));
                }
            }
        }
        if(bot.getSlayerVariables().getBoss() == Bosses.TZKAL_ZUK && bot.getCombatVariables().getMonsters().size() == 0){
            int wave = bot.getCombatVariables().getEventCounter();
            if(wave != 0) {
                if (wave <= 33) {
                    bot.getCombatListener().setPrayers(new ArrayList<>(List.of(Prayer.PROTECT_FROM_MISSILES)));
                } else if (wave >= 35 && wave <= 66) {
                    bot.getCombatListener().setPrayers(new ArrayList<>(List.of(Prayer.PROTECT_FROM_MAGIC)));
                }
            }
        }
        else{
            if(prayers.isEmpty()) return;
        }
        if (bot.getConfig().USING_FLICKING) {
            disablePrayers(bot);
            enablePrayers(bot, prayers);
        } else {
            enableNewPrayers(prayers);
        }
    }

    public void enablePrayers(Bot bot, ArrayList<Prayer> prayers) {
        //log.info("Prayers are: " + prayers);
        prayers.forEach(prayer -> {
            bot.getCombatVariables().setDICounter(bot.getCombatVariables().getDICounter() + 1);
            DirectInput.send(MenuAction.forInterfaceComponent(prayer.getComponent(), 0));
            Execution.delay(0, 10);
        });
    }

    public void disablePrayers(Bot bot) {
        Prayer.getActivePrayers().forEach(prayer -> {
            bot.getCombatVariables().setDICounter(bot.getCombatVariables().getDICounter() + 1);
            DirectInput.send(MenuAction.forInterfaceComponent(prayer.getComponent(), 0));
            Execution.delay(0, 10);
        });
    }

    public void enableNewPrayers(ArrayList<Prayer> prayers) {
        ArrayList<Prayer> currentPrayers = new ArrayList<>(Prayer.getActivePrayers());
        prayers.forEach(prayer -> {
            if (!currentPrayers.contains(prayer)) {
                DirectInput.send(MenuAction.forInterfaceComponent(prayer.getComponent(), 0));
                Execution.delay(0, 10);
            }
        });
    }

    public static Spell getSelectedSpell() {
        for (Magic magic : Magic.values()) {
            if (magic.isSelected()) {
                return magic;
            }
        }
        for (Magic.Lunar lunar : Magic.Lunar.values()) {
            if (lunar.isSelected()) {
                return lunar;
            }
        }
        for (Magic.Ancient ancient : Magic.Ancient.values()) {
            if (ancient.isSelected()) {
                return ancient;
            }
        }
        for (Magic.Arceuus arceuus : Magic.Arceuus.values()) {
            if (arceuus.isSelected()) {
                return arceuus;
            }
        }
        return null;
    }

    public void setPrayers(ArrayList<Prayer> prayers) {
        this.prayers = prayers;
    }

    public void incrementCooldownsAndDITicks(){
        if(bot.getCombatVariables().getMeleeDivineCooldown() > 0){
            bot.getCombatVariables().setMeleeDivineCooldown(bot.getCombatVariables().getMeleeDivineCooldown() - 1);
        }
        if(bot.getCombatVariables().getRangeDivineCooldown() > 0){
            bot.getCombatVariables().setRangeDivineCooldown(bot.getCombatVariables().getRangeDivineCooldown() - 1);
        }
        if(bot.getCombatVariables().getHeartCooldown() > 0){
            bot.getCombatVariables().setHeartCooldown(bot.getCombatVariables().getHeartCooldown() - 1);
        }
        if(bot.getCombatVariables().getDIConsumable() > 0){
            bot.getCombatVariables().setDIConsumable(bot.getCombatVariables().getDIConsumable() - 1);
        }
        if(bot.getCombatVariables().getDIEquipment() > 0){
            bot.getCombatVariables().setDIEquipment(bot.getCombatVariables().getDIEquipment() - 1);
        }
        if(bot.getCombatVariables().getDIMovement() > 0){
            bot.getCombatVariables().setDIMovement(bot.getCombatVariables().getDIMovement() - 1);
        }
        if(bot.getCombatVariables().getDIAttack() > 0){
            bot.getCombatVariables().setDIAttack(bot.getCombatVariables().getDIAttack() - 1);
        }
        if(bot.getCombatVariables().getDISpell() > 0){
            bot.getCombatVariables().setDISpell(bot.getCombatVariables().getDISpell() - 1);
        }
        bot.getCombatVariables().setDICounter(0);
    }

    public void checkForTrialVersion(){
        if(bot.getMetadata().getVariantName().contains("Trial")){
            List<Monster> monsters = new ArrayList<>(bot.getCombatVariables().getMonsters().stream().filter((m) -> m != null && m.getMonster() != null && m.isAlive()).toList());
            int wave = bot.getCombatVariables().getEventCounter();
            if (wave >= 25) {
                Utils.stop(bot, "Thanks for trying out the trial version, please use premium to get further");
            } else if (monsters.size() > 0 && monsters.stream().filter(jal_zek).toList().size() > 0) {
                Utils.stop(bot, "Thanks for trying out the trial version, please use premium to get further");
            }
        }
    }

    public void onEngineEvent(EngineEvent event) {
        if (event.getType() != EngineEvent.Type.SERVER_TICK) return;
        AbstractBot abstractBot = Environment.getBot();
        Player player = Players.getLocal();
        if (abstractBot != null && !abstractBot.isPaused()) {
            if (isActive) {
                if (player != null) {
                    //This is only for inferno/jad/colo, group into a method
                    if (bot.getCombatVariables().getMonsters().size() != 0) {
                        bot.getCombatVariables().setWaveTicks(bot.getCombatVariables().getWaveTicks() + 1);
                    }
                    activatePrayers();
                    checkForTrialVersion();
                    incrementCooldownsAndDITicks();
                    //TODO combine other listeners
                    if(bot.getCombatVariables().isConsumablesListener()) checkConsumables();
                    checkSurroundings();
                    if (bot.getCombatVariables().getMonsters().size() != 0) {
                        bot.getCombatVariables().setPPos(player.getServerPosition());
                        bot.getCombatVariables().setPendingAttack(false);
                        backupPrayerTarget = null;
                        prayerTarget = null;
                        target = null;


                        checkForLOS(false, false, null, false);
                        if (bot.getSlayerVariables().isBossTask()) {
                            checkMonstersPos();
                            checkMonstersArea();
                            checkMonstersMovement();
                            checkMonstersNextPos(false);
                            checkMonstersNextPosBlocked();
                            incrementCounters();
                            //TODO FIX THIS LATER
                            //checkForSameTickDangers();
                            //checkForLOS(false, false, null, true);
                        }
                        checkPrayerPriority(false, false, null);

                        if(!bot.getMetadata().getVariantName().contains("Prayer Helper")){
                            checkForSpecialAttack();
                        }

                        //if (debug)
                        //printLocalTiles();
                        updateLocalTiles();
                        if (bot.getCombatVariables().isAttacked()) {
                            bot.getCombatVariables().setAttacked(false);
                            if (MonstersData.valueOf(bot.getSlayerVariables().getTaskParameters()[bot.getSlayerVariables().getMonsterIndex()]).getFlinch()) {
                                //int ticks = (Monsters.valueOf(bot.getSlayerVariables().getTaskParameters()[bot.getSlayerVariables().getMonsterIndex()]).getSpeed() / 2) + 8;
                                int ticks = MonstersData.valueOf(bot.getSlayerVariables().getTaskParameters()[bot.getSlayerVariables().getMonsterIndex()]).getFlinchingSpeed();
                                bot.getCombatVariables().setFlinchingTicks(ticks);
                            }
                        }

                        if (bot.getSlayerVariables().isBossTask()) {
                            checkPhases(bot);
                            amIFlinching(bot);
                            isThereCombatEvent();
                            isThereDurationEvent();
                            //isThereStallingEvent();
                        }
                    }
                }
            }
        }
    }

    public boolean handleSaraBrews(String p){
        int dose_1 = Inventory.getQuantity("Saradomin brew(1)");
        int dose_2 = Inventory.getQuantity("Saradomin brew(2)");
        int dose_3 = Inventory.getQuantity("Saradomin brew(3)");
        int dose_4 = Inventory.getQuantity("Saradomin brew(4)");
        int brewDoses = (dose_4 * 4) + (dose_3 * 3) + (dose_2 * 2) + dose_1;
        dose_1 = Inventory.getQuantity("Super restore(1)");
        dose_2 = Inventory.getQuantity("Super restore(2)");
        dose_3 = Inventory.getQuantity("Super restore(3)");
        dose_4 = Inventory.getQuantity("Super restore(4)");
        int restoreDoses = (dose_4 * 4) + (dose_3 * 3) + (dose_2 * 2) + dose_1;
        if (!havePotion(p) && bot.getParams()[2].equals("0")) {
            bankTask(bot);
        } else {
            if(!bot.getCombatVariables().isRestore() || bot.getCombatVariables().getBrewCount() > 0){
                if(bot.getCombatVariables().getBrewCount() == 0){
                    bot.getCombatVariables().setBrewCount(3);
                    bot.getCombatVariables().setRestore(true);
                    bot.getCombatVariables().setCurBrewCount(brewDoses);
                    bot.getCombatVariables().setCurRestoreCount(restoreDoses);
//                    if(bot.getSlayerVariables().getBoss() == Bosses.TZKAL_ZUK){
//                        if(safeHealOrNibblersCheck(bot, Players.getLocal(), bot.getCombatVariables().getMonsters(), bot.getCombatVariables().getC33Tile())){
//                            log.info("Switching to south pillar because of high damage");
//                            bot.getCombatVariables().setToggle(true);
//                            bot.getCombatVariables().setIgnoreNibblers(true);
//                            bot.getCombatVariables().setSwitchingPillars(true);
//                        }
//                    }
                }
                bot.getCombatVariables().setDIConsumable(2);
                drinkPotion(bot, p, p);
                delay(200, 250);
                dose_1 = Inventory.getQuantity("Saradomin brew(1)");
                dose_2 = Inventory.getQuantity("Saradomin brew(2)");
                dose_3 = Inventory.getQuantity("Saradomin brew(3)");
                dose_4 = Inventory.getQuantity("Saradomin brew(4)");
                brewDoses = (dose_4 * 4) + (dose_3 * 3) + (dose_2 * 2) + dose_1;
                if(brewDoses < bot.getCombatVariables().getCurBrewCount()){
                    bot.getCombatVariables().setCurBrewCount(brewDoses);
                    bot.getCombatVariables().setBrewCount(bot.getCombatVariables().getBrewCount() - 1);
                }
                return true;
            }
        }
        return false;
    }

    public void checkConsumables() {
        if (bot.getCombatVariables().getDICounter() >= bot.getConfig().DI_COUNTER_THRESHOLD - 1) return;
        if (checkAntifire()) {
            return;
        }
        if (checkAntipoison()) {
            return;
        }
        if (checkHealth()) {
            return;
        }
        if (checkPrayer()) {
            return;
        }
        if (checkAttack()) {
            return;
        }
        if (checkStrength()) {
            return;
        }
        if (checkDefence()) {
            return;
        }
        if (checkRanged()) {
            return;
        }
//        if (checkMagic()) {
//            return;
//        }
    }

    public boolean checkHealth() {
        if (bot.getCombatVariables().getDIConsumable() > 0) return true;
        String p = bot.getBankVariables().getHealing();
        if (p == null || p.isEmpty() || p.equals("NONE")) {
            return false;
        }
        p = Items.valueOf(p).getFullName();

        int healThreshold;
        if(bot.getSlayerVariables().getBoss() == Bosses.TZKAL_ZUK){
            if(safeHealOrNibblersCheck(bot.getCombatVariables().getMonsters(), true)) {
                healThreshold = Skill.CONSTITUTION.getCurrentLevel() + 55;
            }else{
                healThreshold = Skill.CONSTITUTION.getCurrentLevel() + 40;
            }
        }else{
            if (bot.getBankVariables().getHealing().equals("SARADOMIN_BREW")) {
                healThreshold = Skill.CONSTITUTION.getCurrentLevel() + 35;
            }else{
                healThreshold = Skill.CONSTITUTION.getCurrentLevel() + 25;
            }
        }
        if (healThreshold <= Skill.CONSTITUTION.getBaseLevel() || bot.getCombatVariables().getBrewCount() > 0) {
            //Checks if we've picked up food during activity
            for (SpriteItem i : Inventory.getItems()) {
                if (i.getDefinition() != null) {
                    String name = i.getDefinition().getName();
                    if (!Objects.equals(convertName(name), bot.getBankVariables().getHealing())) {
                        if (Items.valueOf(convertName(name)).isFood()) {
                            if(i.getDefinition().getUnnotedId() == i.getId()){
                            //if(getItemID(Items.valueOf(convertName(name)).getFullName()) == i.getId()){
                                if(Items.valueOf(convertName(name)) == Items.SARADOMIN_BREW){
                                    return handleSaraBrews(name);
                                }else{
                                    eatFood(name, name);
                                    delay(200, 250);
                                    return true;
                                }
                            }
                        }
                    }
                }
            }
            if (bot.getBankVariables().getHealing().equals("SARADOMIN_BREW")) {
                return handleSaraBrews(p);
            } else {
                if (!haveFood(p) && bot.getParams()[2].equals("0")) {
                    //check for food on ground first
                    log.info("Run out of " + p + ", banking.");
                    bankTask(bot);
                } else {
                    eatFood(p, p);
                    delay(200, 250);
                    return true;
                }
            }
        }
        return false;
    }

    public boolean checkAttack() {
        if (bot.getCombatVariables().getDIConsumable() > 0) return true;
        SpriteItem weapon = Equipment.getItemIn(Equipment.Slot.WEAPON);
        if(bot.getCombatVariables().getMeleeDivineCooldown() == 0){
            if (weapon != null && weapon.getDefinition() != null && Items.valueOf(convertName(weapon.getDefinition().getName())).meleeWeapon()) {
                String p = getAttackPotion(bot);
                BooleanSupplier condition = () -> Skill.ATTACK.getCurrentLevel() <= (Skill.ATTACK.getBaseLevel() + (Skill.ATTACK.getBaseLevel() * 0.15) - 3);
                return checkPotion(bot, condition, false, bot.getConfig().isEMPTY_POTIONS(), p, "Drink");
            }
        }
        return false;
    }

    public boolean checkStrength() {
        if (bot.getCombatVariables().getDIConsumable() > 0) return true;
        SpriteItem weapon = Equipment.getItemIn(Equipment.Slot.WEAPON);
        if(bot.getCombatVariables().getMeleeDivineCooldown() == 0){
            if (weapon != null && weapon.getDefinition() != null && Items.valueOf(convertName(weapon.getDefinition().getName())).meleeWeapon()) {
                String p = getStrengthPotion(bot);
                BooleanSupplier condition = () -> Skill.STRENGTH.getCurrentLevel() <= (Skill.STRENGTH.getBaseLevel() + (Skill.STRENGTH.getBaseLevel() * 0.15) - 3);
                return checkPotion(bot, condition, false, bot.getConfig().isEMPTY_POTIONS(), p, "Drink");
            }
        }
        return false;
    }

    //TODO special def cases
    public boolean checkDefence() {
        if (bot.getCombatVariables().getDIConsumable() > 0) return true;
        SpriteItem weapon = Equipment.getItemIn(Equipment.Slot.WEAPON);
        if(bot.getCombatVariables().getMeleeDivineCooldown() == 0){
            if (weapon != null && weapon.getDefinition() != null && Items.valueOf(convertName(weapon.getDefinition().getName())).meleeWeapon()) {
                String p = getDefencePotion(bot);
                BooleanSupplier condition = () -> Skill.DEFENCE.getCurrentLevel() <= (Skill.DEFENCE.getBaseLevel()  + (Skill.DEFENCE.getBaseLevel() * 0.15) - 3);
                return checkPotion(bot, condition, false, bot.getConfig().isEMPTY_POTIONS(), p, "Drink");
            }
        }

        return false;
    }

    public boolean checkRanged() {
        if (bot.getCombatVariables().getDIConsumable() > 0) return true;
        SpriteItem weapon = Equipment.getItemIn(Equipment.Slot.WEAPON);
        if(bot.getCombatVariables().getRangeDivineCooldown() == 0){
            if (weapon != null && weapon.getDefinition() != null && Items.valueOf(convertName(weapon.getDefinition().getName())).rangeWeapon()
                    && !convertName(weapon.getDefinition().getName()).equals("ECLIPSE_ATLATL")) {
                String p = getRangedPotion(bot);
                BooleanSupplier condition = () -> Skill.RANGED.getCurrentLevel() <= (Skill.RANGED.getBaseLevel() + (Skill.RANGED.getBaseLevel() * 0.1) - 2);
                return checkPotion(bot, condition, false, bot.getConfig().isEMPTY_POTIONS(), p, "Drink");
            }
        }
        return false;
    }

    public boolean checkMagic() {
        if (bot.getCombatVariables().getDIConsumable() > 0) return true;
        SpriteItem weapon = Equipment.getItemIn(Equipment.Slot.WEAPON);
        if(bot.getCombatVariables().getHeartCooldown() == 0){
            if (weapon != null && weapon.getDefinition() != null && Items.valueOf(convertName(weapon.getDefinition().getName())).magicWeapon()) {
                String p = getMagicPotion(bot);
                BooleanSupplier condition;
                if(p.equals("SATURATED_HEART")){
                    condition = () ->
                            !bot.getCombatVariables().isRestore() &&
                                    Skill.MAGIC.getCurrentLevel() == Skill.MAGIC.getBaseLevel();
                }else{
                    condition = () -> Skill.MAGIC.getCurrentLevel() <= Skill.MAGIC.getBaseLevel() + 2;
                }
                return checkPotion(bot, condition, false, bot.getConfig().isEMPTY_POTIONS(), p, "Invigorate");
            }
        }
        return false;
    }

    public boolean checkPrayer() {
        if (bot.getCombatVariables().getDIConsumable() > 0) return true;
        String p = getPrayerPotion(bot);
        if (p.isEmpty()) {
            return false;
        }
        p = Items.valueOf(p).getFullName();
        if (
                (Skill.PRAYER.getCurrentLevel() <= Skill.PRAYER.getBaseLevel() - ((Skill.PRAYER.getBaseLevel() / 4) + 8) - 5) ||
                        (bot.getCombatVariables().getBrewCount() == 0 && bot.getCombatVariables().isRestore())
        ) {
            if (!havePotion(p) && bot.getParams()[2].equals("0")) {
                bankTask(bot);
            } else {
                bot.getCombatVariables().setDIConsumable(2);
                drinkPotion(bot, p, p);
                delay(200, 250);
                int dose_1 = Inventory.getQuantity("Super restore(1)");
                int dose_2 = Inventory.getQuantity("Super restore(2)");
                int dose_3 = Inventory.getQuantity("Super restore(3)");
                int dose_4 = Inventory.getQuantity("Super restore(4)");
                int restoreDoses = (dose_4 * 4) + (dose_3 * 3) + (dose_2 * 2) + dose_1;
                if(restoreDoses < bot.getCombatVariables().getCurRestoreCount()){
                    bot.getCombatVariables().setCurRestoreCount(restoreDoses);
                    bot.getCombatVariables().setRestore(false);
                }
                return true;
            }
        }
        return false;
    }

    public boolean checkAntipoison() {
        String p = getAntipoisonPotion(bot);
        BooleanSupplier condition = () -> bot.getBankVariables().isAntipoison() && Utils.checkPoison();
        return checkPotion(bot, condition, bot.getParams()[2].equals("0"), bot.getParams()[2].equals("0"), p, "Drink");
    }

    public boolean checkAntifire() {
        String p = getAntifirePotion(bot);
        BooleanSupplier condition = () -> bot.getBankVariables().isAntifire() && Utils.checkAntifire();
        return checkPotion(bot, condition, bot.getParams()[2].equals("0"), bot.getParams()[2].equals("0"), p, "Drink");
    }

    public void checkSurroundings() {
        checkForMonsters();
        checkForMonsterTiles();
    }

    public void checkMonstersArea() {
        List<Monster> monsters = new ArrayList<>(bot.getCombatVariables().getMonsters().stream().filter((m) -> m != null && m.getMonster() != null && m.isAlive()).toList());
        for (Monster monster : monsters) {
            monster.setArea(getMonsterArea(monster));
        }
    }

    public void checkMonstersMovement() {
        List<Monster> monsters = new ArrayList<>(bot.getCombatVariables().getMonsters().stream().filter((m) -> m != null && m.getMonster() != null && m.isAlive()).toList());
        for (Monster monster : monsters) {
            monster.setMoving(monster.getMonster().isMoving());
        }
    }

    public void checkMonstersPos() {
        List<Monster> monsters = new ArrayList<>(bot.getCombatVariables().getMonsters().stream().filter((m) -> m != null && m.getMonster() != null && m.isAlive()).toList());
        for (Monster monster : monsters) {
            if(!Objects.equals(monster.getCurrentPos(), monster.getMonster().getServerPosition())){
                monster.setStuck(false);
                monster.setFrozen(false);
            }
            monster.setCurrentPos(monster.getMonster().getServerPosition());
        }
    }

    public void checkMonstersNextPos(boolean movedEvent) {
        List<Monster> monsters = new ArrayList<>(bot.getCombatVariables().getMonsters().stream().filter((m) -> m != null && m.getMonster() != null && !jal_nib.test(m) && m.isAlive()).toList());
        for (Monster monster : monsters) {
            if (!monster.isAlive()) continue;
            //Reduce calculation load by ignoring bats/far meleers in large waves
            if((!bot.getCombatVariables().getMage().isEmpty() && monsters.size() > 3) || (!bot.getCombatVariables().getRange().isEmpty() && monsters.size() > 3)){
                if (monster.getId() == 7692) continue;
                if (monster.getId() == 7697 && !monster.getArea().getArea().grow(2, 2).contains(Players.getLocal())) continue;
            }
            Coordinate pPos = Players.getLocal().getServerPosition();
            monster.setNextPos(monster.getCurrentPos());
//            log.info("player pos: " + pPos);
//            log.info("Monster curr pos:" + monster.getCurrentPos());
//            log.info("Monster next pos before:" + monster.getNextPos());

            if (monster.getArea().contains(pPos)){
                monster.setNextPos(monster.getCurrentPos());
                continue;
            }

            Area mArea;
            Area mAttackArea;
            int monsterAttackRange = MonstersData.valueOf(convertName(monster.getName())).getAttackRange(monster);
            mArea = getMonsterArea(monster, monster.getNextPos());
            if(monster.isMoving()){
                mArea = mArea.getArea().grow(1, 1);
            }


            if(movedEvent){
                Coordinate currPos = pPos;
                Coordinate lastPos = Players.getLocal().getPosition();
                Coordinate mNearest = nearestCoordinate(bot, new ArrayList<>(mArea.getCoordinates()));
                double distFromMonsterBefore = Distance.between(lastPos, mNearest);
                double distFromMonsterAfter = Distance.between(currPos, mNearest);
                if(distFromMonsterAfter < distFromMonsterBefore){
                    if(Traversal.isRunEnabled()){
                        mAttackArea = mArea.getArea().grow(monsterAttackRange + 2, monsterAttackRange + 2);
                    }else{
                        mAttackArea = mArea.getArea().grow(monsterAttackRange + 1, monsterAttackRange + 1);
                    }
                }else{
                    mAttackArea = mArea.getArea().grow(monsterAttackRange, monsterAttackRange);
                }
            }else{
                mAttackArea = mArea.getArea().grow(monsterAttackRange, monsterAttackRange);
            }

            if(monsterAttackRange == 1){
                //This should fix melee bugs when we're standing still
                if(!findAreaAdjacentCoords(monster.getCurrentPos(), monster.getCurrentPos().getArea(), monster.getLength()).contains(pPos)){
                    if(monster.isLOS() && (mAttackArea.getArea().grow(-1, -1).contains(pPos) && findAreaAdjacentCoords(monster.getNextPos(), mAttackArea.getArea().grow(-1, -1), monster.getLength()).contains(pPos))) continue;
                }else{
                    continue;
                }
            }else{
                if(monster.isLOS() && mAttackArea.contains(pPos)) continue;
            }

            CombatPathing path = new CombatPathing(bot);
            Coordinate mSearch = findMonsterSearchCoordinate(bot, monster, monster.getArea(), pPos);
            ArrayList<Coordinate> mPath = path.generatePath(mSearch, Players.getLocal().getServerPosition(), false, false);

            if (mPath != null && !mPath.isEmpty()) {
                int xMonsterPPosDif = (pPos.getX() - monster.getCurrentPos().getX());
                int yMonsterPPosDif = (pPos.getY() - monster.getCurrentPos().getY());
                int xMonsterDif = xMonsterPPosDif == 0 ? 0 : xMonsterPPosDif / Math.abs(xMonsterPPosDif);
                int yMonsterDif = yMonsterPPosDif == 0 ? 0 : yMonsterPPosDif / Math.abs(yMonsterPPosDif);
                int l = monster.getLength();

                Coordinate nextPos = monsterCanAndWillMove(bot, monster, monster.getCurrentPos(), l, xMonsterDif, yMonsterDif);
                monster.setNextPos(nextPos);
                //log.info("Monster next pos after:" + monster.getNextPos());
            } else {
                monster.setNextPos(monster.getCurrentPos());
            }
        }
    }

    public void checkMonstersNextPosBlocked(){
        List<Monster> monsters = new ArrayList<>(bot.getCombatVariables().getMonsters().stream().filter((m) -> m != null && m.getMonster() != null && !jal_nib.test(m) && m.isAlive()).toList());
        for (Monster monster : monsters) {
            List<Monster> filteredMonsters = new ArrayList<>(monsters.stream().filter((m) -> m.getIndex() != monster.getIndex()).toList());
            List<Coordinate> occupied = new ArrayList<>(getMonstersNextOccupiedCoordinates(filteredMonsters));
            for(Coordinate c : getMonsterArea(monster, monster.getNextPos()).getCoordinates()){
                if(occupied.contains(c)){
                    monster.setNextPos(monster.getCurrentPos());
                    break;
                }
            }
        }
    }

    public void checkPrayerPriority(boolean movedEvent, boolean futureMovement, Coordinate futurePos) {
        if(bot.getSlayerVariables().isBossTask()){
            checkForAttacks(movedEvent, futureMovement, futurePos);
            if(
                    bot.getSlayerVariables().getBoss() != Bosses.TZKAL_ZUK
            ){
                checkForDefault(movedEvent);
            }else if(bot.getSlayerVariables().getBoss() == Bosses.TZKAL_ZUK && bot.getCombatVariables().getEventCounter() < 67){
                checkForDefault(movedEvent);
            }
        }
        else{
            checkForDefault(movedEvent);
        }
        handlePrayers();
    }

    public void checkForLOS(boolean movedEvent, boolean futureMovement, Coordinate futurePos, boolean secondIteration){
        List<Monster> monsters = new ArrayList<>(bot.getCombatVariables().getMonsters().stream().filter((m) -> m != null && m.getMonster() != null && m.isAlive()).toList());
        Coordinate pPos;
        if(futureMovement){
            pPos = futurePos;
        }else{
            pPos = Players.getLocal().getServerPosition();
        }

        for (Monster monster : monsters) {
            if (!monster.isAlive()) continue;
            if (monster.getId() == 7691) continue;
            if (monster.getMonster() == null) continue;
            if (secondIteration && monster.isLOS()) continue;
            //Reduce calculation load by ignoring bats/far meleers in large waves
            if((!bot.getCombatVariables().getMage().isEmpty() && monsters.size() > 3) || (!bot.getCombatVariables().getRange().isEmpty() && monsters.size() > 3)){
                if (monster.getId() == 7692) continue;
                if (monster.getId() == 7697 && !monster.getArea().getArea().grow(2, 2).contains(Players.getLocal())) continue;
            }

            Area mArea;
            Area mAttackArea;
            boolean monsterInRange;
            int monsterAttackRange = MonstersData.valueOf(convertName(monster.getName())).getAttackRange(monster);
            mArea = getMonsterArea(monster, monster.getNextPos());
            if(monster.isMoving()){
                mArea = mArea.getArea().grow(1, 1);
            }

            if(mArea == null) continue;
            if(movedEvent){
                Coordinate currPos = pPos;
                Coordinate lastPos = Players.getLocal().getPosition();
                Coordinate mNearest = nearestCoordinate(bot, new ArrayList<>(mArea.getCoordinates()));
                double distFromMonsterBefore = Distance.between(lastPos, mNearest);
                double distFromMonsterAfter = Distance.between(currPos, mNearest);
                if(distFromMonsterAfter < distFromMonsterBefore){
                    if(Traversal.isRunEnabled()){
                        mAttackArea = mArea.getArea().grow(monsterAttackRange + 2, monsterAttackRange + 2);
                    }else{
                        mAttackArea = mArea.getArea().grow(monsterAttackRange + 1, monsterAttackRange + 1);
                    }
                }else{
                    mAttackArea = mArea.getArea().grow(monsterAttackRange, monsterAttackRange);
                }
            }else{
                mAttackArea = mArea.getArea().grow(monsterAttackRange, monsterAttackRange);
            }

            if(monsterAttackRange == 1){
                if(!findAreaAdjacentCoords(monster.getCurrentPos(), monster.getCurrentPos().getArea(), monster.getLength()).contains(pPos)){
                    monsterInRange = monster.isLOS() && (mAttackArea.getArea().grow(-1, -1).contains(pPos) || findAreaAdjacentCoords(monster.getNextPos(), mAttackArea.getArea().grow(-1, -1), monster.getLength()).contains(pPos));
                }else{
                    monsterInRange = true;
                }
            }else{
                monsterInRange = monster.isLOS() && mAttackArea.contains(pPos);
            }

            if (getMonsterArea(monster, monster.getCurrentPos()).contains(pPos)) {
                if(getMonsterArea(monster, monster.getCurrentPos()).getArea().grow(-1, -1).getSurroundingCoordinates().contains(pPos)){
                    //log.info("monster might see us next tick, turning on LOS");
                    monster.setLOS(true);
                }else if(getMonsterArea(monster, monster.getCurrentPos()).getArea().getSurroundingCoordinates().contains(pPos)){
                    //log.info("monster might see us next tick, turning on LOS");
                    monster.setLOS(true);
                }else{
                    //log.info("monster wont see us next tick, turning off LOS");
                    monster.setLOS(false);
                }
            } else if (!monsterInRange || !monsterHasLOS(bot, monster, mArea, pPos)) {
                if(movedEvent){
                    //log.info(monster.getName() + " doesn't have line of sight, checking next pos");
                    mArea = getMonsterArea(monster, monster.getNextPos());
                }else{
                    //log.info(monster.getName() + " doesn't have line of sight, checking next-next pos");
                    mArea = getMonsterArea(monster, getMonstersNextNextPos(bot, monster, false));
                }
//                log.info("pPos is: " + pPos);
//                log.info("mArea is: " + mArea);
                if (!monsterHasLOS(bot, monster, mArea, pPos)) {
                    //log.info(monster.getName() + " doesn't have line of sight");
                    monster.setLOS(false);
                } else {
                    //log.info(monster.getName() + " has line of sight");
                    monster.setLOS(true);
                }
            } else {
                //log.info(monster.getName() + " has line of sight");
                monster.setLOS(true);
            }
        }
    }

    public void printLocalTiles() {
        int[][] collisionFlags = bot.getCombatVariables().getCollisionFlags();
        Coordinate pPos = Players.getLocal().getServerPosition();

        int radius = 5;

        for (int j = radius; j >= -radius; j--) {
            String conditions = "\t";
            for (int i = -radius; i <= radius; i++) {
                int xPos = pPos.getSceneOffset().getX() + i;
                int yPos = pPos.getSceneOffset().getY() + j;
                int flags = collisionFlags[xPos][yPos];
                int zPos = pPos.getPlane();

                conditions = conditions.concat("\t[");
                conditions = PathingUtils.checkDanger(flags, 8) ? conditions.concat(" 8 ") : conditions.concat("   ");
                conditions = PathingUtils.checkDanger(flags, 25) ? conditions.concat(" M ") : conditions.concat("   ");
                conditions = PathingUtils.checkDanger(flags, 26) ? conditions.concat(" A ") : conditions.concat("   ");
//                conditions = PathingUtils.checkDanger(flags, 27) ? conditions.concat(" P ") : conditions.concat("   ");
//                conditions = PathingUtils.checkDanger(flags, 28) ? conditions.concat(" G ") : conditions.concat("   ");
//                conditions = PathingUtils.checkDanger(flags, 29) ? conditions.concat(" S ") : conditions.concat("   ");
                conditions = conditions.concat("]");

//                RenderTarget tile = new RenderTarget(new Coordinate(xPos, yPos, zPos));
//                renderables.add(tile);
            }
            log.info(conditions);
        }
//        bot.setDebugObjects(renderables);
    }

    public void updateLocalTiles() {
        updateSpotTilesAndGameObjects();
        checkForExpiredProjectiles();
    }

    //Increments the attack cycle ticks of all monsters
    public void incrementCounters() {
        List<Monster> monsters = new ArrayList<>(bot.getCombatVariables().getMonsters().stream().filter((m) -> m != null && m.getMonster() != null).toList());
        List<Monster> deadMonsters = new ArrayList<>(bot.getCombatVariables().getDeadMonsters());
        for(Monster deadMonster : deadMonsters){
            deadMonster.setDeathTicks(deadMonster.getDeathTicks() + 1);
        }
        for (Monster monster : monsters) {
            if (monster.getMonster() == null) continue;
            monster.setTicks(monster.getTicks() - 1);
            if(monster.isIgnore()){
                monster.setIgnoreTicks(monster.getIgnoreTicks() + 1);
            }
            if(monster.getIgnoreTicks() > 3){
                monster.setIgnore(false);
                monster.setIgnoreTicks(0);
            }
            if (Objects.equals(convertName(monster.getName()), "JAL_AK")) {
                if(monster.isLOS()){
                    if (monster.getAlternate() == 1) {
                        monster.setAlternate(2);
                    } else {
                        monster.setAlternate(1);
                    }
                    if(monster.getTicks() == 3 || monster.getTicks() <= -1){
                        overrideJalAkPrayer(monster);
                    }
                    monster.setLOSTicks(monster.getLOSTicks() + 1);
                    monster.setLastLOSTicks(0);
                }else{
                    if (monster.getAlternate() == 1) {
                        monster.setAlternate(2);
                    } else {
                        monster.setAlternate(1);
                    }
                    monster.setLOSTicks(0);
                    monster.setLastLOSTicks(monster.getLastLOSTicks() + 1);
                }
            }
            if (monster.getTicks() <= -1) {
                monster.setTicks(-1);
            }
            checkLOSCounterStatus(false);
        }
    }

    public void checkLOSCounterStatus(boolean movedEvent) {
        List<Monster> monsters = new ArrayList<>(bot.getCombatVariables().getMonsters().stream().filter((m) -> m != null && m.getMonster() != null).toList());
        for (Monster monster : monsters) {
            //log.info("moved event: " + movedEvent);
            //log.info("getLOSTicks: " + monster.getLOSTicks());
            if (Objects.equals(convertName(monster.getName()), "JAL_AK")) {
                if(monster.getLOSTicks() == 1 && monster.getLastLOSTicks() == 0){
                    overrideJalAkPrayer(monster);
                }
//                if(monster.getLOSTicks() == 0 && monster.getLastLOSTicks() == 1){
//                    overrideJalAkPrayer(monster);
//                }
            }
        }
    }

    public void overrideJalAkPrayer(Monster monster){
        if(prayers.contains(Prayer.PROTECT_FROM_MISSILES)){
            monster.setPrayerOverride(Prayer.PROTECT_FROM_MAGIC);
        }else if(prayers.contains(Prayer.PROTECT_FROM_MAGIC)){
            monster.setPrayerOverride(Prayer.PROTECT_FROM_MISSILES);
        }else{
            if (!Objects.equals(bot.getCombatVariables().getStyle(), AttackStyles.NIBBLER_FREEZE)) {
                monster.setPrayerOverride(Prayer.PROTECT_FROM_MISSILES);
            }else{
                monster.setPrayerOverride(Prayer.PROTECT_FROM_MAGIC);
            }
        }
    }

    //Checks for new monsters and clears old ones from the list
    public void checkForMonsters() {
        ArrayList<Npc> newMonsters = new ArrayList<>(Npcs.newQuery().actions("Disturb", "Attack")
                .within(Players.getLocal().getServerPosition().getArea().grow(40, 40)).results());
        for(Monster monster : bot.getCombatVariables().getMonsters()){
            if(!monster.isAlive()){
                Monster m = new Monster();
                m.setAlive(false);
                m.setDeathTicks(0);
                m.setIndex(monster.getIndex());
                m.setMonster(monster.getMonster());
                bot.getCombatVariables().getDeadMonsters().add(m);
            }
        }

        if(bot.getCombatVariables().getMonsters().size() == 0) bot.getCombatVariables().setDeadMonsters(new ArrayList<>());
        //TODO not working
        bot.getCombatVariables().getDeadMonsters().removeIf(monster -> monster.getDeathTicks() > 5);

        bot.getCombatVariables().getMonsters().removeIf(monster -> !monster.isAlive());
        bot.getCombatVariables().getMonsters().removeIf(monster -> monster.getMonster() == null);
        bot.getCombatVariables().getMonsters().removeIf(monster -> !monster.getMonster().isValid());

        List<Integer> monsterIndex = new ArrayList<>();
        for (Monster monster : bot.getCombatVariables().getMonsters()) {
            monsterIndex.add(monster.getIndex());
        }

        List<Integer> deadMonsterIndex = new ArrayList<>();
        for (Monster monster : bot.getCombatVariables().getDeadMonsters()) {
            deadMonsterIndex.add(monster.getIndex());
        }

        newMonsters.removeIf((m) -> m.getName() == null);
        newMonsters.removeIf((m) -> monsterIndex.contains(m.getIndex()));
        newMonsters.removeIf((m) -> deadMonsterIndex.contains(m.getIndex()));
        newMonsters.removeIf((m) -> !MonstersData.names.contains(m.getName()));
        newMonsters.removeIf((m) -> m.getHealthGauge() != null && m.getHealthGauge().getCurrentWidth() == 0);
        newMonsters.removeIf((m) -> MonstersData.valueOf(convertName(m.getName())).getDeathId() != null && MonstersData.valueOf(convertName(m.getName())).getDeathId() == m.getAnimationId());

        for (Npc newMonster : newMonsters) {
            String mName = newMonster.getName();
            if (mName != null) {
                Monster m = null;
                try{
                    m = createNewMonster(newMonster);
                }catch(NullPointerException e){
                    continue;
                }
                if(convertName(mName).equals("JAL_AK")){
                    int wave = bot.getCombatVariables().getEventCounter();
                    if (wave <= 33) {
                        m.setAlternate(2);
                    } else if (wave >= 35 && wave <= 66) {
                        m.setAlternate(1);
                    }
                }else{
                    m.setAlternate(0);
                }
                m.setLOSTicks(0);
                m.setLastLOSTicks(0);
                bot.getCombatVariables().getMonsters().add(m);
            }
        }
        if(bot.getCombatVariables().getMonsters().size() == 1){
            bot.getCombatVariables().getMonsters().get(0).setAlive(true);
        }
        //log.info("Monsters are:" + bot.getCombatVariables().getMonsters());
        //log.info("Dead Monsters are:" + bot.getCombatVariables().getDeadMonsters());
    }

    // Adds monster flags
    // Adds dangerous melee flags
    public void checkForMonsterTiles() {
        ArrayList<Coordinate> bit25Coordinates = new ArrayList<>();
        ArrayList<Coordinate> bit26Coordinates = new ArrayList<>();
        //TODO check if this interferes with GG
        List<Monster> monsters = new ArrayList<>(bot.getCombatVariables().getMonsters().stream().filter((m) -> m != null && m.getMonster() != null && m.isAlive()).toList());
        for (Monster monster : monsters) {
            int mTicks = monster.getTicks();
            bit25Coordinates.addAll(monster.getArea().getCoordinates());
            if (isAOEAttack(monster, monster.getMonster().getAnimationId())){
//            if ((MonstersData.valueOf(convertName(monster.getName())).getRiskyMelee(bot) && mTicks < 2) ||
//                    isAOEAttack(monster, monster.getMonster().getAnimationId()) ||
//                    Objects.equals(convertName(monster.getName()), "JAL_XIL") ||
//                    Objects.equals(convertName(monster.getName()), "JAL_ZEK") ||
//                    Objects.equals(convertName(monster.getName()), "TZTOK_JAD") ||
//                    Objects.equals(convertName(monster.getName()), "JALTOK_JAD")
//            ){
                bit26Coordinates.addAll(monster.getArea().getArea().grow(1, 1).getCoordinates());
            }else if((MonstersData.valueOf(convertName(monster.getName())).getRiskyMelee(bot) && mTicks < 2)
            ){
                bit26Coordinates.addAll(monster.getArea().getArea().grow(1, 1).getCoordinates());
            }
            if (MonstersData.valueOf(convertName(monster.getName())).getTrample(monster.getMonster())) {
                bit26Coordinates.addAll(monster.getArea().getCoordinates());
            }
        }
        ArrayList<Coordinate> sceneCoords = new ArrayList<>(bot.getCombatVariables().getSceneCoords());
        for (Coordinate c : sceneCoords) {
            addOrRemoveCollisionFlags(c, 25, bit25Coordinates.contains(c));
            addOrRemoveCollisionFlags(c, 26, bit26Coordinates.contains(c));
        }
    }

    public void updateSpotTilesAndGameObjects() {
        int[][] collisionFlags = bot.getCombatVariables().getCollisionFlags();
        ArrayList<SpotAnimation> spotAnimations = new ArrayList<>(SpotAnimations.newQuery().results());
        ArrayList<GameObject> gameObjects = new ArrayList<>(bot.getCombatVariables().getEventObjects());
        ArrayList<Coordinate> spotAnimationPositions = new ArrayList<>();
        ArrayList<Coordinate> gameObjectPositions = new ArrayList<>();
        Coordinate sceneBase = bot.getCombatVariables().getSceneBase();
        for (SpotAnimation s : spotAnimations) {
            spotAnimationPositions.add(s.getPosition());
        }
        for(GameObject o : gameObjects){
            gameObjectPositions.add(o.getPosition());
        }
        for (int x = 0; x < 104; x++) {
            for (int y = 0; y < 104; y++) {
                Coordinate pos = new Coordinate(sceneBase.getX() + x, sceneBase.getY() + y, sceneBase.getPlane());
                if (((collisionFlags[x][y] >> 28) & 1) == 1) {
                    if (!spotAnimationPositions.contains(pos) && !gameObjectPositions.contains(pos)) {
                        type2GameObjectOrSpotAnimation(pos, false);
                    }
                }
            }
        }
    }

    //Check for projectiles that have expired
    public void checkForExpiredProjectiles() {
        int[][] collisionFlags = bot.getCombatVariables().getCollisionFlags();
        Coordinate sceneBase = bot.getCombatVariables().getSceneBase();
        if (bot.getCombatVariables().getEventStep() != 0) {
            for (int x = 0; x < 104; x++) {
                for (int y = 0; y < 104; y++) {
                    Coordinate pos = new Coordinate(sceneBase.getX() + x, sceneBase.getY() + y, sceneBase.getPlane());
                    if (((collisionFlags[x][y] >> 27) & 1) == 1) {
                        type1Proj(pos, false);
                    }
                }
            }
        }
    }

    //Checking for attacks on the next tick
    public void checkForAttacks(boolean movedEvent, boolean futureMovement, Coordinate futurePos) {
        List<Integer> prayerPriority = bot.getCombatVariables().getPrayerPriority();
        Coordinate pPos;
        if(futureMovement){
            pPos = futurePos;
        }else{
            pPos = Players.getLocal().getServerPosition();
        }

        int targetID = 0;
        //first iteration checks unknown attacking monsters
        //second iteration replaces with monsters that are almost certainly attacking next tick
        List<Monster> monsters = new ArrayList<>(bot.getCombatVariables().getMonsters().stream().filter((m) -> m != null && m.getMonster() != null && m.isAlive()).toList());
        for (Monster monster : monsters) {
            if (monster.getId() == 7691) continue;

            log.info("Monster: " + monster.getName() + " , monster id: " + monster.getId() + " , ticks: " + monster.getTicks());

            Area mArea;
            Area mAttackArea;
            int monsterAttackRange = MonstersData.valueOf(convertName(monster.getName())).getAttackRange(monster);
            mArea = getMonsterArea(monster, monster.getNextPos());
            if(monster.isMoving()){
                mArea = mArea.getArea().grow(1, 1);
            }

            if(movedEvent){
                Coordinate currPos = pPos;
                Coordinate lastPos = Players.getLocal().getPosition();
                Coordinate mNearest = nearestCoordinate(bot, new ArrayList<>(mArea.getCoordinates()));
                double distFromMonsterBefore = Distance.between(lastPos, mNearest);
                double distFromMonsterAfter = Distance.between(currPos, mNearest);
                if(distFromMonsterAfter < distFromMonsterBefore){
                    if(Traversal.isRunEnabled()){
                        mAttackArea = mArea.getArea().grow(monsterAttackRange + 2, monsterAttackRange + 2);
                    }else{
                        mAttackArea = mArea.getArea().grow(monsterAttackRange + 1, monsterAttackRange + 1);
                    }
                }else{
                    mAttackArea = mArea.getArea().grow(monsterAttackRange, monsterAttackRange);
                }
            }else{
                if(monster.isStuck()) continue;
                mAttackArea = mArea.getArea().grow(monsterAttackRange, monsterAttackRange);
            }

//            log.info("monster cur pos is: " + monster.getCurrentPos());
//            log.info("Monster next pos is: " + monster.getNextPos());

            if(monsterAttackRange == 1){
                //This should fix melee bugs when we're standing still
                if(!findAreaAdjacentCoords(monster.getCurrentPos(), monster.getCurrentPos().getArea(), monster.getLength()).contains(pPos)){
                    if(monster.isLOS() && (!mAttackArea.getArea().grow(-1, -1).contains(pPos) && !findAreaAdjacentCoords(monster.getNextPos(), mAttackArea.getArea().grow(-1, -1), monster.getLength()).contains(pPos))) continue;
                }
            }else{
                if(monster.isLOS() && !mAttackArea.contains(pPos)) continue;
            }

            //log.info("monster has us in range");

            //Does monster have LOS
            if (!(Objects.equals(convertName(monster.getName()), "JAL_AK"))) {
                if (!monster.isLOS()) continue;
            }

            //log.info("monster has us in LOS");

            //For default next tick praying
            if ((!Objects.equals(convertName(monster.getName()), "TZTOK_JAD") && !Objects.equals(convertName(monster.getName()), "JALTOK_JAD")) && monster.isLOS() && monster.getTicks() == 1) {
                if ((prayerPriority.indexOf(monster.getId()) <= prayerPriority.indexOf(targetID)) || (targetID == 0)) {
                    targetID = monster.getId();
                    prayerTarget = monster.getMonster();
                }
            }
            else if((!Objects.equals(convertName(monster.getName()), "TZTOK_JAD") && !Objects.equals(convertName(monster.getName()), "JALTOK_JAD")) && monster.isLOS() && monster.getTicks() < 0) {
                if ((prayerPriority.indexOf(monster.getId()) <= prayerPriority.indexOf(targetID)) || (targetID == 0)) {
                    targetID = monster.getId();
                    prayerTarget = monster.getMonster();
                }
            }
            //For when we're waiting for the attack to hit after
            else if (Objects.equals(convertName(monster.getName()), "JAL_AK") && monster.getLastLOSTicks() == 2) {
                if ((prayerPriority.indexOf(monster.getId()) <= prayerPriority.indexOf(targetID)) || (targetID == 0)) {
                    targetID = monster.getId();
                    prayerTarget = monster.getMonster();
                }
            }
            else if ((Objects.equals(convertName(monster.getName()), "TZTOK_JAD") || (Objects.equals(convertName(monster.getName()), "JALTOK_JAD"))) && monster.getTicks() == MonstersData.valueOf(convertName(monster.getName())).getAttackSpeed() - 2) {
                if ((prayerPriority.indexOf(monster.getId()) <= prayerPriority.indexOf(targetID)) || (targetID == 0)) {
                    targetID = monster.getId();
                    prayerTarget = monster.getMonster();
                }
            }
        }
        if(prayerTarget == null){
            for(Monster monster : monsters){
                //For when no default on tick 4 (3)
                if (Objects.equals(convertName(monster.getName()), "JAL_AK") && monster.getLastLOSTicks() <= 2) {
                    //if (Objects.equals(convertName(monster.getName()), "JAL_AK") && monster.getTicks() == 4) {
                    if ((prayerPriority.indexOf(monster.getId()) <= prayerPriority.indexOf(targetID)) || (targetID == 0)) {
                        targetID = monster.getId();
                        prayerTarget = monster.getMonster();
                    }
                }
            }
        }
    }

    //Checking for default priority prayer target if no expected attacks next tick
    public void checkForDefault(boolean movedEvent) {
        int targetID = 0;
        List<Integer> prayerPriority = bot.getCombatVariables().getPrayerPriority();
        List<Monster> monsters = new ArrayList<>(bot.getCombatVariables().getMonsters().stream().filter((m) ->
                        m != null && m.getMonster() != null && m.isAlive() && !jal_nib.test(m) && !jal_mejRah.test(m) &&
                        !jal_ak.test(m) && !jal_ak_mini.test(m) && !jal_imKot.test(m) && !yt_hurKot.test(m)
        ).toList());
        if (prayerTarget == null) {
            for (Monster monster : monsters) {
                if(MonstersData.valueOf(convertName(monster.getName())).getAttackRange(monster) == 1){
                    if(     (monster.isStuck() &&
                            !monster.getArea().getArea().grow(1, 1).contains(Players.getLocal())) ||
                            !monster.getArea().getArea().grow(2, 2).contains(Players.getLocal())
                    ) continue;
                }
                if(monster.isLOS() && monster.getTicks() > -1 && monster.getTicks() <= 1){
                    if((prayerPriority.indexOf(monster.getId()) <= prayerPriority.indexOf(targetID)) || (targetID == 0)) {
                        targetID = monster.getId();
                        prayerTarget = monster.getMonster();
                    }
                }
            }
        }
        if (prayerTarget == null) {
            for (Monster monster : monsters) {
                if(MonstersData.valueOf(convertName(monster.getName())).getAttackRange(monster) == 1){
                    if(     (monster.isStuck() &&
                            monster.getArea().getArea().grow(1, 1).getSurroundingCoordinates().contains(Players.getLocal())) ||
                            !monster.getArea().getArea().grow(2, 2).contains(Players.getLocal())
                    ) continue;
                }
                if(monsterHasLOS(bot, monster, getMonsterArea(monster, monster.getNextPos()), Players.getLocal().getServerPosition())){
                    if((prayerPriority.indexOf(monster.getId()) <= prayerPriority.indexOf(targetID)) || (targetID == 0)) {
                        targetID = monster.getId();
                        prayerTarget = monster.getMonster();
                    }
                }
            }
        }
    }

    public void checkForSpecialAttack() {
        SpriteItem weaponItem = Equipment.getItemIn(Equipment.Slot.WEAPON);
        if (weaponItem != null) {
            if (weaponItem.getDefinition() != null) {
                Items weapon = Items.valueOf(convertName(weaponItem.getDefinition().getName()));
                if (weapon.specialAttack()) {
                    if (Varps.getAt(300).getValue() >= weapon.specialAttackAmount()) {
                        if (!SpecialAttack.isActivated()) {
                            //ONLY USE BLOWPIPE SPECIAL IF MISSING HP
                            if (weapon == Items.TOXIC_BLOWPIPE || weapon == Items.BLAZING_BLOWPIPE) {
                                if ((Skill.CONSTITUTION.getCurrentLevel() + 15 <= Skill.CONSTITUTION.getBaseLevel())) {
                                    log.info("Turning on special attack.");
                                    SpecialAttack.activate();
                                    //DirectInput.send(MenuAction.builder().identifier(1).param0(-1).param1(38862885).opcode(57).build());
                                }
                            } else {
                                log.info("Turning on special attack.");
                                SpecialAttack.activate();
                                //DirectInput.send(MenuAction.builder().identifier(1).param0(-1).param1(38862885).opcode(57).build());
                            }
                        }
                    }
                }
            }
        }
    }

    public void handlePrayers() {
        if(prayerTarget != null){
            List<Monster> monsters = new ArrayList<>(bot.getCombatVariables().getMonsters().stream().filter((m) -> m != null && m.getMonster() != null && m.isAlive()).toList());
            Monster target = null;
            for(Monster monster : monsters) {
                if(prayerTarget == null) return;
                try{
                    if (Objects.equals(monster.getMonster(), prayerTarget) && Objects.equals(monster.getMonster().getPosition(), prayerTarget.getPosition())) {
                        target = monster;
                    }
                }catch (NullPointerException e){
                    return;
                }
            }
            if(target == null) return;
            int alternate = target.getAlternate();
            if((target.getTicks() == 1 || target.getLOSTicks() == 2 || target.getLastLOSTicks() == 2) && target.getPrayerOverride() == Prayer.PROTECT_FROM_MAGIC){
                alternate = 1;
            }
            if((target.getTicks() == 1 || target.getLOSTicks() == 2 || target.getLastLOSTicks() == 2) && target.getPrayerOverride() == Prayer.PROTECT_FROM_MISSILES){
                alternate = 2;
            }
            setRangePrayer(bot, target, alternate);
//            if (CombatUtils.amIAdjacent(bot, prayerTarget)) {
//                //setMeleePrayer(bot, target, alternate);
//                setRangePrayer(bot, target, alternate);
//            } else {
//                setRangePrayer(bot, target, alternate);
//            }
        }else{
            bot.getCombatListener().setPrayers(new ArrayList<>(List.of(getBuffPrayer(bot))));
        }
    }

    //Set the range prayer if we're not in melee distance of prayer target
    public void setRangePrayer(Bot bot, Monster monster, int alternate) {
        List<Monster> monsters = new ArrayList<>(bot.getCombatVariables().getMonsters().stream().filter((m) -> m != null && m.getMonster() != null && m.isAlive()).toList());
        int tick = monster.getTicks();
        //log.info("We are attempting to set prayer for " + monster + " at alternate " + alternate);
        String name = convertName(monster.getName());
        Prayer prayer;
        if (bot.getSlayerVariables().isBossTask()) {
            prayer = getMonsterAlternatePrayer(bot, name, monster.getId(), alternate);
            log.info("We are turning on " + prayer.toString() + " on tick " + tick + " for " + name);
        } else {
            SlayerMonsters sm = SlayerMonsters.valueOf(bot.getSlayerVariables().getTaskParameters()[bot.getSlayerVariables().getMonsterIndex()]);
            prayer = MonstersData.valueOf(convertName(sm.getFullName(bot.getSlayerVariables().getTaskParameters()[bot.getSlayerVariables().getLocationIndex()]))).getPrayerStyle(bot, 0);
        }
        if (prayer != null) {
            if(getBuffPrayer(bot) == null){
                bot.getCombatListener().setPrayers(new ArrayList<>(List.of(prayer)));
            }else{
                bot.getCombatListener().setPrayers(new ArrayList<>(Stream.concat(Stream.of(prayer), Stream.of(getBuffPrayer(bot))).toList()));
            }
        } else {
            if(getBuffPrayer(bot) == null){
                bot.getCombatListener().setPrayers(new ArrayList<>());
            }else{
                bot.getCombatListener().setPrayers(new ArrayList<>(List.of(getBuffPrayer(bot))));
            }
        }
    }

    public void setDurationEvent(int ticks) {
        bot.getCombatVariables().setDurationTicks(ticks);
        //todo change this
        //Combat.setEvent(true);
    }

    public void isThereCombatEvent() {
        if (bot.getCombatVariables().getCombatEventTicks() >= 2) {
            bot.getCombatVariables().setCombatEventTicks(-1);
        } else if (bot.getCombatVariables().getCombatEventTicks() >= 0) {
            log.info("combat event ticks:" + bot.getCombatVariables().getCombatEventTicks());
            bot.getCombatVariables().setCombatEventTicks(bot.getCombatVariables().getCombatEventTicks() + 1);
        } else {
            bot.getCombatVariables().setCombatEventToggle(false);
        }
    }


    public void isThereDurationEvent() {
        if (bot.getCombatVariables().getDurationTicks() > 0) {
            bot.getCombatVariables().setDurationTicks(bot.getCombatVariables().getDurationTicks() - 1);
        } else if (bot.getCombatVariables().getDurationTicks() == 0) {
            bot.getCombatVariables().setDurationTicks(-1);
            bot.getCombatVariables().setDurationEvent(false);
        }
    }

    @Override
    public void onMessageReceived(MessageEvent messageEvent) {
        if (messageEvent.getMessage().contains("received a drop")) {
            log.info("Message is: " + messageEvent.getMessage().split("received")[1]);
        } else {
            log.info("Message is: " + messageEvent.getMessage());
        }
        if (debug) log.info("Type is: " + messageEvent.getType());
        if (Objects.equals(messageEvent.getType().toString(), "Server")) {
            String message = messageEvent.getMessage();
            //TODO case for hydra empowering to set back to 0
            if (message.contains("received a drop")) {
                bot.getCombatVariables().setCombatEvent(false);
            } else if (message.contains("Wave completed!")) {
                bot.getCombatVariables().setCombatEvent(false);
            } else if (message.contains("Wave:")) {
                bot.getCombatVariables().resetScene(bot);
                log.info("Tracking wave:" + message.split(" ")[1]);
                bot.getCombatVariables().setEventCounter(Integer.parseInt(message.split(" ")[1]));
            } else if (message.equals("Oh dear, you are dead!")) {
                ClientUI.showAlert(ClientUI.AlertLevel.ERROR, "You have died, stopping bot.");
                stop(bot, "You have died, stopping bot.");
            } else if (message.contains("The heart is still drained of its power.")) {
                log.info("Saturated heart cooldown");
                bot.getCombatVariables().setHeartCooldown(30);
            } else if (message.equals("A superior foe has appeared...")) {
                log.info("Superior creature has spawned");
                bot.getCombatVariables().setSuperior(true);
            } else if (message.equals("There is no ammo left in your quiver.")) {
                SlayerUtils.bankTask(bot);
                delay(2000, 2500);
                ClientUI.showAlert(ClientUI.AlertLevel.ERROR, "Out of ammunition, stopping bot.");
                stop(bot, "Out of ammunition, stopping bot.");

            } else if (bot.getSlayerVariables().getBoss() == Bosses.GROTESQUE_GUARDIANS && message.equals("You absorb the energy sphere.")) {
                bot.getCombatVariables().getEventObjects().remove(GameObjects.newQuery().provider(() -> bot.getCombatVariables().getEventObjects()).results().nearest());
            } else if (bot.getSlayerVariables().getBoss() == Bosses.GROTESQUE_GUARDIANS && message.equals("Dusk is defending himself with his wing! He absorbs the attack.")) {
                log.info("Correcting GG P3 mistake.");
                DirectInput.sendMovement(Players.getLocal().getServerPosition());
                bot.getCombatVariables().setTarget(null);
                bot.getCombatVariables().setEventStep(1);
            } else if (bot.getSlayerVariables().getBoss() == Bosses.ALCHEMICAL_HYDRA && message.equals("The chemicals neutralise the Alchemical Hydra's defences!")) {
                log.info("Hydra defense event ended.");
                bot.getCombatVariables().setEventStep(1);
            } else if (bot.getSlayerVariables().getBoss() == Bosses.SARACHNIS && message.equals("Sarachnis has webbed you in place!")) {
                log.info("Sarachnis event started.");
                setDurationEvent(6);
            } else if (bot.getSlayerVariables().getBoss() == Bosses.VORKATH && message.equals("You have been frozen!")) {
                log.info("Vorkath zombie event started.");
                DirectInput.sendMovement(bot.getCombatVariables().getPPos());
                bot.getCombatVariables().setPendingAction(true);
                bot.getCombatVariables().setTarget(null);
                bot.getCombatVariables().setEventStep(1);
            } else if (bot.getSlayerVariables().getBoss() == Bosses.VORKATH && message.equals("The dragon is currently immune to your attacks.")) {
                log.info("Vorkath zombie event started.");
                DirectInput.sendMovement(bot.getCombatVariables().getPPos());
                bot.getCombatVariables().setPendingAction(true);
                bot.getCombatVariables().setTarget(null);
                bot.getCombatVariables().setEventStep(1);
            } else if (bot.getSlayerVariables().getBoss() == Bosses.VORKATH && message.equals("The spawn violently explodes, unfreezing you as it does so.")) {
                log.info("Vorkath zombie event ended.");
                bot.getCombatVariables().setCombatEventToggle(false);
                bot.getCombatVariables().setPendingAction(false);
                bot.getCombatVariables().setCombatEvent(false);
                bot.getCombatVariables().setEventStep(0);
            } else if (bot.getSlayerVariables().getBoss() == Bosses.VORKATH && message.equals("You become unfrozen as you kill the spawn.")) {
                log.info("Vorkath zombie event ended.");
                bot.getCombatVariables().setCombatEventToggle(false);
                bot.getCombatVariables().setPendingAction(false);
                bot.getCombatVariables().setCombatEvent(false);
                bot.getCombatVariables().setEventStep(0);
            }
        }
    }


    public void checkPhases(Bot bot) {
        List<Monster> monsters = new ArrayList<>(bot.getCombatVariables().getMonsters().stream().filter((m) -> m != null && m.getMonster() != null && m.isAlive()).toList());
        for (Monster monster : monsters) {
//            if (monster.getName() != null && MonstersData.valueOf(convertName(monster.getName())) == MonstersData.ALCHEMICAL_HYDRA) {
//                if (lastBossHpPercent >= 75 && monster.getHpPercent() < 75) {
//                    bot.getCombatVariables().setEventStep(0);
//                    bot.getCombatVariables().setEventCounter(0);
//                } else if (lastBossHpPercent >= 50 && monster.getHpPercent() < 50) {
//                    bot.getCombatVariables().setEventStep(0);
//                    bot.getCombatVariables().setEventCounter(0);
//                } else if (lastBossHpPercent >= 25 && monster.getHpPercent() < 25) {
//                    bot.getCombatVariables().setEventStep(0);
//                    bot.getCombatVariables().setEventCounter(0);
//                    if (monster.getAlternate() == 1) {
//                        monster.setAlternate(2);
//                    } else if (monster.getAlternate() == 2) {
//                        monster.setAlternate(1);
//                    }
//                    lastBossHpPercent = monster.getHpPercent();
//                }
//            }
        }
    }


    public void amIFlinching(Bot bot) {
        int ticks = MonstersData.valueOf(bot.getSlayerVariables().getTaskParameters()[bot.getSlayerVariables().getMonsterIndex()]).getFlinchingSpeed();
        if (bot.getCombatVariables().getFlinchingTicks() == ticks) {
            log.info("turning on flinching.");
            bot.getCombatVariables().setFlinchingTicks(bot.getCombatVariables().getFlinchingTicks() - 1);
            bot.getCombatVariables().setFlinching(true);
        } else if (bot.getCombatVariables().getFlinchingTicks() > 0) {
            bot.getCombatVariables().setFlinchingTicks(bot.getCombatVariables().getFlinchingTicks() - 1);
            log.info("flinching is now: " + bot.getCombatVariables().getFlinchingTicks());
        } else {
            if (bot.getCombatVariables().isFlinching()) {
                log.info("Done flinching.");
                bot.getCombatVariables().setFlinchingTicks(-1);
                bot.getCombatVariables().setFlinching(false);
            }
        }
    }



    public void setActive(Bot bot, boolean flag) {
        bot.getCombatVariables().setMonsters(new ArrayList<>());
        isActive = flag;
        if (!flag) {
            Execution.delay(10, 25);
            disablePrayers(bot);
        }
    }

    public boolean getActive() {
        return isActive;
    }
}