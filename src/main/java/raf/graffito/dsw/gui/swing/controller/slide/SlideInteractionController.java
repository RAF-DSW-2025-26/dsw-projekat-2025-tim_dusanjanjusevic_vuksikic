package raf.graffito.dsw.gui.swing.controller.slide;

import raf.graffito.dsw.gui.swing.view.SlideView;

import java.awt.event.*;

public class SlideInteractionController implements MouseListener, MouseMotionListener, MouseWheelListener {

    private final SlideView slideView;
    private SlideMode mode;

    public SlideInteractionController(SlideView slideView) {
        this.slideView = slideView;
    }

    public SlideView getSlideView() { return slideView; }

    public void setMode(SlideMode mode) { this.mode = mode; }

    @Override public void mouseClicked(MouseEvent e) { if (mode != null) mode.mouseClicked(e); }
    @Override public void mousePressed(MouseEvent e) { if (mode != null) mode.mousePressed(e); }
    @Override public void mouseReleased(MouseEvent e) { if (mode != null) mode.mouseReleased(e); }
    @Override public void mouseEntered(MouseEvent e) {}
    @Override public void mouseExited(MouseEvent e) {}

    @Override public void mouseDragged(MouseEvent e) { if (mode != null) mode.mouseDragged(e); }
    @Override public void mouseMoved(MouseEvent e) { if (mode != null) mode.mouseMoved(e); }

    @Override public void mouseWheelMoved(MouseWheelEvent e) { if (mode != null) mode.mouseWheelMoved(e); }
}
