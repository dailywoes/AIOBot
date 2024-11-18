package com.runemate.dailywoes.aiobot.Combat;

import com.runemate.dailywoes.Bot;
import com.runemate.game.api.script.framework.tree.BranchTask;
import com.runemate.game.api.script.framework.tree.TreeTask;
import com.runemate.game.api.hybrid.entities.Player;
import com.runemate.game.api.hybrid.entities.Npc;
import lombok.extern.log4j.Log4j2;

@Log4j2
public class IsThereTarget extends BranchTask {
    private final Bot bot;
    private final Player player;

    public IsThereTarget(Bot bot, Player player){
        this.player = player;
        this.bot = bot;
    }

    @Override
    public boolean validate() {
        try{
            Npc cTarget = bot.getCombatVariables().getTarget().getNpc();
            if(bot.getSlayerVariables().isBossTask()) return true;
            return ((cTarget != null) && (cTarget.isValid()));
        }catch(NullPointerException e){
            return false;
        }
    }

    @Override
    public TreeTask successTask() {
        log.info("Attacking target.");
        return new AttackTarget(bot, player);
    }

    @Override
    public TreeTask failureTask() {
        log.info("Attacking nearest.");
        return new AttackNearest(bot, player);
    }
}
