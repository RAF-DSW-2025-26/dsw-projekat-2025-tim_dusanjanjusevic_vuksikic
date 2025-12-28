package raf.graffito.dsw.gui.swing;

import lombok.*;
import raf.graffito.dsw.controller.ActionManager;
import raf.graffito.dsw.core.*;
import raf.graffito.dsw.core.tree.GraffTree;
import raf.graffito.dsw.core.tree.GraffTreeImplementation;
import raf.graffito.dsw.core.tree.model.GraffTreeItem;
import raf.graffito.dsw.gui.swing.controller.slide.SlideModeManager;
import raf.graffito.dsw.gui.swing.view.ProjectView;
import raf.graffito.dsw.gui.swing.window.WindowMode;
import raf.graffito.dsw.gui.swing.window.WindowModeController;

import javax.swing.*;
import java.awt.*;

@Getter
@Setter
public class MainFrame extends JFrame implements Subscriber {

    // Buduća polja za sve komponente view-a na glavnom prozoru

    private static MainFrame mainFrame;
    private GraffTree graffTree;
    private JTree graffTreeView;
    private JPanel desktop;
    private JSplitPane splitPane;
    private ProjectView currentProjectView;
    private final ActionManager actionManager = new ActionManager();
    private final SlideModeManager slideModeManager = new SlideModeManager();
    private WindowModeController windowModeController;


    //
    private MainFrame() {
        initialize();
        ApplicationFramework.getInstance().getMessageGenerator().subscribe(this); // MainFrame se pretplacuje na MessageGenerator da bi primao sistemske poruke
    }

    public static MainFrame getInstance(){
        if(mainFrame == null)
            mainFrame = new MainFrame();
        return mainFrame;
    }

    private void initialize() {
        graffTree = new GraffTreeImplementation();
        Toolkit kit = Toolkit.getDefaultToolkit(); // Toolkit omogućava interakciju sa platformom
        Dimension screenSize = kit.getScreenSize(); // Veličina ekrana
        int screenHeight = screenSize.height;
        int screenWidth = screenSize.width;
        setSize(screenWidth - 300, screenHeight - 300);

        windowModeController = new WindowModeController(this);
        windowModeController.setMode(WindowMode.NORMAL);

        setLocationRelativeTo(null); // Centriranje prozora na ekranu
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // Zatvaranje aplikacije pri zatvaranju prozora
        setTitle("Graffito"); // Naslov prozora

        MyMenuBar menu = new MyMenuBar(actionManager); // Kreiranje menija
        setJMenuBar(menu); // Postavljanje menija na prozor

        MyToolBar toolBar = new MyToolBar(actionManager);
        add(toolBar, BorderLayout.NORTH);


        desktop = new JPanel(new BorderLayout());

        graffTreeView = graffTree.generateTree(
                ApplicationFramework.getInstance().getGraffRepositoryImplementation().getWorkspace()
        );

        graffTreeView.addTreeSelectionListener(e -> {
            Object sel = graffTreeView.getLastSelectedPathComponent();
            if (!(sel instanceof GraffTreeItem item)) return;

            GraffNode node = item.getGraffNode();

            if (node instanceof Slide slide) {
                GraffNode parent = slide.getParent();
                if (parent instanceof Presentation pres) {
                    pres.setActiveSlide(slide);           // 1) menja current slide u modelu
                }
            } else if (node instanceof Presentation pres) {
                // Ako klikne prezentaciju, prikaži njen active slide (prvi ako null)
                if (pres.getActiveSlide() == null && !pres.getChildren().isEmpty()) {
                    pres.setActiveSlide((Slide) pres.getChildren().getFirst());
                }
            }
        });

        JScrollPane scroll = new JScrollPane(graffTreeView);
        scroll.setMinimumSize(new Dimension(200,150));

        JPanel desktop = new JPanel();
        desktop.setLayout(new BorderLayout());

        splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, scroll, desktop);
        splitPane.setDividerLocation(250);
        splitPane.setOneTouchExpandable(true);

        getContentPane().add(splitPane, BorderLayout.CENTER);

        setVisible(true);
    }

    @Override
    public void onMessage(Message message) {
        if (message == null || message.getType() == null) {
            return;
        }

        if (message.getType() == MessageType.ERROR) {
            JOptionPane.showMessageDialog(
                    this,
                    message.getContent(),
                    "Greska",
                    JOptionPane.ERROR_MESSAGE
            );
        } else if (message.getType() == MessageType.INFO) {
            JOptionPane.showMessageDialog(
                    this,
                    message.getContent(),
                    "Obavestenje",
                    JOptionPane.INFORMATION_MESSAGE
            );
        } else if(message.getType() == MessageType.WARNING){
            JOptionPane.showMessageDialog(
                    this,
                    message.getContent(),
                    "Upozorenje",
                    JOptionPane.WARNING_MESSAGE
            );
        }
    }

    public void openProjectView(Project project, Color color) {
        JPanel desktop = (JPanel) splitPane.getRightComponent();

        if (currentProjectView != null && currentProjectView.getProject() == project) {
            return;
        }

        SwingUtilities.invokeLater(() -> {
            desktop.removeAll();

            if (currentProjectView != null) {
                currentProjectView.getProject().unsubscribe(currentProjectView);
            }

            ProjectView projectView = new ProjectView(project, color);
            desktop.add(projectView, BorderLayout.CENTER);
            currentProjectView = projectView;

            desktop.revalidate();
            desktop.repaint();
        });
    }

    public void closeProjectViewIfOpen(Project project) {
        if (project == null) return;

        JPanel desktop = (JPanel) splitPane.getRightComponent();

        if (currentProjectView != null && currentProjectView.getProject() == project) {

            // unsubscribe da ne ostane listener zakačen
            currentProjectView.getProject().unsubscribe(currentProjectView);

            // očisti desni panel
            desktop.removeAll();
            desktop.revalidate();
            desktop.repaint();

            // reset active slide view (da toolbar akcije ne gađaju "mrtav" projekat)
            MainFrame.getInstance().getSlideModeManager().setActiveSlideView(null);

            currentProjectView = null;
        }
    }

}

