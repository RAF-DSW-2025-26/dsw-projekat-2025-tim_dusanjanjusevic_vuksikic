package raf.graffito.dsw.core;

import lombok.Getter;
import lombok.Setter;
import com.fasterxml.jackson.annotation.JsonIgnore;


@Getter
@Setter
public class Presentation extends GraffNodeComposite{

    @JsonIgnore
    private Slide activeSlide;

    public Presentation() {
        super();
    }


    public Presentation(String name) {
        super(name);
    }

    @Override
    public void addNode(GraffNode node) {
        if (node instanceof Slide) {
            super.getChildren().add(node);
            node.setParent(this);
            if(activeSlide == null){
                this.activeSlide = (Slide) node;
                notify(new Message("active_slide_changed", MessageType.INFO));
            }
            notify(new Message("added_slide", MessageType.INFO));
        } else {
            ApplicationFramework.getInstance().getMessageGenerator().error("Prezentacije mogu da imaju samo slajdove!");
        }
    }

    @Override
    public void removeNode(GraffNode node) {
        super.getChildren().remove(node);
        if(node == activeSlide){
            activeSlide = super.getChildren().isEmpty() ? null : (Slide)  super.getChildren().getFirst();
            notify(new Message("active_slide_changed", MessageType.INFO));
        }
        notify(new Message("removed_slide", MessageType.INFO));
    }

    @Override
    public void setName(String name){
        super.setName(name);
        notify(new Message("presentation_renamed", MessageType.INFO));
    }

    public Slide getActiveSlide() {
        if (activeSlide == null && !getChildren().isEmpty()) {
            GraffNode first = getChildren().getFirst();
            if (first instanceof Slide s) {
                activeSlide = s;
            }
        }
        return activeSlide;
    }

    public void setActiveSlide(Slide slide) {
        if (slide != null && !super.getChildren().contains(slide)) return;
        this.activeSlide = slide;
        notify(new Message("active_slide_changed", MessageType.INFO));
    }
}
