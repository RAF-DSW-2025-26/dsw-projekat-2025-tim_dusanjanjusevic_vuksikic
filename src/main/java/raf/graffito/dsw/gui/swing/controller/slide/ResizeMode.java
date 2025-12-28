package raf.graffito.dsw.gui.swing.controller.slide;

import raf.graffito.dsw.core.Slide;
import raf.graffito.dsw.core.commands.ResizeElementCommand;
import raf.graffito.dsw.core.slideElements.SlideElement;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.geom.AffineTransform;
import java.awt.geom.Point2D;
import java.util.ArrayList;

public class ResizeMode extends AbstractSlideMode {

    private static final int HANDLE_SIZE = 12;
    private static final int MIN_W = 20;
    private static final int MIN_H = 20;

    private SlideElement target;
    private Point anchorLocal;   // <-- promenjeno: anchor u LOCAL prostoru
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

        SlideElement el = selected.get(0);

        Point pWorld = context.getSlideView().toWorldPoint(e.getPoint());
        Point pLocal = toLocalPoint(pWorld, el); // <-- NOVO

        if (!isOnBottomRightHandleLocal(el, pLocal)) return; // <-- NOVO

        target = el;
        anchorLocal = pLocal; // <-- lokalni anchor
        startW = el.getWidth();
        startH = el.getHeight();
    }

    @Override
    public void mouseDragged(MouseEvent e) {
        if (target == null || anchorLocal == null) return;

        Point nowWorld = context.getSlideView().toWorldPoint(e.getPoint());
        Point nowLocal = toLocalPoint(nowWorld, target); // <-- NOVO

        int dx = nowLocal.x - anchorLocal.x; // <-- lokalno
        int dy = nowLocal.y - anchorLocal.y;

        int newW = Math.max(MIN_W, startW + dx);
        int newH = Math.max(MIN_H, startH + dy);

        target.setWidth(newW);
        target.setHeight(newH);

        Slide slide = context.getSlideView().getSlide();
        if (slide != null) slide.notifySlideChanged();
    }

    @Override
    public void mouseReleased(MouseEvent e) {

        if (target == null) {
            anchorLocal = null;
            return;
        }

        int endW = target.getWidth();
        int endH = target.getHeight();

        if (endW != startW || startH != endH) {
            ResizeElementCommand cmd = new ResizeElementCommand(
                    context.getSlideView().getSlide(),
                    target,
                    startW, startH,
                    endW, endH);
            context.getCommandManager().addExecutedCommand(cmd);
        }

        target = null;
        anchorLocal = null;
    }

    // -------------------- NOVO: LOCAL transform helpers --------------------

    private Point toLocalPoint(Point world, SlideElement el) {
        double cx = el.getX() + el.getWidth() / 2.0;
        double cy = el.getY() + el.getHeight() / 2.0;

        AffineTransform at = new AffineTransform();
        at.rotate(-el.getRotation(), cx, cy); // inverse rotacija (world -> local)

        Point2D out = at.transform(new Point2D.Double(world.x, world.y), null);
        return new Point((int) Math.round(out.getX()), (int) Math.round(out.getY()));
    }

    private boolean isOnBottomRightHandleLocal(SlideElement el, Point pLocal) {
        int hx = el.getX() + el.getWidth() - HANDLE_SIZE;
        int hy = el.getY() + el.getHeight() - HANDLE_SIZE;
        Rectangle handle = new Rectangle(hx, hy, HANDLE_SIZE, HANDLE_SIZE);
        return handle.contains(pLocal);
    }
}
