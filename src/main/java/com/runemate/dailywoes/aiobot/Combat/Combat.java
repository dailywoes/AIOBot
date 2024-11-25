package com.runemate.dailywoes.aiobot.Combat;

import com.runemate.dailywoes.aiobot.Data.SettingsData.AttackStyles.AttackStyles;
import com.runemate.dailywoes.aiobot.Looting.IsThereLoot;
import com.runemate.dailywoes.Bot;
import com.runemate.dailywoes.aiobot.Utility.DoNothing;

import com.runemate.game.api.script.framework.tree.BranchTask;
import com.runemate.game.api.script.framework.tree.TreeTask;
import com.runemate.game.api.hybrid.entities.Player;
import com.runemate.game.api.hybrid.region.Players;
import com.runemate.game.api.hybrid.RuneScape;
import lombok.extern.log4j.Log4j2;

import static com.runemate.dailywoes.aiobot.Utils.CombatUtils.areWeNotUsingEventEquipment;

@Log4j2
public class Combat extends BranchTask {
    private final Bot bot;
    private final Player player;

    public Combat(Bot bot) {
        this.player = Players.getLocal();
        this.bot = bot;
    }

    @Override
    public boolean validate() {
        //if(bot.getCombatVariables().isCombatLoop()){
            if(System.currentTimeMillis() - bot.getCombatVariables().getTimer() < 2400){
                //TODO as of rn this is only inferno jal-ak deaths
                areWeNotUsingEventEquipment(bot, AttackStyles.NIBBLER_FREEZE, false);
                return false;
            }
            bot.getCombatVariables().setTimer(0);
            return (player != null && !bot.getCombatVariables().isIdle() && !RuneScape.isCutscenePlaying());
//        }else{
//            return false;
//        }
    }

    @Override
    public TreeTask successTask() {
        if (!bot.getSlayerVariables().isBossTask()) {
            return new IsThereLoot(bot, player);
        } else {
            return new IsThereMonsters(bot, player);
        }
    }

    @Override
    public TreeTask failureTask() {
        //log.info("Idling.");
        return new DoNothing();
    }
}
