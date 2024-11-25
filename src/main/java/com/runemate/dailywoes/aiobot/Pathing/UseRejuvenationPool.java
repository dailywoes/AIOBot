package com.runemate.dailywoes.aiobot.Pathing;

import com.runemate.game.api.hybrid.entities.GameObject;
import com.runemate.game.api.hybrid.input.direct.DirectInput;
import com.runemate.game.api.hybrid.input.direct.MenuAction;
import com.runemate.game.api.hybrid.region.GameObjects;
import com.runemate.game.api.script.framework.tree.LeafTask;
import lombok.extern.log4j.Log4j2;

import java.util.regex.Pattern;

import static com.runemate.dailywoes.aiobot.Utils.Utils.delay;
import static com.runemate.dailywoes.aiobot.Utils.Utils.delayWhileMoving;

@Log4j2
public class UseRejuvenationPool extends LeafTask {

    @Override
    public void execute() {
        GameObject pool = GameObjects.newQuery().names(Pattern.compile("Rejuvenation")).results().first();
        if (pool != null) {
            log.info("Using rejuvenation pool");
            DirectInput.send(MenuAction.forGameObject(pool, "Drink"));
            delay(600, 1200);
            delayWhileMoving(1200, 1600);
            delay(1200, 1600);
        }
    }
}
