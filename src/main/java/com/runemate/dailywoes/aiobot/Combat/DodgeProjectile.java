package com.runemate.dailywoes.aiobot.Combat;

import com.runemate.dailywoes.Bot;
import com.runemate.dailywoes.aiobot.Utils.PathingUtils;
import com.runemate.game.api.hybrid.entities.Player;
import com.runemate.game.api.hybrid.location.Area;
import com.runemate.game.api.hybrid.location.Coordinate;
import com.runemate.game.api.script.framework.tree.LeafTask;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.log4j.Log4j2;

import java.util.List;

import static com.runemate.dailywoes.aiobot.Utils.PathingUtils.walkToNearestSafeCoordinate;
import static com.runemate.dailywoes.aiobot.Utils.Utils.delay;

@Getter
@Setter
@Log4j2
@AllArgsConstructor
public class DodgeProjectile extends LeafTask {
    private final Bot bot;
    private final Player player;

    @Override
    public void execute() {
        handleDodge();
    }

    private void handleDodge() {
        Coordinate currentPosition = bot.getCombatVariables().getPPos();
        int projectileType = bot.getCombatVariables().getProjectileType();

        switch(projectileType) {
            case 1:
                type1Proj(currentPosition);
                break;
            case 2:
                type2Proj(currentPosition);
                break;
            default:
                log.info("Unknown projectile type");
                break;
        }
    }

    private void type1Proj(Coordinate pPos) {
        Area dangerousArea = pPos.getArea().grow(1, 1);
        Area targetArea = pPos.getArea().grow(5, 5);

        walkToNearestSafeCoordinate(bot, targetArea, dangerousArea);
    }

    private void type2Proj(Coordinate pPos) {
        Area dangerousArea = pPos.getArea().grow(2, 2);
        Area targetArea = pPos.getArea().grow(5, 5);

        walkToNearestSafeCoordinate(bot, targetArea, dangerousArea);
    }
}
