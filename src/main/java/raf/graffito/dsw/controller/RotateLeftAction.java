package raf.graffito.dsw.controller;

import raf.graffito.dsw.core.Slide;
import raf.graffito.dsw.core.commands.RotateLeftElementCommand;
import raf.graffito.dsw.core.slideElements.SlideElement;
import raf.graffito.dsw.gui.swing.MainFrame;
import raf.graffito.dsw.gui.swing.controller.slide.SlideModeManager;
import raf.graffito.dsw.gui.swing.view.SlideView;

import java.awt.event.ActionEvent;
import java.util.ArrayList;

public class RotateLeftAction extends AbstractGraffAction {

    public RotateLeftAction() {
        putValue(NAME, "Rotate ⟲");
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        SlideView sv = MainFrame.getInstance().getSlideModeManager().getActiveSlideView();
        if (sv == null) return;

        Slide slide = sv.getSlide();
        if (slide == null) return;

        ArrayList<SlideElement> selected = slide.getSelectedElements();
        if (selected.isEmpty()) return;

        RotateLeftElementCommand cmd = new RotateLeftElementCommand(slide, selected);
        MainFrame.getInstance().getSlideModeManager().getActiveController().getCommandManager().executeCommand(cmd);
    }
}
