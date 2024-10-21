package com.runemate.dailywoes.aiobot.UI.instructions;

import com.runemate.dailywoes.Bot;
import com.runemate.dailywoes.aiobot.UI.SettingsView;
import com.runemate.dailywoes.aiobot.UI.TitledVBox;
import com.runemate.game.api.hybrid.Environment;
import javafx.geometry.Insets;
import javafx.scene.Node;
import javafx.scene.layout.HBox;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.log4j.Log4j2;

import java.util.ArrayList;
import java.util.List;

@Log4j2
@Getter
public abstract class InstructionsView extends SettingsView {
    final InstructionsNodes nodes;
    final InstructionsProps props;
    final Bot bot;
    @Setter
    String profileName = "default";

    public InstructionsView() {
        bot = (Bot) Environment.getBot();
        nodes = new InstructionsNodes();
        props = new InstructionsProps();
        buildPage();
    }

    @Override
    public void initNodes() {
        String[] is = ((Bot) bot).instructionsSettings();
        getNodes().setP1(buildLabel(is[0], getBoxWidth() / 2, 200, true, true));
        getNodes().setP2(buildLabel(is[1], getBoxWidth() / 2, 200, true, true));
        getNodes().setP3(buildLabel(is[2], getBoxWidth() / 2, 200, true, true));
//        getNodes().setP4(buildLabel(is[3], getBoxWidth() / 2, 200, true, true));
//        getNodes().setP5(buildLabel(is[4], getBoxWidth() / 2, 200, true, true));
//        getNodes().setP6(buildLabel(is[5], getBoxWidth() / 2, 200, true, true));
//        getNodes().setP7(buildLabel(is[6], getBoxWidth() / 2, 200, true, true));
//        getNodes().setP8(buildLabel(is[7], getBoxWidth() / 2, 200, true, true));
    }

    @Override
    public void cacheAndAddRowBoxes() {
        if(bot instanceof Bot) {
            List<TitledVBox> boxes = new ArrayList<>();

            getNodes().setP1Box(buildInstructionsRowBox());
            boxes.add(getNodes().getP1Box());

            getNodes().setP2Box(buildDebugRowBox());
            boxes.add(getNodes().getP2Box());

            getChildren().addAll(boxes);
        }
    }

    private TitledVBox buildInstructionsRowBox() {
        int cols = 2;

        List<Node> nodes = new ArrayList<>();
        if(getNodes().getP1().isManaged()) nodes.add(buildHBoxWithChildren(getBoxWidth() / cols, 200, getBoxWidth() / cols, getNodes().getP1()));
        if(getNodes().getP2().isManaged()) nodes.add(buildHBoxWithChildren(getBoxWidth() / cols, 200, getBoxWidth() / cols, getNodes().getP2()));
        HBox[] labelBox1 = buildModularHBoxWithChildren(getBoxWidth(), 200, getBoxWidth(), cols + 1, nodes);
        for(HBox h : labelBox1){
            h.setPadding(new Insets(5, 10, -5, 10));
        }

        List<Node> boxes = new ArrayList<>();

        boxes.add(labelBox1[0]);
        //boxes.add(labelBox2[0]);
        Node[] boxNodes = new Node[boxes.size()];
        for(int x = 0; x < boxNodes.length; x++){
            boxNodes[x] = boxes.get(x);
        }

        String[] is = ((Bot) bot).instructionsSettings();
        String[] lines = is[0].split("\r\n|\r|\n");
        return buildRowBox("Instructions", getBoxWidth(), 20 * lines.length, getBoxWidth(), boxNodes);
    }

    private TitledVBox buildDebugRowBox() {
        int cols = 1;

        List<Node> nodes = new ArrayList<>();
        if(getNodes().getP3().isManaged()) nodes.add(buildHBoxWithChildren(getBoxWidth() / cols, 200, getBoxWidth() / cols, getNodes().getP3()));
        HBox[] labelBox1 = buildModularHBoxWithChildren(getBoxWidth(), 200, getBoxWidth(), cols + 1, nodes);
        for(HBox h : labelBox1){
            h.setPadding(new Insets(5, 10, -5, 10));
        }

        List<Node> boxes = new ArrayList<>();

        boxes.add(labelBox1[0]);
        //boxes.add(labelBox2[0]);
        Node[] boxNodes = new Node[boxes.size()];
        for(int x = 0; x < boxNodes.length; x++){
            boxNodes[x] = boxes.get(x);
        }

        String[] is = ((Bot) bot).instructionsSettings();
        String[] lines = is[2].split("\r\n|\r|\n");
        return buildRowBox("Debug Instructions", getBoxWidth(), 20 * lines.length, getBoxWidth(), boxNodes);
    }
}
