package raf.graffito.dsw.core;
public class Presentation extends GraffNodeComposite{


    public Presentation(String name) {
        super(name);
    }

    @Override
    public void addNode(GraffNode node) {
        if (node instanceof Slide) {
            super.getChildren().add(node);
            notify(new Message("added_slide", MessageType.INFO));
        } else {
            ApplicationFramework.getInstance().getMessageGenerator().error("Prezentacije mogu da imaju samo slajdove!");
        }
    }

    @Override
    public void removeNode(GraffNode node) {
        super.getChildren().remove(node);
        notify(new Message("removed_slide", MessageType.INFO));
    }

    @Override
    public void setName(String name){
        super.setName(name);
        notify(new Message("presentation_renamed", MessageType.INFO));
    }
}
