package raf.graffito.dsw.core;

public class Presentation extends GraffNodeComposite{

    public Presentation(String name) {
        super(name);
    }

    @Override
    public void addNode(GraffNode node){
        if(node instanceof Slide){
            super.addNode(node);
        }
        else {
            System.out.println("Prezentacija moze da sadrzi samo slajdove!");
        }
    }
}
