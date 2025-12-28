package raf.graffito.dsw.controller;

import raf.graffito.dsw.core.Slide;
import raf.graffito.dsw.core.commands.PasteElementCommand;
import raf.graffito.dsw.core.slideElements.SlideElement;
import raf.graffito.dsw.gui.swing.MainFrame;
import raf.graffito.dsw.gui.swing.controller.slide.SlideInteractionController;
import raf.graffito.dsw.gui.swing.controller.slide.SlideModeManager;

import javax.naming.Name;
import java.awt.event.ActionEvent;
import java.time.OffsetTime;
import java.util.*;
public class PasteAction extends AbstractGraffAction{

    private static final int OFFSET = 20;

    public PasteAction() {
        putValue(NAME, "Paste");
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        SlideInteractionController controller = MainFrame.getInstance().getSlideModeManager().getActiveController();
        if(controller == null) return;

        Slide slide = MainFrame.getInstance().getSlideModeManager().getActiveSlideView().getSlide();
        if(slide == null) return;

        if(controller.getClipboard().isEmpty()) return;

        List<SlideElement> pasted = controller.getClipboard().getCopies();
        for(SlideElement element: pasted){
            element.setX(element.getX() + OFFSET);
            element.setY(element.getY() + OFFSET);
            element.setSelected(true);
        }

        slide.clearSelection();
        PasteElementCommand pasteCommand = new PasteElementCommand(slide, pasted);
        controller.getCommandManager().executeCommand(pasteCommand);
    }
}
