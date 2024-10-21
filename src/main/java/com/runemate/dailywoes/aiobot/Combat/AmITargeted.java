package com.runemate.dailywoes.aiobot.Combat;

import com.runemate.dailywoes.aiobot.Data.SlayerMonsters;
import com.runemate.dailywoes.Bot;
import com.runemate.dailywoes.aiobot.Data.Bosses;
import com.runemate.game.api.hybrid.entities.definitions.NpcDefinition;

import com.runemate.game.api.hybrid.region.Npcs;
import com.runemate.game.api.hybrid.region.Players;
import com.runemate.game.api.script.framework.tree.BranchTask;
import com.runemate.game.api.script.framework.tree.TreeTask;
import com.runemate.game.api.hybrid.entities.Player;
import com.runemate.game.api.hybrid.entities.Actor;
import com.runemate.game.api.hybrid.local.Varbits;
import com.runemate.game.api.hybrid.local.Varbit;
import com.runemate.game.api.hybrid.entities.Npc;
import lombok.extern.log4j.Log4j2;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import static com.runemate.dailywoes.aiobot.Utils.Utils.activateConsumablesListener;

@Log4j2
public class AmITargeted extends BranchTask {
    private final Bot bot;
    private final Player player;
    private Npc monster;

    public AmITargeted(Bot bot, Player player) {
        this.player = player;
        this.bot = bot;
    }

    @Override
    public boolean validate() {
        Varbit multi = Varbits.load(4605);

        if (multi == null) return false;
        if (player == null) return false;
        if (multi.getValue() == 1) return false;

        List<Npc> monsters = new ArrayList<>(Npcs.newQuery().actions("Disturb", "Attack")
                .within(Players.getLocal().getServerPosition().getArea().grow(40, 40)).results());
        for (Npc m : monsters) {
            log.info("Monster is: " + m);
            log.info("Monster target is: " + m.getTarget());
            Actor mTarget = m.getTarget();
            if(mTarget == null) continue;
            log.info("mTarget is: " + mTarget);
            if (Objects.equals(mTarget, player) && m.getPosition().isReachable()) {
                boolean flag;
                if (bot.getSlayerVariables().isBossTask()) {
                    flag = Objects.equals(m.getName(), Bosses.valueOf(bot.getSlayerVariables().getTaskParameters()[bot.getSlayerVariables().getMonsterIndex()]).getName());
                } else {
                    flag = Objects.equals(m.getName(), SlayerMonsters.valueOf(bot.getSlayerVariables().getTaskParameters()[bot.getSlayerVariables().getMonsterIndex()]).getFullName(bot.getSlayerVariables().getTaskParameters()[bot.getSlayerVariables().getLocationIndex()]));
                }
                log.info("M name is: " + m.getName());
                log.info("Flag is: " + flag);
                if (flag) {
                    NpcDefinition mDef = m.getActiveDefinition();
                    if(mDef == null) continue;
                    if (mDef.getActions().contains("Attack")) {
                        activateConsumablesListener(bot);
                        this.monster = m;
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override
    public TreeTask successTask() {
        log.info("I am being targeted.");
        return new AmITargetingAttacker(bot, player, monster);
    }

    @Override
    public TreeTask failureTask() {
        log.info("I am not being targeted.");
        return new IsThereTarget(bot, player);
    }
}