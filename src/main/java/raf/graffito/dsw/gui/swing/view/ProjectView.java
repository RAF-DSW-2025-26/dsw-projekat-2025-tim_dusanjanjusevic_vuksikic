package raf.graffito.dsw.gui.swing.view;

import lombok.Getter;
import raf.graffito.dsw.core.*;

import javax.swing.*;
import javax.swing.border.Border;
import java.awt.*;
import java.util.List;

public class ProjectView extends JPanel implements Subscriber {
    @Getter
    private Project project;
    private JTabbedPane tabbedPane;
    private Color color;
    private RightInfoPanel infoPanel;

    public ProjectView(Project project, Color color){
        this.project = project;
        project.subscribe(this);
        this.color = color;
        setLayout(new BorderLayout());

        List<GraffNode> children = project.getChildren();

        Presentation firstPresentation = null;
        for(GraffNode node : children){
            if(node instanceof Presentation){
                firstPresentation = (Presentation) node;
                break;
            }
        }

        if(firstPresentation == null){
            JLabel emptyLabel = new JLabel("Ovaj projekat nema nijednu prezentaciju", SwingConstants.CENTER);
            add(emptyLabel, BorderLayout.CENTER);
            return;
        }

        infoPanel = new RightInfoPanel(project, firstPresentation);
        add(infoPanel, BorderLayout.NORTH);

        tabbedPane = new JTabbedPane();

        for(GraffNode node : children){
            if(node instanceof Presentation){
                Presentation pres = (Presentation) node;
                PresentationView presView = new PresentationView(pres, this);
                tabbedPane.addTab(pres.getName(), presView);
            }
        }

        for (int i = 0; i < tabbedPane.getTabCount(); i++) {
            tabbedPane.setBackgroundAt(i, color);
        }

        add(tabbedPane, BorderLayout.CENTER);

        tabbedPane.addChangeListener(e -> {
            int index = tabbedPane.getSelectedIndex();
            if (index >= 0) {
                GraffNode node = children.get(index);
                if (node instanceof Presentation) {
                    Presentation selected = (Presentation) node;
                    infoPanel.updateInfo(project, selected);
                }
            }
        });
    }

    public JTabbedPane getTabbedPane() {
        return tabbedPane;
    }

    private void refreshTabs() {
        tabbedPane.removeAll();  // obriši stare tabove

        for (GraffNode node : project.getChildren()) {
            if (node instanceof Presentation) {
                Presentation pres = (Presentation) node;
                PresentationView presView = new PresentationView(pres, this);
                tabbedPane.addTab(pres.getName(), presView);
            }
        }

        for (int i = 0; i < tabbedPane.getTabCount(); i++) {
            tabbedPane.setBackgroundAt(i, color);
        }

        revalidate();
        repaint();
    }


    @Override
    public void onMessage(Message message) {
        if (message == null || message.getContent() == null) return;

        String content = message.getContent();

        if (content.equals("added_presentation") || content.equals("removed_presentation")) {
            refreshTabs();
        }
    }



    //testdadaddad
}
