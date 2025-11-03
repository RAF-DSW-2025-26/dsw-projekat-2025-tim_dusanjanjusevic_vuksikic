package raf.graffito.dsw.gui.swing;

import raf.graffito.dsw.core.*;
import raf.graffito.dsw.gui.swing.PresentationTabbedPane;

import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame implements Subscriber {

    // Buduća polja za sve komponente view-a na glavnom prozoru

    private static MainFrame mainFrame;
    private final GraffRepository repository;
    private PresentationTabbedPane presentationTabbedPane;
    private WorkspaceTree workspaceTree;


    private MainFrame() {
        repository = ApplicationFramework.getInstance().getRepository();
        initialize();
        ApplicationFramework.getInstance().getMessageGenerator().subscribe(this); // MainFrame se pretplacuje na MessageGenerator da bi primao sistemske poruke
    }

    public static MainFrame getInstance(){
        if(mainFrame == null)
            mainFrame = new MainFrame();
        return mainFrame;
    }

    private void initialize() {
        Toolkit kit = Toolkit.getDefaultToolkit(); // Toolkit omogućava interakciju sa platformom
        Dimension screenSize = kit.getScreenSize(); // Veličina ekrana
        int screenHeight = screenSize.height;
        int screenWidth = screenSize.width;
        setSize(screenWidth / 2, screenHeight / 2);
        setLocationRelativeTo(null); // Centriranje prozora na ekranu
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // Zatvaranje aplikacije pri zatvaranju prozora
        setTitle("Graffito"); // Naslov prozora

        MyMenuBar menu = new MyMenuBar(); // Kreiranje menija
        setJMenuBar(menu); // Postavljanje menija na prozor

        MyToolBar toolBar = new MyToolBar(); // Kreiranje toolbar-a
        add(toolBar, BorderLayout.NORTH); // Postavljanje toolbar-a na vrh prozora

        presentationTabbedPane = new PresentationTabbedPane(repository);
        workspaceTree = new WorkspaceTree(repository);

        JSplitPane splitPane = new JSplitPane(
                JSplitPane.HORIZONTAL_SPLIT,
                new JScrollPane(workspaceTree),
                presentationTabbedPane
        );
        splitPane.setResizeWeight(0.3);
        add(splitPane, BorderLayout.CENTER);
    }

    @Override
    public void onMessage(Message message) {
        if (message == null || message.getType() == null) {
            return;
        }

        switch (message.getType()) {
            case ERROR -> JOptionPane.showMessageDialog(
                    this,
                    message.getContent(),
                    "Greška",
                    JOptionPane.ERROR_MESSAGE
            );
            case WARNING -> JOptionPane.showMessageDialog(
                    this,
                    message.getContent(),
                    "Upozorenje",
                    JOptionPane.WARNING_MESSAGE
            );
            case INFO -> JOptionPane.showMessageDialog(
                    this,
                    message.getContent(),
                    "Obaveštenje",
                    JOptionPane.INFORMATION_MESSAGE
            );
        }
    }

    private void populateSampleTabs() {
        Project project = new Project("Projektni plan", "Projektni plan", "Team Graffito");

        Presentation introduction = new Presentation(
                "Uvodna prezentacija",
                "Uvod u projekat",
                "Team Graffito",
                "Osnovne informacije o projektnim ciljevima i timu.",
                java.time.LocalDateTime.now().minusDays(10)
        );
        introduction.addNode(new Slide("Ciljevi", "Glavni ciljevi projekta i očekivanja."));
        introduction.addNode(new Slide("Tim", "Predstavljanje članova tima i zaduženja."));

        Presentation architecture = new Presentation(
                "Arhitektura",
                "Arhitektura sistema",
                "Team Graffito",
                "Opis softverske arhitekture i ključnih modula.",
                java.time.LocalDateTime.now().minusDays(7)
        );
        architecture.addNode(new Slide("Pregled", "Visokonivojski pregled arhitekture."));
        architecture.addNode(new Slide("Moduli", "Detalji o glavnim modulima aplikacije."));

        presentationTabbedPane.openTab(project, introduction, false);
        presentationTabbedPane.openTab(project, architecture, false);
    }
}
