package raf.graffito.dsw.core;

import com.sun.nio.sctp.PeerAddressChangeNotification;
import lombok.Getter;
import raf.graffito.dsw.gui.swing.DialogFrame;

import java.util.Random;
@Getter//
public class ProjectFactory implements GraffNodeFactory{

    public ProjectFactory() {
    }

    @Override
    public GraffNode createChild(GraffNodeComposite parent) {
        Random random = new Random();
        DialogFrame dialog = new DialogFrame(null);
        dialog.setVisible(true);

        String selected = dialog.getSelectedType();

        if (selected == null) return null;

        if (selected.equals("presentation")) {
            GraffNode presentation =  new Presentation("Prezentacija " + random.nextInt(1001));
            parent.addNode(presentation);
            presentation.setParent(parent);
            return presentation;
        } else if (selected.equals("slide")) {
            GraffNode slide =  new Slide("Slajd " + random.nextInt(1001));
            parent.addNode(slide);
            slide.setParent(parent);
            return slide;
        } else {
            return null;
        }
    }

    @Override
    public GraffNode createNode() {
        Random random = new Random();
        int ime = random.nextInt(1001);
        return new Project("Projekat " + ime, "Projekat " + ime, "Autor " + ime);
    }
}
