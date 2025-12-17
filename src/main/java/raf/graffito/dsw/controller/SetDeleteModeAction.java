package raf.graffito.dsw.controller;

import raf.graffito.dsw.gui.swing.controller.slide.*;

import java.awt.event.ActionEvent;

public class SetDeleteModeAction extends AbstractGraffAction {

    public SetDeleteModeAction() {
        putValue(NAME, "Delete");
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        SlideInteractionController controller =
                SlideModeManager.getInstance().getActiveController();
        if (controller == null) return;

        controller.setMode(new DeleteMode(controller));
    }
}
