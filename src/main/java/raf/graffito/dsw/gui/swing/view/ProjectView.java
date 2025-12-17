package raf.graffito.dsw.gui.swing.view;

import lombok.Getter;
import raf.graffito.dsw.core.*;
import raf.graffito.dsw.core.decorator.ColorDecorator;
import raf.graffito.dsw.gui.swing.controller.slide.SlideModeManager;


import javax.swing.*;
import java.awt.*;
import java.util.List;

@Getter
public class ProjectView extends JPanel implements Subscriber {
    private final Project project;
    private final JTabbedPane tabbedPane;
    private final Color color;
    private RightInfoPanel infoPanel;
    private final java.util.Map<Presentation, PresentationView> presentationViewCache = new java.util.HashMap<>();

    public ProjectView(Project project, Color color){
        this.project = project;
        this.color = color;

        project.subscribe(this);

        setLayout(new BorderLayout());

        tabbedPane = new JTabbedPane();
        add(tabbedPane, BorderLayout.CENTER);

        Presentation firstPresentation = findFirstPresentation(project.getChildren());

        infoPanel = new RightInfoPanel(project, firstPresentation);
        add(infoPanel, BorderLayout.NORTH);

        rebuildTabs();

        tabbedPane.addChangeListener(e -> {
            int index = tabbedPane.getSelectedIndex();
            Presentation selected = getPresentationAt(project.getChildren(), index);
            infoPanel.updateInfo(project, selected);

            Component comp = tabbedPane.getSelectedComponent();
            if (comp instanceof PresentationView pv) {
                SlideModeManager.getInstance().setActiveSlideView(pv.getCurrentSlideView());
            }
        });

    }

    private Presentation findFirstPresentation(List<GraffNode> children) {
        for (GraffNode node : children) {
            if (node instanceof Presentation) return (Presentation) node;
        }
        return null;
    }

    private Presentation getPresentationAt(List<GraffNode> children, int presIndexAmongPresentations) {
        if (presIndexAmongPresentations < 0) return null;

        int idx = -1;
        for (GraffNode node : children) {
            if (node instanceof Presentation) {
                idx++;
                if (idx == presIndexAmongPresentations) return (Presentation) node;
            }
        }
        return null;
    }

    private void rebuildTabs() {
        tabbedPane.removeAll();
        presentationViewCache.keySet().removeIf(p -> !project.getChildren().contains(p));
        for (GraffNode node : project.getChildren()) {
            if (node instanceof Presentation pres) {
                ColorDecorator decorator = new ColorDecorator(pres.getName(), pres, color);
                PresentationView presView = presentationViewCache.computeIfAbsent(pres, p -> new PresentationView(p, this));
                tabbedPane.addTab(pres.getName(), presView);
                int index = tabbedPane.getTabCount() - 1;
                tabbedPane.setBackgroundAt(index, decorator.getColor());
            }
        }

        tabbedPane.setUI(new javax.swing.plaf.basic.BasicTabbedPaneUI());

        for (int i = 0; i < tabbedPane.getTabCount(); i++) {
            tabbedPane.setBackgroundAt(i, color);
            tabbedPane.setForegroundAt(i, Color.BLACK);
            tabbedPane.setOpaque(false);
        }

        int selected = tabbedPane.getSelectedIndex();
        if (selected >= 0) {
            tabbedPane.setBackgroundAt(selected, color);
        }

        SwingUtilities.invokeLater(() -> {
            tabbedPane.updateUI();
            tabbedPane.repaint();
        });

        if (tabbedPane.getTabCount() > 0) {
            tabbedPane.setSelectedIndex(0);
            infoPanel.updateInfo(project, getPresentationAt(project.getChildren(), 0));
        } else {
            infoPanel.updateInfo(project, null);
        }

        SwingUtilities.invokeLater(() -> {
            tabbedPane.updateUI();
            tabbedPane.repaint();
        });

        revalidate();
        repaint();
    }


    @Override
    public void onMessage(Message message) {
        if (message == null || message.getContent() == null) return;

        String content = message.getContent();
        if (content.equals("added_presentation") || content.equals("removed_presentation")
                || content.equals("renamed_presentation")) {
            SwingUtilities.invokeLater(this::rebuildTabs);
        }
    }

}
