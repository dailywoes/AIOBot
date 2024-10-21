package com.runemate.dailywoes.aiobot.UI.equipment;

import com.runemate.dailywoes.Bot;
import com.runemate.dailywoes.aiobot.UI.SettingsView;
import com.runemate.dailywoes.aiobot.UI.TitledVBox;
import com.runemate.game.api.hybrid.Environment;
import javafx.scene.Node;
import javafx.scene.layout.HBox;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.log4j.Log4j2;

import java.util.ArrayList;
import java.util.List;

@Log4j2
@Getter
public abstract class EquipmentView extends SettingsView {
    final EquipmentNodes nodes;
    final EquipmentProps props;
    final Bot bot;
    @Setter
    String profileName = "default";

    public EquipmentView() {
        bot = (Bot) Environment.getBot();
        nodes = new EquipmentNodes();
        props = new EquipmentProps();
        buildPage();
    }

    @Override
    public void initNodes() {
        boolean[] es = bot.equipSettings();
        List<EquipmentBox> enabledEquipment = new ArrayList<>();

        for (int x = 0; x < es.length; x++) {
            if(es[x]) enabledEquipment.add(buildEquipmentRowBox(getNodes().getGearSet()[x], getBoxWidth(), 280, getBoxWidth(), es[x], es[x], new GearBoxController(getNodes().getGearSet()[x] + " Equipment")));
        }

        EquipmentBox[] equipment = enabledEquipment.toArray(EquipmentBox[]::new);
        getNodes().setEquipment(equipment);
    }

    @Override
    public void cacheAndAddRowBoxes() {
        boolean[] es = bot.equipSettings();

        List<TitledVBox> boxes = new ArrayList<>();
        if(!bot.getMetadata().getVariantName().contains("Prayer Helper")){
            if(es[0] | es[1] | es[2] | es[3]
                    | es[4] | es[5] | es[6]
                    | es[7] | es[8] | es[9]
                    | es[10] | es[11] | es[12]
                    | es[13] | es[14] | es[15]
                    | es[16] | es[17] | es[18]
                    | es[19] | es[20] | es[21]
            ){
                getNodes().setEquipmentBox(buildEquipmentRowBox());
                boxes.add(getNodes().getEquipmentBox());
            }
        }

        getChildren().addAll(boxes);
    }

    private TitledVBox buildEquipmentRowBox() {
        int cols = 3;

        List<Node> nodes = new ArrayList<>();

        for(int x = 0; x < getNodes().getEquipment().length; x++){
            if(getNodes().getEquipment()[x].isManaged()) nodes.add(buildHBoxWithChildren(getBoxWidth() / cols, getNodeHeight(), getBoxWidth() / cols, getNodes().getEquipment()[x]));
        }

        while(nodes.size() % cols != 0) nodes = padNodes(nodes, getBoxWidth() / cols, getNodeHeight());

        HBox[] typeBox = buildModularHBoxWithChildren(getBoxWidth(), getNodeHeight(), getBoxWidth(), cols, nodes);
        return buildRowBox("Equipment Settings", getBoxWidth(), getNodeHeight() * ((int) Math.ceil((double) nodes.size() / cols) + 1), getBoxWidth(), typeBox);
    }
}
