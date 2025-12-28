package raf.graffito.dsw.gui.swing.view;

import raf.graffito.dsw.gui.swing.MainFrame;
import raf.graffito.dsw.gui.swing.window.WindowMode;
import raf.graffito.dsw.gui.swing.window.WindowModeController;

import javax.swing.*;

public class WindowModeToolPanel extends JPanel {

    public WindowModeToolPanel() {
        JRadioButton normal = new JRadioButton("Normal", true);
        JRadioButton fullscreen = new JRadioButton("Fullscreen");
        JRadioButton small = new JRadioButton("Small");

        ButtonGroup group = new ButtonGroup();
        group.add(normal);
        group.add(fullscreen);
        group.add(small);

        normal.addActionListener(e ->
                MainFrame.getInstance().getWindowModeController().setMode(WindowMode.NORMAL));

        fullscreen.addActionListener(e ->
                MainFrame.getInstance().getWindowModeController().setMode(WindowMode.FULLSCREEN));

        small.addActionListener(e ->
                MainFrame.getInstance().getWindowModeController().setMode(WindowMode.SMALL));


        add(normal);
        add(fullscreen);
        add(small);
    }
}
