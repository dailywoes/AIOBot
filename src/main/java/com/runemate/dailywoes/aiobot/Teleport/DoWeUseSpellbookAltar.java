package com.runemate.dailywoes.aiobot.Teleport;

import com.runemate.dailywoes.aiobot.Data.SpellsData;
import com.runemate.dailywoes.aiobot.Data.TeleportLocations;
import com.runemate.dailywoes.Bot;
import com.runemate.game.api.hybrid.entities.GameObject;
import com.runemate.game.api.hybrid.entities.Player;
import com.runemate.game.api.hybrid.region.GameObjects;
import com.runemate.game.api.hybrid.region.Players;
import com.runemate.game.api.hybrid.util.calculations.Distance;
import com.runemate.game.api.osrs.local.hud.interfaces.Magic;
import com.runemate.game.api.script.framework.tree.BranchTask;
import com.runemate.game.api.script.framework.tree.TreeTask;
import lombok.extern.log4j.Log4j2;

import java.util.Objects;
import java.util.regex.Pattern;

@Log4j2
public class DoWeUseSpellbookAltar extends BranchTask {
    private final TeleportLocations teleport;
    private final Bot bot;
    private GameObject spellbookAltar;

    public DoWeUseSpellbookAltar(Bot bot, TeleportLocations teleport){
        this.teleport = teleport;
        this.bot = bot;
    }

    @Override
    public boolean validate() {
        Player player = Players.getLocal();
        spellbookAltar = GameObjects.newQuery().names(Pattern.compile("Altar of the Occult"), Pattern.compile("Ancient altar"), Pattern.compile("Dark altar"), Pattern.compile("Lunar altar")).results().first();
        if(spellbookAltar != null){
            return (Distance.between(spellbookAltar, player) < 30);
        }else{
            return false;
        }
    }

    @Override
    public TreeTask successTask() {
        Magic.Book currentBook = Magic.Book.getCurrent();
        Magic.Book requiredBook = SpellsData.valueOf(bot.getSlayerVariables().getTaskParameters()[bot.getSlayerVariables().getSpellIndex()]).getBook();

        log.info("Current spellbook is: " + currentBook.toString());
        log.info("Required spellbook is: " + requiredBook.toString());
        if(!Objects.equals(currentBook, requiredBook)){
            return new UseSpellbookAltar(bot);
        }else{
            return new IsTeleportObjectFairyRing(bot, teleport);
        }
    }

    @Override
    public TreeTask failureTask() {
        return new IsTeleportObjectFairyRing(bot, teleport);
    }
}
