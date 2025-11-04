package raf.graffito.dsw.core;
import raf.graffito.dsw.gui.swing.MainFrame;
public class ApplicationFramework {
    // Buduća polja za model celog projekta

    private static ApplicationFramework applicationFramework;
    private MessageGenerator messageGenerator;
    private GraffRepository graffRepository;

    private ApplicationFramework(){
        messageGenerator = new MessageGenerator();
        graffRepository = new GraffRepository(new Workspace("Workspace"));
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

    public static ApplicationFramework getApplicationFramework() {
        return applicationFramework;
    }

    public MessageGenerator getMessageGenerator() {
        return messageGenerator;
    }

    public GraffRepository getGraffRepository() {
        return graffRepository;
    }
}
