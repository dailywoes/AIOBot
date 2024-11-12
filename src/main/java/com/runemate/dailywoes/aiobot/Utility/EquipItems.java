package com.runemate.dailywoes.aiobot.Utility;

import com.runemate.dailywoes.Bot;
import com.runemate.dailywoes.aiobot.Data.Item;
import com.runemate.dailywoes.aiobot.Utils.EquipmentUtils;
import com.runemate.game.api.script.framework.tree.LeafTask;

@SuppressWarnings("CanBeFinal")
public class EquipItems extends LeafTask {
    private final Bot bot;
    private final Item item;

    public EquipItems(Bot bot, Item item){
        this.bot = bot;
        this.item = item;
    }

    public void execute() {
        EquipmentUtils.equipItem(bot, item.getFullName(), true);
    }
}
