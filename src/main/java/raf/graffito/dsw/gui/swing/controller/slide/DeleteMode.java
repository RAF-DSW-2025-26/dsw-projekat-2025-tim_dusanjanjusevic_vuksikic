package raf.graffito.dsw.gui.swing.controller.slide;

import raf.graffito.dsw.core.Slide;
import raf.graffito.dsw.core.commands.DeleteElementCommand;
import raf.graffito.dsw.core.slideElements.SlideElement;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseEvent;
import java.util.ArrayList;

public class DeleteMode extends AbstractSlideMode {

    public DeleteMode(SlideInteractionController context) {
        super(context);
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        if (!SwingUtilities.isLeftMouseButton(e)) return;

        Slide slide = context.getSlideView().getSlide();
        if (slide == null) return;

        // 1) Ako postoji selekcija -> briši sve selektovane
        ArrayList<SlideElement> selected = slide.getSelectedElements();
        if (!selected.isEmpty()) {
            ArrayList<SlideElement> toRemove = new ArrayList<>(selected);
            for (SlideElement el : toRemove) {
                context.getCommandManager().executeCommand(new DeleteElementCommand(slide, el));
            }
            return;
        }

        // 2) Ako nema selekcije -> briši element na koji si kliknuo (hit-test u WORLD)
        Point pWorld = context.getSlideView().toWorldPoint(e.getPoint());
        SlideElement hit = hitTest(slide, pWorld);

        if (hit != null) {
            context.getCommandManager().executeCommand(new DeleteElementCommand(slide, hit));
        }
    }

    private SlideElement hitTest(Slide slide, Point pWorld) {
        // od poslednjeg ka prvom (top-most)
        for (int i = slide.getSlideElements().size() - 1; i >= 0; i--) {
            SlideElement el = slide.getSlideElements().get(i);
            Rectangle r = new Rectangle(el.getX(), el.getY(), el.getWidth(), el.getHeight());
            if (r.contains(pWorld)) return el;
        }
        return null;
    }
}
