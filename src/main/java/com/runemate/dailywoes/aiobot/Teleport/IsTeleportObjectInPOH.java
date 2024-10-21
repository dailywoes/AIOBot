package com.runemate.dailywoes.aiobot.Teleport;

import com.runemate.dailywoes.aiobot.Data.TeleportLocations;
import com.runemate.dailywoes.aiobot.Data.TeleportObjects;
import com.runemate.dailywoes.Bot;
import com.runemate.game.api.script.framework.tree.BranchTask;
import com.runemate.game.api.script.framework.tree.TreeTask;
import lombok.extern.log4j.Log4j2;

import java.util.Objects;

import static com.runemate.dailywoes.aiobot.Data.TeleportLocations.POH;

@Log4j2
public class IsTeleportObjectInPOH extends BranchTask {
    private final TeleportLocations teleport;
    private final Bot bot;
    private final boolean step;

    public IsTeleportObjectInPOH(Bot bot, TeleportLocations teleport, boolean step){
        this.teleport = teleport;
        this.step = step;
        this.bot = bot;
    }
    @Override
    public boolean validate() {
        return Objects.equals("House", TeleportObjects.valueOf(teleport.getTeleportObject(bot)).getType(bot));
    }

    @Override
    public TreeTask successTask() {
        log.info("Teleport object is in POH.");
        return new Teleport(bot, POH, true);
    }

    @Override
    public TreeTask failureTask() {
        log.info("Teleport object is not in POH.");
        return new IsTeleportObjectRegion(bot, teleport);
    }
}

