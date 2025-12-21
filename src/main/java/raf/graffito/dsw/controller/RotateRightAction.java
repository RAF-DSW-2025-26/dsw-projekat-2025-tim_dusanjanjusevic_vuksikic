package raf.graffito.dsw.controller;

import raf.graffito.dsw.core.Slide;
import raf.graffito.dsw.core.commands.RotateRightElementCommand;
import raf.graffito.dsw.core.slideElements.SlideElement;
import raf.graffito.dsw.gui.swing.controller.slide.SlideModeManager;
import raf.graffito.dsw.gui.swing.view.SlideView;

import java.awt.event.ActionEvent;
import java.util.ArrayList;

public class RotateRightAction extends AbstractGraffAction {

    public RotateRightAction() {
        putValue(NAME, "Rotate ⟳");
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        SlideView sv = SlideModeManager.getInstance().getActiveSlideView();
        if (sv == null) return;

        Slide slide = sv.getSlide();
        if (slide == null) return;

        ArrayList<SlideElement> selected = slide.getSelectedElements();
        if (selected.isEmpty()) return;

        RotateRightElementCommand rotateRight = new RotateRightElementCommand(slide, selected);
        SlideModeManager.getInstance().getActiveController().getCommandManager().executeCommand(rotateRight);
    }
}
