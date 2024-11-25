package com.runemate.dailywoes.aiobot.Utils;

import com.runemate.dailywoes.Bot;
import com.runemate.dailywoes.aiobot.BotStates.SlayerStates.SlayerStates;
import com.runemate.game.api.client.ClientUI;
import com.runemate.game.api.hybrid.Environment;
import com.runemate.game.api.hybrid.util.Resources;
import javafx.beans.property.StringProperty;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import lombok.extern.log4j.Log4j2;

import javax.annotation.Nullable;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.*;
import java.net.URI;
import java.net.URISyntaxException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Log4j2
public class InterfaceUtils {

    public static final Color GROUP_BACKGROUND = Color.color(.10, .9, .15, .4);
    public static final Insets INSET_2 = new Insets(2, 2, 2, 2);
    public static final Insets INSET_2_5 = new Insets(2.5, 2.5, 2.5, 2.5);
    public static final Insets INSET_3 = new Insets(3, 3, 3, 3);
    public static final Insets INSET_5 = new Insets(5, 5, 5, 5);
    public static final BorderStrokeStyle STYLE_SOLID = BorderStrokeStyle.SOLID;
    public static final CornerRadii RADII_10 = new CornerRadii(10);
    public static final BorderWidths WIDTHS_MED = BorderStroke.MEDIUM;
    public static final Border DEFAULT_SOLID = new Border(new BorderStroke(GROUP_BACKGROUND.grayscale(), STYLE_SOLID, RADII_10, WIDTHS_MED));
    public static final Border WHITESMOKE = new Border(new BorderStroke(Color.WHITESMOKE, STYLE_SOLID, RADII_10, WIDTHS_MED));


    public static void applyTextPropertyBind(Label label, StringProperty prop) {
        label.textProperty().bind(prop);
    }

    public static void defineRootVBox(VBox box) {
        defineRootVBox(box, 600, 1600, 750, 800, 1100, 800);
    }

    public static void defineRootVBox(VBox box, int minW, int maxW, int prefW, int minH, int maxH, int prefH) {
        box.setAlignment(Pos.TOP_CENTER);
        box.setPadding(INSET_2_5);
        box.setSpacing(2.5);
        box.setMinHeight(minH);
        box.setMaxHeight(maxH);
        box.setPrefHeight(prefH);
        box.setMinWidth(minW);
        box.setMaxWidth(maxW);
        box.setPrefWidth(prefW);
    }

    public static void defineHBox(HBox box, int prefW, int prefH) {
        defineHBox(box, prefW, prefH, 5, Pos.CENTER);
    }

    public static void defineHBox(HBox box, int prefW, int prefH, double spacing, Pos alignment) {
        box.setSpacing(spacing);
        box.setPadding(new Insets(0, 2.5, 2.5, 2.5));
        box.setPrefHeight(prefH);
        box.setPrefWidth(prefW);
        box.setAlignment(alignment);
    }

    public static void defineVBox(VBox box, int prefW, int prefH) {
        defineVBox(box, prefW, prefH, Pos.CENTER);
    }

    public static void defineVBox(VBox box, int prefW, int prefH, Pos alignment) {
        box.setSpacing(2.5);
        box.setPadding(INSET_2_5);
        box.setPrefHeight(prefH);
        box.setPrefWidth(prefW);
        box.setAlignment(alignment);
    }

    public static HBox borderedHBox(int width, int height) {
        HBox box = emptyHBox(width, height, Pos.CENTER, 2.5);
        box.setPadding(InterfaceUtils.INSET_2_5);
        box.setBorder(InterfaceUtils.DEFAULT_SOLID);
        box.setMaxWidth((width * 1.1));
        box.setMaxHeight((height * 1.1));
        return box;
    }

    public static HBox emptyHBox(Pos align) {
        return emptyHBox(0, 0, align);
    }

    public static HBox emptyHBox(int width, int height, @Nullable Pos align) {
        return emptyHBox(width, height, align, 0);
    }

    public static HBox emptyHBox(int width, int height, @Nullable Pos align, double spacing) {
        return emptyHBox(width, height, align, false, spacing);
    }

    public static HBox emptyHBox(int width, int height, @Nullable Pos align, boolean setMin, double spacing) {
        HBox box = new HBox();
        if (align != null)
            box.setAlignment(align);
        else
            box.setAlignment(Pos.CENTER);
        if (setMin)
            box.setMinSize(width, height);
        if (width > 0)
            box.setPrefWidth(width);
        if (height > 0)
            box.setPrefHeight(height);
        if (spacing > 0)
            box.setSpacing(spacing);
        else
            box.setSpacing(2.5);
        box.setPadding(InterfaceUtils.INSET_2_5);
        return box;
    }

    public static VBox emptyVBox(int width, int height, @Nullable Pos align) {
        return emptyVBox(width, height, align, 0);
    }

    public static VBox emptyVBox(int width, int height, @Nullable Pos align, double spacing) {
        return emptyVBox(width, height, align, false, spacing);
    }

    public static VBox emptyVBox(int width, int height, @Nullable Pos align, boolean setMin, double spacing) {
        VBox box = new VBox();
        if (align != null)
            box.setAlignment(align);
        if (setMin)
            box.setMinSize(width, height);
        if (width > 0)
            box.setPrefWidth(width);
        if (height > 0)
            box.setPrefHeight(height);
        if (spacing > 0)
            box.setSpacing(spacing);
        return box;
    }

    public static void addToolTipToVBox(VBox box, String text) {
        FastToolTip toolTip = new FastToolTip(text);
        toolTip.install(box);
    }

    public static void addToolTipToHBox(HBox box, String text) {
        FastToolTip toolTip = new FastToolTip(text);
        toolTip.install(box);
    }

    @Nullable
    public static BufferedImage loadCommonIcon(String path) {
        try {
            return Resources.getAsBufferedImage(Environment.getBot(), path);
        } catch (IOException e) {
            log.debug("IconLoader", e.getMessage());
            log.error("IconLoader", null, "Error=", e);
        }
        return null;
    }

    @Nullable
    public static String loadCommonData(String path) {
        try {
            return Resources.getAsString(path, StandardCharsets.UTF_8);
        } catch (IOException e) {
            log.debug("IconLoader", e.getMessage());
            log.error("IconLoader", null, "Error=", e);
        }
        return null;
    }

    @Nullable
    public static byte[] loadByteData(String path) {
        try {
            return Resources.getAsByteArray(path);
        } catch (IOException e) {
            log.debug("IconLoader", e.getMessage());
            log.error("IconLoader", null, "Error=", e);
        }
        return null;
    }



    public static BufferedImage getScaledImage(BufferedImage src, double scale) {
        if (scale == 1.0) {
            return src;
        }
        int finalw = (int) (src.getWidth() * scale);
        int finalh = (int) (src.getHeight() * scale);
        if (src.getWidth() > src.getHeight()) {
            double ratio = ((double) src.getHeight() / (double) src.getWidth());
            finalh = (int) (finalw * ratio);
        } else {
            double ratio = ((double) src.getWidth() / (double) src.getHeight());
            finalw = (int) (finalh * ratio);
        }

        BufferedImage resizedImg = new BufferedImage(finalw, finalh, BufferedImage.TRANSLUCENT);
        Graphics2D g2 = resizedImg.createGraphics();
        g2.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
        g2.drawImage(src, 0, 0, finalw, finalh, null);
        g2.dispose();
        return resizedImg;
    }

    public static void save(Bot bot, List<String> data){
        BufferedWriter bw;
        PrintWriter pw;

        try {

            File output = new File(Environment.getStorageDirectory(bot),"settings.properties");

            bw = new BufferedWriter(new FileWriter(output));
            pw = new PrintWriter(bw);

            for(String s : data){
                pw.println(s);
            }

            bw.close();
            pw.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static List<String> load(Bot bot){
        List<String> data = new ArrayList<>();
        BufferedReader br;

        try {

            log.info("Reading settings");

            File output = new File(Environment.getStorageDirectory(bot),"settings.properties");

            InputStream input = new FileInputStream(output);
            br = new BufferedReader(new InputStreamReader(input));

            for (String line = br.readLine(); line != null; line = br.readLine()) {
                data.add(line);
            }

            br.close();
            input.close();
        } catch (IOException e) {
            e.printStackTrace();
        }

        return data;
    }

    public static void onDiscord() {
        if (Desktop.isDesktopSupported()) {
            Desktop desktop = Desktop.getDesktop();
            try {
                desktop.browse(new URI("https://discord.gg/TuJ5SaVfuV"));
            } catch (IOException | URISyntaxException e) {
                log.error("Failed to launch Discord invite link", e);
            }
        }
    }
}
