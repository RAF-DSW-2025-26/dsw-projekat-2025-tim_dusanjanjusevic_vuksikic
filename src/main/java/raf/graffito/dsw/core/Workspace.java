package raf.graffito.dsw.core;

public class Workspace extends GraffNodeComposite{
    public Workspace(String name) {
        super(name);
    }

    @Override
    public void addNode(GraffNode node) {
        if(!(node instanceof Project))
            throw new IllegalArgumentException("Workspace moze da sadrzi samo projekte");
        getChildren().add(node);
    }

    @Override
    public void removeNode(GraffNode node) {
        getChildren().remove(node);
    }
}
