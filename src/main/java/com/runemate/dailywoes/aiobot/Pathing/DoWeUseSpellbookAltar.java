package com.runemate.dailywoes.aiobot.Pathing;

import com.runemate.dailywoes.aiobot.Data.GameData.SpellsData;
import com.runemate.dailywoes.Bot;
import com.runemate.game.api.hybrid.entities.GameObject;
import com.runemate.game.api.hybrid.entities.Player;
import com.runemate.game.api.hybrid.region.GameObjects;
import com.runemate.game.api.hybrid.region.Players;
import com.runemate.game.api.hybrid.util.calculations.Distance;
import com.runemate.game.api.osrs.local.hud.interfaces.Magic;
import com.runemate.game.api.script.framework.tree.BranchTask;
import com.runemate.game.api.script.framework.tree.TreeTask;
import lombok.AllArgsConstructor;
import lombok.extern.log4j.Log4j2;

import java.util.Objects;
import java.util.regex.Pattern;

@Log4j2
@AllArgsConstructor
public class DoWeUseSpellbookAltar extends BranchTask {
    private final Bot bot;
    private final Player player;

    private GameObject spellbookAltar;

    public DoWeUseSpellbookAltar(Bot bot, Player player){
        this.bot = bot;
        this.player = player;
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
        Magic.Book requiredBook = SpellsData.getSpell(bot.getSlayerVariables().getTask().getSpell()).getBook();

        log.info("Current spellbook is: {}", currentBook.toString());
        log.info("Required spellbook is: {}", requiredBook.toString());
        if(!Objects.equals(currentBook, requiredBook)){
            return new UseSpellbookAltar(bot);
        }else{
            return new HaveObstacles(bot, player);
        }
    }

    @Override
    public TreeTask failureTask() {
        return new HaveObstacles(bot, player);
    }
}
