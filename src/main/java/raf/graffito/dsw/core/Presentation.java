package raf.graffito.dsw.core;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;
//
public class Presentation extends GraffNodeComposite{


    public Presentation(String name) {
        super(name);
    }


    @Override
    public void addNode(GraffNode node){
        if(node instanceof Slide){
            super.getChildren().add(node);
        }
        else {
            ApplicationFramework.getInstance().getMessageGenerator().error("Prezentacije mogu da imaju samo slajdove!");
        }
    }

    @Override
    public void removeNode(GraffNode node) {
        super.getChildren().remove(node);
    }
}
