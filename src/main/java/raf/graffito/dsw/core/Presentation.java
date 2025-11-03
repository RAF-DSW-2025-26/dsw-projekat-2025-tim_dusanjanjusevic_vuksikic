package raf.graffito.dsw.core;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

public class Presentation extends GraffNodeComposite{

    private final String title;
    private final String author;
    private final String description;
    private final LocalDateTime createdAt;

    public Presentation(String name, String title, String author, String description, LocalDateTime createdAt) {
        super(name);
        this.title = title;
        this.author = author;
        this.description = description;
        this.createdAt = createdAt;
    }


    @Override
    public void addNode(GraffNode node){
        if(node instanceof Slide){
            super.addNode(node);
        }
        else {
            ApplicationFramework.getInstance().getMessageGenerator().
                    warning("Prezentacija može da sadrži samo slajdove.");
        }
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public String getDescription() {
        return description;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public List<Slide> getSlides(){
        return getChildren().stream()
                .filter(child -> child instanceof Slide)
                .map(child -> (Slide) child)
                .collect(Collectors.toList());
    }
}
