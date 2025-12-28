package raf.graffito.dsw.controller;

import raf.graffito.dsw.gui.swing.MainFrame;
import raf.graffito.dsw.gui.swing.controller.slide.*;

import java.awt.event.ActionEvent;

public class SetResizeModeAction extends AbstractGraffAction {

    public SetResizeModeAction() {
        putValue(NAME, "Resize");
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        SlideInteractionController controller =
                MainFrame.getInstance().getSlideModeManager().getActiveController();
        if (controller == null) return;

        controller.setMode(new ResizeMode(controller));
    }
}
