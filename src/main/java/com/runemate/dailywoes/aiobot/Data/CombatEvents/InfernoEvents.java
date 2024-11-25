package com.runemate.dailywoes.aiobot.Data.CombatEvents;

import com.runemate.dailywoes.Bot;
import com.runemate.dailywoes.aiobot.Data.GameData.GameObjectsData;
import com.runemate.dailywoes.aiobot.Data.Monster;
import com.runemate.dailywoes.aiobot.Data.GameData.SpellsData;
import com.runemate.dailywoes.aiobot.Data.SettingsData.AttackStyles.AttackStyles;
import com.runemate.dailywoes.aiobot.Utils.CombatUtils;
import com.runemate.game.api.hybrid.entities.GameObject;
import com.runemate.game.api.hybrid.entities.Npc;
import com.runemate.game.api.hybrid.entities.Player;
import com.runemate.game.api.hybrid.input.direct.DirectInput;
import com.runemate.game.api.hybrid.local.Skill;
import com.runemate.game.api.hybrid.location.Area;
import com.runemate.game.api.hybrid.location.Coordinate;
import com.runemate.game.api.hybrid.location.navigation.Traversal;
import com.runemate.game.api.hybrid.region.GameObjects;
import com.runemate.game.api.hybrid.region.Npcs;
import com.runemate.game.api.hybrid.region.Players;
import com.runemate.game.api.hybrid.util.calculations.Distance;
import lombok.extern.log4j.Log4j2;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.function.BooleanSupplier;
import java.util.function.Predicate;

import static com.runemate.dailywoes.aiobot.Data.CombatEvents.CombatEvents.OFF_TICKING;
import static com.runemate.dailywoes.aiobot.Data.CombatEvents.TzKalZukEvents.FOLLOW_ZUK_SHIELD;
import static com.runemate.dailywoes.aiobot.Utils.CombatUtils.*;
import static com.runemate.dailywoes.aiobot.Utils.EventUtils.prepEventConditions;
import static com.runemate.dailywoes.aiobot.Utils.InfernoSpawnConditions.checkInfernoStartingCase;
import static com.runemate.dailywoes.aiobot.Utils.ItemUtils.checkPotion;
import static com.runemate.dailywoes.aiobot.Utils.PathingUtils.*;
import static com.runemate.dailywoes.aiobot.Utils.Utils.*;

@Log4j2
public enum InfernoEvents {

    MOVE_TO_SAFER_TILE {
        public boolean setEvent(Bot bot, Player player, List<Monster> monsters, GameObject nPillar) {
            int[][] collisionFlags = bot.getCombatVariables().getCollisionFlags();
            if(Objects.equals(player.getServerPosition(), bot.getCombatVariables().getN3Tile())) {
                if(((collisionFlags[bot.getCombatVariables().getN3Tile().getSceneOffset().getX()][bot.getCombatVariables().getN3Tile().getSceneOffset().getY()] >> 26) & 1) == 1){
                    return regularPath(bot, player, bot.getCombatVariables().getN2Tile(), true, true);
                }
            }
            if(Objects.equals(player.getServerPosition(), bot.getCombatVariables().getE3Tile())) {
                return regularPath(bot, player, bot.getCombatVariables().getE1Tile(), true, true);
            }
            if(Objects.equals(player.getServerPosition().getX(), bot.getCombatVariables().getE1Tile().getX() + 1)) {
                return regularPath(bot, player, bot.getCombatVariables().getE1Tile(), true, true);
            }
            else if(Objects.equals(player.getServerPosition(), bot.getCombatVariables().getW1Tile())) {
                return regularPath(bot, player, bot.getCombatVariables().getW2Tile(), true, true);
            }
            else if(Objects.equals(player.getServerPosition(), bot.getCombatVariables().getW3Tile())) {
                return regularPath(bot, player, bot.getCombatVariables().getW2Tile(), true, true);
            }
            return false;
        }
    },

    PRIORITY_TWO_SOUTH_OF_NORTH_PILLAR {
        public boolean setEvent(Bot bot, Player player, List<Monster> monsters, GameObject nPillar) {
            List<Monster> possibleTargets = new ArrayList<>();
            Coordinate safeTile = null;
            Monster target = null;

            int plane = Players.getLocal().getServerPosition().getPlane();
            Coordinate topRight = Coordinate.instance(new Coordinate(2277, 5350, plane));
            Coordinate bottomLeft = Coordinate.instance(new Coordinate(2273, 5349, plane));

            if(topRight == null) return false;
            if(bottomLeft == null) return false;
            Area southArea = new Area.Rectangular(bottomLeft, topRight);
            for(Monster monster : monsters){
                for(Coordinate c : monster.getArea().getCoordinates()){
                    if(southArea.contains(c)){
                        possibleTargets.add(monster);
                        break;
                    }
                }
            }

            if(possibleTargets.size() >= 2){
                for(Monster monster : possibleTargets){
                    if(bot.getCombatVariables().getMage().isEmpty()){
                        if(jal_xil.test(monster)){
                            target = monster;
                        }
                    }else{
                        if(jal_zek.test(monster)){
                            target = monster;
                        }
                    }
                }
            }

            if(target == null) return false;
            possibleTargets.remove(target);
            //log.info("target is: " + target);
            if(target.getCurrentPos().getX() > possibleTargets.get(0).getCurrentPos().getX()){
                safeTile = bot.getCombatVariables().getE2Tile();
            }if(target.getCurrentPos().getX() < possibleTargets.get(0).getCurrentPos().getX()){
                safeTile = bot.getCombatVariables().getNWBatTile();
            }

            int[][] collisionFlags = bot.getCombatVariables().getCollisionFlags();
            if(((collisionFlags[bot.getCombatVariables().getE2Tile().getSceneOffset().getX()][bot.getCombatVariables().getE2Tile().getSceneOffset().getY()] >> 26) & 1) == 1){
                safeTile = bot.getCombatVariables().getE62Tile();
            }

            if(safeTile == null) return false;
            if (!Objects.equals(player.getServerPosition(), safeTile)) {
                if(Objects.equals(safeTile, bot.getCombatVariables().getE2Tile()) || Objects.equals(safeTile, bot.getCombatVariables().getE62Tile())){
                    return regularPath(bot, player, safeTile, false, false);
                }else{
                    return regularPath(bot, player, safeTile, false, true);
                }
            }else{
                return false;
            }
        }
    },

    PRIORITY_SOUTH_AND_WEST {
        public boolean setEvent(Bot bot, Player player, List<Monster> monsters, GameObject nPillar) {
            Coordinate safeTile = null;

            int plane = Players.getLocal().getServerPosition().getPlane();
            Coordinate topRight = Coordinate.instance(new Coordinate(2276, 5350, plane));
            Coordinate bottomLeft = Coordinate.instance(new Coordinate(2274, 5347, plane));

            if(topRight == null) return false;
            if(bottomLeft == null) return false;
            Area southArea = new Area.Rectangular(bottomLeft, topRight);

            topRight = Coordinate.instance(new Coordinate(2273, 5353, plane));
            bottomLeft = Coordinate.instance(new Coordinate(2270, 5351, plane));

            if(topRight == null) return false;
            if(bottomLeft == null) return false;
            Area westArea = new Area.Rectangular(bottomLeft, topRight);

            for(Monster monster : monsters){
                if(bot.getCombatVariables().getMage().isEmpty() && bot.getCombatVariables().getRange().isEmpty()){
                    if(jal_imKot.test(monster)){
                        for(Coordinate c : monster.getArea().getCoordinates()){
                            if(westArea.contains(c)){
                                safeTile = bot.getCombatVariables().getN2Tile();
                                break;
                            }
                            if(southArea.contains(c)){
                                safeTile = bot.getCombatVariables().getE2Tile();
                                break;
                            }
                        }
                    }
                }
                else if(bot.getCombatVariables().getMage().isEmpty()){
                    if(jal_xil.test(monster)){
                        for(Coordinate c : monster.getArea().getCoordinates()){
                            if(westArea.contains(c)){
                                safeTile = bot.getCombatVariables().getN2Tile();
                                break;
                            }
                            if(southArea.contains(c)){
                                safeTile = bot.getCombatVariables().getE2Tile();
                                break;
                            }
                        }
                    }
                }else{
                    if(jal_zek.test(monster)){
                        for(Coordinate c : monster.getArea().getCoordinates()){
                            if(westArea.contains(c)){
                                safeTile = bot.getCombatVariables().getN2Tile();
                                break;
                            }
                            if(southArea.contains(c)){
                                safeTile = bot.getCombatVariables().getE2Tile();
                                break;
                            }
                        }
                    }
                }
            }

            if(!bot.getCombatVariables().getMage().isEmpty()){
                if(Objects.equals(safeTile, bot.getCombatVariables().getE2Tile())){
                    for(Monster monster : monsters){
                        if(jal_xil.test(monster)){
                            for(Coordinate c : monster.getArea().getCoordinates()){
                                if(southArea.contains(c)){
                                    return false;
                                }
                            }
                        }
                    }
                }
            }

            int[][] collisionFlags = bot.getCombatVariables().getCollisionFlags();
            if(((collisionFlags[bot.getCombatVariables().getE2Tile().getSceneOffset().getX()][bot.getCombatVariables().getE2Tile().getSceneOffset().getY()] >> 26) & 1) == 1){
                safeTile = bot.getCombatVariables().getE62Tile();
            }

            if(safeTile == null) return false;
            if (!Objects.equals(player.getServerPosition(), safeTile)) {
                if(Objects.equals(safeTile, bot.getCombatVariables().getE2Tile()) || Objects.equals(safeTile, bot.getCombatVariables().getE62Tile())){
                    return regularPath(bot, player, safeTile, false, false);
                }else{
                    return regularPath(bot, player, safeTile, false, true);
                }
            }else{
                return false;
            }
        }
    },

    PRIORITY_SOUTH_AND_EAST {
        public boolean setEvent(Bot bot, Player player, List<Monster> monsters, GameObject nPillar) {
            Coordinate safeTile = null;

            int plane = Players.getLocal().getServerPosition().getPlane();
            Coordinate topRight = Coordinate.instance(new Coordinate(2276, 5350, plane));
            Coordinate bottomLeft = Coordinate.instance(new Coordinate(2274, 5347, plane));

            if(topRight == null) return false;
            if(bottomLeft == null) return false;
            Area southArea = new Area.Rectangular(bottomLeft, topRight);

            topRight = Coordinate.instance(new Coordinate(2280, 5353, plane));
            bottomLeft = Coordinate.instance(new Coordinate(2277, 5351, plane));

            if(topRight == null) return false;
            if(bottomLeft == null) return false;
            Area eastArea = new Area.Rectangular(bottomLeft, topRight);

            for(Monster monster : monsters){
                if(bot.getCombatVariables().getMage().isEmpty()){
                    if(jal_xil.test(monster)){
                        for(Coordinate c : monster.getArea().getCoordinates()){
                            if(eastArea.contains(c)){
                                safeTile = bot.getCombatVariables().getN2Tile();
                                break;
                            }
                            if(southArea.contains(c)){
                                safeTile = bot.getCombatVariables().getW2Tile();
                                break;
                            }
                        }
                    }
                }else{
                    if(jal_zek.test(monster)){
                        for(Coordinate c : monster.getArea().getCoordinates()){
                            if(eastArea.contains(c)){
                                safeTile = bot.getCombatVariables().getN2Tile();
                                break;
                            }
                            if(southArea.contains(c)){
                                safeTile = bot.getCombatVariables().getW2Tile();
                                break;
                            }
                        }
                    }
                }
            }

            if(!bot.getCombatVariables().getMage().isEmpty()){
                if(Objects.equals(safeTile, bot.getCombatVariables().getW2Tile())){
                    for(Monster monster : monsters){
                        if(jal_xil.test(monster)){
                            for(Coordinate c : monster.getArea().getCoordinates()){
                                if(southArea.contains(c)){
                                    return false;
                                }
                            }
                        }
                    }
                }
            }

            if(safeTile == null) return false;
            if (!Objects.equals(player.getServerPosition(), safeTile)) {
                return regularPath(bot, player, safeTile, false, true);
            }else{
                return false;
            }
        }
    },

//    JAL_NIB_FIRST_FREEZE {
//        public boolean setEvent(Bot bot, Player player, List<Monster> monsters, GameObject nPillar) {
//            List<Npc> nibblers = Npcs.newQuery().ids(7691).results().stream().toList();
//
//            if(nibblers.size() > 0){
//                List<Coordinate> nibblerCoords = new ArrayList<>();
//                for(Npc n : nibblers){
//                    nibblerCoords.add(n.getServerPosition());
//                }
//
//                int index = -1;
//                int indexOneCount = -1;
//                int indexTwoCount = -1;
//                int indexThreeCount = -1;
//                int indexFourCount = -1;
//                int indexFiveCount = -1;
//                int indexSixCount = -1;
//                for(Coordinate c : nibblerCoords){
//                    if(c.getY() == nPillar.getPosition().getY() - 6) continue;
//                    int nibblerCount = 0;
//                    nibblerCount += nibblerCoords.stream().filter((c2) -> Objects.equals(c2, new Coordinate(c.getX()-1, c.getY()-1, c.getPlane()))).count();
//                    nibblerCount += nibblerCoords.stream().filter((c2) -> Objects.equals(c2, new Coordinate(c.getX()-1, c.getY(), c.getPlane()))).count();
//                    nibblerCount += nibblerCoords.stream().filter((c2) -> Objects.equals(c2, new Coordinate(c.getX()-1, c.getY()+1, c.getPlane()))).count();
//                    nibblerCount += nibblerCoords.stream().filter((c2) -> Objects.equals(c2, new Coordinate(c.getX(), c.getY()-1, c.getPlane()))).count();
//                    nibblerCount += nibblerCoords.stream().filter((c2) -> Objects.equals(c2, new Coordinate(c.getX(), c.getY(), c.getPlane()))).count();
//                    nibblerCount += nibblerCoords.stream().filter((c2) -> Objects.equals(c2, new Coordinate(c.getX(), c.getY()+1, c.getPlane()))).count();
//                    nibblerCount += nibblerCoords.stream().filter((c2) -> Objects.equals(c2, new Coordinate(c.getX()+1, c.getY()-1, c.getPlane()))).count();
//                    nibblerCount += nibblerCoords.stream().filter((c2) -> Objects.equals(c2, new Coordinate(c.getX()+1, c.getY(), c.getPlane()))).count();
//                    nibblerCount += nibblerCoords.stream().filter((c2) -> Objects.equals(c2, new Coordinate(c.getX()+1, c.getY()+1, c.getPlane()))).count();
//                    if(nibblerCount == 1) indexOneCount = nibblerCoords.indexOf(c);
//                    if(nibblerCount == 2) indexTwoCount = nibblerCoords.indexOf(c);
//                    if(nibblerCount == 3) indexThreeCount = nibblerCoords.indexOf(c);
//                    if(nibblerCount == 4) indexFourCount = nibblerCoords.indexOf(c);
//                    if(nibblerCount == 5) indexFiveCount = nibblerCoords.indexOf(c);
//                    if(nibblerCount == 6) indexSixCount = nibblerCoords.indexOf(c);
//                }
//                if(indexSixCount != -1) index = indexSixCount;
//                else if(indexFiveCount != -1) index = indexFiveCount;
//                else if(indexFourCount != -1) index = indexFourCount;
//                else if(indexThreeCount != -1) index = indexThreeCount;
//                else if(indexTwoCount != -1) index = indexTwoCount;
//                else index = indexOneCount;
//
//                if(index == -1) return false;
//                if((Skill.CONSTITUTION.getCurrentLevel() + 5 <= Skill.CONSTITUTION.getBaseLevel()) && easy_nibblers.contains(bot.getCombatVariables().getEventCounter())){
//                    return spellCastTarget(bot, player, nibblers.get(index), false, true);
//                }else{
//                    return spellCastTarget(bot, player, nibblers.get(index), true, false);
//                }
//            }else{
//                return false;
//            }
//        }
//    },

    JAL_NIB {
        public boolean setEvent(Bot bot, Player player, List<Monster> monsters, GameObject nPillar) {
            Coordinate bottomLeft = new Coordinate(nPillar.getPosition().getX() - 8, nPillar.getPosition().getY() - 5, nPillar.getPosition().getPlane());
            Coordinate topRight = new Coordinate(nPillar.getPosition().getX() - 1, nPillar.getPosition().getY() + 2, nPillar.getPosition().getPlane());
            Area.Rectangular safe = new Area.Rectangular(bottomLeft, topRight);

            List<Monster> nibblers = new ArrayList<>(monsters.stream().filter((m) -> m.getMonster() != null && m.getId() == 7691 && safe.contains(m.getCurrentPos())).toList());
            if(nibblers.size() > 0){
                List<Coordinate> nibblerCoords = new ArrayList<>();
                for(Monster n : nibblers){
                    nibblerCoords.add(n.getCurrentPos());
                }


                int index = -1;
                int indexOneCount = -1;
                int indexTwoCount = -1;
                int indexThreeCount = -1;
                for(Coordinate c : nibblerCoords){
                    if(c.getY() == nPillar.getPosition().getY() - 6) continue;
                    int nibblerCount = 0;
                    nibblerCount += nibblerCoords.stream().filter((c2) -> Objects.equals(c2, new Coordinate(c.getX()-1, c.getY()-1, c.getPlane()))).count();
                    nibblerCount += nibblerCoords.stream().filter((c2) -> Objects.equals(c2, new Coordinate(c.getX()-1, c.getY(), c.getPlane()))).count();
                    nibblerCount += nibblerCoords.stream().filter((c2) -> Objects.equals(c2, new Coordinate(c.getX()-1, c.getY()+1, c.getPlane()))).count();
                    nibblerCount += nibblerCoords.stream().filter((c2) -> Objects.equals(c2, new Coordinate(c.getX(), c.getY()-1, c.getPlane()))).count();
                    nibblerCount += nibblerCoords.stream().filter((c2) -> Objects.equals(c2, new Coordinate(c.getX(), c.getY(), c.getPlane()))).count();
                    nibblerCount += nibblerCoords.stream().filter((c2) -> Objects.equals(c2, new Coordinate(c.getX(), c.getY()+1, c.getPlane()))).count();
                    nibblerCount += nibblerCoords.stream().filter((c2) -> Objects.equals(c2, new Coordinate(c.getX()+1, c.getY()-1, c.getPlane()))).count();
                    nibblerCount += nibblerCoords.stream().filter((c2) -> Objects.equals(c2, new Coordinate(c.getX()+1, c.getY(), c.getPlane()))).count();
                    nibblerCount += nibblerCoords.stream().filter((c2) -> Objects.equals(c2, new Coordinate(c.getX()+1, c.getY()+1, c.getPlane()))).count();
                    if(nibblerCount == 1) indexOneCount = nibblerCoords.indexOf(c);
                    if(nibblerCount == 2) indexTwoCount = nibblerCoords.indexOf(c);
                    if(nibblerCount == 3) indexThreeCount = nibblerCoords.indexOf(c);
                }
                if(indexThreeCount != -1) index = indexThreeCount;
                else if(indexTwoCount != -1) index = indexTwoCount;
                else index = indexOneCount;

                if(index == -1) return false;
                else{
                    if((Skill.CONSTITUTION.getCurrentLevel() + 5 <= Skill.CONSTITUTION.getBaseLevel()) && easy_nibblers.contains(bot.getCombatVariables().getEventCounter())){
                        return spellCastTarget(bot, player, nibblers.get(index), false, true);
                    }else{
                        return spellCastTarget(bot, player, nibblers.get(index), true, false);
                    }
                }
            }else{
                return false;
            }
        }
    },

    JAL_AK_MINI_CLUMPED {
        public boolean setEvent(Bot bot, Player player, List<Monster> monsters, GameObject nPillar) {
            List<Monster> minisMonsters = new ArrayList<>();
            Monster target = null;
            if(monsters.stream().anyMatch((m) -> jal_ak_mini.test(m) && m.isAlive())){
                minisMonsters = monsters.stream().filter(jal_ak_mini).toList();
            }else{
                List<Npc> minis = Npcs.newQuery().ids(7694, 7695, 7696).results().stream().toList();
                if(minis.size() > 0){
                    for(Npc mini : minis){
                        try{
                            minisMonsters.add(createNewMonster(mini));
                        }catch(NullPointerException e){
                            return false;
                        }
                    }
                }
            }

            if(minisMonsters.size() != 0){
                boolean triple = false;
                for(Monster m : minisMonsters) {
                    Coordinate mPos = m.getCurrentPos();
                    Area mArea = mPos.getArea().grow(1, 1);
                    if(minisMonsters.stream().filter((mini) -> mArea.contains(m.getCurrentPos())).toList().size() == 3) {
                        triple = true;
                    }
                }

                if(triple){
                    for(Monster m : minisMonsters) {
                        Area mArea = m.getCurrentPos().getArea();
                        //Bursting the mage usually pulls you into a bad spot, they spawn with LOS true, so it might drag
                        if(m.getId() != 7694 && monsterHasLOS(bot, m, mArea, Players.getLocal().getServerPosition())){
                            target = m;
                            break;
                        }
                    }

                    if(target == null) return false;
                    //if(!nPillar.getPosition().getArea().grow(1, 1).contains(target.getCurrentPos())) return false;
                    return spellCastTarget(bot, player, target, false, true);
                }else{
                    bot.getCombatVariables().setCombatEventToggle(false);
                    bot.getCombatVariables().setCombatEvent(false);
                    return false;
                }
            }else{
                bot.getCombatVariables().setCombatEventToggle(false);
                bot.getCombatVariables().setCombatEvent(false);
                return false;
            }
        }
    },

    HEAL_OFF_ONLY_LOS_OR_LAST_MONSTER {
        public boolean setEvent(Bot bot, Player player, List<Monster> monsters, GameObject nPillar) {
            List<Monster> filteredMonsters = new ArrayList<>(monsters.stream().filter((m) -> m.getNpc() != null && m.isAlive() && !jal_nib.test(m)).toList());
            List<Monster> healableMonsters = new ArrayList<>(filteredMonsters.stream().filter((m) -> m.getNpc() != null && m.isAlive() && jal_ak_mini_no_mager.test(m) || jal_mejRah.test(m) || jal_imKot.test(m) || jal_xil.test(m) || jal_zek.test(m)).toList());
            List<Monster> possibleTargets = new ArrayList<>();
            Monster target = null;
            int targetID = 0;
            int count = 0;
            for(Monster m : filteredMonsters){
                if(m.isLOS()){
                    count++;
                }
                if(m.isLOS() && Distance.between(player, m.getCurrentPos()) <= 10){
                    possibleTargets.add(m);
                }
            }

            if(count >= 3) return false;

            for (Monster monster : possibleTargets) {
                if ((bot.getCombatVariables().getAttackPriority().indexOf(monster.getId()) <= bot.getCombatVariables().getAttackPriority().indexOf(targetID)) || (targetID == 0)) {
                    targetID = monster.getId();
                    target = monster;
                }
            }

            if(target == null) return false;
            if(Distance.between(player, target.getCurrentPos()) > 10) return false;
            if(getMonsterArea(target).contains(player.getServerPosition())) return false;

            int healThreshold = 15;
            if(!bot.getCombatVariables().isIgnoreNibblers() || monsters.stream().noneMatch((m) -> jal_nib.test(m) && m.isAlive())){
                healThreshold = 5;
            }

            if(jal_zek.test(target) && monsters.size() > 1){
                healThreshold = 15;
            }

            //todo fix blowpipe spec if theyre close enough
//            if(Varps.getAt(300).getValue() >= 500){
//                log.info("we can blowpipe spec");
//                bot.getCombatVariables().setCombatEventToggle(false);
//                bot.getCombatVariables().setCombatEvent(false);
//                return false;
//            }else
            if((Skill.CONSTITUTION.getCurrentLevel() + healThreshold <= Skill.CONSTITUTION.getBaseLevel()) && healableMonsters.contains(target)){
                return spellCastTarget(bot, player, target, false, true);
            }else if((Skill.CONSTITUTION.getCurrentLevel() + healThreshold <= Skill.CONSTITUTION.getBaseLevel()) && !healableMonsters.isEmpty() && filteredMonsters.size() == 1){
                return spellCastTarget(bot, player, healableMonsters.get(0), false, true);
            }else{
                bot.getCombatVariables().setCombatEventToggle(false);
                bot.getCombatVariables().setCombatEvent(false);
                return false;
            }
        }
    },

    IN_DANGER {
        @Override
        public boolean setEvent(Bot bot, Player player, List<Monster> monsters, GameObject nPillar) {
            List<Monster> filteredMonsters = new ArrayList<>(monsters.stream().filter((m) -> m.getNpc() != null && !m.getIgnore() && m.isAlive() && (jal_mejRah.test(m) || jal_imKot.test(m))).toList());
            Coordinate safeTile = null;

            //log.info("Filtered monsters are: " + filteredMonsters);

            for(Monster monster : filteredMonsters){
                Area mArea = monster.getArea();
                int monsterAttackRange = monster.getAttackRange();
                Area mAttackArea = mArea.getArea().grow(monsterAttackRange, monsterAttackRange);
//                if(jal_mejRah.test(monster)){
////                    log.info("Melee area is: " + monster.getArea());
////                    log.info("Melee adjacent area is: " + findAreaAdjacentCoords(monster.getCurrentPos(), monster.getArea(), monster.getLength()));
////                    log.info("Player server position is: " + player.getServerPosition());
////                    log.info("are we in danger? " + findAreaAdjacentCoords(monster.getCurrentPos(), monster.getArea(), monster.getLength()).contains(player.getServerPosition()));
//                }
//                if(jal_mejRah.test(monster) && monster.isLOS() && mAttackArea.contains(player)){
//                    if(monster.getCurrentPos().getY() <= nPillar.getPosition().getY() - 1){
////                        safeTile = bot.getCombatVariables().getSEBatTile();
////                        break;
////                    }else{
//                        safeTile = bot.getCombatVariables().getNWBatTile();
//                        break;
//                    }
//                }
                if(jal_imKot.test(monster)){
//                    log.info("Melee area is: " + monster.getArea());
//                    log.info("Melee adjacent area is: " + findAreaAdjacentCoords(monster.getCurrentPos(), monster.getArea(), monster.getLength()));
//                    log.info("Player server position is: " + player.getServerPosition());
//                    log.info("are we in danger? " + findAreaAdjacentCoords(monster.getCurrentPos(), monster.getArea(), monster.getLength()).contains(player.getServerPosition()));
                }
                if(jal_imKot.test(monster) && findAreaAdjacentCoords(monster.getCurrentPos(), monster.getArea(), monster.getLength()).contains(player.getServerPosition())){
                    if(monster.getCurrentPos().getX() >= nPillar.getPosition().getX() - 3 && monster.getCurrentPos().getY() >= nPillar.getPosition().getY() + 2){
                        safeTile = bot.getCombatVariables().getW2Tile();
                        break;
                    }else if(monster.getCurrentPos().getX() <= nPillar.getPosition().getX() - 4 && monster.getCurrentPos().getY() >= nPillar.getPosition().getY() - 3){
                        safeTile = bot.getCombatVariables().getSEBatTile();
                        break;
                    }else{
                        safeTile = bot.getCombatVariables().getNWBatTile();
                        break;
                    }
                }
            }

            if(safeTile == null) return false;
            if (!bot.getCombatVariables().isDurationEvent() && !Objects.equals(player.getServerPosition(), safeTile)) {
                return regularPath(bot, player, safeTile, true, true);
            } else {
                return false;
            }
        }
    },

    ATTACK_FAR_TARGET {
        @Override
        public boolean setEvent(Bot bot, Player player, List<Monster> monsters, GameObject nPillar) {
            List<Monster> filteredMonsters = new ArrayList<>(monsters.stream().filter((m) -> m.getNpc() != null && m.isAlive() && !jal_nib.test(m)).toList());
            int[][] collisionFlags = bot.getCombatVariables().getCollisionFlags();
            List<Monster> possibleTargets = new ArrayList<>();
            Coordinate safeTile = null;
            Monster target = null;
            int targetID = 0;

            Area safeRange = new Area.Rectangular(
                    new Coordinate(nPillar.getPosition().getX() - 12, nPillar.getPosition().getY(), nPillar.getPosition().getPlane()),
                    new Coordinate(nPillar.getPosition().getX() - 1, nPillar.getPosition().getY() + 2, nPillar.getPosition().getPlane())
            );

            for (Monster filteredMonster : filteredMonsters) {
                if (!filteredMonster.isLOS()) continue;

                Area mArea = filteredMonster.getArea().getArea().grow(5, 5);
                List<Coordinate> attackOptions = mArea.getCoordinates();
                attackOptions.removeAll(filteredMonster.getArea().getCoordinates());

                for(Coordinate c : attackOptions){
                    if(((collisionFlags[c.getSceneOffset().getX()][c.getSceneOffset().getY()] >> 26) & 1) == 1){
                        continue;
                    }
                    if(safeRange.contains(c)){
                        possibleTargets.add(filteredMonster);
                        if(safeTile == null || Distance.between(player, c) < Distance.between(player, safeTile)){
                            safeTile = c;
                        }
                    }
                }
                if(safeTile != null) break;
            }

            for (Monster monster : possibleTargets) {
                if ((bot.getCombatVariables().getAttackPriority().indexOf(monster.getId()) <= bot.getCombatVariables().getAttackPriority().indexOf(targetID)) || (targetID == 0)) {
                    targetID = monster.getId();
                    target = monster;
                }
            }

            bot.getCombatVariables().setCombatEventCase(0);
            bot.getCombatVariables().setCombatEvent(true);
            bot.getCombatVariables().setPriorityOverride(false);

            if(target == null) return false;
            if(areWeNotUsingCorrectEquipment(bot, player, target, false)) return false;

            if(!Objects.equals(player.getServerPosition(), safeTile)){
                return regularPath(bot, player, safeTile, false, true);
            }else{
                bot.getCombatVariables().setPriorityOverride(true);
                bot.getCombatVariables().setCombatEvent(false);
                bot.getCombatVariables().setTarget(target);
                log.info("Set priority override to true");
                return true;
            }
        }
    },

    ATTACK_IN_SIGHT {

        @Override
        public boolean setEvent(Bot bot, Player player, List<Monster> monsters, GameObject nPillar) {
            if(bot.getCombatVariables().getDIAttack() > 0) return false;
            List<Monster> filteredMonsters = new ArrayList<>(monsters.stream().filter((m) -> m.getNpc() != null && m.isAlive() && !jal_nib.test(m)).toList());
            //List<Monster> meleeMonsters = new ArrayList<>(monsters.stream().filter((m) -> m.getNpc() != null && m.isAlive() && jal_imKot.test(m)).toList());
            List<Monster> possibleTargets = new ArrayList<>();
            Monster target = null;
            int targetID = 0;

            for (Monster filteredMonster : filteredMonsters) {
                Area mArea = getMonsterArea(filteredMonster);
                if(mArea == null) continue;
                if (!filteredMonster.isLOS()) continue;
                if (!monsterHasLOS(bot, filteredMonster, mArea, player.getServerPosition())) continue;
                Area safeRange = Players.getLocal().getArea().grow(5, 5);

                for(Coordinate c : mArea.getCoordinates()){
                    if(safeRange.contains(c)) possibleTargets.add(filteredMonster);
                }
            }

            for (Monster monster : possibleTargets) {
                if(monster.getId() == 7692 && monster.getArea().getArea().grow(4, 4).contains(player)){
                    target = monster;
                    break;
                }else if(monster.getId() == 7697 && monster.getArea().getArea().grow(1, 1).contains(player)){
                    target = monster;
                    break;
                } else if ((bot.getCombatVariables().getAttackPriority().indexOf(monster.getId()) <= bot.getCombatVariables().getAttackPriority().indexOf(targetID)) || (targetID == 0)) {
                    targetID = monster.getId();
                    target = monster;
                }
            }

            bot.getCombatVariables().setCombatEventCase(0);
            bot.getCombatVariables().setCombatEvent(true);
            bot.getCombatVariables().setPriorityOverride(false);

            if(target == null) return false;
            Area mArea = getMonsterArea(target);
            if(mArea == null) return false;
            if(mArea.contains(Players.getLocal().getServerPosition())) return false;
            if(areWeNotUsingCorrectEquipment(bot, player, target, false)) return false;
            bot.getCombatVariables().setPriorityOverride(true);
            bot.getCombatVariables().setCombatEvent(false);
            bot.getCombatVariables().setTarget(target);
            log.info("Set priority override to true");
            return true;
        }
    },

    MONSTERS_SOUTH_OR_WEST_OF_NORTH_PILLAR_POSITIONING {
        @Override
        public boolean setEvent(Bot bot, Player player, List<Monster> monsters, GameObject nPillar) {
            List<Monster> filteredMonsters = new ArrayList<>(monsters.stream().filter((m) -> m.getNpc() != null && m.isAlive() && !jal_nib.test(m)).toList());

            Coordinate safeTile;
            safeTile = bot.getCombatVariables().getN2Tile();

            if(checkInfernoStartingCase(bot, player) != 5 || safeHealOrNibblersCheck(monsters, false)){
                //Movement Condition 2: If spawns are west && not close enough to hit, go to E
                //safeTile = condition2(filteredMonsters, nPillar, safeTile, bot.getCombatVariables().getE2Tile());
                safeTile = condition1(filteredMonsters, nPillar, safeTile, bot.getCombatVariables().getE2Tile());
                if(!Objects.equals(safeTile, bot.getCombatVariables().getE2Tile())){
                    safeTile = condition2(filteredMonsters, nPillar, safeTile, bot.getCombatVariables().getN3Tile());
                }

                if(Objects.equals(safeTile, bot.getCombatVariables().getE2Tile()) || Objects.equals(safeTile, bot.getCombatVariables().getN3Tile())){
                    if(Objects.equals(safeTile, player.getServerPosition())){
                        log.info("Checking for ATTACK_IN_SIGHT Event.");
                        if (ATTACK_IN_SIGHT.setEvent(bot, player, monsters, nPillar)) return true;
                    }
                }
            }

            if(Objects.equals(safeTile, bot.getCombatVariables().getE2Tile())){
                int[][] collisionFlags = bot.getCombatVariables().getCollisionFlags();
                if(((collisionFlags[bot.getCombatVariables().getE2Tile().getSceneOffset().getX()][bot.getCombatVariables().getE2Tile().getSceneOffset().getY()] >> 26) & 1) == 1){
                    safeTile = bot.getCombatVariables().getE62Tile();
                }
            }

            if(!Objects.equals(safeTile, bot.getCombatVariables().getN3Tile()) && !Objects.equals(safeTile, bot.getCombatVariables().getE2Tile()) && !Objects.equals(safeTile, bot.getCombatVariables().getE62Tile())){
                    //If filtered monsters occupy the south wall, continue to next events
                if (bot.getCombatVariables().isSouth()) {
                    if(
                            bot.getCombatVariables().getOccupied().contains(new Coordinate(nPillar.getPosition().getX() - 1, nPillar.getPosition().getY() - 1, nPillar.getPosition().getPlane())) ||
                                    bot.getCombatVariables().getOccupied().contains(new Coordinate(nPillar.getPosition().getX(), nPillar.getPosition().getY() - 1, nPillar.getPosition().getPlane())) ||
                                    bot.getCombatVariables().getOccupied().contains(new Coordinate(nPillar.getPosition().getX() + 1, nPillar.getPosition().getY() - 1, nPillar.getPosition().getPlane()))
                    ){
                        log.info("we are south");
                        if (bot.getCombatVariables().getWaiting() < 10 || bot.getCombatVariables().getWaiting() > 14) {
                            log.info("s/w case 8");
                            return false;
                        } else {
                            log.info("s/w case 9");
                            safeTile = bot.getCombatVariables().getN2Tile();
                        }
                    }
                }

            }

            log.info("Safe tile is: " + safeTile);
            if (areWeNotUsingEventEquipment(bot, AttackStyles.INFERNO, false)) {
                bot.getCombatVariables().setCombatEvent(true);
                bot.getCombatVariables().setCombatEventCase(0);
                return true;
            }
            if (bot.getCombatVariables().getDICounter() >= bot.getConfig().DI_COUNTER_THRESHOLD) return true;
            if (!bot.getCombatVariables().isDurationEvent() && !Objects.equals(player.getServerPosition(), safeTile)) {
                if(Objects.equals(safeTile, bot.getCombatVariables().getE2Tile()) || Objects.equals(safeTile, bot.getCombatVariables().getE62Tile())){
                    return regularPath(bot, player, safeTile, false, false);
                }else{
                    return regularPath(bot, player, safeTile, false, true);
                }
            } else if (bot.getCombatVariables().getWaiting() >= 10 && bot.getCombatVariables().getWaiting() <= 14) {
                bot.getCombatVariables().setWaiting(bot.getCombatVariables().getWaiting() + 1);
                return regularPath(bot, player, bot.getCombatVariables().getN2Tile(), true, true);
            } else {
                return false;
            }
        }

        private Coordinate condition1(List<Monster> monsters, GameObject nPillar, Coordinate safeTile, Coordinate tile) {
            for (Monster monster : monsters) {
                if (monster.getCurrentPos() != null && monster.getLength() >= 3) {
                    if ((monster.getCurrentPos().getX() < nPillar.getPosition().getX() - 6) && (monster.getCurrentPos().getY() >= nPillar.getPosition().getY() - 2)) {
                        safeTile = tile;
                    }
                }
            }
            return safeTile;
        }

        private Coordinate condition2(List<Monster> monsters, GameObject nPillar, Coordinate safeTile, Coordinate tile) {
            for (Monster monster : monsters) {
                if (monster.getCurrentPos() != null && monster.getLength() >= 3) {
                    if (monster.getCurrentPos().getX() < nPillar.getPosition().getX() - 6) {
                        safeTile = tile;
                    }
                }
            }
            return safeTile;
        }
    },

    MONSTERS_SOUTH_OF_NORTH_PILLAR_PEEK {
        @Override
        public boolean setEvent(Bot bot, Player player, List<Monster> monsters, GameObject nPillar) {
            List<Monster> filteredMonsters = new ArrayList<>(monsters.stream().filter((m) -> m.getNpc() != null && m.isAlive() && !jal_nib.test(m)).toList());
            List<Integer> magerXValues = new ArrayList<>(Arrays.asList(nPillar.getPosition().getX() - 1, nPillar.getPosition().getX(), nPillar.getPosition().getX() + 1, nPillar.getPosition().getX() + 2));
            List<Integer> magerYValues = new ArrayList<>(Arrays.asList(nPillar.getPosition().getY() - 5));
            List<Integer> batXValues = new ArrayList<>(Arrays.asList(nPillar.getPosition().getX() - 1, nPillar.getPosition().getX(), nPillar.getPosition().getX() + 1, nPillar.getPosition().getX() + 2));
            List<Integer> batYValues = new ArrayList<>(Arrays.asList(nPillar.getPosition().getY() - 1));

            //Bat safe tile
            Coordinate batTile = new Coordinate((nPillar.getPosition().getX() - 1), (nPillar.getPosition().getY() + 4), nPillar.getPosition().getPlane());
            Coordinate nwTile = new Coordinate((nPillar.getPosition().getX() - 1), (nPillar.getPosition().getY() + 3), nPillar.getPosition().getPlane());
            Coordinate w2Tile = new Coordinate((nPillar.getPosition().getX() - 1), (nPillar.getPosition().getY() + 1), nPillar.getPosition().getPlane());
            Coordinate safeTile = nwTile;

            if(bot.getCombatVariables().isNorth() && Objects.equals(player.getServerPosition(), w2Tile)) {
                bot.getCombatVariables().setCombatEventCase(0);
                return false;
            }

            if (bot.getCombatVariables().isSouth()) {
                if(!(
                        bot.getCombatVariables().getOccupied().contains(new Coordinate(nPillar.getPosition().getX() - 1, nPillar.getPosition().getY() - 1, nPillar.getPosition().getPlane())) ||
                                bot.getCombatVariables().getOccupied().contains(new Coordinate(nPillar.getPosition().getX(), nPillar.getPosition().getY() - 1, nPillar.getPosition().getPlane())) ||
                                bot.getCombatVariables().getOccupied().contains(new Coordinate(nPillar.getPosition().getX() + 1, nPillar.getPosition().getY() - 1, nPillar.getPosition().getPlane()))
                        )){
                    bot.getCombatVariables().setCombatEventCase(0);
                    return true;
                }
            }

            //Movement condition: Move to bat tile when there are bats or blobs
            Predicate<Coordinate> magerConditional = (c) -> magerXValues.contains(c.getX()) && magerYValues.contains(c.getY());
            Predicate<Coordinate> batConditional = (c) -> batXValues.contains(c.getX()) && batYValues.contains(c.getY());

            return handlePeekEvent(bot, player, filteredMonsters, safeTile, nwTile, batTile, w2Tile, magerConditional, batConditional);
        }
    },

    MONSTERS_SOUTH_OF_NORTH_PILLAR_ATTACK {
        @Override
        public boolean setEvent(Bot bot, Player player, List<Monster> monsters, GameObject nPillar) {
            Coordinate hideTile = new Coordinate(nPillar.getPosition().getX() + 1, nPillar.getPosition().getY() + 3, nPillar.getPosition().getPlane());
            Coordinate attackTile1 = new Coordinate(nPillar.getPosition().getX() - 1, nPillar.getPosition().getY() - 1, nPillar.getPosition().getPlane());
            Coordinate attackTile2 = new Coordinate(nPillar.getPosition().getX(), nPillar.getPosition().getY() - 1, nPillar.getPosition().getPlane());
            Coordinate magerAttackTile1 = new Coordinate(nPillar.getPosition().getX() - 1, nPillar.getPosition().getY() - 4, nPillar.getPosition().getPlane());
            Coordinate magerAttackTile2 = new Coordinate(nPillar.getPosition().getX(), nPillar.getPosition().getY() - 4, nPillar.getPosition().getPlane());
            return attackAfterPeeking(bot, player, monsters, hideTile, attackTile1, attackTile2, magerAttackTile1, magerAttackTile2, false);
        }
    },

    JAL_NIB_SAFELY_WEST_PILLAR {
        public boolean setEvent(Bot bot, Player player, List<Monster> monsters, GameObject nPillar) {
            Coordinate safeTile = new Coordinate((nPillar.getPosition().getX() - 3), (nPillar.getPosition().getY() + 1), nPillar.getPosition().getPlane());
            if(bot.getCombatVariables().getC33CountRange() > 2){
                bot.getCombatVariables().setIgnoreNibblers(true);
                return false;
            }
            //List<Integer> safeYValues = new ArrayList<>(Arrays.asList(nPillar.getPosition().getY() + 2, nPillar.getPosition().getY() + 1, nPillar.getPosition().getY(), nPillar.getPosition().getY() - 1, nPillar.getPosition().getY() - 2));

            for (Monster nibbler : monsters.stream().filter((m) -> m.getNpc() != null && m.getId() == 7691).toList()) {
                if ((nibbler.getCurrentPos().getX() >= nPillar.getPosition().getX() - 12 && (nibbler.getCurrentPos().getX() <= nPillar.getPosition().getX() - 9))) {
                    return handleNibblerActions(bot, player, nibbler, safeTile, bot.getCombatVariables().getC33CountRange());
                }
            }
            return false;
        }
    },

    JAL_NIB_RISKY_WEST_PILLAR {
        public boolean setEvent(Bot bot, Player player, List<Monster> monsters, GameObject nPillar) {
            Coordinate safeTile = new Coordinate((nPillar.getPosition().getX() - 5), (nPillar.getPosition().getY()), nPillar.getPosition().getPlane());
//            if(bot.getCombatVariables().getC33Count() > 2 || bot.getCombatVariables().getS62Count() > 2){
//                bot.getCombatVariables().setIgnoreNibblers(true);
//                return false;
//            }
            List<Integer> safeYValues = new ArrayList<>(Arrays.asList(nPillar.getPosition().getY() + 2, nPillar.getPosition().getY() + 1, nPillar.getPosition().getY(), nPillar.getPosition().getY() - 1, nPillar.getPosition().getY() - 2));
            for (Monster nibbler : monsters.stream().filter((m) -> m.getNpc() != null && m.getId() == 7691).toList()) {
                if (nibbler.getCurrentPos().getX() < nPillar.getPosition().getX() - 13 && safeYValues.contains(nibbler.getCurrentPos().getY())) {
                    return handleNibblerActions(bot, player, nibbler, safeTile, bot.getCombatVariables().getC33Count());
                }
            }
            return false;
        }
    },

    JAL_NIB_SAFELY_SOUTH_PILLAR {
        public boolean setEvent(Bot bot, Player player, List<Monster> monsters, GameObject nPillar) {
            if(bot.getCombatVariables().getC33CountRange() > 2){
                bot.getCombatVariables().setIgnoreNibblers(true);
                return false;
            }
            //List<Integer> safeXValues = new ArrayList<>(Arrays.asList(nPillar.getPosition().getX() - 5, nPillar.getPosition().getX() - 6, nPillar.getPosition().getX() - 7));
            for (Monster nibbler : monsters.stream().filter((m) -> m.getNpc() != null && m.getId() == 7691).toList()) {
                if ((nibbler.getCurrentPos().getY() <= nPillar.getPosition().getY() - 7 && nibbler.getCurrentPos().getY() >= nPillar.getPosition().getY() - 8)) {
                    return handleNibblerActions(bot, player, nibbler, bot.getCombatVariables().getW2Tile(), bot.getCombatVariables().getC33CountRange());
                }
            }
            return false;
        }
    },

    JAL_NIB_RISKY_SOUTH_PILLAR {
        public boolean setEvent(Bot bot, Player player, List<Monster> monsters, GameObject nPillar) {
//            if(bot.getCombatVariables().getC33Count() > 2 || bot.getCombatVariables().getS62Count() > 2){
//                bot.getCombatVariables().setIgnoreNibblers(true);
//                return false;
//            }
            List<Integer> safeXValues = new ArrayList<>(Arrays.asList(nPillar.getPosition().getX() - 5, nPillar.getPosition().getX() - 6, nPillar.getPosition().getX() - 7));
            for (Monster nibbler : monsters.stream().filter((m) -> m.getNpc() != null && m.getId() == 7691).toList()) {
                if (safeXValues.contains(nibbler.getCurrentPos().getX()) && nibbler.getCurrentPos().getY() < nPillar.getPosition().getY() - 9) {
                    return handleNibblerActions(bot, player, nibbler, bot.getCombatVariables().getC33Tile(), bot.getCombatVariables().getC33Count());
                }
            }
            return false;
        }
    },

    FREEZE_JAL_IMKOT {
        public boolean setEvent(Bot bot, Player player, List<Monster> monsters, GameObject nPillar) {
            List<Monster> meleeMonsters = new ArrayList<>(monsters.stream().filter((m) -> m.getNpc() != null && jal_imKot.test(m)).toList());
            Monster target = null;

            for(Monster monster : meleeMonsters){
                if(!monster.isFrozen()){
                    if(monster.getCurrentPos().getX() < nPillar.getPosition().getX() - 3){
                        target = monster;
                        monster.setFrozen(true);
                    }else if(
                            player.getServerPosition().getX() < nPillar.getPosition().getX() - 4 &&
                                    monster.getCurrentPos().getX() < nPillar.getPosition().getX()
                    ){
                        target = monster;
                        monster.setFrozen(true);
                    }
                }
            }

            if(target == null) return false;
            return spellCastTarget(bot, player, target, true, false);
        }
    },

    JAL_NIB_SAFELY_NORTH_PILLAR {
        public boolean setEvent(Bot bot, Player player, List<Monster> monsters, GameObject nPillar) {
            List<Monster> magers = new ArrayList<>(monsters.stream().filter(jal_zek).toList());
            Coordinate safeTile;
//            if(magers.size() > 0 && magers.get(0).getCurrentPos().getX() >= nPillar.getPosition().getX() + 3 && magers.get(0).getCurrentPos().getY() > nPillar.getPosition().getY() - 2){
//                safeTile = bot.getCombatVariables().getW2Tile();
//            }else{
//                safeTile = bot.getCombatVariables().getNNibTile();
//            }
            if(checkInfernoStartingCase(bot, player) == 0 || checkInfernoStartingCase(bot, player) == 5){
                safeTile = bot.getCombatVariables().getNibTile();
            }else if(checkInfernoStartingCase(bot, player) == 4){
                return false;
            }else{
                safeTile = bot.getCombatVariables().getW2Tile();
            }

            List<Integer> safeXValues = new ArrayList<>(Arrays.asList(nPillar.getPosition().getX() - 1, nPillar.getPosition().getX() - 2, nPillar.getPosition().getX() - 3, nPillar.getPosition().getX() - 4, nPillar.getPosition().getX() - 5, nPillar.getPosition().getX() - 6));
            List<Integer> safeYValues = new ArrayList<>(Arrays.asList(nPillar.getPosition().getY() + 2, nPillar.getPosition().getY() + 1, nPillar.getPosition().getY(), nPillar.getPosition().getY() - 1, nPillar.getPosition().getY() - 2, nPillar.getPosition().getY() - 3));

            //this will prioritize nibblers that are closer to the pillar
            Monster target = null;
            for (Integer safeXValue : safeXValues) {
                if(target != null) break;
                for (Monster nibbler : monsters.stream().filter((m) -> m.getNpc() != null && m.getId() == 7691).toList()) {
                    if (nibbler.getCurrentPos().getX() == safeXValue && safeYValues.contains(nibbler.getCurrentPos().getY())) {
                        target = nibbler;
                        break;
                    }
                }
            }

            if(target == null) return false;
            if (!Objects.equals(player.getServerPosition(), safeTile)) {
                return regularPath(bot, player, safeTile, false, true);
            }else{
                return spellCastTarget(bot, player, target, true, false);
            }
        }
    };

    public abstract boolean setEvent(Bot bot, Player player, List<Monster> monsters, GameObject nPillar);

    public boolean spellCastTarget(Bot bot, Player player, Monster monster, boolean ice, boolean blood){
        if(bot.getCombatVariables().getDISpell() > 1){
            bot.getCombatVariables().setCombatEvent(true);
            return true;
        }
        log.info("spellCastTarget");
        SpellsData.Spell spell;
        if(ice){
            spell = SpellsData.getSpell("ICE_BARRAGE");
        } else if(blood){
            spell = SpellsData.getSpell("BLOOD_BARRAGE");
        }else{
            if (monster.isMoving() && Objects.equals(monster.getName(), "JAL_NIB")) {
                spell = SpellsData.getSpell("ICE_BARRAGE");
            } else if(Skill.CONSTITUTION.getCurrentLevel() >= Skill.CONSTITUTION.getBaseLevel() - 5){
                spell = SpellsData.getSpell("ICE_BARRAGE");
            }else {
                spell = SpellsData.getSpell("BLOOD_BARRAGE");
            }
        }
        if(
                bot.getCombatVariables().getDICounter() <= bot.getConfig().DI_COUNTER_THRESHOLD - 2 &&
                        bot.getCombatVariables().getDIConsumable() == 0
        ){
            if(bot.getCombatVariables().getHeartCooldown() == 0 && !bot.getCombatVariables().isRestore()){
                if(Skill.MAGIC.getCurrentLevel() < spell.getSkillReq()){
                    String p = getMagicPotion(bot);
                    SpellsData.Spell finalSpell = spell;
                    BooleanSupplier condition = () -> Skill.MAGIC.getCurrentLevel() < finalSpell.getSkillReq();
                    checkPotion(bot, condition, false, bot.getParams()[2].equals("0"), p, "Invigorate");
                }
            }
        }
        if(Skill.MAGIC.getCurrentLevel() < spell.getSkillReq()){
            if(ice){
                spell = SpellsData.getSpell("ICE_BURST");
            }else if(blood){
                spell = SpellsData.getSpell("BLOOD_BURST");
            }else{
                if(Skill.CONSTITUTION.getCurrentLevel() >= Skill.CONSTITUTION.getBaseLevel() - 5){
                    spell = SpellsData.getSpell("ICE_BURST");
                }else {
                    spell = SpellsData.getSpell("BLOOD_BURST");
                }
            }
        }
        log.info("spell is: " + spell);
        AttackStyles attackStyle = AttackStyles.NIBBLER_FREEZE;
        if(hard_nibblers.contains(bot.getCombatVariables().getEventCounter()) && monster.getId() == 7691){
            attackStyle = AttackStyles.INFERNO_HYBRID;
        }
        if (areWeNotUsingEventEquipment(bot, attackStyle, false)) {
            bot.getCombatVariables().setCombatEvent(true);
            bot.getCombatVariables().setCombatEventCase(0);
            return true;
        }else if(
                (spell == SpellsData.getSpell("ICE_BARRAGE")) ||
                (spell == SpellsData.getSpell("BLOOD_BARRAGE")) ||
                (spell == SpellsData.getSpell("ICE_BURST")) ||
                (spell == SpellsData.getSpell("BLOOD_BURST"))
        ){
            bot.getCombatVariables().setEventSpell(spell.getSpell());
            bot.getCombatVariables().setEventTarget(monster);
            prepEventConditions(bot, 2, false);
            bot.getCombatVariables().setTarget(null);
            return true;
        } else{
            log.info("case 5");
            bot.getCombatVariables().setTarget(monster);
            bot.getCombatVariables().setPriorityOverride(true);
            bot.getCombatVariables().setCombatEvent(false);
            log.info("Set priority override to true");
            return true;
        }
    }

    public boolean attackAfterPeeking(Bot bot, Player player, List<Monster> monsters, Coordinate hideTile, Coordinate attackTile1, Coordinate attackTile2, Coordinate magerAttackTile1, Coordinate magerAttackTile2, boolean southPillar){
        List<Monster> filteredMonsters = new ArrayList<>(monsters.stream().filter((m) -> m.getNpc() != null && m.isAlive() && !jal_nib.test(m)).toList());
        Monster target = null;

        for(Monster m : filteredMonsters){
            if(m.getArea() != null){
                if(m.isLOS() && (jal_zek.test(m) && !(m.getArea().contains(attackTile1) || m.getArea().contains(attackTile2))  && (m.getArea().contains(magerAttackTile1) || m.getArea().contains(magerAttackTile2)))){
                    target = m;
                    break;
                }
                if(m.isLOS() && (m.getArea().contains(attackTile1) || m.getArea().contains(attackTile2))){
                    target = m;
                }
            }
        }

        if(monsters.size() > 1 && target != null && Objects.equals(convertName(target.getName()), "JAL_AK")){
            for(Monster m : filteredMonsters){
                if(m.getArea() != null){
                    if(m.isLOS() && (m.getArea().contains(magerAttackTile1) || m.getArea().contains(magerAttackTile2))){
                        target = m;
                    }
                }
            }
        }

        log.info("Target is: " + target);
        log.info("Waiting is: " + bot.getCombatVariables().getWaiting());

        //if there is no target we wait until there is one
        bot.getCombatVariables().setCombatEventCase(0);
        if(target == null){
            log.info("Case 1");
            bot.getCombatVariables().setWaiting(bot.getCombatVariables().getWaiting() + 1);
            bot.getCombatVariables().setCombatEvent(true);
            return true;
        }
        if(southPillar){
            for(Monster m : monsters){
                if(m.getId() == 7691 && target.getCurrentPos().getArea().grow(1, 1).contains(m.getCurrentPos())){
                    log.info("Case 2");
                    return spellCastTarget(bot, player, target, false, true);
                }
            }
        }

        //if(checkForWalkUnderMonsters(bot, player, monsters)) return true;
        if(bot.getCombatVariables().getPosCountRange() >= 3){
            log.info("Case 3");
            bot.getCombatVariables().setWaiting(bot.getCombatVariables().getWaiting() + 10);
            bot.getCombatVariables().setCombatEvent(true);
            return true;
            //if(checkForSameTickDangers(bot, player, player.getServerPosition().getArea().grow(10, 10))) return true;
        }
        if(areWeNotUsingCorrectEquipment(bot, player, target, false)){
            log.info("Case 4");
            bot.getCombatVariables().setCombatEvent(true);
            return true;
        }

        bot.getCombatVariables().setPriorityOverride(true);
        bot.getCombatVariables().setCombatEvent(false);
        bot.getCombatVariables().setTarget(target);
        log.info("Set priority override to true");
        return false;
    }

    public boolean handleNibblerActions(Bot bot, Player player, Monster nibbler, Coordinate safeTile, int count){
        if (!Objects.equals(player.getServerPosition(), safeTile)) {
            return regularPath(bot, player, safeTile, false, true);
        } else{
            if(count == 2){
                return spellCastTarget(bot, player, nibbler, true, false);
            }else{
                return spellCastTarget(bot, player, nibbler, true, false);
            }
        }
    }

    public boolean handlePeekEvent(Bot bot, Player player, List<Monster> monsters, Coordinate safeTile, Coordinate peekTile, Coordinate batTile, Coordinate closeTile, Predicate<Coordinate> magerConditional, Predicate<Coordinate> batConditional){
        List<Monster> magers = new ArrayList<>(monsters.stream().filter(jal_zek).toList());
        List<Monster> blobs = new ArrayList<>(monsters.stream().filter(jal_ak).toList());
        List<Monster> bats = new ArrayList<>(monsters.stream().filter(jal_mejRah).toList());
        boolean multipleStacked = false;
        boolean mager2ndNearest = false;
        boolean blobNearest = false;

        for (Monster monster : monsters) {
            if (monsterAreaWithinRegion(monster, magerConditional)){
                multipleStacked = true;
            }
        }
        for (Monster mager : magers) {
            if (monsterAreaWithinRegion(mager, magerConditional)){
                mager2ndNearest = true;
            }
        }
        for (Monster blob : blobs) {
            if (monsterAreaWithinRegion(blob, batConditional)){
                blobNearest = true;
                safeTile = batTile;
            }
        }
        for (Monster bat : bats) {
            if (monsterAreaWithinRegion(bat, batConditional)){
                safeTile = batTile;
            }
        }

        if(bot.getCombatVariables().isNorth()) {
            safeTile = closeTile;
        }

        if(multipleStacked && (blobNearest || mager2ndNearest)){
            int[][] collisionFlags = bot.getCombatVariables().getCollisionFlags();
            if(((collisionFlags[closeTile.getSceneOffset().getX()][closeTile.getSceneOffset().getY()] >> 26) & 1) == 1){
                bot.getCombatVariables().setToggle(!bot.getCombatVariables().isToggle());
                bot.getCombatVariables().setSwitchingPillars(true);
                bot.getCombatVariables().setIgnoreNibblers(true);
                bot.getCombatVariables().setCombatEvent(true);
                return true;
            }
        }

        log.info("Safe tile is: " + safeTile);
        if(
                !bot.getCombatVariables().isDurationEvent() &&
                (!(multipleStacked && (blobNearest || mager2ndNearest)) && (!(Objects.equals(player.getServerPosition(), peekTile) || Objects.equals(player.getServerPosition(), batTile)))) ||
                ( (multipleStacked && (blobNearest || mager2ndNearest)) && !Objects.equals(player.getServerPosition(), closeTile))){
            if (areWeNotUsingEventEquipment(bot, AttackStyles.INFERNO, false)) {
                bot.getCombatVariables().setCombatEvent(true);
                bot.getCombatVariables().setCombatEventCase(0);
                return true;
            }
            if(!Traversal.isRunEnabled()){
                Traversal.toggleRun();
                bot.getCombatVariables().setCombatEvent(true);
                return false;
            }else{
                if(multipleStacked && (blobNearest || mager2ndNearest)){
                    if(Objects.equals(player.getPosition(), safeTile)){
                        return regularPath(bot, player, closeTile, true, true);
                    }else if(!Objects.equals(player.getPosition(), closeTile) && !Objects.equals(player.getPosition(), safeTile) &&
                            (player.getServerPosition().getY() == closeTile.getY() && player.getServerPosition().getY() == safeTile.getY()) ||
                            (player.getServerPosition().getX() == closeTile.getX() && player.getServerPosition().getX() == safeTile.getX())){
                        return regularPath(bot, player, closeTile, true, true);
                    }else{
                        return regularPath(bot, player, safeTile, false, true);
                    }
                }else{
                    return regularPath(bot, player, safeTile, false, true);
                }
            }
        }else if(bot.getCombatVariables().getWaiting() > 14){
            if(bot.getCombatVariables().getWaiting() > 16){
                bot.getCombatVariables().setWaiting(0);
            }else{
                bot.getCombatVariables().setCombatEvent(true);
                return false;
            }
            if(multipleStacked && (blobNearest || mager2ndNearest)){
                if(Objects.equals(player.getPosition(), safeTile)){
                    return regularPath(bot, player, closeTile, true, true);
                }else if(!Objects.equals(player.getPosition(), closeTile) && !Objects.equals(player.getPosition(), safeTile) &&
                        (player.getServerPosition().getY() == closeTile.getY() && player.getServerPosition().getY() == safeTile.getY()) ||
                        (player.getServerPosition().getX() == closeTile.getX() && player.getServerPosition().getX() == safeTile.getX())){
                    return regularPath(bot, player, closeTile, true, true);
                }else{
                    return regularPath(bot, player, safeTile, false, true);
                }
            }else{
                return regularPath(bot, player, safeTile, false, true);
            }
        }else{
            return false;
        }
    }

    public static void checkInfernoEvents(Bot bot, Player player) {
        List<Monster> monsters = CombatUtils.getAvailableMonsters(bot);
        if (Objects.equals(bot.getSlayerVariables().getBoss().getKey(), "TZKAL_ZUK")) {
            if(bot.getCombatVariables().getEventCounter() <= 66) {
                GameObject nPillar = GameObjects.newQuery().names(GameObjectsData.getGameObject("INFERNO_PILLAR").getName()).within(player.getArea().grow(30, 30))
                        .results().stream().min(compareYPositionsDesc.thenComparing(compareXPositions)).stream().findFirst().orElse(null);
                if (nPillar == null) {
                    bot.getCombatVariables().setCombatEvent(true);
                    return;
                }else{
                    List<Monster> filteredMonsters = new ArrayList<>(bot.getCombatVariables().getMonsters().stream().filter((m) -> m != null && m.getMonster() != null && !jal_nib.test(m) && !m.getIgnore() && m.isAlive()).toList());
                    List<Monster> meleeMonsters = new ArrayList<>(bot.getCombatVariables().getMonsters().stream().filter((m) -> m != null && m.getMonster() != null && jal_imKot.test(m) && !m.getIgnore() && m.isAlive()).toList());

                    configureInfernoTileInformation(bot, player, nPillar, filteredMonsters, meleeMonsters);
                    configureInfernoDirectionalFlags(bot, player, nPillar, filteredMonsters, meleeMonsters);
                }

                //First Freeze at start of waves
                if (bot.getCombatVariables().isWaveStart() || bot.getCombatVariables().isFirstFreeze()) {
                    if (bot.getCombatVariables().isFirstFreeze()) {
                        //TODO
                        //if (JAL_NIB_FIRST_FREEZE.setEvent(bot, player, monsters, nPillar)) return;
                        if (JAL_NIB.setEvent(bot, player, monsters, nPillar)) return;
                    } else {
                        bot.getCombatVariables().setCombatEvent(true);
                        bot.getCombatVariables().setWaveStart(false);
                        return;
                    }
                }

                if (!monsters.isEmpty()) {
                    log.info("Starting Case: " + checkInfernoStartingCase(bot, player) +
                            ", Bat Spawn: " + bot.getCombatVariables().getBat() +
                            ", Blob Spawn: " + bot.getCombatVariables().getBlob() +
                            ", Melee Spawn: " + bot.getCombatVariables().getMelee() +
                            ", Range Spawn: " + bot.getCombatVariables().getRange() +
                            ", Mage Spawn: " + bot.getCombatVariables().getMage()
                    );
                    if(!safeHealOrNibblersCheck(monsters, true)) {
                        if (new ArrayList<>(Arrays.asList(0, 1, 2, 3, 4, 5)).contains(bot.getCombatVariables().getWaveTicks())) {
                            //default case
                            if (checkInfernoStartingCase(bot, player) == 0 || checkInfernoStartingCase(bot, player) == 5) {
                                if (!Objects.equals(Players.getLocal().getServerPosition(), bot.getCombatVariables().getNNTile())) {
                                    if (bot.getCombatVariables().getDICounter() >= bot.getConfig().DI_COUNTER_THRESHOLD)
                                        return;
                                    DirectInput.sendMovement(bot.getCombatVariables().getNNTile());
                                    bot.getCombatVariables().setCombatEventCase(0);
                                    bot.getCombatVariables().setCombatEvent(true);
                                    return;
                                }
                            }
                            //case 1
                            else if (checkInfernoStartingCase(bot, player) == 1) {
                                if(!Objects.equals(player.getServerPosition(), bot.getCombatVariables().getE2Tile()) &&
                                        (player.getServerPosition().getX() < bot.getCombatVariables().getE2Tile().getX() || player.getServerPosition().getY() != bot.getCombatVariables().getE2Tile().getY())){
                                    int[][] collisionFlags = bot.getCombatVariables().getCollisionFlags();
                                    if(((collisionFlags[bot.getCombatVariables().getE2Tile().getSceneOffset().getX()][bot.getCombatVariables().getE2Tile().getSceneOffset().getY()] >> 26) & 1) == 1){
                                        if(((collisionFlags[bot.getCombatVariables().getE62Tile().getSceneOffset().getX()][bot.getCombatVariables().getE62Tile().getSceneOffset().getY()] >> 26) & 1) != 1){
                                            regularPath(bot, player, bot.getCombatVariables().getE62Tile(), true, false);
                                        }else if(((collisionFlags[bot.getCombatVariables().getE72Tile().getSceneOffset().getX()][bot.getCombatVariables().getE72Tile().getSceneOffset().getY()] >> 26) & 1) != 1){
                                            regularPath(bot, player, bot.getCombatVariables().getE72Tile(), true, false);
                                        }else{
                                            regularPath(bot, player, bot.getCombatVariables().getE82Tile(), true, false);
                                        }
                                    }else{
                                        regularPath(bot, player, bot.getCombatVariables().getE2Tile(), true, true);
                                    }
//                                    if (bot.getCombatVariables().getDICounter() >= bot.getConfig().DI_COUNTER_THRESHOLD) return;
//                                    DirectInput.sendMovement(bot.getCombatVariables().getE2Tile());
//                                    bot.getCombatVariables().setCombatEventCase(0);
//                                    bot.getCombatVariables().setCombatEvent(true);
                                    return;
                                }
                            }
                            //case 4
                            else if (checkInfernoStartingCase(bot, player) == 4) {
                                if (!Objects.equals(Players.getLocal().getServerPosition(), bot.getCombatVariables().getW2Tile())) {
                                    if (bot.getCombatVariables().getDICounter() >= bot.getConfig().DI_COUNTER_THRESHOLD)
                                        return;
                                    DirectInput.sendMovement(bot.getCombatVariables().getW2Tile());
                                    bot.getCombatVariables().setCombatEventCase(0);
                                    bot.getCombatVariables().setCombatEvent(true);
                                    return;
                                }
                            }
                            //case 2/3 tick 3 -> 4
                            else if (
                                    (checkInfernoStartingCase(bot, player) == 2 || checkInfernoStartingCase(bot, player) == 3) &&
                                            bot.getCombatVariables().getWaveTicks() == 3
                            ) {
                                if (!Objects.equals(Players.getLocal().getServerPosition(), bot.getCombatVariables().getNWTile())) {
                                    if (bot.getCombatVariables().getDICounter() >= bot.getConfig().DI_COUNTER_THRESHOLD)
                                        return;
                                    DirectInput.sendMovement(bot.getCombatVariables().getNWTile());
                                    bot.getCombatVariables().setCombatEventCase(0);
                                    bot.getCombatVariables().setCombatEvent(true);
                                    return;
                                }
                            }
                            //case 2/3 tick 4 -> 5
                            else if (
                                    (checkInfernoStartingCase(bot, player) == 2 || checkInfernoStartingCase(bot, player) == 3) &&
                                            bot.getCombatVariables().getWaveTicks() == 4
                            ) {
                                if (!Objects.equals(Players.getLocal().getServerPosition(), bot.getCombatVariables().getW2Tile())) {
                                    if (bot.getCombatVariables().getDICounter() >= bot.getConfig().DI_COUNTER_THRESHOLD)
                                        return;
                                    DirectInput.sendMovement(bot.getCombatVariables().getW2Tile());
                                    bot.getCombatVariables().setCombatEventCase(0);
                                    bot.getCombatVariables().setCombatEvent(true);
                                    return;
                                }
                            }
                        }
                    }

                    if((checkInfernoStartingCase(bot, player) == 0 || checkInfernoStartingCase(bot, player) == 1 || checkInfernoStartingCase(bot, player) == 5) && !safeHealOrNibblersCheck(monsters, true)){
                        bot.getCombatVariables().setIgnoreNibblers(true);
                    }
                    if((checkInfernoStartingCase(bot, player) == 0 || checkInfernoStartingCase(bot, player) == 1 || checkInfernoStartingCase(bot, player) == 5) && safeHealOrNibblersCheck(monsters, true)){
                        bot.getCombatVariables().setIgnoreNibblers(false);
                    }

                    //Killing nibblers in case 1 is risky
                    if(checkInfernoStartingCase(bot, player) != 1 || safeHealOrNibblersCheck(monsters, true)){
                        if(monsters.stream().anyMatch((m) -> jal_nib.test(m) && m.isAlive())){
                            //if(!bot.getCombatVariables().isIgnoreNibblers() && monsters.stream().anyMatch((m) -> jal_nib.test(m) && m.isAlive())){
                            if(!new ArrayList<>(Arrays.asList(1, 2, 3, 4, 5)).contains(bot.getCombatVariables().getWaveTicks())){
                                log.info("Checking for JAL_NIB_SAFELY_NORTH_PILLAR Event.");
                                if (JAL_NIB_SAFELY_NORTH_PILLAR.setEvent(bot, player, monsters, nPillar)) return;
                            }

                            log.info("Checking for JAL_NIB Event.");
                            if (JAL_NIB.setEvent(bot, player, monsters, nPillar)) return;
                        }

                        //Handle Nibbler events on case 4 OR after waiting period
                        if((checkInfernoStartingCase(bot, player) == 4 && !(bot.getCombatVariables().getMage().contains(2) || bot.getCombatVariables().getMage().contains(4))) || safeHealOrNibblersCheck(monsters, true) || !new ArrayList<>(Arrays.asList(1, 2, 3, 4, 5)).contains(bot.getCombatVariables().getWaveTicks())){
                            if ((!bot.getCombatVariables().isIgnoreNibblers() && !bot.getCombatVariables().isToggle()) && monsters.stream().anyMatch((m) -> jal_nib.test(m) && m.isAlive())) {
                                if(checkInfernoStartingCase(bot, player) == 2 || checkInfernoStartingCase(bot, player) == 3 || checkInfernoStartingCase(bot, player) == 4 || safeHealOrNibblersCheck(monsters, true)){
                                    log.info("Checking for JAL_NIB_RISKY_SOUTH_PILLAR Event.");
                                    if (JAL_NIB_RISKY_SOUTH_PILLAR.setEvent(bot, player, monsters, nPillar)) return;

                                    log.info("Checking for JAL_NIB_RISKY_WEST_PILLAR Event.");
                                    if (JAL_NIB_RISKY_WEST_PILLAR.setEvent(bot, player, monsters, nPillar)) return;

                                    log.info("Checking for JAL_NIB_SAFELY_SOUTH_PILLAR Event.");
                                    if (JAL_NIB_SAFELY_SOUTH_PILLAR.setEvent(bot, player, monsters, nPillar)) return;

                                    log.info("Checking for JAL_NIB_SAFELY_WEST_PILLAR Event.");
                                    if (JAL_NIB_SAFELY_WEST_PILLAR.setEvent(bot, player, monsters, nPillar)) return;
                                }
                            }
                        }
                    }

                    if(bot.getCombatVariables().getEventDestination() != null && Objects.equals(player.getServerPosition(), bot.getCombatVariables().getEventDestination())){
                        bot.getCombatVariables().setEventDestination(null);
                    }else if(bot.getCombatVariables().getEventDestination() != null && !Objects.equals(player.getServerPosition(), bot.getCombatVariables().getEventDestination())){
                        if(Objects.equals(bot.getCombatVariables().getEventDestination(), bot.getCombatVariables().getE2Tile()) || Objects.equals(bot.getCombatVariables().getEventDestination(), bot.getCombatVariables().getE62Tile())){
                            regularPath(bot, player, bot.getCombatVariables().getEventDestination(), false, false);
                        }else{
                            regularPath(bot, player, bot.getCombatVariables().getEventDestination(), false, true);
                        }
                        return;
                    }


                    if(checkInfernoStartingCase(bot, player) != 4 && new ArrayList<>(Arrays.asList(1, 2, 3, 4, 5)).contains(bot.getCombatVariables().getWaveTicks())){
                        log.info("Checking for HEAL_OFF_ONLY_LOS_OR_LAST_MONSTER Event.");
                        if (HEAL_OFF_ONLY_LOS_OR_LAST_MONSTER.setEvent(bot, player, monsters, nPillar)) return;

                        log.info("Checking for ATTACK_IN_SIGHT Event.");
                        if (ATTACK_IN_SIGHT.setEvent(bot, player, monsters, nPillar)) return;
                        bot.getCombatVariables().setCombatEventCase(0);
                        bot.getCombatVariables().setCombatEvent(true);
                        return;
                    }

                    if((checkInfernoStartingCase(bot, player) == 2 || checkInfernoStartingCase(bot, player) == 3 || checkInfernoStartingCase(bot, player) == 4) && !(bot.getCombatVariables().getMage().contains(2) || bot.getCombatVariables().getMage().contains(4))){
                        Area safeRangeWofN = new Area.Rectangular(
                                new Coordinate(nPillar.getPosition().getX() - 10, nPillar.getPosition().getY(), nPillar.getPosition().getPlane()),
                                new Coordinate(nPillar.getPosition().getX() - 1, nPillar.getPosition().getY() + 2, nPillar.getPosition().getPlane())
                        );

                        if(safeRangeWofN.contains(player)){
                            log.info("Checking for OFF_TICKING W_OF_N Event.");
                            checkForSameTickDangers(bot, player, safeRangeWofN);

                            log.info("Checking for OFF_TICKING Event.");
                            if(OFF_TICKING.setEvent(bot, player)) return;

                            log.info("Checking for ATTACK_FAR_TARGET Event.");
                            if (ATTACK_FAR_TARGET.setEvent(bot, player, monsters, nPillar)) return;
                        }else{
                            log.info("Checking for OFF_TICKING Event.");
                            checkForSameTickDangers(bot, player, player.getServerPosition().getArea().grow(5, 5));

                            log.info("Checking for OFF_TICKING Event.");
                            if (OFF_TICKING.setEvent(bot, player)) return;

                            bot.getCombatVariables().setCombatEventCase(0);
                            bot.getCombatVariables().setCombatEvent(false);
                            //regularPath(bot, player, nearestCoordinate(bot, new ArrayList<>(safeRangeWofN.getCoordinates())), true, false);
                        }
                    }
                    else if(checkInfernoStartingCase(bot, player) == 4 && (bot.getCombatVariables().getMage().contains(2) || bot.getCombatVariables().getMage().contains(4))){

                        if(!Objects.equals(player.getServerPosition(), bot.getCombatVariables().getE2Tile()) &&
                                (player.getServerPosition().getX() < bot.getCombatVariables().getE2Tile().getX() || player.getServerPosition().getY() != bot.getCombatVariables().getE2Tile().getY())){
                            //!Objects.equals(player.getServerPosition(), bot.getCombatVariables().getE61Tile())){
                            int[][] collisionFlags = bot.getCombatVariables().getCollisionFlags();
                            if(((collisionFlags[bot.getCombatVariables().getE2Tile().getSceneOffset().getX()][bot.getCombatVariables().getE2Tile().getSceneOffset().getY()] >> 26) & 1) == 1){
                                if(((collisionFlags[bot.getCombatVariables().getE62Tile().getSceneOffset().getX()][bot.getCombatVariables().getE62Tile().getSceneOffset().getY()] >> 26) & 1) != 1){
                                    regularPath(bot, player, bot.getCombatVariables().getE62Tile(), true, false);
                                }else if(((collisionFlags[bot.getCombatVariables().getE72Tile().getSceneOffset().getX()][bot.getCombatVariables().getE72Tile().getSceneOffset().getY()] >> 26) & 1) != 1){
                                    regularPath(bot, player, bot.getCombatVariables().getE72Tile(), true, false);
                                }else{
                                    regularPath(bot, player, bot.getCombatVariables().getE82Tile(), true, false);
                                }
                            }else{
                                regularPath(bot, player, bot.getCombatVariables().getE2Tile(), true, false);
                            }
                            return;
                        }

                        if(bot.getCombatVariables().getDIMovement() > 0){
                            bot.getCombatVariables().setCombatEventCase(0);
                            bot.getCombatVariables().setCombatEvent(true);
                        }else{
                            log.info("Checking for HEAL_OFF_ONLY_LOS_OR_LAST_MONSTER Event.");
                            if (HEAL_OFF_ONLY_LOS_OR_LAST_MONSTER.setEvent(bot, player, monsters, nPillar)) return;

                            log.info("Checking for ATTACK_IN_SIGHT Event.");
                            if (ATTACK_IN_SIGHT.setEvent(bot, player, monsters, nPillar)) return;
                        }
                    }

                    if((bot.getCombatVariables().isIgnoreNibblers() || monsters.stream().noneMatch((m) -> jal_nib.test(m) && m.isAlive()))){
                        if(Objects.equals(player.getServerPosition(), bot.getCombatVariables().getNibTile())){
                            regularPath(bot, player, bot.getCombatVariables().getN2Tile(), true, true);
                        }

                        if (monsters.stream().anyMatch((m) -> jal_ak_mini.test(m) && m.isAlive()) || Npcs.newQuery().ids(7694, 7695, 7696).results().stream().toList().size() > 0) {
                            log.info("Checking for MINIS_CLUMPED Event.");
                            if (JAL_AK_MINI_CLUMPED.setEvent(bot, player, monsters, nPillar)) return;
                        }

                        Area safeRange = new Area.Rectangular(
                                new Coordinate(nPillar.getPosition().getX() - 12, nPillar.getPosition().getY(), nPillar.getPosition().getPlane()),
                                new Coordinate(nPillar.getPosition().getX() - 1, nPillar.getPosition().getY() + 4, nPillar.getPosition().getPlane())
                        );

                        if(safeRange.contains(player.getServerPosition())){
                            log.info("Checking for IN_DANGER Event.");
                            if(IN_DANGER.setEvent(bot, player, monsters, nPillar)) return;
                        }

                        if(monsters.size() == 1){
                            log.info("case 1");
                            if(bot.getCombatVariables().isSouth()){
                                log.info("Checking for MONSTERS_SOUTH_OR_WEST_OF_NORTH_PILLAR_POSITIONING Event.");
                                if (MONSTERS_SOUTH_OR_WEST_OF_NORTH_PILLAR_POSITIONING.setEvent(bot, player, monsters, nPillar)) return;

                                if (bot.getCombatVariables().isSouth() || bot.getCombatVariables().isNorth()) {
                                    log.info("Checking for MONSTERS_SOUTH_OF_NORTH_PILLAR_PEEK Event.");
                                    if (!bot.getCombatVariables().isPriorityOverride() && MONSTERS_SOUTH_OF_NORTH_PILLAR_PEEK.setEvent(bot, player, monsters, nPillar)) return;
                                }
                                if (bot.getCombatVariables().isSouth() || bot.getCombatVariables().isNorth()) {
                                    log.info("Checking for MONSTERS_SOUTH_OF_NORTH_PILLAR_ATTACK Event.");
                                    if (!bot.getCombatVariables().isPriorityOverride() && MONSTERS_SOUTH_OF_NORTH_PILLAR_ATTACK.setEvent(bot, player, monsters, nPillar)) return;
                                }
                            }else if(
                                    (monsters.get(0).getCurrentPos().getX() >= nPillar.getPosition().getX() + 3 ||
                                            (monsters.get(0).getCurrentPos().getX() <= nPillar.getPosition().getX() - 1 &&
                                                    monsters.get(0).getCurrentPos().getX() >= nPillar.getPosition().getX() - 4)) &&
                                            monsters.get(0).getCurrentPos().getY() >= nPillar.getPosition().getY()
                            ){
                                log.info("case 2");
                                //Is north is a fix for melee as last monster
                                if(!bot.getCombatVariables().isNorth() && !Objects.equals(player.getServerPosition(), bot.getCombatVariables().getN2Tile())){
                                    regularPath(bot, player, bot.getCombatVariables().getN2Tile(), true, true);
                                    return;
                                }else{
                                    if(bot.getCombatVariables().getDIMovement() > 0){
                                        bot.getCombatVariables().setCombatEventCase(0);
                                        bot.getCombatVariables().setCombatEvent(true);
                                    }else{
                                        log.info("Checking for HEAL_OFF_ONLY_LOS_OR_LAST_MONSTER Event.");
                                        if (HEAL_OFF_ONLY_LOS_OR_LAST_MONSTER.setEvent(bot, player, monsters, nPillar)) return;

                                        log.info("Checking for ATTACK_IN_SIGHT Event.");
                                        if (ATTACK_IN_SIGHT.setEvent(bot, player, monsters, nPillar)) return;
                                    }
                                }
                            }else if((monsters.get(0).getCurrentPos().getX() <= nPillar.getPosition().getX() - 4)){
                                log.info("case 3");
                                if(!Objects.equals(player.getServerPosition(), bot.getCombatVariables().getE2Tile()) &&
                                        (player.getServerPosition().getX() < bot.getCombatVariables().getE2Tile().getX() || player.getServerPosition().getY() != bot.getCombatVariables().getE2Tile().getY())){
                                    //!Objects.equals(player.getServerPosition(), bot.getCombatVariables().getE62Tile())){
                                    int[][] collisionFlags = bot.getCombatVariables().getCollisionFlags();
                                    if(((collisionFlags[bot.getCombatVariables().getE2Tile().getSceneOffset().getX()][bot.getCombatVariables().getE2Tile().getSceneOffset().getY()] >> 26) & 1) == 1){
                                        if(((collisionFlags[bot.getCombatVariables().getE62Tile().getSceneOffset().getX()][bot.getCombatVariables().getE62Tile().getSceneOffset().getY()] >> 26) & 1) != 1){
                                            regularPath(bot, player, bot.getCombatVariables().getE62Tile(), true, false);
                                        }else if(((collisionFlags[bot.getCombatVariables().getE72Tile().getSceneOffset().getX()][bot.getCombatVariables().getE72Tile().getSceneOffset().getY()] >> 26) & 1) != 1){
                                            regularPath(bot, player, bot.getCombatVariables().getE72Tile(), true, false);
                                        }else{
                                            regularPath(bot, player, bot.getCombatVariables().getE82Tile(), true, false);
                                        }
                                    }else{
                                        regularPath(bot, player, bot.getCombatVariables().getE2Tile(), true, false);
                                    }
                                    return;
                                }else{
                                    bot.getCombatVariables().setCombatEventCase(0);
                                    bot.getCombatVariables().setCombatEvent(true);
                                    return;
                                }
                            }
                        }else{
                            //log.info("Checking if we're in north area");
                            Area northArea = new Area.Rectangular(
                                    new Coordinate(nPillar.getPosition().getX(), nPillar.getPosition().getY() + 3, nPillar.getPosition().getPlane()),
                                    new Coordinate(nPillar.getPosition().getX() + 2, nPillar.getPosition().getY() + 7, nPillar.getPosition().getPlane())
                            );

                            if(northArea.contains(player) && bot.getCombatVariables().isNorth()) {
                                Area safeRangeNofN = new Area.Rectangular(
                                        new Coordinate(nPillar.getPosition().getX(), nPillar.getPosition().getY() + 3, nPillar.getPosition().getPlane()),
                                        new Coordinate(nPillar.getPosition().getX() + 2, nPillar.getPosition().getY() + 4, nPillar.getPosition().getPlane())
                                );

                                log.info("Checking for OFF_TICKING N_OF_N Event.");
                                checkForSameTickDangers(bot, player, safeRangeNofN);

                                log.info("Checking for OFF_TICKING Event.");
                                if(OFF_TICKING.setEvent(bot, player)) return;

                                log.info("this should fire if melee goes north");
                                if (!Objects.equals(player.getServerPosition(), bot.getCombatVariables().getN2Tile())) {
                                    regularPath(bot, player, bot.getCombatVariables().getN2Tile(), true, true);
                                    return;
                                } else {
                                    if(bot.getCombatVariables().getDIMovement() > 0){
                                        bot.getCombatVariables().setCombatEventCase(0);
                                        bot.getCombatVariables().setCombatEvent(true);
                                    }else{
                                        log.info("Checking for HEAL_OFF_ONLY_LOS_OR_LAST_MONSTER Event.");
                                        if (HEAL_OFF_ONLY_LOS_OR_LAST_MONSTER.setEvent(bot, player, monsters, nPillar)) return;

                                        log.info("Checking for ATTACK_IN_SIGHT Event.");
                                        if (ATTACK_IN_SIGHT.setEvent(bot, player, monsters, nPillar)) return;
                                    }
                                }
                            }

                            //Fix east position when meleer is north of us
                            if(player.getServerPosition().getX() == bot.getCombatVariables().getE2Tile().getX() && bot.getCombatVariables().isNorth()) {
                                log.info("Checking for HEAL_OFF_ONLY_LOS_OR_LAST_MONSTER Event.");
                                if (HEAL_OFF_ONLY_LOS_OR_LAST_MONSTER.setEvent(bot, player, monsters, nPillar)) return;

                                log.info("Checking for ATTACK_IN_SIGHT Event.");
                                if (ATTACK_IN_SIGHT.setEvent(bot, player, monsters, nPillar)) return;
                            }

                            if(bot.getCombatVariables().isWest()){
                                log.info("Checking for MAGER_PRIORITY_SOUTH_AND_WEST Event.");
                                if (PRIORITY_SOUTH_AND_WEST.setEvent(bot, player, monsters, nPillar)) return;
                            }

                            if(bot.getCombatVariables().isEast()){
                                log.info("Checking for MAGER_PRIORITY_SOUTH_AND_EAST Event.");
                                if (PRIORITY_SOUTH_AND_EAST.setEvent(bot, player, monsters, nPillar)) return;
                            }

                            if(!bot.getCombatVariables().isWest() && !bot.getCombatVariables().isEast()){
                                log.info("Checking for MAGER_PRIORITY_TWO_SOUTH_OF_NORTH_PILLAR Event.");
                                if (PRIORITY_TWO_SOUTH_OF_NORTH_PILLAR.setEvent(bot, player, monsters, nPillar)) return;
                            }

                            if(checkInfernoStartingCase(bot, player) != 3){
                                log.info("Checking for MOVE_TO_SAFER_TILE Event.");
                                if (MOVE_TO_SAFER_TILE.setEvent(bot, player, monsters, nPillar)) return;
                            }

                            if(bot.getCombatVariables().getDIMovement() > 0){
                                bot.getCombatVariables().setCombatEventCase(0);
                                bot.getCombatVariables().setCombatEvent(true);
                            }else{
                                log.info("Checking for HEAL_OFF_ONLY_LOS_OR_LAST_MONSTER Event.");
                                if (HEAL_OFF_ONLY_LOS_OR_LAST_MONSTER.setEvent(bot, player, monsters, nPillar)) return;

                                log.info("Checking for ATTACK_IN_SIGHT Event.");
                                if (ATTACK_IN_SIGHT.setEvent(bot, player, monsters, nPillar)) return;
                            }

                            if(checkInfernoStartingCase(bot, player) == 0 || checkInfernoStartingCase(bot, player) == 5 || safeHealOrNibblersCheck(monsters, true)){
                                log.info("Checking for MONSTERS_SOUTH_OR_WEST_OF_NORTH_PILLAR_POSITIONING Event.");
                                if (MONSTERS_SOUTH_OR_WEST_OF_NORTH_PILLAR_POSITIONING.setEvent(bot, player, monsters, nPillar)) return;

                                if(checkInfernoStartingCase(bot, player) == 5 && !bot.getCombatVariables().getMage().isEmpty() && !bot.getCombatVariables().getRange().isEmpty()){
                                    ArrayList<Monster> deadlyMonsters = new ArrayList<>(monsters.stream().filter((m) ->jal_zek.test(m) || jal_xil.test(m)).toList());
                                    for(Monster m : deadlyMonsters){
                                        if((jal_zek.test(m) && m.getCurrentPos().getX() < nPillar.getPosition().getX() - 4) ||
                                                (jal_xil.test(m) && m.getCurrentPos().getX() < nPillar.getPosition().getX() - 3)){
                                            log.info("Checking for HEAL_OFF_ONLY_LOS_OR_LAST_MONSTER Event.");
                                            if (HEAL_OFF_ONLY_LOS_OR_LAST_MONSTER.setEvent(bot, player, monsters, nPillar)) return;

                                            log.info("Checking for ATTACK_IN_SIGHT Event.");
                                            if (ATTACK_IN_SIGHT.setEvent(bot, player, monsters, nPillar)) return;

                                            bot.getCombatVariables().setCombatEventCase(0);
                                            bot.getCombatVariables().setCombatEvent(true);
                                        }
                                    }
                                }

                                if (!bot.getCombatVariables().isEast() && !bot.getCombatVariables().isWest() && bot.getCombatVariables().isSouth()){
                                    log.info("Checking for MONSTERS_SOUTH_OF_NORTH_PILLAR_PEEK Event.");
                                    if (!bot.getCombatVariables().isPriorityOverride() && MONSTERS_SOUTH_OF_NORTH_PILLAR_PEEK.setEvent(bot, player, monsters, nPillar)) return;

                                    log.info("Checking for MONSTERS_SOUTH_OF_NORTH_PILLAR_ATTACK Event.");
                                    if (!bot.getCombatVariables().isPriorityOverride() && MONSTERS_SOUTH_OF_NORTH_PILLAR_ATTACK.setEvent(bot, player, monsters, nPillar)) return;
                                }
                            }
                        }
                    }

                    if(bot.getCombatVariables().getDIMovement() == 0 && (checkInfernoStartingCase(bot, player) == 2 || checkInfernoStartingCase(bot, player) == 3 || safeHealOrNibblersCheck(monsters, true))){
                        log.info("Checking for OFF_TICKING Event.");
                        checkForSameTickDangers(bot, player, player.getServerPosition().getArea().grow(5, 5));

                        log.info("Checking for OFF_TICKING Event.");
                        if (OFF_TICKING.setEvent(bot, player)) return;

                        if(bot.getCombatVariables().getDIMovement() > 0 || bot.getCombatVariables().getDIEquipment() > 0){
                            bot.getCombatVariables().setCombatEventCase(0);
                            bot.getCombatVariables().setCombatEvent(true);
                        }else {
                            bot.getCombatVariables().setCombatEventCase(0);
                            bot.getCombatVariables().setCombatEvent(false);
                        }
                    }else{
                        bot.getCombatVariables().setCombatEventCase(0);
                        bot.getCombatVariables().setCombatEvent(true);
                    }
                }
            } else if(bot.getCombatVariables().getEventCounter() == 67 || bot.getCombatVariables().getEventCounter() == 68){
                noCombatEvent(bot);
            } else if(bot.getCombatVariables().getEventCounter() == 69){
                log.info("Checking for FOLLOW_ZUK_SHIELD_EVENT Event.");
                if (FOLLOW_ZUK_SHIELD.setEvent(bot, player, monsters)) return;
            }
        }
    }
}
