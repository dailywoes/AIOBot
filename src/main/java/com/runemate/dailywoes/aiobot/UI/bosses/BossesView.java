package com.runemate.dailywoes.aiobot.UI.bosses;

import com.runemate.dailywoes.Bot;
import com.runemate.dailywoes.aiobot.UI.SettingsView;
import com.runemate.dailywoes.aiobot.UI.TitledVBox;
import com.runemate.game.api.hybrid.Environment;
import javafx.scene.Node;
import javafx.scene.layout.HBox;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
public abstract class BossesView extends SettingsView {
    final BossesNodes nodes;
    final BossesProps props;
    final Bot bot;
    @Setter
    String profileName = "default";

    final int cols = 1;

    public BossesView() {
        bot = (Bot) Environment.getBot();
        nodes = new BossesNodes();
        props = new BossesProps();
        buildPage();
    }

    @Override
    public void initNodes() {
        if(bot instanceof Bot) {
            boolean[] bs = ((Bot) bot).bossSettings();
            getNodes().setKalphiteLabel(buildLabel("Kalphite Queen", getBoxWidth() / cols, 35, bs[0], bs[0]));
            getNodes().setKalphite(buildCheckBox(33, bs[0], bs[0]));
            getNodes().setKbdLabel(buildLabel("King Black Dragon", getBoxWidth() / cols, 35, bs[1], bs[1]));
            getNodes().setKbd(buildCheckBox(33, bs[1], bs[1]));
            getNodes().setKingsLabel(buildLabel("Dagannoth Kings", getBoxWidth() / cols, 35, bs[2], bs[2]));
            getNodes().setKings(buildCheckBox(33, bs[2], bs[2]));
            getNodes().setVorkathLabel(buildLabel("Vorkath", getBoxWidth() / cols, 35, bs[3], bs[3]));
            getNodes().setVorkath(buildCheckBox(33, bs[3], bs[3]));
            getNodes().setGrotesqueLabel(buildLabel("Grotesque Guardians", getBoxWidth() / cols, 35, bs[4], bs[4]));
            getNodes().setGrotesque(buildCheckBox(33, bs[4], bs[4]));
            getNodes().setKrakenLabel(buildLabel("Kraken", getBoxWidth() / cols, 35, bs[5], bs[5]));
            getNodes().setKraken(buildCheckBox(33, bs[5], bs[5]));
            getNodes().setCerberusLabel(buildLabel("Cerberus", getBoxWidth() / cols, 35, bs[6], bs[6]));
            getNodes().setCerberus(buildCheckBox(33, bs[6], bs[6]));
            getNodes().setThermyLabel(buildLabel("Thermy", getBoxWidth() / cols, 35, bs[7], bs[7]));
            getNodes().setThermy(buildCheckBox(33, bs[7], bs[7]));
            getNodes().setHydraLabel(buildLabel("Hydra", getBoxWidth() / cols, 35, bs[8], bs[8]));
            getNodes().setHydra(buildCheckBox(33, bs[8], bs[8]));
        }
    }

    @Override
    public void cacheAndAddRowBoxes() {
        if(bot instanceof Bot) {
            boolean[] bs = ((Bot) bot).bossSettings();

            List<TitledVBox> boxes = new ArrayList<>();

            if(bs[0] | bs[1] | bs[2] | bs[3] || bs[4] | bs[5] | bs[6] | bs[7] | bs[8]){
                getNodes().setBossesBox(buildBossesBox());
                boxes.add(getNodes().getBossesBox());
            }

            getChildren().addAll(boxes);
        }
    }

    @Override
    public void addPropBindings() {
        getNodes().getKalphite().selectedProperty().bindBidirectional(getProps().getKalphite());
        getNodes().getVorkath().selectedProperty().bindBidirectional(getProps().getVorkath());
        getNodes().getGrotesque().selectedProperty().bindBidirectional(getProps().getGrotesque());
        getNodes().getKraken().selectedProperty().bindBidirectional(getProps().getKraken());
        getNodes().getCerberus().selectedProperty().bindBidirectional(getProps().getCerberus());
        getNodes().getThermy().selectedProperty().bindBidirectional(getProps().getThermy());
        getNodes().getHydra().selectedProperty().bindBidirectional(getProps().getHydra());
    }

    private TitledVBox buildBossesBox() {
        List<Node> nodes = new ArrayList<>();

        if(getNodes().getKalphite().isManaged()) nodes.add(buildHBoxWithChildrenAndToolTip(getBoxWidth() / cols, 35, getBoxWidth() / cols, "Do you want to do Kalphite Queen for Kalphite tasks?", getNodes().getKalphiteLabel(), getNodes().getKalphite()));
        if(getNodes().getKbd().isManaged()) nodes.add(buildHBoxWithChildrenAndToolTip(getBoxWidth() / cols, 35, getBoxWidth() / cols, "Do you want to do King Black Dragon for Black Dragon tasks?",  getNodes().getKbdLabel(), getNodes().getKbd()));
        if(getNodes().getKings().isManaged()) nodes.add(buildHBoxWithChildrenAndToolTip(getBoxWidth() / cols, 35, getBoxWidth() / cols, "Do you want to do Dagannoth Kings for Dagannoth tasks?", getNodes().getKingsLabel(), getNodes().getKings()));
        if(getNodes().getVorkath().isManaged()) nodes.add(buildHBoxWithChildrenAndToolTip(getBoxWidth() / cols, 35, getBoxWidth() / cols, "Do you want to do Vorkath for Blue Dragon tasks?", getNodes().getVorkathLabel(), getNodes().getVorkath()));
        if(getNodes().getGrotesque().isManaged()) nodes.add(buildHBoxWithChildrenAndToolTip(getBoxWidth() / cols, 35, getBoxWidth() / cols, "Do you want to do Grotesque Gargoyles for Gargoyle tasks?", getNodes().getGrotesqueLabel(), getNodes().getGrotesque()));
        if(getNodes().getKraken().isManaged()) nodes.add(buildHBoxWithChildrenAndToolTip(getBoxWidth() / cols, 35, getBoxWidth() / cols, "Do you want to do Kraken for Cave Kraken tasks?", getNodes().getKrakenLabel(), getNodes().getKraken()));
        if(getNodes().getCerberus().isManaged()) nodes.add(buildHBoxWithChildrenAndToolTip(getBoxWidth() / cols, 35, getBoxWidth() / cols, "Do you want to do Cerberus for HellHound tasks?", getNodes().getCerberusLabel(), getNodes().getCerberus()));
        if(getNodes().getThermy().isManaged()) nodes.add(buildHBoxWithChildrenAndToolTip(getBoxWidth() / cols, 35, getBoxWidth() / cols, "Do you want to do Thermy for Smoke Devil tasks?", getNodes().getThermyLabel(), getNodes().getThermy()));
        if(getNodes().getHydra().isManaged()) nodes.add(buildHBoxWithChildrenAndToolTip(getBoxWidth() / cols, 35, getBoxWidth() / cols, "Do you want to do Alchemical Hydra for Hydra tasks?", getNodes().getHydraLabel(), getNodes().getHydra()));

        while(nodes.size() % cols != 0) nodes = padNodes(nodes, getBoxWidth() / cols, 35);

        HBox[] box = buildModularHBoxWithChildren(getBoxWidth(), 35, getBoxWidth() / 3, cols, nodes);
        return buildRowBox("Boss Settings", getBoxWidth() / 3, 35 * ((int) Math.ceil((double) nodes.size() / cols)) + 10, getBoxWidth() / 3, box);
    }
}
