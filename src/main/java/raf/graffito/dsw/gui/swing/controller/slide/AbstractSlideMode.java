package raf.graffito.dsw.gui.swing.controller.slide;

import java.awt.event.MouseWheelEvent;

public abstract class AbstractSlideMode implements SlideMode {
    protected final SlideInteractionController context;

    protected AbstractSlideMode(SlideInteractionController context) {
        this.context = context;
    }

    @Override
    public void mouseWheelMoved(MouseWheelEvent e) {
        context.getSlideView().zoomAt(e.getWheelRotation(), e.getPoint());
    }
}
