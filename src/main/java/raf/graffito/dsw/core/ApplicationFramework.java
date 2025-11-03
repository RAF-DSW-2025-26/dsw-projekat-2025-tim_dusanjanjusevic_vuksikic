package raf.graffito.dsw.core;
import raf.graffito.dsw.gui.swing.MainFrame;

public class ApplicationFramework {
    // Buduća polja za model celog projekta

    private static ApplicationFramework applicationFramework;
    private final MessageGenerator messageGenerator;
    private final GraffRepository repository;

    private ApplicationFramework(){
        messageGenerator = new MessageGenerator();
        repository = new GraffRepository(createSampleWorkspace());
    }

    public static ApplicationFramework getInstance(){
        if(applicationFramework == null)
            applicationFramework = new ApplicationFramework();
        return applicationFramework;
    }

    public void initialize(){
        MainFrame mainFrame = MainFrame.getInstance();
        mainFrame.setVisible(true);
    }

    public MessageGenerator getMessageGenerator() {
        return messageGenerator;
    }

    public GraffRepository getRepository() {
        return repository;
    }

    private Workspace createSampleWorkspace() {
        Workspace workspace = new Workspace("Workspace");

        Project projectPlan = new Project("Projektni plan", "Projektni plan", "Team Graffito");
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

        projectPlan.addNode(introduction);
        projectPlan.addNode(architecture);

        Project marketing = new Project("Marketing", "Marketing strategija", "Team Graffito");
        Presentation launch = new Presentation(
                "Strategija lansiranja",
                "Plan lansiranja",
                "Marketing tim",
                "Plan aktivnosti za lansiranje proizvoda.",
                java.time.LocalDateTime.now().minusDays(3)
        );
        launch.addNode(new Slide("Kanali", "Definisani prodajni i komunikacioni kanali."));
        launch.addNode(new Slide("Budžet", "Predložena raspodela budžeta."));

        marketing.addNode(launch);

        workspace.addNode(projectPlan);
        workspace.addNode(marketing);

        return workspace;
    }
}
