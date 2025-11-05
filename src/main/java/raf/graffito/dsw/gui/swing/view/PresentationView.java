package raf.graffito.dsw.gui.swing.view;

import raf.graffito.dsw.core.Presentation;

import javax.swing.*;
import java.awt.*;

public class PresentationView extends JPanel{
    private Presentation presentation;

    public PresentationView(Presentation presentation) {
        this.presentation = presentation;
        setLayout(new BorderLayout());
        JLabel label = new JLabel("Prezentacija: " + presentation.getName(), SwingConstants.CENTER);
        add(label, BorderLayout.CENTER);
    }

    //testdqdad
}
