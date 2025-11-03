package raf.graffito.dsw.gui.swing;

import raf.graffito.dsw.core.GraffRepository;
import raf.graffito.dsw.core.Presentation;
import raf.graffito.dsw.core.Project;
import raf.graffito.dsw.core.RepositorySubscriber;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class PresentationTabbedPane extends JTabbedPane implements RepositorySubscriber {

    private static final Color DEFAULT_TAB_COLOR = new Color(204, 229, 255);

    private final Map<Presentation, TabInfo> tabs = new LinkedHashMap<>();

    public PresentationTabbedPane(GraffRepository repository) {
        super(JTabbedPane.TOP, JTabbedPane.SCROLL_TAB_LAYOUT);
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2 && SwingUtilities.isLeftMouseButton(e)) {
                    changeColorAt(e.getX(), e.getY());
                }
            }
        });
        if (repository != null) {
            repository.subscribe(this);
        }
    }

    public void focusPresentation(Presentation presentation) {
        TabInfo info = tabs.get(presentation);
        if (info != null) {
            setSelectedComponent(info.getPanel());
        }
    }

    @Override
    public void onRepositoryChanged(GraffRepository repository){
        Project project = repository.getSelectedProject();
        Presentation presentation = repository.getSelectedPresentation();
        if (presentation != null && project != null) {
            openTab(project, presentation, false);
            focusPresentation(presentation);
            return;
        }
        if (project != null) {
            showProject(project);
        }
    }

    public void openTab(Project project, Presentation presentation) {
        openTab(project, presentation, true);
    }

    public void openTab(Project project, Presentation presentation, boolean promptForColor) {
        if (project == null || presentation == null) {
            return;
        }
        if (tabs.containsKey(presentation)) {
            focusPresentation(presentation);
            return;
        }

        PresentationTabPanel panel = new PresentationTabPanel(project, presentation);
        addTab(presentation.getName(), panel);

        Color color = DEFAULT_TAB_COLOR;
        if (promptForColor) {
            Color chosen = JColorChooser.showDialog(
                    this,
                    "Izaberite boju taba za " + presentation.getName(),
                    DEFAULT_TAB_COLOR
            );
            if (chosen != null) {
                color = chosen;
            }
        }

        TabInfo info = new TabInfo(panel, color);
        tabs.put(presentation, info);
        applyColor(info);
        setSelectedComponent(panel);
    }

    private void showProject(Project project) {
        List<Presentation> presentations = project.getPresentations();
        if (presentations.isEmpty()) {
            return;
        }
        for (Presentation presentation : presentations) {
            openTab(project, presentation, false);
        }
        focusPresentation(presentations.get(0));
    }

    private void changeColorAt(int x, int y) {
        int index = indexAtLocation(x, y);
        if (index < 0) {
            return;
        }
        TabInfo info = findTabInfoByIndex(index);
        if (info == null) {
            return;
        }
        Color chosen = JColorChooser.showDialog(
                this,
                "Promena boje taba",
                info.getColor()
        );
        if (chosen != null) {
            info.setColor(chosen);
            applyColor(info);
        }
    }

    private TabInfo findTabInfoByIndex(int index) {
        Component component = getComponentAt(index);
        for (TabInfo info : tabs.values()) {
            if (info.getPanel() == component) {
                return info;
            }
        }
        return null;
    }

    private void applyColor(TabInfo info) {
        int index = indexOfComponent(info.getPanel());
        if (index >= 0) {
            TabDecorator decorator = new ColorTabDecorator(new DefaultTabDecorator(), info.getColor());
            decorator.decorate(this, index);
        }
    }

    private static class TabInfo {
        private final PresentationTabPanel panel;
        private Color color;

        private TabInfo(PresentationTabPanel panel, Color color) {
            this.panel = panel;
            this.color = color;
        }

        public PresentationTabPanel getPanel() {
            return panel;
        }

        public Color getColor() {
            return color;
        }

        public void setColor(Color color) {
            this.color = color;
        }

        //test
    }
}