package com.runemate.dailywoes.aiobot.Utility;

import com.runemate.dailywoes.Bot;
import com.runemate.dailywoes.aiobot.Utils.EquipmentUtils;
import com.runemate.game.api.script.framework.tree.LeafTask;

@SuppressWarnings("CanBeFinal")
public class EquipItems extends LeafTask {
    private final Bot bot;
    private final String i;

    public EquipItems(Bot bot, String i){
        this.bot = bot;
        this.i = i;
    }

    public void execute() {
        EquipmentUtils.equipItem(bot, i, true);
    }
}
