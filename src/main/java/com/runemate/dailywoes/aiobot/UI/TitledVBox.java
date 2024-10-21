package com.runemate.dailywoes.aiobot.UI;

import com.runemate.dailywoes.aiobot.Utils.InterfaceUtils;
import javafx.embed.swing.SwingFXUtils;
import javafx.geometry.Orientation;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.control.Separator;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import lombok.Getter;

import java.awt.image.BufferedImage;

import static com.runemate.dailywoes.aiobot.Utils.InterfaceUtils.DEFAULT_SOLID;
import static com.runemate.dailywoes.aiobot.Utils.InterfaceUtils.INSET_3;

@Getter
public class TitledVBox extends VBox {
    final TitledVBoxProps boxProps;

    public TitledVBox(int width, int height, String title) {
        boxProps = new TitledVBoxProps(width, height, title);
        defineThis();
    }

    private void defineThis() {
        setAlignment(Pos.TOP_CENTER);
        prefHeightProperty().bind(boxProps.getHeightProp());
        prefWidthProperty().bind(boxProps.getWidthProp());
        setBorder(DEFAULT_SOLID);
        getChildren().add(titleBox());
        setSpacing(3.0);
        setPadding(INSET_3);
    }

    private HBox titleBox() {
        HBox box = new HBox();
        box.setPrefHeight(30);
        box.setAlignment(Pos.CENTER);
        Label l = createLabel();
        ImageView view = createImageView();
        Separator spacer = createSeparator();
        box.getChildren().addAll(l, spacer, boxProps.getHelpIcon());
        return box;
    }

    private Label createLabel() {
        Label l = new Label("Example");
        l.textProperty().bind(boxProps.getTitleProp());
        l.fontProperty().bind(boxProps.getFontProp());
        return l;
    }

    private ImageView createImageView() {
        ImageView view = new ImageView();
        view.setFitWidth(24);
        view.setFitHeight(24);
        view.setPreserveRatio(true);
        view.maxHeight(26);
        view.maxWidth(26);
        BufferedImage image = InterfaceUtils.loadCommonIcon("images/infoIconWhite.png");
        if (image != null)
            view.setImage(SwingFXUtils.toFXImage(image, null));
        boxProps.setHelpIcon(view);
        boxProps.getHelpIcon().visibleProperty().bind(boxProps.getToolTipShown());
        boxProps.getHelpIcon().managedProperty().bind(boxProps.getToolTipShown());
        return view;
    }

    private Separator createSeparator() {
        Separator spacer = new Separator(Orientation.VERTICAL);
        spacer.setVisible(false);
        spacer.managedProperty().bind(boxProps.getToolTipShown());
        spacer.setPrefWidth(15);
        return spacer;
    }
}