package com.runemate.dailywoes.aiobot.Data.Variables;

import com.runemate.dailywoes.aiobot.Data.Monster;
import com.runemate.dailywoes.aiobot.Utils.RenderTarget;
import com.runemate.game.api.hybrid.entities.Actor;
import com.runemate.game.api.hybrid.entities.Player;
import com.runemate.game.api.hybrid.location.Coordinate;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.log4j.Log4j2;

import java.util.ArrayList;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.concurrent.Callable;

@Getter
@Setter
@Log4j2
public class DebugVariables {

    private Coordinate pPos;

    private boolean combatListenerActive;

    private ArrayList<Monster> monsters = new ArrayList<>();
    private ArrayList<String> monsterTargets = new ArrayList<>();
    private Monster target;

    public Collection<RenderTarget> getRenderables() {
        final var res = new ArrayList<RenderTarget>();
        res.add(new RenderTarget(getPPos()));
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
                        String mName = monsters.get(i).getMonster().getFullName();
                        int mIndex = monsters.get(i).getIndex();
                        Coordinate mPos = monsters.get(i).getCurrentPos();
                        String mTarget = monsterTargets.get(i);
                        texts.add(
                                "Monster: " + (mName != null ? mName : "null") + ", \t" +
                                        "Index: " + mIndex + ", \t" +
                                        "Pos: " + (mPos != null ? mPos.getX() + ", " + mPos.getY() + ", " + mPos.getPlane() : "null") + ", \t" +
                                        "Monster Target: " + (mTarget != null ? mTarget : "null")
                        );
                    }catch (Exception ignored){}
                }
            }catch(ConcurrentModificationException ignored){};
        }
        return texts;
    }
}
