package com.runemate.dailywoes.aiobot.Debug;

import com.runemate.dailywoes.aiobot.Data.Monster;
import com.runemate.game.api.hybrid.location.Coordinate;
import javafx.scene.paint.Color;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.log4j.Log4j2;

import java.util.ArrayList;
import java.util.Collection;
import java.util.ConcurrentModificationException;

@Getter
@Setter
@Log4j2
public class DebugVariables {

    private Coordinate pPos;

    private boolean combatListenerActive;

    private ArrayList<Monster> monsters = new ArrayList<>();
    private ArrayList<String> monsterTargets = new ArrayList<>();
    private ArrayList<Coordinate> bit25 = new ArrayList<>();
    private ArrayList<Coordinate> bit26 = new ArrayList<>();
    private ArrayList<Coordinate> bit27 = new ArrayList<>();
    private ArrayList<Coordinate> bit28 = new ArrayList<>();
    private ArrayList<Coordinate> bit29 = new ArrayList<>();
    private Monster target;

    //private Area pRange;
    private ArrayList<Coordinate> pLOS = new ArrayList<>();

    public Collection<RenderTarget> getRenderables() {
        final var res = new ArrayList<RenderTarget>();
        res.add(new RenderTarget(getPPos(), true));
        for(Coordinate c : bit29) res.add(new RenderTarget(c, Color.PURPLE));
        for(Coordinate c : bit28) res.add(new RenderTarget(c, Color.BLUE));
        for(Coordinate c : bit27) res.add(new RenderTarget(c, Color.BROWN));
        for(Coordinate c : bit26) res.add(new RenderTarget(c, Color.RED));
        for(Coordinate c : pLOS) res.add(new RenderTarget(c, Color.GREEN));
        return res;
    }

    public Collection<String> getTexts() {
        final var texts = new ArrayList<String>();
        texts.add("Debug Variables");

        if(pPos != null) texts.add("Player Pos: " + pPos.getX() + ", " + pPos.getY() + ", " + pPos.getPlane());
        texts.add("Combat Listener Active: " + combatListenerActive);
        texts.add("Player Target: " + (target != null ? target.getName() : "null"));
        texts.add("Nearby Monsters: " + (monsters != null ? monsters.size() : "null"));
        if(monsters != null){
            try{
                for(int i = 0; i < monsters.size(); i++){
                    try{
                        String mName = monsters.get(i).getMonster().getName();
                        Coordinate mPos = monsters.get(i).getCurrentPos();
                        int mId = monsters.get(i).getId();
                        int mTick = monsters.get(i).getTicks();
                        int mAnim = monsters.get(i).getNpc().getAnimationId();
                        //int mIndex = monsters.get(i).getIndex();
                        String mTarget = monsterTargets.get(i);
                        texts.add(
                                "Monster: " + (mName != null ? mName : "null") + ", \t" +
                                        "Pos: " + (mPos != null ? mPos.getX() + ", " + mPos.getY() + ", " + mPos.getPlane() : "null") + ", \t" +
                                        "ID: " + mId + ", \t" +
                                        "Tick: " + mTick + ", \t" +
                                        "Anim: " + mAnim + ", \t" +
                                        "Monster Target: " + (mTarget != null ? mTarget : "null")
                        );
                    }catch (Exception ignored){}
                }
            }catch(ConcurrentModificationException ignored){}
        }
        return texts;
    }
}
