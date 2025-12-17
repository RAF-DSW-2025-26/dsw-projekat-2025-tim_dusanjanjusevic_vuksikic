package raf.graffito.dsw.gui.swing.controller.slide;

import raf.graffito.dsw.core.Slide;
import raf.graffito.dsw.core.slideElements.SlideElement;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseEvent;

public class SelectMode extends AbstractSlideMode {

    private Point start;
    private boolean dragging;

    public SelectMode(SlideInteractionController context) {
        super(context);
    }

    @Override
    public void mousePressed(MouseEvent e) {
        if (!SwingUtilities.isLeftMouseButton(e)) return;

        start = e.getPoint();
        dragging = false;

        context.getSlideView().setMarqueeStart(start);
        context.getSlideView().setMarqueeEnd(start);
        context.getSlideView().repaint();
    }

    @Override
    public void mouseDragged(MouseEvent e) {
        if (start == null) return;

        dragging = true;
        context.getSlideView().setMarqueeEnd(e.getPoint());
        context.getSlideView().repaint();
    }

    @Override
    public void mouseReleased(MouseEvent e) {
        if (start == null) return;

        Slide slide = context.getSlideView().getSlide();
        if (slide == null) return;

        boolean shift = e.isShiftDown();

        // CLICK selection
        if (!dragging) {
            Point wp = context.getSlideView().toWorldPoint(e.getPoint());
            SlideElement hit = hitTest(slide, wp);

            if (!shift) slide.clearSelection();

            if (hit != null) {
                if (shift) hit.setSelected(!hit.isSelected()); // toggle
                else hit.setSelected(true);
            }

            context.getSlideView().setMarqueeStart(null);
            context.getSlideView().setMarqueeEnd(null);

            slide.notifySlideChanged();
            start = null;
            return;
        }

        Point a = context.getSlideView().toWorldPoint(context.getSlideView().getMarqueeStart());
        Point b = context.getSlideView().toWorldPoint(context.getSlideView().getMarqueeEnd());
        Rectangle r = makeRect(a ,b);

        if (!shift) slide.clearSelection();

        for (SlideElement el : slide.getSlideElements()) {
            Rectangle elRect = new Rectangle(el.getX(), el.getY(), el.getWidth(), el.getHeight());
            if (r.intersects(elRect)) {
                el.setSelected(true);
            }
        }

        context.getSlideView().setMarqueeStart(null);
        context.getSlideView().setMarqueeEnd(null);

        slide.notifySlideChanged();
        start = null;
        dragging = false;
    }

    private SlideElement hitTest(Slide slide, Point p) {
        // od poslednjeg ka prvom (top-most)
        for (int i = slide.getSlideElements().size() - 1; i >= 0; i--) {
            SlideElement el = slide.getSlideElements().get(i);
            Rectangle r = new Rectangle(el.getX(), el.getY(), el.getWidth(), el.getHeight());
            if (r.contains(p)) return el;
        }
        return null;
    }

    private Rectangle makeRect(Point a, Point b) {
        int x = Math.min(a.x, b.x);
        int y = Math.min(a.y, b.y);
        int w = Math.abs(a.x - b.x);
        int h = Math.abs(a.y - b.y);
        return new Rectangle(x, y, w, h);
    }
}
