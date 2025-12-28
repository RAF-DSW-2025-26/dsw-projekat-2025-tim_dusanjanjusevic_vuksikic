package raf.graffito.dsw.gui.swing.window;

import raf.graffito.dsw.gui.swing.MainFrame;
import raf.graffito.dsw.gui.swing.view.SlideView;

import javax.swing.*;
import java.awt.*;

public class WindowModeController {

    private static WindowModeController instance;

    private final MainFrame mainFrame;

    // normal dimenzija iz trenutka pokretanja (zahtev: Normal je default) :contentReference[oaicite:4]{index=4}
    private final Dimension normalSize;
    private WindowMode currentMode = WindowMode.NORMAL;

    private WindowModeController(MainFrame mainFrame) {
        this.mainFrame = mainFrame;
        this.normalSize = mainFrame.getSize();
    }

    public static void init(MainFrame mainFrame) {
        if (instance == null) instance = new WindowModeController(mainFrame);
    }

    public static WindowModeController getInstance() {
        return instance;
    }

    public WindowMode getCurrentMode() {
        return currentMode;
    }

    public void setMode(WindowMode mode) {
        if (mode == null || mode == currentMode) return;
        currentMode = mode;

        switch (mode) {
            case NORMAL -> applyNormal();
            case SMALL -> applySmall();
            case FULLSCREEN -> applyFullscreen();
        }

        // Posle promene režima — refit svih SlideView-ova (srazmerno skaliranje) :contentReference[oaicite:5]{index=5}
        SwingUtilities.invokeLater(this::fitAllSlideViews);
    }

    private void applyNormal() {
        mainFrame.dispose();
        mainFrame.setUndecorated(false);
        mainFrame.setVisible(true);

        mainFrame.setExtendedState(JFrame.NORMAL);
        mainFrame.setSize(normalSize);
        mainFrame.setLocationRelativeTo(null);
    }

    private void applySmall() {
        mainFrame.dispose();
        mainFrame.setUndecorated(false);
        mainFrame.setVisible(true);

        mainFrame.setExtendedState(JFrame.NORMAL);
        mainFrame.setSize(normalSize.width / 2, normalSize.height / 2);
        mainFrame.setLocationRelativeTo(null);
    }

    private void applyFullscreen() {
        mainFrame.dispose();
        mainFrame.setUndecorated(true);
        mainFrame.setVisible(true);

        mainFrame.setExtendedState(JFrame.MAXIMIZED_BOTH);
    }

    private void fitAllSlideViews() {
        fitInContainer(mainFrame.getContentPane());
    }

    private void fitInContainer(Container c) {
        for (Component comp : c.getComponents()) {
            if (comp instanceof SlideView sv) {
                sv.fitToPanel(); // tvoj SlideView već ima ovu metodu
            } else if (comp instanceof Container child) {
                fitInContainer(child);
            }
        }
    }
}
