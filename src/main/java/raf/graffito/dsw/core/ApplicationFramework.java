package raf.graffito.dsw.core;
import lombok.Getter;
import lombok.Setter;
import raf.graffito.dsw.gui.swing.MainFrame;
@Getter
@Setter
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

}
