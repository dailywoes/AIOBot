package com.runemate.dailywoes.aiobot.Utils;

import javafx.scene.Node;
import javafx.scene.control.Tooltip;
import javafx.scene.text.Font;

public class FastToolTip extends Tooltip {
    public FastToolTip(String text) {
        super(text);
        setFont(new Font(14));
    }

    public void install(Node node) {
        node.setOnMouseEntered(e -> show(node, e.getScreenX(), e.getScreenY() + 15));
        node.setOnMouseExited(e -> hide());
        node.setOnMouseMoved(e -> {
            setAnchorX(e.getScreenX() + 10);
            setAnchorY(e.getScreenY());
        });
    }
}
