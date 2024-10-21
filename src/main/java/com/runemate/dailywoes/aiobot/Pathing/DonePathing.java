package com.runemate.dailywoes.aiobot.Pathing;



import com.runemate.dailywoes.Bot;
import com.runemate.game.api.script.framework.tree.LeafTask;
import lombok.AllArgsConstructor;

@AllArgsConstructor

public class DonePathing extends LeafTask {
    private final Bot bot;

    @Override
    public void execute() {
        switch (bot.getGeneralVariables().getState()) {
            case SLAYING -> bot.getSlayerVariables().setArrived(true);
        }
    }
}
