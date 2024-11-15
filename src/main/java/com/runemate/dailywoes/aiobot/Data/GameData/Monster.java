package com.runemate.dailywoes.aiobot.Data.GameData;

import com.runemate.dailywoes.Bot;
import com.runemate.dailywoes.aiobot.Data.SettingsData.AttackStyles.AttackStyles;
import com.runemate.game.api.hybrid.entities.Npc;
import com.runemate.game.api.hybrid.location.Area;
import com.runemate.game.api.hybrid.location.Coordinate;
import com.runemate.game.api.osrs.local.hud.interfaces.Prayer;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.Objects;

import static com.runemate.dailywoes.aiobot.Utils.CombatUtils.dusk;

@Getter
@Setter
public class Monster {

    private String name;
    private String fullName;
    private MonstersData.Monster monster;

    private boolean tag;
    private boolean tagged;
    private boolean ignore;

    private boolean riskyMelee;


    Npc npc;
    Coordinate currentPos;
    Coordinate nextPos;
    Area area;
    int ticks;
    int alternate;
    boolean delay;//
    boolean LOS;//
    boolean stuck;
    boolean frozen;
    boolean alive;//
    //boolean ignore;
    boolean isMoving;
    int index;
    int id;
    int length;//
    int LOSTicks;//
    int deathTicks;//
    int ignoreTicks;
    int lastLOSTicks;//
    Prayer prayerOverride;//
    int hp;

    public void resetAttackTicks(int animationId) {
        if (this.monster.getAttackIds().contains(animationId)) {
            if(animationId == 7601){
                this.setTicks(this.monster.getAttackSpeed() + 5);
            }if(animationId == 7611){
                this.setTicks(this.monster.getAttackSpeed() + 4);
            }else{
                this.setTicks(this.monster.getAttackSpeed());
            }
            this.setPrayerOverride(null);
        }
        else if (this.getTicks() == 0 && this.monster.getFlinchId() == animationId) {
            this.setTicks(this.monster.getAttackSpeed());
            this.setPrayerOverride(null);
            this.setDelay(false);
        }
    }

    public boolean getIgnore(){
        if(this.name.equals("DUSK") && this.id == 7855){
            //DUSK
            return true;
        }else if(this.name.equals("TEKTON") && this.id == 7545) {
            //TEKTON
            return true;
        }else if(this.name.equals("TEKTON_ENRAGED") && this.id == 7545) {
            //TEKTON
            return true;
        }else{
            return ignore;
        }
    }

    public boolean isTrample(){
        if(this.getId() == 7882 || this.getId() == 7887 || this.getId() == 7888 || this.getId() == 7889){
            return true;
        }else{
            return this.monster.isTrample();
        }
    }

    public int getAttackRange(){
        if(dusk.test(this)){
            return 16;
        }else{
            return this.monster.getAttackRange();
        }
    }

    public boolean getRiskyMelee(Bot bot){
        if(this.getName().equals("VORKATH") && Objects.equals(bot.getConfig().DRAGON_STYLE, "RANGE")){
            return true;
        }else{
            return this.monster.isDangerous();
        }
    }
}