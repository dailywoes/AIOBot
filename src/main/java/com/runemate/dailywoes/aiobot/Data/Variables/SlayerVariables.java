package com.runemate.dailywoes.aiobot.Data.Variables;

import com.runemate.dailywoes.aiobot.BotStates.SlayerStates.SlayerStates;
import com.runemate.dailywoes.Bot;
import com.runemate.dailywoes.aiobot.Data.GameData.BossesData;
import com.runemate.dailywoes.aiobot.Data.GameData.SlayerMonsterData;
import com.runemate.dailywoes.aiobot.Data.SlayerData.SlayerMaster;
import com.runemate.dailywoes.aiobot.Data.SlayerData.SlayerTask;
import com.runemate.dailywoes.aiobot.Utils.EquipmentUtils;
import com.runemate.dailywoes.aiobot.Utils.SlayerUtils;
import com.runemate.game.api.hybrid.location.Coordinate;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.log4j.Log4j2;

import static com.runemate.dailywoes.aiobot.BotStates.SlayerStates.SlayerStates.SLAYING;
import static com.runemate.dailywoes.aiobot.Utils.Utils.deactivateCombatListener;

@Getter
@Setter
@Log4j2
public class SlayerVariables {

    private SlayerStates state = SlayerStates.SLAYING_SETUP;

    private SlayerMaster master;
    private SlayerTask task;

    private SlayerMonsterData.SlayerMonster monster;
    private BossesData.Boss boss;
    //private String[] masterParameters;
    //private String[] taskParameters;

    private int destinationIndex = 8;
    private int obstacleIndex = 9;
    private int teleportIndex = 0;
    private int locationIndex = 1;
    private int monsterIndex = 3;
    private int cannonIndex = 5;
    private int spellIndex = 6;
    private int styleIndex = 2;
    private int skipIndex = 7;
    private int itemIndex = 4;

    private boolean arrived = false;

    private boolean bossTask = false;
    private boolean raid = false;

    private Coordinate logoutLocation;

    private int raidStep = 0;

    public void setState(Bot bot, SlayerStates state) {
        if(state != SLAYING){
            deactivateCombatListener(bot);
        }else{
            SlayerUtils.setStyle(bot);
            EquipmentUtils.doWeNeedToChangeEquipment(bot, false);
        }
        log.info("Switching slayer step state to {}", state);
        this.state = state;
    }

}
