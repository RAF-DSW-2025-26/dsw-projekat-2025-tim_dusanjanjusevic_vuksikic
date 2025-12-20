package raf.graffito.dsw.gui.swing.controller.slide;

import lombok.Getter;
import lombok.Setter;
import raf.graffito.dsw.core.Slide;
import raf.graffito.dsw.core.commands.CommandManager;
import raf.graffito.dsw.core.commands.MoveElementCommand;
import raf.graffito.dsw.core.slideElements.SlideElement;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseEvent;
import java.util.ArrayList;


@Getter
@Setter
public class MoveMode extends AbstractSlideMode {

    private Point last;
    private ArrayList<SlideElement> moving;

    private ArrayList<Integer> startX, startY;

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

        startX = new ArrayList<>();
        startY = new ArrayList<>();
        for (SlideElement el : moving) {
            startX.add(el.getX());
            startY.add(el.getY());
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
        Slide slide = context.getSlideView().getSlide();
        if (slide == null || moving == null || moving.isEmpty() || startX == null || startY == null) {
            last = null;
            moving = null;
            startX = null;
            startY = null;
            return;
        }

        // end pozicije
        ArrayList<Integer> endX = new ArrayList<>();
        ArrayList<Integer> endY = new ArrayList<>();
        boolean changed = false;
        for (int i = 0; i < moving.size(); i++) {
            SlideElement el = moving.get(i);
            endX.add(el.getX());
            endY.add(el.getY());

            if (el.getX() != startX.get(i) || el.getY() != startY.get(i)) {
                changed = true;
            }
        }

        if (changed) {
            MoveElementCommand cmd = new MoveElementCommand(slide, moving, startX, startY, endX, endY);
            context.getCommandManager().executeCommand(cmd);
        }

        last = null;
        moving = null;
        startX = null;
        startY = null;
    }
}
