package com.runemate.dailywoes.aiobot.Data.Variables;

import com.runemate.dailywoes.aiobot.Utils.RenderTarget;
import com.runemate.game.api.hybrid.location.Coordinate;
import javafx.scene.paint.Color;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.log4j.Log4j2;

import java.util.ArrayList;
import java.util.Collection;

@Getter
@Setter
@Log4j2
public class DebugVariables {

    private Coordinate pPos;

//    public ArrayList<Object> getRenderables() {
//        renderables.clear();
//        renderables.add(pPos);
//        return renderables;
//    }

    public Collection<RenderTarget> getRenderables() {
        final var res = new ArrayList<RenderTarget>();
        //log.info("ppos is: " + getPPos());
        res.add(new RenderTarget(getPPos()));
        return res;
    }

//    public ArrayList<String> getTexts() {
//        texts.clear();
//        if(pPos != null) texts.add("Player Pos: " + pPos.getX() + ", " + pPos.getY() + ", " + pPos.getPlane());
//        return texts;
//    }
}
