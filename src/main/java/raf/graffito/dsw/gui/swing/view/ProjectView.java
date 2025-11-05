package raf.graffito.dsw.gui.swing.view;

import raf.graffito.dsw.core.Presentation;
import raf.graffito.dsw.core.Project;

import javax.swing.*;
import javax.swing.border.Border;
import java.awt.*;

public class ProjectView extends JPanel {
    private Project project;
    private JTabbedPane tabbedPane;
    private Color color;
    private RightInfoPanel infoPanel;

    public ProjectView(Project project, Color color){
        this.project = project;
        this.color = color;
        setLayout(new BorderLayout());

        Presentation firstPresentation = project.getPresentations().get(0);
        infoPanel = new RightInfoPanel(project, firstPresentation);
        add(infoPanel, BorderLayout.NORTH);

        tabbedPane = new JTabbedPane();
        for (Presentation p : project.getPresentations()) {
            PresentationView view = new PresentationView(p);
            tabbedPane.addTab(p.getName(), view);
        }

        for(int i = 0; i < tabbedPane.getTabCount(); i++){
            tabbedPane.setBackgroundAt(i, color);
        }

        add(tabbedPane, BorderLayout.CENTER);

        tabbedPane.addChangeListener(e -> {
            int index = tabbedPane.getSelectedIndex();
            if (index >= 0) {
                Presentation selected = project.getPresentations().get(index);
                infoPanel.updateInfo(project, selected);
            }
        });
    }

    //testdadad
}
