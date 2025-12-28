package raf.graffito.dsw.controller;

import raf.graffito.dsw.gui.swing.MainFrame;
import raf.graffito.dsw.gui.swing.controller.slide.SlideInteractionController;
import raf.graffito.dsw.gui.swing.controller.slide.SlideModeManager;

import java.awt.event.ActionEvent;

public class UndoAction extends AbstractGraffAction{

    public UndoAction() {
        putValue(NAME, "Undo");
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        SlideInteractionController controller = MainFrame.getInstance().getSlideModeManager().getActiveController();
        if(controller == null) return;

        controller.getCommandManager().undo();
        controller.getSlideView().getSlide().notifySlideChanged();
    }
}
