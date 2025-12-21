package raf.graffito.dsw.gui.swing.controller.slide;

import lombok.Getter;
import lombok.Setter;
import raf.graffito.dsw.core.commands.CommandManager;
import raf.graffito.dsw.core.slideElements.SlideElement;
import raf.graffito.dsw.gui.swing.view.SlideView;

import java.awt.event.*;
import java.util.ArrayList;
import java.util.List;


@Getter
@Setter
public class SlideInteractionController implements MouseListener, MouseMotionListener, MouseWheelListener {

    private final SlideView slideView;
    private SlideMode mode;
    private final CommandManager commandManager;
    private final Clipboard clipboard;

    public SlideInteractionController(SlideView slideView) {
        this.slideView = slideView;
        commandManager = new CommandManager();
        clipboard = new Clipboard();
    }

    @Override public void mouseClicked(MouseEvent e) { if (mode != null) mode.mouseClicked(e); }
    @Override public void mousePressed(MouseEvent e) { if (mode != null) mode.mousePressed(e); }
    @Override public void mouseReleased(MouseEvent e) { if (mode != null) mode.mouseReleased(e); }
    @Override public void mouseEntered(MouseEvent e) {}
    @Override public void mouseExited(MouseEvent e) {}

    @Override public void mouseDragged(MouseEvent e) { if (mode != null) mode.mouseDragged(e); }
    @Override public void mouseMoved(MouseEvent e) { if (mode != null) mode.mouseMoved(e); }

    @Override public void mouseWheelMoved(MouseWheelEvent e) { if (mode != null) mode.mouseWheelMoved(e); }
}
