package com.runemate.dailywoes.aiobot.Listeners;

import com.runemate.dailywoes.aiobot.Data.*;
import com.runemate.dailywoes.Bot;
import com.runemate.dailywoes.aiobot.Data.GameData.ItemsData;
import com.runemate.dailywoes.aiobot.Data.GameData.MonstersData;
import com.runemate.dailywoes.aiobot.Data.SettingsData.AttackStyles.AttackStyles;
import com.runemate.dailywoes.aiobot.Utils.*;
import com.runemate.game.api.hybrid.Environment;
import com.runemate.game.api.hybrid.entities.*;
import com.runemate.game.api.hybrid.entities.definitions.NpcDefinition;
import com.runemate.game.api.hybrid.input.direct.DirectInput;
import com.runemate.game.api.hybrid.input.direct.MenuAction;
import com.runemate.game.api.hybrid.local.Skill;
import com.runemate.game.api.hybrid.local.Varps;
import com.runemate.game.api.hybrid.local.hud.interfaces.*;
import com.runemate.game.api.hybrid.location.Area;
import com.runemate.game.api.hybrid.location.Coordinate;
import com.runemate.game.api.hybrid.location.navigation.Traversal;
import com.runemate.game.api.hybrid.region.Npcs;
import com.runemate.game.api.hybrid.region.Players;
import com.runemate.game.api.hybrid.region.SpotAnimations;
import com.runemate.game.api.hybrid.util.calculations.Distance;
import com.runemate.game.api.hybrid.util.collections.Pair;
import com.runemate.game.api.osrs.local.SpecialAttack;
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
import java.util.function.Consumer;
import java.util.function.Supplier;
import java.util.stream.Collectors;

import static com.runemate.dailywoes.aiobot.Utils.CombatUtils.*;
import static com.runemate.dailywoes.aiobot.Utils.ItemUtils.*;
import static com.runemate.dailywoes.aiobot.Utils.PathingUtils.*;
import static com.runemate.dailywoes.aiobot.Utils.SlayerUtils.bankTask;
import static com.runemate.dailywoes.aiobot.Utils.Utils.*;

@Getter
@Setter
@Log4j2
public class CombatListener implements EngineListener, PlayerListener, NpcListener, GameObjectListener, ChatboxListener, SpotAnimationListener, ProjectileListener, SkillListener {
    private final Bot bot;
    private boolean isActive = true;

    public CombatListener(Bot bot) {
        this.bot = bot;
    }

    private boolean debug = false;

    private Npc target;
    private Npc prayerTarget;
    private Npc backupPrayerTarget;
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
                int projectileType = getProjectileType(event.getProjectile().getDefinition().getId());
                if(projectileType == 0) return;

                //Dodgeable Projectile on player
                if(projectileType == 1 || projectileType == 2) {
                    bot.getCombatVariables().getDangerousProjectiles().add(event.getProjectile());
                }

                //Idle event
                if(projectileType == 3) {
                    interruptCombatEvent(bot);
                }
            }
        }catch(Exception e){
            log.info("We caught an error in onProjectileLaunched");
        }
    }

    public int getProjectileType(int id){
        switch(id){
            case 395 -> {return 3;}//Vorkath Zombie
            case 660 -> {return 1;}//Tekton Fireball
            case 1481 -> {return 1;}//Vorkath Fireball
            case 1486 -> {return 2;}//Adamant Dragon Poison
            default -> {return 0;}
        }
    }

    public void onGameObjectSpawned(GameObjectSpawnEvent event) {
        if (debug) log.info("GAMEOBJECT SPAWNED: id:{} {}", event.getEventObject().getId(), event);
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
        if (debug) log.info("GAMEOBJECT DESPAWNED: id:{} {}", event.getEventObject().getId(), event);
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
        log.info("SPOT ANIMATION:{}", event);
        try{
            switch (event.getSpotAnimation().getId()) {
                //  case  131   -> {log.info("Vorkath Poison Attack");          bot.getCombatVariables().setSpotType(1);}
                case 1246 -> {
                    log.info("Cerberus Fire Attack");
                    bot.getCombatVariables().setSpotType(1);
                }
                case 1416, 1424 -> {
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
                case 1446, 1447, 1448 -> {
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
        Player player = Players.getLocal();
        if(player == null) return;

        List<Monster> monsters = CombatUtils.getAvailableMonsters(bot);
        if(Animations.getPlayerAttackAnimations().contains(Players.getLocal().getAnimationId())){
            for(Monster monster : monsters){
                if(monster.getIndex() != bot.getCombatVariables().getTarget().getIndex()) continue;
                if(monster.isTag() && !monster.isTagged()) monster.setTag(true);
            }
        }
    }

    @Override
    public void onNpcAnimationChanged(AnimationEvent event) {
        log.info("animation id: {} - source id: {}", event.getAnimationId(), event.getSource().toString());
        try{
            List<Monster> monsters = CombatUtils.getAvailableMonsters(bot);
            Npc source = (Npc) event.getSource();
            for (Monster monster : monsters) {
                log.info("monster index: {} - source index: {}", monster.getIndex(), source.getIndex());
                if (source.getIndex() != monster.getIndex()) continue;
                String name = convertName(monster.getName());
                isAOEAttack(monster, event.getAnimationId());
                isSpecialAttack(event.getAnimationId());

                isDelayedAttack(monsters.indexOf(monster), event.getAnimationId());
                isAlternatingAttack(name, monsters.indexOf(monster), event.getAnimationId());
                log.info("resetting animation ticks");
                monster.resetAttackTicks(event.getAnimationId());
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

    //TODO refactor this so its not only inferno related
    @Override
    public void onNpcSpawned(NpcSpawnedEvent event) {
        if(event.getNpc() == null || event.getNpc().getName() == null) return;
        if(event.getNpc().getName().equals("null")) return;

        Coordinate npcPos = Coordinate.uninstance(event.getNpc().getServerPosition());
        if(npcPos == null) return;

        List<Monster> monsters = CombatUtils.getAvailableMonsters(bot);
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

        log.info("{} spawned at x position {}, y position {}", event.getNpc().getName(), npcPos.getX(), npcPos.getY());
        checkInfernoSpawns(event.getNpc());
    }

    public void checkInfernoSpawns(Npc npc){
        Coordinate npcPos = Coordinate.uninstance(npc.getServerPosition());
        if(npcPos == null) return;

        int spawn = bot.getCombatVariables().getSpawns().indexOf(new Pair<>(
                npcPos.getX(),
                npcPos.getY()
        ));
        if(spawn == -1) return;

        //log.info("{} spawned at position {}", event.getNpc().getName(), spawn + 1);
        if(Objects.equals(convertName(npc.getName()), "JAL_MEJRAH")){
            bot.getCombatVariables().getBat().add(spawn + 1);
        }else if(Objects.equals(convertName(npc.getName()), "JAL_AK")){
            bot.getCombatVariables().getBlob().add(spawn + 1);
        }else if(Objects.equals(convertName(npc.getName()), "JAL_IMKOT")){
            bot.getCombatVariables().getMelee().add(spawn + 1);
        }else if(Objects.equals(convertName(npc.getName()), "JAL_XIL")){
            bot.getCombatVariables().getRange().add(spawn + 1);
        }else if(Objects.equals(convertName(npc.getName()), "JAL_ZEK")){
            bot.getCombatVariables().getMage().add(spawn + 1);
        }
    }

    @Override
    public void onNpcHitsplat(HitsplatEvent event) {
        List<Monster> monsters = CombatUtils.getAvailableMonsters(bot);
        monsters = new ArrayList<>(monsters.stream().filter((m) -> !jal_zek.test(m)).toList());
        if(event.getHitsplat().getDamage() == 0) return;
        int sourceIndex = ((Npc) event.getSource()).getIndex();
        for (Monster monster : monsters) {
            if (sourceIndex != monster.getIndex()) continue;
            if (monster.isTag()) monster.setTag(false);

            NpcDefinition monsterDefinition = monster.getNpc().getActiveDefinition();
            if(monsterDefinition == null) return;

            int hit = event.getHitsplat().getDamage();
            int monsterHp = monsterDefinition.getCombatLevels().get(Skill.CONSTITUTION);
            if(monsterHp - hit == 0.0){
                monsterDeathEvent(monster);
            }else{
                int monsterCurrentHp = monster.getHp();
                monster.setHp(monsterCurrentHp-hit);
                if(monsterCurrentHp - hit == 0.0){
                    monsterDeathEvent(monster);
                }
            }
        }
    }

    public void monsterDeathEvent(Monster monster){
        log.info("{} has died.", monster.getName());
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
                bot.getCombatVariables().setAttackAngle(monster.getNpc().getOrientationAsAngle());
            }
        }
        return false;
    }

    public void isDelayedAttack(int i, int animationId) {
        if ((animationId == 2656) || (animationId == 7592)) {
            log.info("Jad Mage Attack.");
            bot.getCombatVariables().getMonsters().get(i).setAlternate(1);
        } else if ((animationId == 2652) || (animationId == 7593)) {
            log.info("Jad Range Attack.");
            bot.getCombatVariables().getMonsters().get(i).setAlternate(2);
        }
    }

    public void isSpecialAttack(int animationId) {
        switch (animationId) {
            case 4494 -> {
                log.info("Cerberus Ghost Attack");
                bot.getCombatVariables().setEventStep(1);
                setDurationEvent(15);
            }
            /*
            //  case 8529   -> {log.info("No idea what attack");}
            //  case 8530   -> {log.info("No idea what attack");}
             */
            case 8238, 8245 -> {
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
            case 7800 -> {
                log.info("Dusk P4 Melee Attack");
                bot.getCombatVariables().getMonsters().get(i).setAlternate(1);
            }
            case 7801 -> {
                log.info("Dusk P4 Range Attack");
                bot.getCombatVariables().getMonsters().get(i).setAlternate(2);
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
        Player player = Players.getLocal();
        if(player == null) return;

        List<Monster> monsters = CombatUtils.getAvailableMonsters(bot);
        if(event.getSkill() != Skill.RANGED && event.getSkill() != Skill.MAGIC) return;
        Monster target = monsters.stream().filter((m) -> Objects.equals(m.getNpc(), player.getTarget())).toList().get(0);
        if(target == null) return;

        if(event.getSkill() == Skill.RANGED){
            if(event.getChange() / 4 == target.getHp()){
                setIgnoreDeath(target);
            }
        }else{
            if(target.getId() == 7691){
                int totalHp = 0;
                List<Monster> nibblers = new ArrayList<>(bot.getCombatVariables().getMonsters().stream().filter((m) -> m != null && m.getMonster() != null && m.isAlive() && jal_nib.test(m)).toList());
                for(Monster m : nibblers){
                    totalHp = totalHp + m.getHp();
                }
                if(event.getChange() / 1.33 == totalHp){
                    setIgnoreDeath(target);
                }
            }else{
                if(event.getChange() / 1.33 == target.getHp()){
                    setIgnoreDeath(target);
                }
            }
        }
    }

    public void setIgnoreDeath(Monster monster){
        log.info("target died");
        monster.setIgnore(true);
    }

    public void onNpcDeath(DeathEvent event) {
        try {
            List<Monster> monsters = CombatUtils.getAvailableMonsters(bot);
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

    @Setter
    private ArrayList<Prayer> prayers = new ArrayList<>();

    public void activatePrayers() {
        if(Objects.equals(bot.getSlayerVariables().getBoss().getKey(), "TZTOK_JAD") && bot.getCombatVariables().getMonsters().isEmpty()){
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
        else if(Objects.equals(bot.getSlayerVariables().getBoss().getKey(), "TZKAL_ZUK") && bot.getCombatVariables().getMonsters().isEmpty()){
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

    public void decrementCooldownsAndResetDICount() {
        decrementCooldowns();
        resetDICounter();
    }

    private void decrementCooldowns() {
        decrementIfPositive(bot.getCombatVariables()::getMeleeDivineCooldown, bot.getCombatVariables()::setMeleeDivineCooldown);
        decrementIfPositive(bot.getCombatVariables()::getRangeDivineCooldown, bot.getCombatVariables()::setRangeDivineCooldown);
        decrementIfPositive(bot.getCombatVariables()::getHeartCooldown, bot.getCombatVariables()::setHeartCooldown);
        decrementIfPositive(bot.getCombatVariables()::getDIConsumable, bot.getCombatVariables()::setDIConsumable);
        decrementIfPositive(bot.getCombatVariables()::getDIEquipment, bot.getCombatVariables()::setDIEquipment);
        decrementIfPositive(bot.getCombatVariables()::getDIMovement, bot.getCombatVariables()::setDIMovement);
        decrementIfPositive(bot.getCombatVariables()::getDIAttack, bot.getCombatVariables()::setDIAttack);
        decrementIfPositive(bot.getCombatVariables()::getDISpell, bot.getCombatVariables()::setDISpell);
    }

    private void decrementIfPositive(Supplier<Integer> getter, Consumer<Integer> setter) {
        int value = getter.get();
        if (value > 0) {
            setter.accept(value - 1);
        }
    }

    private void resetDICounter() {
        bot.getCombatVariables().setDICounter(0);
    }

    public void checkForTrialVersion(){
        if(bot.getMetadata().getVariantName().contains("Trial")){
            List<Monster> monsters = CombatUtils.getAvailableMonsters(bot);
            int wave = bot.getCombatVariables().getEventCounter();
            if (wave >= 25) {
                Utils.stop(bot, "Thanks for trying out the trial version, please use premium to get further");
            } else if (!monsters.isEmpty() && !monsters.stream().filter(jal_zek).toList().isEmpty()) {
                Utils.stop(bot, "Thanks for trying out the trial version, please use premium to get further");
            }
        }
    }

    public void checkNearbyDangerousMonsters(Player player){
        if (player == null || player.getArea() == null) return;

        log.info("Checking nearby dangerous monsters targeting me");
        List<Monster> monsters = CombatUtils.getAvailableMonstersTargetingPlayer(bot, player);
        log.info("Monsters targeting me: {}", monsters);
        if(!monsters.isEmpty() && findDangerousMonsterInRange(monsters, player)) return;

        log.info("Checking nearby dangerous monsters targeting nobody");
        monsters = CombatUtils.getAvailableMonstersTargetingNobody(bot);
        monsters = CombatUtils.getAggressiveMonsters(bot, monsters);
        findDangerousMonsterInRange(monsters, player);
    }

    public boolean findDangerousMonsterInRange(List<Monster> monsters, Player player){
        for(Monster monster : monsters){
            if(isCoordinateInArea(player.getArea(), monster.getCurrentPos(), bot.getConfig().DANGER_RADIUS)){
                prayerTarget = monster.getNpc();
                return true;
            }
        }
        return false;
    }

    public void onEngineEvent(EngineEvent event) {
        if (event.getType() != EngineEvent.Type.SERVER_TICK) return;
        AbstractBot abstractBot = Environment.getBot();
        Player player = Players.getLocal();
        if (abstractBot != null && !abstractBot.isPaused()) {
            if (isActive) {
                if (player != null) {
                    activatePrayers();
                    checkForTrialVersion();
                    decrementCooldownsAndResetDICount();
                    bot.getCombatVariables().setPPos(player.getServerPosition());
                    if(bot.getCombatVariables().isConsumablesListener()) checkConsumables();

                    checkForMonsters();

                    log.info("HELLO 1");

                    if (!bot.getCombatVariables().getMonsters().isEmpty()) {
                        bot.getCombatVariables().setWaveTicks(bot.getCombatVariables().getWaveTicks() + 1);
                        bot.getCombatVariables().setPendingAttack(false);
                        backupPrayerTarget = null;
                        prayerTarget = null;
                        target = null;
                        log.info("HELLO 2");
                        checkForLOS(false, false, null, false);
                        if (bot.getSlayerVariables().isBossTask()) {
                            log.info("HELLO 3");
                            checkMonstersTickData();
                            checkMonstersPos();
                            checkForMonsterTiles();
                            log.info("HELLO 4");
                            checkMonstersNextPos(false);
                            log.info("HELLO 5");
                            checkMonstersNextPosBlocked();
                            log.info("HELLO 6");
                            incrementCounters();
                            //TODO FIX THIS LATER
                            //checkForSameTickDangers();
                            //checkForLOS(false, false, null, true);
                        }

                        log.info("HELLO 2");

                        checkPrayerPriority(false, false, null);
                        if(prayerTarget == null){
                            log.info("No prayer target attacking, checking if theres a nearby dangerous monster");
                            checkNearbyDangerousMonsters(player);
                            log.info("Prayer Target is {}", prayerTarget);
                            handlePrayers();
                        }

                        log.info("HELLO 3 prayer target is {}", prayerTarget);

                        if(!bot.getMetadata().getVariantName().contains("Prayer Helper")){
                            checkForSpecialAttack();
                        }

                        //if (debug)
                        //printLocalTiles();
                        updateLocalTiles();
                        if (bot.getCombatVariables().isAttacked()) {
                            bot.getCombatVariables().setAttacked(false);
//                            if (MonstersData.valueOf(bot.getSlayerVariables().getTask().getMonster()).getFlinch()) {
//                                //int ticks = (Monsters.valueOf(bot.getSlayerVariables().getTaskParameters()[bot.getSlayerVariables().getMonsterIndex()]).getSpeed() / 2) + 8;
//                                int ticks = MonstersData.valueOf(bot.getSlayerVariables().getTask().getMonster()).getFlinchingSpeed();
//                                bot.getCombatVariables().setFlinchingTicks(ticks);
//                            }
                        }

                        if (bot.getSlayerVariables().isBossTask()) {
                            checkPhases(bot);
                            //amIFlinching(bot);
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
        p = ItemsData.getItem(p).getName();

        int healThreshold;
        if(Objects.equals(bot.getSlayerVariables().getBoss().getKey(), "TZKAL_ZUK")){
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
                        if (ItemsData.getItem(convertName(name)).isFood()) {
                            if(i.getDefinition().getUnnotedId() == i.getId()){
                                if(convertName(name).equals("SARADOMIN_BREW")){
                                    if(bot.getConfig().isUSE_LOOT_BREWS()){
                                        return handleSaraBrews(name);
                                    }
                                }else{
                                    eatFood(name);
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
                    log.info("Run out of {}, banking.", p);
                    bankTask(bot);
                } else {
                    eatFood(p);
                    delay(200, 250);
                    return true;
                }
            }
        }
        return false;
    }

    public boolean checkAttack() {
        BooleanSupplier condition = () -> Skill.ATTACK.getCurrentLevel() <= (Skill.ATTACK.getBaseLevel() + (Skill.ATTACK.getBaseLevel() * 0.15) - 3);
        String p = getAttackPotion(bot);
        return checkMelee(condition, p);
    }

    public boolean checkStrength() {
        BooleanSupplier condition = () -> Skill.STRENGTH.getCurrentLevel() <= (Skill.STRENGTH.getBaseLevel() + (Skill.STRENGTH.getBaseLevel() * 0.15) - 3);
        String p = getStrengthPotion(bot);
        return checkMelee(condition, p);
    }

    public boolean checkDefence() {
        BooleanSupplier condition = () -> Skill.DEFENCE.getCurrentLevel() <= (Skill.DEFENCE.getBaseLevel()  + (Skill.DEFENCE.getBaseLevel() * 0.15) - 3);
        String p = getDefencePotion(bot);
        return checkMelee(condition, p);
    }

    public boolean checkMelee(BooleanSupplier condition, String p){
        if (bot.getCombatVariables().getDIConsumable() > 0) return true;
        SpriteItem weapon = Equipment.getItemIn(Equipment.Slot.WEAPON);
        if(bot.getCombatVariables().getMeleeDivineCooldown() == 0){
            if (weapon != null && weapon.getDefinition() != null && ItemsData.getItem(convertName(weapon.getDefinition().getName())).isMeleeWeapon()) {
                return checkPotion(bot, condition, false, bot.getConfig().isEMPTY_POTIONS(), p, "Drink");
            }
        }
        return false;
    }

    public boolean checkRanged() {
        if (bot.getCombatVariables().getDIConsumable() > 0) return true;
        SpriteItem weapon = Equipment.getItemIn(Equipment.Slot.WEAPON);
        if(bot.getCombatVariables().getRangeDivineCooldown() == 0){
            if (weapon != null && weapon.getDefinition() != null && ItemsData.getItem(convertName(weapon.getDefinition().getName())).isRangeWeapon()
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
            if (weapon != null && weapon.getDefinition() != null && ItemsData.getItem(convertName(weapon.getDefinition().getName())).isMagicWeapon()) {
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
        p = ItemsData.getItem(p).getName();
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

    public void checkMonstersTickData() {
        List<Monster> monsters = CombatUtils.getAvailableTaskMonsters(bot);
        for (Monster monster : monsters) {
            monster.setId(monster.getNpc().getId());
            monster.setArea(getMonsterArea(monster));
            monster.setMoving(monster.getNpc().isMoving());
        }
    }

    public void checkMonstersPos() {
        List<Monster> monsters = CombatUtils.getAvailableTaskMonsters(bot);
        for (Monster monster : monsters) {
            if(!Objects.equals(monster.getCurrentPos(), monster.getNpc().getServerPosition())){
                monster.setStuck(false);
                monster.setFrozen(false);
            }
            monster.setCurrentPos(monster.getNpc().getServerPosition());
        }
    }

    public void checkMonstersNextPos(boolean movedEvent) {
        List<Monster> monsters = CombatUtils.getAvailableTaskMonsters(bot);

        monsters = new ArrayList<>(monsters.stream().filter((m) -> !jal_nib.test(m)).toList());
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

            Area mNextArea = getMonstersNextArea(monster);
            boolean monsterInRange = isMonsterInRange(monster, pPos, mNextArea, movedEvent);

            if(monsterInRange) continue;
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
            List<Coordinate> occupied = new ArrayList<>(getMonsterOccupiedCoordinates(filteredMonsters, true));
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
        }else{
            checkForDefaultPrayer();
        }
        handlePrayers();
    }

    public void checkForLOS(boolean movedEvent, boolean futureMovement, Coordinate futurePos, boolean secondIteration){
        List<Monster> monsters = CombatUtils.getAvailableMonsters(bot);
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
            if (monster.getNpc().getTarget() == null) continue;

            //Reduce calculation load by ignoring bats/far meleers in large waves
            if((!bot.getCombatVariables().getMage().isEmpty() && monsters.size() > 3) || (!bot.getCombatVariables().getRange().isEmpty() && monsters.size() > 3)){
                if (monster.getId() == 7692) continue;
                if (monster.getId() == 7697 && !monster.getArea().getArea().grow(2, 2).contains(Players.getLocal())) continue;
            }

            Area mArea = monster.getArea();
            Area mNextArea = getMonstersNextArea(monster);
            boolean monsterInRange = isMonsterInRange(monster, pPos, mNextArea, movedEvent);

            if (mArea == null) continue;

            if (mArea.contains(pPos)) {
                if(mArea.getArea().grow(-1, -1).getSurroundingCoordinates().contains(pPos)){
                    //log.info("monster might see us next tick, turning on LOS");
                    monster.setLOS(true);
                }else if(mArea.getArea().getSurroundingCoordinates().contains(pPos)){
                    //log.info("monster might see us next tick, turning on LOS");
                    monster.setLOS(true);
                }else{
                    //log.info("monster won't see us next tick, turning off LOS");
                    monster.setLOS(false);
                }
            } else if (!monsterInRange || !monsterHasLOS(bot, monster, mNextArea, pPos)) {
                if(movedEvent){
                    //log.info(monster.getName() + " doesn't have line of sight, checking next pos");
                    mNextArea = getMonsterArea(monster, monster.getNextPos());
                }else{
                    //log.info(monster.getName() + " doesn't have line of sight, checking next-next pos");
                    mNextArea = getMonsterArea(monster, getMonstersNextNextPos(bot, monster, false));
                }
//                log.info("pPos is: " + pPos);
//                log.info("mArea is: " + mArea);
                if (!monsterHasLOS(bot, monster, mNextArea, pPos)) {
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

    private Area getMonstersNextArea(Monster monster){
        Area mNextArea = getMonsterArea(monster, monster.getNextPos());
        if(monster.isMoving()){
            mNextArea = mNextArea.getArea().grow(1, 1);
        }
        return mNextArea;
    }

    private boolean isMonsterInRange(Monster monster, Coordinate pPos, Area mNextArea, boolean movedEvent){
        if(mNextArea == null) return false;

        int monsterAttackRange = monster.getAttackRange();
        Area mNextAttackArea = getMonsterNextAttackArea(movedEvent, pPos, mNextArea, monsterAttackRange);
        if(mNextAttackArea == null) return false;

        return checkIfMonstersInRange(monster, pPos, mNextAttackArea, monsterAttackRange);
    }

    private boolean checkIfMonstersInRange(Monster monster, Coordinate pPos, Area mNextAttackArea, int monsterAttackRange){
        if(mNextAttackArea.getArea() == null) return false;

        boolean monsterInRange;
        if(monsterAttackRange == 1){
            if(!findAreaAdjacentCoords(monster.getCurrentPos(), monster.getCurrentPos().getArea(), monster.getLength()).contains(pPos)){
                monsterInRange = monster.isLOS() && (mNextAttackArea.getArea().grow(-1, -1).contains(pPos) || findAreaAdjacentCoords(monster.getNextPos(), mNextAttackArea.getArea().grow(-1, -1), monster.getLength()).contains(pPos));
            }else{
                monsterInRange = true;
            }
        }else{
            monsterInRange = monster.isLOS() && mNextAttackArea.contains(pPos);
        }
        return monsterInRange;
    }

    private Area getMonsterNextAttackArea(boolean movedEvent, Coordinate pPos, Area mNextArea, int monsterAttackRange) {
        if(mNextArea.getArea() == null) return null;
        Player player = Players.getLocal();
        if(player == null) return null;

        Area mAttackArea;
        if(movedEvent){
            Coordinate lastPos = player.getPosition();
            Coordinate mNearest = nearestCoordinate(bot, new ArrayList<>(mNextArea.getCoordinates()));
            double distFromMonsterBefore = Distance.between(lastPos, mNearest);
            double distFromMonsterAfter = Distance.between(pPos, mNearest);
            if(distFromMonsterAfter < distFromMonsterBefore){
                if(Traversal.isRunEnabled()){
                    mAttackArea = mNextArea.getArea().grow(monsterAttackRange + 2, monsterAttackRange + 2);
                }else{
                    mAttackArea = mNextArea.getArea().grow(monsterAttackRange + 1, monsterAttackRange + 1);
                }
            }else{
                mAttackArea = mNextArea.getArea().grow(monsterAttackRange, monsterAttackRange);
            }
        }else{
            mAttackArea = mNextArea.getArea().grow(monsterAttackRange, monsterAttackRange);
        }
        return mAttackArea;
    }

    public void updateLocalTiles() {
        updateSpotTilesAndGameObjects();
        UpdateProjectiles();
    }

    //Increments the attack cycle ticks of all monsters
    public void incrementCounters() {
        updateDeadMonsterTicks();
        updateLiveMonsterCounters();
    }

    private void updateDeadMonsterTicks() {
        List<Monster> deadMonsters = new ArrayList<>(bot.getCombatVariables().getDeadMonsters());
        deadMonsters.forEach(monster -> monster.setDeathTicks(monster.getDeathTicks() + 1));
    }

    private void updateLiveMonsterCounters() {
        List<Monster> monsters = getAvailableMonsters(bot);
        monsters.forEach(this::updateMonsterCounters);
    }

    private void updateMonsterCounters(Monster monster) {
        decrementAttackTicks(monster);
        updateIgnoreStatus(monster);
        updateJalAkStatus(monster);
    }

    private void decrementAttackTicks(Monster monster) {
        monster.setTicks(Math.max(-1, monster.getTicks() - 1));
    }

    private void updateIgnoreStatus(Monster monster) {
        if (monster.getIgnore()) {
            monster.setIgnoreTicks(monster.getIgnoreTicks() + 1);
            if (monster.getIgnoreTicks() > 3) {
                monster.setIgnore(false);
                monster.setIgnoreTicks(0);
            }
        }
    }

    private void updateJalAkStatus(Monster monster) {
        if (!Objects.equals(convertName(monster.getName()), "JAL_AK")) {
            return;
        }

        toggleJalAkAlternate(monster);

        if (monster.isLOS()) {
            handleJalAkInLOS(monster);
        } else {
            handleJalAkOutOfLOS(monster);
        }

        if(monster.getLOSTicks() == 1 && monster.getLastLOSTicks() == 0){
            overrideJalAkPrayer(monster);
        }
    }

    private void handleJalAkInLOS(Monster monster) {
        if (monster.getTicks() == 3 || monster.getTicks() <= -1) {
            overrideJalAkPrayer(monster);
        }
        monster.setLOSTicks(monster.getLOSTicks() + 1);
        monster.setLastLOSTicks(0);
    }

    private void handleJalAkOutOfLOS(Monster monster) {
        monster.setLastLOSTicks(monster.getLastLOSTicks() + 1);
        monster.setLOSTicks(0);
    }

    private void toggleJalAkAlternate(Monster monster) {
        monster.setAlternate(monster.getAlternate() == 1 ? 2 : 1);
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

    private void checkForMonsters() {
        updateDeadMonsters();
        cleanupMonsterLists();
        addNewMonsters();
    }

    private void updateDeadMonsters() {
        for(Monster monster : bot.getCombatVariables().getMonsters()) {
            if(!monster.isAlive()) {
                Monster deadMonster = new Monster();
                deadMonster.setAlive(false);
                deadMonster.setDeathTicks(0);
                deadMonster.setIndex(monster.getIndex());
                deadMonster.setMonster(monster.getMonster());
                bot.getCombatVariables().getDeadMonsters().add(deadMonster);
            }
        }

//        if(bot.getCombatVariables().getMonsters().isEmpty()) {
//            bot.getCombatVariables().setDeadMonsters(new ArrayList<>());
//        }

        bot.getCombatVariables().getDeadMonsters().forEach((m) -> log.info("Dead monster index: {}", m.getIndex()));
        bot.getCombatVariables().getDeadMonsters().forEach((m) -> log.info("Dead monster ticks: {}", m.getDeathTicks()));
    }

    private void cleanupMonsterLists() {
        bot.getCombatVariables().getMonsters().removeIf(m -> !CombatUtils.isValidMonster(m));
        bot.getCombatVariables().getDeadMonsters().removeIf(m -> !CombatUtils.isValidMonster(m));
    }

    private void addNewMonsters() {
        Player player = Players.getLocal();
        if(player == null) return;

        ArrayList<Npc> newMonsters = new ArrayList<>(Npcs.newQuery()
                .actions("Disturb", "Attack")
                .within(Players.getLocal().getServerPosition().getArea().grow(40, 40))
                .results());

        List<Integer> existingMonsterIndexes = getMonsterIndexes(bot.getCombatVariables().getMonsters());
        List<Integer> deadMonsterIndexes = getMonsterIndexes(bot.getCombatVariables().getDeadMonsters());
        newMonsters.removeIf(m -> shouldFilterMonster(m, existingMonsterIndexes, deadMonsterIndexes));
        for (Npc newMonster : newMonsters) {
            if (newMonster.getName() != null) {
                try {
                    Monster monster = createNewMonster(newMonster);
                    setupMonsterAlternates(monster);
                    monster.setLOSTicks(0);
                    monster.setLastLOSTicks(0);
                    bot.getCombatVariables().getMonsters().add(monster);
                } catch(NullPointerException e) {
                    continue;
                }
            }
        }
    }

    private List<Integer> getMonsterIndexes(ArrayList<Monster> monsters) {
        return monsters.stream()
                .map(Monster::getIndex)
                .collect(Collectors.toList());
    }

    private boolean shouldFilterMonster(Npc monster, List<Integer> existingIds, List<Integer> deadIds) {
        return
                monster.getName() == null ||
                deadIds.contains(monster.getIndex()) ||
                existingIds.contains(monster.getIndex()) ||
                (MonstersData.getMonster(monster.getName()) != null &&
                MonstersData.getMonster(monster.getName()).getDeathId() != null &&
                MonstersData.getMonster(monster.getName()).getDeathId() == monster.getAnimationId()) ||
                (monster.getHealthGauge() != null && monster.getHealthGauge().getCurrentWidth() == 0);
    }

    private void setupMonsterAlternates(Monster monster) {
//        if(convertName(monster.getName()).equals("JAL_AK")) {
//            int wave = bot.getCombatVariables().getEventCounter();
//            monster.setAlternate(wave <= 33 ? 2 : (wave >= 35 && wave <= 66 ? 1 : 0));
//        } else {
            monster.setAlternate(0);
//        }
    }

    // Adds monster flags
    // Adds dangerous melee flags
    public void checkForMonsterTiles() {
        List<Monster> monsters = CombatUtils.getAvailableTaskMonsters(bot);

        ArrayList<Coordinate> bit25Coordinates = new ArrayList<>();
        ArrayList<Coordinate> bit26Coordinates = new ArrayList<>();
        //TODO check if this interferes with GG
        for (Monster monster : monsters) {
            int mTicks = monster.getTicks();
            bit25Coordinates.addAll(monster.getArea().getCoordinates());
            if (isAOEAttack(monster, monster.getNpc().getAnimationId())){
                bit26Coordinates.addAll(monster.getArea().getArea().grow(1, 1).getCoordinates());
            }else if((monster.getRiskyMelee(bot) && mTicks < 2)){
                bit26Coordinates.addAll(monster.getArea().getArea().grow(1, 1).getCoordinates());
            }
            if (monster.isTrample()) {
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
    public void UpdateProjectiles() {
        clearOldProjectiles();
        removeOldCollisionFlags(27);
        addProjectileCollisionFlags();
    }

    public void removeOldCollisionFlags(int flag){
        int[][] collisionFlags = bot.getCombatVariables().getCollisionFlags();
        Coordinate sceneBase = bot.getCombatVariables().getSceneBase();
        for (int x = 0; x < 104; x++) {
            for (int y = 0; y < 104; y++) {
                Coordinate pos = new Coordinate(sceneBase.getX() + x, sceneBase.getY() + y, sceneBase.getPlane());
                if (((collisionFlags[x][y] >> 27) & 1) == 1) {
                        addOrRemoveCollisionFlags(pos, 27, false);
                }
            }
        }
    }

    public void addProjectileCollisionFlags() {
        ArrayList<Projectile> dangerousProjectiles = new ArrayList<>(bot.getCombatVariables().getDangerousProjectiles());
        for(Projectile p : dangerousProjectiles){
            int projectileId = getProjectileType(p.getDefinition().getId());
            Coordinate projectilePosition = p.getPosition();
            int radius = 1;

            if(projectileId == 1) radius = 2;
            if(projectileId == 2) radius = 3;


            CombatPathing path = new CombatPathing(bot);
            Coordinate futureProjectilePosition = path.generatePath(
                            projectilePosition,
                            Players.getLocal().getPosition(), false, true
            ).get(0);

            futureProjectilePosition.getArea().grow(radius - 1, radius - 1)
                    .getCoordinates()
                    .forEach(c -> addOrRemoveCollisionFlags(c, 27, true));
        }
    }



    public void clearOldProjectiles() {
        ArrayList<Projectile> dangerousProjectiles = new ArrayList<>(bot.getCombatVariables().getDangerousProjectiles());
        for(Projectile p : dangerousProjectiles){
            if(!p.isValid()){
                bot.getCombatVariables().getDangerousProjectiles().remove(dangerousProjectiles.indexOf(p));
            }
        }
    }

    public void checkForAttacks(boolean movedEvent, boolean futureMovement, Coordinate futurePos) {
        Coordinate playerPosition = getPlayerPosition(futureMovement, futurePos);
        List<Monster> targetingMonsters = CombatUtils.getAvailableMonstersTargetingPlayer(bot, Players.getLocal());

        findPrimaryPrayerTarget(targetingMonsters, playerPosition, movedEvent);

        if (prayerTarget == null) {
            findSecondaryPrayerTarget(targetingMonsters);
        }
    }

    private Coordinate getPlayerPosition(boolean futureMovement, Coordinate futurePos) {
        Player player = Players.getLocal();
        if(player == null) return futurePos;

        return futureMovement ? futurePos : Players.getLocal().getServerPosition();
    }

    private void findPrimaryPrayerTarget(List<Monster> monsters, Coordinate playerPos, boolean movedEvent) {
        List<Integer> prayerPriority = bot.getCombatVariables().getPrayerPriority();
        int targetID = 0;

        for (Monster monster : monsters) {
            if (shouldSkipMonster(monster)) continue;

            if (isMonsterInAttackRange(monster, playerPos, movedEvent)) {
                targetID = updatePrayerTarget(monster, targetID, prayerPriority);
            }
        }
    }

    private void findSecondaryPrayerTarget(List<Monster> monsters) {
        List<Integer> prayerPriority = bot.getCombatVariables().getPrayerPriority();
        int targetID = 0;

        for (Monster monster : monsters) {
            if (shouldSkipMonster(monster)) continue;

            if (
                    //COMMENTING THIS OUT FOR DUSK/DAWN TESTING
                    //!Objects.equals(bot.getSlayerVariables().getBoss().getKey(), "TZKAL_ZUK") ||
                    (Objects.equals(convertName(monster.getName()), "JAL_AK") &&
                    monster.getLastLOSTicks() <= 2)
            ) {
                targetID = updatePrayerTarget(monster, targetID, prayerPriority);
            }
        }
    }

    private boolean shouldSkipMonster(Monster monster) {
        return monster.getId() == 7691;
    }

    private boolean isMonsterInAttackRange(Monster monster, Coordinate playerPos, boolean movedEvent) {
        Area monsterArea = getMonsterArea(monster, monster.getNextPos());
        if (monster.isMoving()) {
            if(monsterArea.getArea() == null) return false;
            monsterArea = monsterArea.getArea().grow(1, 1);
        }

        Area attackArea = calculateAttackArea(monster, monsterArea, playerPos, movedEvent);
        return isInRange(monster, playerPos, attackArea) && hasLineOfSight(monster);
    }

    private Area calculateAttackArea(Monster monster, Area monsterArea, Coordinate playerPos, boolean movedEvent) {
        int range = monster.getAttackRange();

        if (movedEvent) {
            return calculateMovementAttackArea(monster, monsterArea, playerPos, range);
        }

        if(monsterArea.getArea() == null) return null;
        return monsterArea.getArea().grow(range, range);
    }

    private Area calculateMovementAttackArea(Monster monster, Area monsterArea, Coordinate playerPos, int range) {
        Player player = Players.getLocal();
        if(player == null) return null;

        Coordinate nearest = nearestCoordinate(bot, new ArrayList<>(monsterArea.getCoordinates()));
        Coordinate lastPos = player.getPosition();

        if (isMovingCloser(playerPos, lastPos, nearest)) {
            if(monsterArea.getArea() == null) return null;
            return monsterArea.getArea().grow(range + (Traversal.isRunEnabled() ? 2 : 1),
                    range + (Traversal.isRunEnabled() ? 2 : 1));
        }

        if(monsterArea.getArea() == null) return null;
        return monsterArea.getArea().grow(range, range);
    }

    private boolean isMovingCloser(Coordinate current, Coordinate last, Coordinate target) {
        return Distance.between(current, target) < Distance.between(last, target);
    }

    private boolean isInRange(Monster monster, Coordinate playerPos, Area attackArea) {
        if (monster.getAttackRange() == 1) {
            return checkMeleeRange(monster, playerPos, attackArea);
        }
        return monster.isLOS() && attackArea.contains(playerPos);
    }

    private boolean checkMeleeRange(Monster monster, Coordinate playerPos, Area attackArea) {
        if (!findAreaAdjacentCoords(monster.getCurrentPos(), monster.getCurrentPos().getArea(), monster.getLength()).contains(playerPos)) {
            return monster.isLOS() && (attackArea.getArea().grow(-1, -1).contains(playerPos) ||
                    findAreaAdjacentCoords(monster.getNextPos(), attackArea.getArea().grow(-1, -1), monster.getLength()).contains(playerPos));
        }
        return true;
    }

    private boolean hasLineOfSight(Monster monster) {
        return Objects.equals(convertName(monster.getName()), "JAL_AK") || monster.isLOS();
    }

    private int updatePrayerTarget(Monster monster, int currentTargetId, List<Integer> priorities) {
        if (shouldUpdatePrayerTarget(monster, currentTargetId, priorities)) {
            prayerTarget = monster.getNpc();
            return monster.getId();
        }
        return currentTargetId;
    }

    private boolean shouldUpdatePrayerTarget(Monster monster, int currentTargetId, List<Integer> priorities) {
        return isValidAttackTiming(monster) && hasHigherPriority(monster.getId(), currentTargetId, priorities);
    }

    private boolean isValidAttackTiming(Monster monster) {
        String name = convertName(monster.getName());

        if (Objects.equals(name, "TZTOK_JAD") || Objects.equals(name, "JALTOK_JAD")) {
            return monster.getTicks() == monster.getMonster().getAttackSpeed() - 2;
        }

        if (Objects.equals(name, "JAL_AK")) {
            return monster.getLastLOSTicks() == 2;
        }

        return monster.isLOS() && (monster.getTicks() == 1 || monster.getTicks() < 0);
    }

    public void checkForDefaultPrayer() {
        log.info("Checking for default prayer target");
        List<Monster> monsters = CombatUtils.getAvailableMonstersTargetingPlayer(bot, Players.getLocal());
//        monsters = monsters.stream().filter((m) -> !jal_nib.test(m) && !jal_mejRah.test(m) &&
//                !jal_ak.test(m) && !jal_ak_mini.test(m) && !jal_imKot.test(m) && !yt_hurKot.test(m)).toList();
        log.info("Monsters targeting player: {}", monsters.size());
        if(!monsters.isEmpty()){
            prayerTarget = monsters.get(0).getNpc();
        }
    }

    private boolean hasHigherPriority(int monsterId, int currentTargetId, List<Integer> priorities) {
        return (priorities.indexOf(monsterId) <= priorities.indexOf(currentTargetId)) ||
                (currentTargetId == 0);
    }

    public void checkForSpecialAttack() {
        SpriteItem weaponItem = Equipment.getItemIn(Equipment.Slot.WEAPON);
        if (weaponItem != null) {
            if (weaponItem.getDefinition() != null) {
                ItemsData.Item weapon = ItemsData.getItem(convertName(weaponItem.getDefinition().getName()));
                if (weapon.hasSpecialAttack()) {
                    if (Varps.getAt(300).getValue() >= weapon.getSpecialEnergy()) {
                        if (!SpecialAttack.isActivated()) {
                            //ONLY USE BLOWPIPE SPECIAL IF MISSING HP
                            if (Objects.equals(weapon.getName(), "TOXIC_BLOWPIPE") || Objects.equals(weapon.getName(), "BLAZING_BLOWPIPE")) {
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
        Prayer overheadPrayer = checkForOverheadPrayer();
        Prayer buffPrayer = checkForBuffPrayer();

        configurePrayers(overheadPrayer, buffPrayer);
    }

    public void configurePrayers(Prayer overheadPrayer, Prayer buffPrayer) {
        if(overheadPrayer != null && buffPrayer != null){
            bot.getCombatListener().setPrayers(new ArrayList<>(List.of(overheadPrayer, buffPrayer)));
        }else if(overheadPrayer != null) {
            bot.getCombatListener().setPrayers(new ArrayList<>(List.of(overheadPrayer)));
        }else if(buffPrayer != null) {
            bot.getCombatListener().setPrayers(new ArrayList<>(List.of(buffPrayer)));
        }else{
            bot.getCombatListener().setPrayers(new ArrayList<>(List.of()));
        }
        log.info("Prayers: {}", bot.getCombatListener().getPrayers());
    }

    public Prayer checkForBuffPrayer() {
        if (bot.getCombatVariables().getTarget() == null) return null;

        return getBuffPrayer(bot);
    }

    public Prayer checkForOverheadPrayer() {
        if (prayerTarget == null) return null;

        Monster prayerMonster = getPrayerMonster();
        if(prayerMonster == null) return null;

        int alternate = getMonsterAlternate(prayerMonster);

        return getOverheadPrayer(prayerMonster, alternate);
    }

    public Monster getPrayerMonster() {
        List<Monster> monsters = CombatUtils.getAvailableMonsters(bot);
        return monsters.stream().filter(
                        (m) -> prayerTarget.getIndex() == m.getIndex())
                .findAny().orElse(null);
    }

    public int getMonsterAlternate(Monster monster) {
        int alternate = monster.getAlternate();
        if((monster.getTicks() == 1 || monster.getLOSTicks() == 2 || monster.getLastLOSTicks() == 2) && monster.getPrayerOverride() == Prayer.PROTECT_FROM_MAGIC){
            alternate = 1;
        }
        if((monster.getTicks() == 1 || monster.getLOSTicks() == 2 || monster.getLastLOSTicks() == 2) && monster.getPrayerOverride() == Prayer.PROTECT_FROM_MISSILES){
            alternate = 2;
        }
        return alternate;
    }

    public Prayer getOverheadPrayer(Monster monster, int alternate) {
        return monster.getMonster()
                .getMonsterAlternatePrayer(
                        bot,
                        monster.getMonster(),
                        monster.getId(), alternate
                );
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
            log.info("combat event ticks:{}", bot.getCombatVariables().getCombatEventTicks());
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
        logMessageEvent(messageEvent);

        if (!isServerMessage(messageEvent)) return;

        handleServerMessage(bot, messageEvent.getMessage());
    }

    public void checkPhases(Bot bot) {
        List<Monster> monsters = CombatUtils.getAvailableMonsters(bot);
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

    public boolean getActive() {
        return isActive;
    }
}