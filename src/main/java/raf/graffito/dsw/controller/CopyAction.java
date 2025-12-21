package raf.graffito.dsw.controller;

import raf.graffito.dsw.core.Slide;
import raf.graffito.dsw.core.slideElements.SlideElement;
import raf.graffito.dsw.gui.swing.controller.slide.SlideInteractionController;
import raf.graffito.dsw.gui.swing.controller.slide.SlideMode;
import raf.graffito.dsw.gui.swing.controller.slide.SlideModeManager;

import java.awt.event.ActionEvent;
import java.util.ArrayList;

public class CopyAction extends AbstractGraffAction{

    public CopyAction() {
        putValue(NAME, "Copy");
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        SlideInteractionController controller = SlideModeManager.getInstance().getActiveController();
        if(controller == null) return;

        Slide slide = SlideModeManager.getInstance().getActiveSlideView().getSlide();
        if(slide == null) return;

        ArrayList<SlideElement> selected = slide.getSelectedElements();
        if(selected.isEmpty()) return;

        controller.getClipboard().copy(selected);
    }
}
