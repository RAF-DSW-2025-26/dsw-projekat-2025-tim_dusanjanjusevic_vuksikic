package raf.graffito.dsw.gui.swing.controller.slide;

import raf.graffito.dsw.core.Slide;
import raf.graffito.dsw.core.slideElements.SlideElement;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseEvent;
import java.util.ArrayList;

public class MoveMode extends AbstractSlideMode {

    private Point last;
    private ArrayList<SlideElement> moving;

    public MoveMode(SlideInteractionController context) {
        super(context);
    }

    @Override
    public void mousePressed(MouseEvent e) {
        if (!SwingUtilities.isLeftMouseButton(e)) return;

        Slide slide = context.getSlideView().getSlide();
        if (slide == null) return;

        // Ako nema selekcije, ne radimo ništa (move radi samo nad selektovanim)
        moving = slide.getSelectedElements();
        if (moving.isEmpty()) {
            last = null;
            return;
        }

        last = context.getSlideView().toWorldPoint(e.getPoint());
    }

    @Override
    public void mouseDragged(MouseEvent e) {
        if (last == null || moving == null || moving.isEmpty()) return;

        Point now = context.getSlideView().toWorldPoint(e.getPoint());
        int dx = now.x - last.x;
        int dy = now.y - last.y;

        // pomeri sve selektovane
        for (SlideElement el : moving) {
            el.setX(el.getX() + dx);
            el.setY(el.getY() + dy);
        }

        last = now;

        // repaint
        Slide slide = context.getSlideView().getSlide();
        if (slide != null) slide.notifySlideChanged();
    }

    @Override
    public void mouseReleased(MouseEvent e) {
        last = null;
        moving = null;
    }
}
