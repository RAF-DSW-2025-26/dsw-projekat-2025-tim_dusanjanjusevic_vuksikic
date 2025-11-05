package raf.graffito.dsw.core;

import java.util.ArrayList;
import java.util.List;

public class Project extends GraffNodeComposite{
    private String title;
    private String author;
    private int number;
    private List<Presentation> presentations;

    public Project(String name, String title, String author) {
        super(name);
        this.title = title;
        this.author = author;
        this.presentations = new ArrayList<>();
        this.number = this.getChildren().size();
    }

    @Override
    public void addNode(GraffNode node) {
        if(node instanceof Slide || node instanceof Presentation){
            super.getChildren().add(node);
            number++;
        }
        else ApplicationFramework.getInstance().getMessageGenerator().error("Projekti mogu da sadrze samo slajdove ili prezentacije");
    }

    public boolean isValid(){
        for(GraffNode child: this.getChildren()){
            if(child instanceof Presentation || child instanceof Slide)
                return true;
        }
        return false;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public int getNumber() {
        return number;
    }

    public List<Presentation> getPresentations() {
        return presentations;
    }

    public void addPresentation(Presentation p){
        presentations.add(p);
    }

    public void removePresentation(Presentation p){
        presentations.remove(p);
    }

    //testdaddad
}
