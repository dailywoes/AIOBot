package com.runemate.dailywoes.aiobot.Data.Variables;

import com.runemate.game.api.hybrid.entities.details.Locatable;
import com.runemate.game.api.hybrid.location.navigation.Path;
import com.runemate.game.api.hybrid.location.navigation.cognizant.ScenePath;
import com.runemate.game.api.hybrid.web.WebPath;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;

@Getter
@Setter
public class PathingVariables {

    private ArrayList<String> obstacles = new ArrayList<>();
    private ArrayList<Integer> obstacleTypes = new ArrayList<>();

    private String[] destination;
    private Integer destinationType;

    private Path path;
    //private ScenePath scenePath;

    private WebPath webPath;

    private Locatable lastStep;



    public void resetPath() {
        path = null;
    }

//    //public void resetScenePath(){
//        scenePath = null;
//    }

    public void resetWebPath(){
        webPath = null;
    }

    public void removeObstacle(){
        if(!obstacles.isEmpty()){
            obstacles.remove(0);
            obstacleTypes.remove(0);
        }
    }
}
