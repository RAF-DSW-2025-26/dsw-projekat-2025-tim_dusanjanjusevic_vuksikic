package raf.graffito.dsw.gui.swing;

import raf.graffito.dsw.controller.ActionManager;

import javax.swing.*;
import java.awt.event.KeyEvent;

public class MyMenuBar extends JMenuBar {
    public MyMenuBar(ActionManager actionManager) {
        JMenu fileMenu = new JMenu("File");
        fileMenu.setMnemonic(KeyEvent.VK_F);

        fileMenu.add(actionManager.getOpenProjectAction());
        fileMenu.add(actionManager.getSaveProjectAction());
        fileMenu.add(actionManager.getSaveAsProjectAction());
        fileMenu.addSeparator();
        fileMenu.add(actionManager.getSaveTemplateAction());
        fileMenu.add(actionManager.getLoadTemplateAction());


        fileMenu.addSeparator();

        fileMenu.add(actionManager.getNewNodeAction());
        fileMenu.add(actionManager.getRenameNodeAction());
        fileMenu.add(actionManager.getDeleteNodeAction());

        fileMenu.addSeparator();

        fileMenu.add(actionManager.getAboutUsAction());
        fileMenu.add(actionManager.getExitAction());

        add(fileMenu);
    }
}
