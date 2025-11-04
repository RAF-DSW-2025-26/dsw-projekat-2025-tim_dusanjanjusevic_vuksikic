package raf.graffito.dsw.gui.swing;

import javax.swing.*;
import java.awt.*;

public class DialogFrame extends JDialog {

    private String selectedType = null;

    public DialogFrame(Frame owner) {
        super(owner, "Dodaj novi čvor", true);

        setLayout(new BorderLayout());
        setSize(350, 160);
        setLocationRelativeTo(owner);

        JLabel label = new JLabel("Da li želite da dodate Prezentaciju ili Slajd u projekat?");
        label.setHorizontalAlignment(SwingConstants.CENTER);
        add(label, BorderLayout.NORTH);

        JButton presentationButton = new JButton("Prezentacija");
        JButton slideButton = new JButton("Slajd");

        JPanel panel = new JPanel();
        panel.add(presentationButton);
        panel.add(slideButton);
        add(panel, BorderLayout.CENTER);

        presentationButton.addActionListener(e -> {
            selectedType = "presentation";
            dispose();
        });

        slideButton.addActionListener(e -> {
            selectedType = "slide";
            dispose();
        });
    }

    public String getSelectedType() {
        return selectedType;
    }
}
