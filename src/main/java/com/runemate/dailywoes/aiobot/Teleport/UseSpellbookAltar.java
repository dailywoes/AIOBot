package com.runemate.dailywoes.aiobot.Teleport;

import com.runemate.dailywoes.aiobot.Data.SpellsData;
import com.runemate.dailywoes.Bot;
import com.runemate.game.api.hybrid.entities.GameObject;
import com.runemate.game.api.hybrid.local.Camera;
import com.runemate.game.api.hybrid.region.GameObjects;
import com.runemate.game.api.osrs.local.hud.interfaces.Magic;
import com.runemate.game.api.script.framework.tree.LeafTask;

import java.util.regex.Pattern;

import static com.runemate.dailywoes.aiobot.Utils.Utils.delayWhileMoving;
import static com.runemate.dailywoes.aiobot.Utils.Utils.delayWhileNotIdle;

public class UseSpellbookAltar extends LeafTask {
    private final Bot bot;
    public UseSpellbookAltar(Bot bot){
        this.bot = bot;
    }
    @Override
    public void execute() {
        //TODO add a case for other spellbook altars
        GameObject spellbookAltar = GameObjects.newQuery().names(Pattern.compile("Altar of the Occult")).results().first();
        if(spellbookAltar != null){
            if(spellbookAltar.isVisible()){
                Magic.Book requiredBook = SpellsData.valueOf(bot.getSlayerVariables().getTaskParameters()[bot.getSlayerVariables().getSpellIndex()]).getBook();
                switch(requiredBook){
                    case STANDARD   -> spellbookAltar.interact(Pattern.compile("Standard"));
                    case ANCIENT    -> spellbookAltar.interact(Pattern.compile("Ancient"));
                    case ARCEUUS    -> spellbookAltar.interact(Pattern.compile("Arceuus"));
                    case LUNAR      -> spellbookAltar.interact(Pattern.compile("Lunar"));
                }
                delayWhileNotIdle(250, 500);
                delayWhileMoving(500, 750);
            } else {
                Camera.turnTo(spellbookAltar);
            }
        }
    }
}
