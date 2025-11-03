package raf.graffito.dsw.core;

import java.util.ArrayList;
import java.util.List;

public class Project extends GraffNodeComposite{
    private String title;
    private String author;
    private int number;

    public Project(String name, String title, String author) {
        super(name);
        this.title = title;
        this.author = author;
        this.number = this.getChildren().size();
    }

    @Override
    public void addNode(GraffNode node) {
        if(node instanceof Slide || node instanceof Presentation){
            super.addNode(node);
            number++;
        }
        else ApplicationFramework.getInstance().getMessageGenerator().
                warning("Projekat može sadržati samo prezentacije ili slajdove.");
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
        List<Presentation> presentations = new ArrayList<>();
        for (GraffNode child : getChildren()) {
            if (child instanceof Presentation) {
                presentations.add((Presentation) child);
            }
        }
        return presentations;
    }
}
