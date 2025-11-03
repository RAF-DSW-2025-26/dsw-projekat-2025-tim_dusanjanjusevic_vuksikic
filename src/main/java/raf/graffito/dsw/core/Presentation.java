package raf.graffito.dsw.core;

public class Presentation extends GraffNodeComposite{

    public Presentation(String name) {
        super(name);
    }

    @Override
    public void addNode(GraffNode node){
        if(node instanceof Slide){
            super.getChildren().add(this);
        }
        else {
            System.out.println("Prezentacija moze da sadrzi samo slajdove!");
        }
    }

    @Override
    public void removeNode(GraffNode node) {
        getChildren().remove(node);
    }
}
