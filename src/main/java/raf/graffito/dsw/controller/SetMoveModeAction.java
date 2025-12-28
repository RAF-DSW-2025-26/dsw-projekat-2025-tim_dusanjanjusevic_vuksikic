package raf.graffito.dsw.controller;

import raf.graffito.dsw.gui.swing.MainFrame;
import raf.graffito.dsw.gui.swing.controller.slide.*;

import java.awt.event.ActionEvent;

public class SetMoveModeAction extends AbstractGraffAction {

    public SetMoveModeAction() {
        putValue(NAME, "Move");
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        SlideInteractionController controller =
                MainFrame.getInstance().getSlideModeManager().getActiveController();
        if (controller == null) return;

        controller.setMode(new MoveMode(controller));
    }
}
