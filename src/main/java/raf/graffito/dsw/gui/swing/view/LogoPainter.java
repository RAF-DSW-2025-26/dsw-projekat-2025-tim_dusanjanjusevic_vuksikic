package raf.graffito.dsw.gui.swing.view;

import java.awt.*;
import java.awt.geom.AffineTransform;

public class LogoPainter {

    public static void drawAsterisk4(Graphics2D g2,
                                     int x, int y,
                                     int width, int height,
                                     double rotationRad) {

        int cx = x + width / 2;
        int cy = y + height / 2;

        AffineTransform old = g2.getTransform();
        g2.rotate(rotationRad, cx, cy);

        // horizontal
        g2.drawLine(x, cy, x + width, cy);
        // vertical
        g2.drawLine(cx, y, cx, y + height);
        // diagonal \
        g2.drawLine(x, y, x + width, y + height);
        // diagonal /
        g2.drawLine(x + width, y, x, y + height);

        g2.setTransform(old);
    }
}
