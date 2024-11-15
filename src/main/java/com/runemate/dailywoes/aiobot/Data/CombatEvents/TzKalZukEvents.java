package com.runemate.dailywoes.aiobot.Data.CombatEvents;

import com.runemate.dailywoes.Bot;
import com.runemate.dailywoes.aiobot.Data.GameData.GameObjectsData;
import com.runemate.dailywoes.aiobot.Data.GameData.Monster;
import com.runemate.game.api.hybrid.entities.Player;
import com.runemate.game.api.hybrid.region.Npcs;
import lombok.extern.log4j.Log4j2;

import java.util.List;

@Log4j2
public enum TzKalZukEvents {

    FOLLOW_ZUK_SHIELD {
        @Override
        public boolean setEvent(Bot bot, Player player, List <Monster> monsters){
            Npcs.newQuery().names(GameObjectsData.getGameObject("INFERNO_ANCESTRAL_GLYPH").getFullName()).results().nearest();
//            Coordinate safeTile = new Coordinate((nPillar.getPosition().getX() + 1), (nPillar.getPosition().getY() + 3), nPillar.getPosition().getPlane());
//            if (!Objects.equals(player.getServerPosition(), safeTile)) {
//                return defensivePath(bot, player, monsters, nPillar, safeTile, true);
//            }else{
//                bot.getCombatVariables().setCombatEvent(true);
//                bot.getCombatVariables().setSwitchingPillars(false);
//                return true;
//            }
            return false;
        }
    };

    public abstract boolean setEvent(Bot bot, Player player, List<Monster> monsters);
}
