package com.runemate.dailywoes.aiobot.Looting;

import com.runemate.dailywoes.aiobot.Combat.IsThereAvoidableAttack;
import com.runemate.dailywoes.Bot;
import com.runemate.game.api.script.framework.tree.BranchTask;

import com.runemate.game.api.script.framework.tree.TreeTask;
import com.runemate.game.api.hybrid.entities.Player;
import lombok.extern.log4j.Log4j2;

import static com.runemate.dailywoes.aiobot.Utils.Utils.isThereLootOnGround;

@Log4j2
public class IsThereLoot extends BranchTask {
    private final Bot bot;
    private final Player player;

    public IsThereLoot(Bot bot, Player player){
        this.player = player;
        this.bot = bot;
    }

    @Override
    public boolean validate() {
        if(player.getArea() != null){
            return isThereLootOnGround(bot, player);
        }
        return false;
    }

    @Override
    public TreeTask successTask() {
        log.info("There is loot on floor.");
        return new CanWeAlchAnything(bot, player, bot.getCombatVariables().getLoot());
    }

    @Override
    public TreeTask failureTask() {
        log.info("There is no loot on floor.");
        return new IsThereAvoidableAttack(bot, player);
    }
}
