package com.runemate.dailywoes.aiobot.Data;

import com.runemate.dailywoes.Bot;
import com.runemate.dailywoes.aiobot.Data.GameData.MonstersData;
import com.runemate.game.api.hybrid.entities.Npc;
import com.runemate.game.api.hybrid.location.Area;
import com.runemate.game.api.hybrid.location.Coordinate;
import com.runemate.game.api.osrs.local.hud.interfaces.Prayer;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.log4j.Log4j2;

import java.util.Objects;

import static com.runemate.dailywoes.aiobot.Utils.CombatUtils.duskP4;

@Getter
@Setter
@Log4j2
public class Monster {

    //Data
    private Npc npc;
    private String name;
    private MonstersData.Monster monster;

    //Positioning
    private Coordinate currentPos;
    private Coordinate nextPos;
    private Area area;

    //Int values
    private int hp;
    private int id;
    private int index;
    private int length;

    //Tick Tracking
    private int ticks;
    private int LOSTicks;//
    private int deathTicks;//
    private int ignoreTicks;
    private int lastLOSTicks;//

    //States
    private int alternate;

    private boolean tag;
    private boolean LOS;//
    private boolean alive;//
    private boolean stuck;
    private boolean tagged;
    private boolean ignore;
    private boolean moving;
    private boolean frozen;
    private boolean doubleAttack;
    private Prayer prayerOverride;//

    public void resetAttackTicks(int animationId) {
        log.info("animation ID: {}", animationId);
        log.info("attack IDs: {}", this.monster.getAttackIds());
        if (this.monster.getAttackIds().contains(animationId)) {
            if(animationId == 7601){
                this.setTicks(this.monster.getAttackSpeed() + 5);
            }if(animationId == 7611){
                this.setTicks(this.monster.getAttackSpeed() + 4);
            }if((animationId == 7775 || animationId == 7801)){
                if(!this.doubleAttack){
                    this.setTicks(this.monster.getAttackSpeed());
                    this.setDoubleAttack(true);
                }else{
                    this.setDoubleAttack(false);
                }
            }
            else{
                this.setTicks(this.monster.getAttackSpeed());
            }
            this.setPrayerOverride(null);
        }
        else if (this.getTicks() == 0 && this.monster.getFlinchId() == animationId) {
            this.setTicks(this.monster.getAttackSpeed());
            this.setPrayerOverride(null);
        }
    }

    public boolean getIgnore(){
//        if(this.name.equals("DUSK") && this.id == 7855){
//            //DUSK
//            return true;
//        }else
        if(this.name.equals("TEKTON") && this.id == 7545) {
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
        if(this.getId() == 7855 || this.getId() == 7882 || this.getId() == 7887 || this.getId() == 7888 || this.getId() == 7889){
            return true;
        }else{
            return this.monster.isTrample();
        }
    }

    public int getAttackRange(){
        if(duskP4.test(this)){
            return 16;
        }else{
            return this.monster.getAttackRange();
        }
    }

    public boolean getRiskyMelee(Bot bot){
        return switch(this.getName()){
            //TODO FIGHTCAVE MELEE
            case "TOK_XIL"        -> true;
            case "KET_ZEK"        -> true;
            case "JAL_AK"         -> false;
            case "JAL_IMKOT"      -> false;
            case "JAL_XIL"        -> true;
            case "JAL_ZEK"        -> true;
            case "TZTOK_JAD"      -> true;
            case "JALTOK_JAD"     -> true;
            case "VORKATH"        -> Objects.equals(bot.getConfig().DRAGON_STYLE, "RANGE");
            //case SARACHNIS      -> true;
            default -> false;
        };
    }
}