package raf.graffito.dsw.core;

import java.util.ArrayList;
import java.util.List;

import lombok.Getter;
//
@Getter
public class Project extends GraffNodeComposite implements Publisher{
    private String title;
    private String author;
    private int number;
    List<Subscriber> subscribers;

    public Project(String name, String title, String author) {
        super(name);
        this.title = title;
        this.author = author;
        this.number = this.getChildren().size();
        this.subscribers = new ArrayList<>();
    }

    @Override
    public void addNode(GraffNode node) {
        if (node instanceof Slide || node instanceof Presentation) {
            super.getChildren().add(node);
            node.setParent(this);
            number++;

            if (subscribers != null && !subscribers.isEmpty()) {
                notify(new Message("added_presentation", MessageType.INFO));
            }
        }
    }


    /*public boolean isValid(){
        for(GraffNode child: this.getChildren()){
            if(child instanceof Presentation || child instanceof Slide)
                return true;
        }
        return false;
    }*/

    @Override
    public void removeNode(GraffNode node) {
        super.getChildren().remove(node);
        notify(new Message("removed_presentation", MessageType.INFO));
    }

    @Override
    public void notify(Message message) {
        for (Subscriber s : subscribers) {
            System.out.println("    -> šaljem poruku subscriberu: " + s.hashCode());
            s.onMessage(message);
        }
    }


    @Override
    public void subscribe(Subscriber s) {
        if (s == null) return;
        if (!subscribers.contains(s)) {
            subscribers.add(s);
        }
    }

    @Override
    public void unsubscribe(Subscriber s) {
        subscribers.remove(s);
    }

}
