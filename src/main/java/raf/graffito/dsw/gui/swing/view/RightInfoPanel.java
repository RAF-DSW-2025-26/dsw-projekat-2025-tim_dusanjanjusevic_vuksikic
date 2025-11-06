package raf.graffito.dsw.gui.swing.view;

import raf.graffito.dsw.core.Presentation;
import raf.graffito.dsw.core.Project;

import javax.swing.*;
import java.awt.*;

public class RightInfoPanel extends JPanel {
    private JLabel projectLabel;
    private JLabel presentationLabel;
    private JLabel authorLabel;

    public RightInfoPanel(Project project, Presentation presentation) {
        setLayout(new GridLayout(3, 1, 5, 5));
        setBorder(BorderFactory.createTitledBorder("Informacije o projektu"));

        projectLabel = new JLabel("Projekat: " + safeText(project.getName()));
        authorLabel = new JLabel("Autor: " + safeText(project.getAuthor()));

        String presName = (presentation != null)
                ? presentation.getName()
                : "Nema aktivne prezentacije";
        presentationLabel = new JLabel("Prezentacija: " + presName);

        add(projectLabel);
        add(presentationLabel);
        add(authorLabel);
    }

    public void updateInfo(Project project, Presentation presentation) {
        projectLabel.setText("Projekat: " + safeText(project.getName()));
        authorLabel.setText("Autor: " + safeText(project.getAuthor()));

        if (presentation != null) {
            presentationLabel.setText("Prezentacija: " + presentation.getName());
        } else {
            presentationLabel.setText("Nema aktivne prezentacije");
        }

        revalidate();
        repaint();
    }

    private String safeText(String value) {
        return (value != null) ? value : "(nepoznato)";
    }
}
