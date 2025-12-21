package raf.graffito.dsw.gui.swing.controller.slide;

import raf.graffito.dsw.core.Slide;
import raf.graffito.dsw.core.commands.CommandManager;
import raf.graffito.dsw.core.commands.ResizeElementCommand;
import raf.graffito.dsw.core.slideElements.SlideElement;
import raf.graffito.dsw.gui.swing.view.SlideView;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseEvent;
import java.util.ArrayList;

public class ResizeMode extends AbstractSlideMode {

    private static final int HANDLE_SIZE = 12;
    private static final int MIN_W = 20;
    private static final int MIN_H = 20;

    private SlideElement target;
    private Point anchorWorld; // anchor u WORLD koordinatama
    private int startW, startH;

    public ResizeMode(SlideInteractionController context) {
        super(context);
    }

    @Override
    public void mousePressed(MouseEvent e) {
        if (!SwingUtilities.isLeftMouseButton(e)) return;

        Slide slide = context.getSlideView().getSlide();
        if (slide == null) return;

        ArrayList<SlideElement> selected = slide.getSelectedElements();
        if (selected.isEmpty()) return;

        // resize radimo nad prvim selektovanim (minimalna varijanta)
        SlideElement el = selected.get(0);

        Point pWorld = context.getSlideView().toWorldPoint(e.getPoint());

        // počinjemo resize samo ako klikneš na donji-desni handle (u WORLD koordinatama)
        if (!isOnBottomRightHandle(el, pWorld)) return;

        target = el;
        anchorWorld = pWorld;
        startW = el.getWidth();
        startH = el.getHeight();
    }

    @Override
    public void mouseDragged(MouseEvent e) {
        if (target == null || anchorWorld == null) return;

        Point nowWorld = context.getSlideView().toWorldPoint(e.getPoint());

        int dx = nowWorld.x - anchorWorld.x;
        int dy = nowWorld.y - anchorWorld.y;

        int newW = Math.max(MIN_W, startW + dx);
        int newH = Math.max(MIN_H, startH + dy);

        target.setWidth(newW);
        target.setHeight(newH);

        Slide slide = context.getSlideView().getSlide();
        if (slide != null) slide.notifySlideChanged();
    }

    @Override
    public void mouseReleased(MouseEvent e) {

        if(target == null){
            anchorWorld = null;
            return;
        }

        int endW = target.getWidth();
        int endH = target.getHeight();

        if(endW != startW || startH != endH){
            ResizeElementCommand cmd = new ResizeElementCommand(
                    context.getSlideView().getSlide(),
                    target,
                    startW, startH,
                    endW, endH);
            context.getCommandManager().addExecutedCommand(cmd);
        }

        target = null;
        anchorWorld = null;
    }

    private boolean isOnBottomRightHandle(SlideElement el, Point pWorld) {
        int hx = el.getX() + el.getWidth() - HANDLE_SIZE;
        int hy = el.getY() + el.getHeight() - HANDLE_SIZE;
        Rectangle handle = new Rectangle(hx, hy, HANDLE_SIZE, HANDLE_SIZE);
        return handle.contains(pWorld);
    }
}
