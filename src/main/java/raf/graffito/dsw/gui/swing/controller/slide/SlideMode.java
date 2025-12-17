package raf.graffito.dsw.gui.swing.controller.slide;

import java.awt.event.MouseEvent;
import java.awt.event.MouseWheelEvent;

/**
 * State/Strategy interface for slide editing behaviors.
 */
public interface SlideMode {
    default void mousePressed(MouseEvent e) {}
    default void mouseReleased(MouseEvent e) {}
    default void mouseClicked(MouseEvent e) {}
    default void mouseDragged(MouseEvent e) {}
    default void mouseMoved(MouseEvent e) {}
    default void mouseWheelMoved(MouseWheelEvent e) {}
}
