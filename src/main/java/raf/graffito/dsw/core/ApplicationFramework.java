package raf.graffito.dsw.core;
import lombok.Getter;
import lombok.Setter;
import raf.graffito.dsw.core.strategy.*;
import raf.graffito.dsw.gui.swing.MainFrame;
//
@Getter
@Setter
public class ApplicationFramework {
    // Buduća polja za model celog projekta

    private static ApplicationFramework applicationFramework;
    private MessageGenerator messageGenerator;
    private GraffRepositoryImplementation graffRepositoryImplementation;
    private LoggerFactory loggerFactory;
    private final SpaceCheckService spaceCheckService;
    private final Serializer serializer;

    private ApplicationFramework(){
        messageGenerator = new MessageGenerator();
        loggerFactory = new LoggerFactory();
        graffRepositoryImplementation = new GraffRepositoryImplementation(new Workspace("Workspace"));
        messageGenerator.subscribe(loggerFactory.createLogger("FILE"));
        messageGenerator.subscribe(loggerFactory.createLogger("CONSOLE"));
        spaceCheckService = new SpaceCheckService(new SumAreaSpaceCheckStrategy());

        serializer = new Serializer();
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
}
