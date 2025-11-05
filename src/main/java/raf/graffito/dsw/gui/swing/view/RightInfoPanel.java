package raf.graffito.dsw.gui.swing.view;

import raf.graffito.dsw.core.Presentation;
import raf.graffito.dsw.core.Project;

import javax.swing.*;
import java.awt.*;

public class RightInfoPanel extends JLabel {
    private JLabel projectLabel;
    private JLabel presentationLabel;
    private JLabel authorLabel;

    public RightInfoPanel(Project project, Presentation presentation) {
        setLayout(new GridLayout(3, 1));
        setBorder(BorderFactory.createTitledBorder("Informacije o projektu"));

        projectLabel = new JLabel("Project: " + project.getName());
        presentationLabel = new JLabel("Presentation: " + presentation.getName());
        authorLabel = new JLabel("Author: " + project.getAuthor());

        add(projectLabel);
        add(presentationLabel);
        add(authorLabel);
    }

    public void updateInfo(Project project, Presentation presentation) {
        projectLabel.setText("Project: " + project.getName());
        presentationLabel.setText("Presentation: " + presentation.getName());
        authorLabel.setText("Author: " + project.getAuthor());
    }

    //testdaddad
}
