package com.runemate.dailywoes.aiobot.Listeners.Combat;

import com.runemate.dailywoes.Bot;
import com.runemate.dailywoes.aiobot.Utils.CombatPathing;
import com.runemate.dailywoes.aiobot.Utils.Utils;
import com.runemate.game.api.hybrid.entities.Projectile;
import com.runemate.game.api.hybrid.location.Coordinate;
import com.runemate.game.api.hybrid.region.Players;
import com.runemate.game.api.script.framework.listeners.ProjectileListener;
import com.runemate.game.api.script.framework.listeners.events.ProjectileLaunchEvent;

import java.util.ArrayList;

import static com.runemate.dailywoes.aiobot.Utils.CombatUtils.interruptCombatEvent;

public class ProjectileManager implements ProjectileListener {
    private final Bot bot;

    public ProjectileManager(Bot bot) {
        this.bot = bot;
    }

    @Override
    public void onProjectileLaunched(ProjectileLaunchEvent event) {
        if (event.getProjectile().getDefinition() == null) return;

        int projectileType = getProjectileType(event.getProjectile().getDefinition().getId());
        if (projectileType == 0) return;

        handleProjectileType(event.getProjectile(), projectileType);
    }

    private void handleProjectileType(Projectile projectile, int type) {
        switch(type) {
            case 1, 2 -> handleDangerousProjectile(projectile);
            case 3 -> handleIdleEvent();
        }
    }

    private void handleDangerousProjectile(Projectile projectile) {
        bot.getCombatVariables().getDangerousProjectiles().add(projectile);
    }

    private void handleIdleEvent() {
        interruptCombatEvent(bot);
    }

    public int getProjectileType(int id) {
        return switch(id) {
            //TODO increment these 1->2 2->3 etc.
            case 395 -> 3;  // Vorkath Zombie
            case 660 -> 1;  // Tekton Fireball
            case 1481 -> 1; // Vorkath Fireball
            case 1486 -> 2; // Adamant Dragon Poison
            default -> 0;
        };
    }

    public void clearOldProjectiles() {
        ArrayList<Projectile> dangerousProjectiles = new ArrayList<>(bot.getCombatVariables().getDangerousProjectiles());
        for(Projectile p : dangerousProjectiles){
            if(!p.isValid()){
                bot.getCombatVariables().getDangerousProjectiles().remove(dangerousProjectiles.indexOf(p));
            }
        }
    }

    public void addProjectileCollisionFlags() {
        ArrayList<Projectile> dangerousProjectiles = new ArrayList<>(bot.getCombatVariables().getDangerousProjectiles());
        for(Projectile p : dangerousProjectiles){
            int projectileId = getProjectileType(p.getDefinition().getId());
            Coordinate projectilePosition = p.getPosition();
            int radius = 1;

            if(projectileId == 1) radius = 2;
            if(projectileId == 2) radius = 3;

            CombatPathing path = new CombatPathing(bot);
            Coordinate futureProjectilePosition = path.generatePath(
                    projectilePosition,
                    Players.getLocal().getPosition(), false, true
            ).get(0);

            futureProjectilePosition.getArea().grow(radius - 1, radius - 1)
                    .getCoordinates()
                    .forEach(c -> Utils.addOrRemoveCollisionFlags(bot, c, 27, true));
        }
    }
}
