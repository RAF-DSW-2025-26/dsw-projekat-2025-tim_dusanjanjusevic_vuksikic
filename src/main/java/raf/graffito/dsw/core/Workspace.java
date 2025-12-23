package raf.graffito.dsw.core;

import java.util.Random;
//
public class Workspace extends GraffNodeComposite implements GraffNodeFactory {
    public Workspace(){
        super();
    }

    public Workspace(String name) {
        super(name);
    }

    @Override
    public void addNode(GraffNode node) {
        if(!(node instanceof Project))
            ApplicationFramework.getInstance().getMessageGenerator().error("Workspace moze da sadrzi samo projekte!");
        super.getChildren().add(node);
    }

    @Override
    public void removeNode(GraffNode node) {
        super.getChildren().remove(node);
    }

    @Override
    public GraffNode createChild(GraffNodeComposite parent) {
        Random random = new Random();
        int ime = random.nextInt(1001);
        Project project = new Project("Projekat " + ime, "Projekat " + ime, "Autor " + ime);
        parent.addNode(project);
        project.setParent(parent);
        return project;
    }

    @Override
    public GraffNode createNode() {
        return this;
    }
}
