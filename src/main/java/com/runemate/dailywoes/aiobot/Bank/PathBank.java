package com.runemate.dailywoes.aiobot.Bank;

import com.runemate.dailywoes.Bot;
import com.runemate.game.api.hybrid.entities.GameObject;
import com.runemate.game.api.hybrid.location.Coordinate;
import com.runemate.game.api.hybrid.region.Banks;
import com.runemate.game.api.hybrid.region.GameObjects;
import com.runemate.game.api.script.framework.tree.LeafTask;
import lombok.AllArgsConstructor;
import lombok.extern.log4j.Log4j2;

import java.util.regex.Pattern;

import static com.runemate.dailywoes.aiobot.Utils.PathingUtils.walkToCoordinate;

@AllArgsConstructor
@Log4j2
public class PathBank extends LeafTask {
    private final Bot bot;

    @Override
    public void execute() {
        GameObject bank = GameObjects.newQuery().names(Pattern.compile("Bank")).actions("Bank", "Use").results().nearest();
        if (bank != null && bank.getPosition() != null && !bank.isVisible()) {
            Coordinate bankTile = Banks.getLoaded().nearest().getPosition();
            if(bankTile != null) walkToCoordinate(bot, bankTile);
        }
        //TODO CATCH for error, teleport / reset
    }
}
