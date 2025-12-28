package raf.graffito.dsw.controller;

import raf.graffito.dsw.gui.swing.MainFrame;
import raf.graffito.dsw.gui.swing.controller.slide.AddTextMode;
import raf.graffito.dsw.gui.swing.controller.slide.SlideInteractionController;
import raf.graffito.dsw.gui.swing.controller.slide.SlideModeManager;

import java.awt.event.ActionEvent;

public class SetAddTextModeAction extends AbstractGraffAction {

    public SetAddTextModeAction() {
        putValue(NAME, "Add Text");
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        SlideInteractionController controller =
                MainFrame.getInstance().getSlideModeManager().getActiveController();
        if (controller == null) return;

        controller.setMode(new AddTextMode(controller));
    }
}
