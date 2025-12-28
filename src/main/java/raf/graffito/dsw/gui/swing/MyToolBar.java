package raf.graffito.dsw.gui.swing;

import raf.graffito.dsw.controller.ActionManager;

import javax.swing.*;

public class MyToolBar extends JToolBar {
    public MyToolBar(ActionManager actionManager) {
        super(HORIZONTAL);
        setFloatable(false);

        add(actionManager.getOpenProjectAction());
        add(actionManager.getSaveProjectAction());
        add(actionManager.getSaveAsProjectAction());

        addSeparator();

        add(actionManager.getExitAction());
        add(actionManager.getAboutUsAction());
        add(actionManager.getNewNodeAction());
        add(actionManager.getRenameNodeAction());
        add(actionManager.getDeleteNodeAction());

        addSeparator();

        add(actionManager.getSetAddLogoModeAction());
        add(actionManager.getSetAddTextModeAction());
        add(actionManager.getSetSelectModeAction());
        add(actionManager.getSetMoveModeAction());
        add(actionManager.getSetDeleteModeAction());
        add(actionManager.getSetResizeModeAction());
        add(actionManager.getRotateLeftAction());
        add(actionManager.getRotateRightAction());
        add(actionManager.getRedoAction());
        add(actionManager.getUndoAction());
        add(actionManager.getCopyAction());
        add(actionManager.getPasteAction());
        add(actionManager.getLoadImagesAction());
        add(actionManager.getSwitchCheckSpaceStrategyAction());
        addSeparator();
        add(new raf.graffito.dsw.gui.swing.view.WindowModeToolPanel());

    }
}
