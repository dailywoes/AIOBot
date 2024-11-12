package com.runemate.dailywoes.aiobot.Data;

import com.runemate.dailywoes.Bot;
import com.runemate.game.api.hybrid.entities.Npc;
import com.runemate.game.api.hybrid.location.Area;
import com.runemate.game.api.hybrid.location.Coordinate;
import com.runemate.game.api.osrs.local.hud.interfaces.Prayer;
import lombok.Data;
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

    private boolean tag;
    private boolean freeze;
    private boolean tagged;
    private boolean ignore;
    private boolean trample;
    private boolean dangerous;
    private boolean aggressive;
    private boolean riskyMelee;

    private int attackSpeed;
    private int attackRange;


    private Integer deathId;
    private Integer flinchId;
    private ArrayList<Integer> attackIds;


    private Prayer prayerStyle;
    private AttackStyles weakness;

    Npc monster;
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

    public AttackStyles getWeakness(Bot bot, int id) {
        if(this.getName().equals("SPAWN_OF_SARACHNIS")) {
            return id == 963 ? AttackStyles.KALPHITE_QUEEN_P1 : AttackStyles.KALPHITE_QUEEN_P2;
        }else{
            return weakness;
        }
    }

    public Prayer getPrayerStyle(Bot bot, int id){
        if(this.getName().equals("SPAWN_OF_SARACHNIS") && id == 8715){
            return Prayer.PROTECT_FROM_MAGIC;
        }else if(this.getName().equals("SPAWN_OF_SARACHNIS")){
            return Prayer.PROTECT_FROM_MELEE;
        }else if(this.getName().equals("ADAMANT_DRAGON")){
            return bot.getConfig().DRAGON_STYLE.equals("MELEE") ? Prayer.PROTECT_FROM_MAGIC : Prayer.PROTECT_FROM_MISSILES;
        }else if(this.getName().equals("RUNE_DRAGON")){
            return bot.getConfig().DRAGON_STYLE.equals("MELEE") ? Prayer.PROTECT_FROM_MAGIC : Prayer.PROTECT_FROM_MISSILES;
        }else if(this.getName().equals("VORKATH")){
            return bot.getConfig().DRAGON_STYLE.equals("MELEE") ? Prayer.PROTECT_FROM_MAGIC : Prayer.PROTECT_FROM_MISSILES;
        }else{
            return this.prayerStyle;
        }
    }


    public Prayer getAlternatePrayerStyle(boolean alternate) {
        if(
                this.getName().equals("DUSK") ||
                this.getName().equals("CERBERUS")
        ) {
            return alternate ? Prayer.PROTECT_FROM_MELEE : Prayer.PROTECT_FROM_MISSILES;
        }else if(
                this.getName().equals("ALCHEMICAL_HYDRA") ||
                this.getName().equals("TZTOK_JAD") ||
                this.getName().equals("JALTOK_JAD") ||
                this.getName().equals("JAL_AK")
        ) {
            return alternate ? Prayer.PROTECT_FROM_MAGIC : Prayer.PROTECT_FROM_MISSILES;
        }else{
            return this.prayerStyle;
        }
    }

    public void resetAttackTicks(int animationId) {
        if (this.getAttackIds().contains(animationId)) {
            if(animationId == 7601){
                this.setTicks(this.getAttackSpeed() + 5);
            }if(animationId == 7611){
                this.setTicks(this.getAttackSpeed() + 4);
            }else{
                this.setTicks(this.getAttackSpeed());
            }
            this.setPrayerOverride(null);
        }
        else if (this.getTicks() == 0 && this.getFlinchId() == animationId) {
            this.setTicks(this.getAttackSpeed());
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
            return this.trample;
        }
    }

    public int getAttackRange(Monster m){
        if(dusk.test(m)){
            return 16;
        }else{
            return this.attackRange;
        }
    }

    public boolean getRiskyMelee(Bot bot){
        if(this.getName().equals("VORKATH") && Objects.equals(bot.getConfig().DRAGON_STYLE, "RANGE")){
            return true;
        }else{
            return this.riskyMelee;
        }
    }


}
