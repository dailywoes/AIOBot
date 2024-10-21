package com.runemate.dailywoes.aiobot.Bank;

import com.runemate.dailywoes.Bot;
import com.runemate.game.api.hybrid.entities.GameObject;
import com.runemate.game.api.hybrid.location.Coordinate;
import com.runemate.game.api.hybrid.region.GameObjects;
import com.runemate.game.api.script.framework.tree.LeafTask;
import lombok.AllArgsConstructor;
import lombok.extern.log4j.Log4j2;

import static com.runemate.dailywoes.aiobot.Utils.PathingUtils.walkToCoordinate;

@AllArgsConstructor
@Log4j2
public class PathBank extends LeafTask {
    private final Bot bot;

    @Override
    public void execute() {
        String action = "Bank";
        GameObject bank = GameObjects.newQuery().actions(action).results().nearest();
        if (bank != null && bank.getPosition() != null && !bank.isVisible()) {
            Coordinate bankTile = bank.getPosition().getArea().getSurroundingCoordinates().stream().filter(Coordinate::isReachable).toList().get(0);
            if(bankTile != null) walkToCoordinate(bot, bankTile);
        }
        //TODO CATCH for error, teleport / reset
    }
}
