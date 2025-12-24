package raf.graffito.dsw.core;
import lombok.*;
import raf.graffito.dsw.core.slideElements.*;
import com.fasterxml.jackson.annotation.JsonIgnore;

import java.util.ArrayList;

@Getter
@Setter
public class Slide extends GraffLeaf implements Publisher{

    ArrayList<SlideElement> slideElements;
    @JsonIgnore
    ArrayList<Subscriber> subscribers = new ArrayList<>();

    public static final int width = 500;
    public static final int height = 400;

    public Slide() {
        super();
    }


    public Slide(String name){
        super(name);
        this.slideElements = new ArrayList<>();
        this.subscribers = new ArrayList<>();
    }

    public void addElement(SlideElement element){
        slideElements.add(element);
        notify(new Message("slide_changed", MessageType.INFO));
    }

    public void removeElement(SlideElement element){
        slideElements.remove(element);
        notify(new Message("slide_changed", MessageType.INFO));
    }

    public void notifySlideChanged() {
        notify(new Message("slide_changed", MessageType.INFO));
    }

    public void clearSelection() {
        for (SlideElement el : slideElements) {
            el.setSelected(false);
        }
        notifySlideChanged();
    }

    public ArrayList<SlideElement> getSelectedElements() {
        ArrayList<SlideElement> selected = new ArrayList<>();
        for (SlideElement el : slideElements) {
            if (el.isSelected()) selected.add(el);
        }
        return selected;
    }


    @Override
    public void subscribe(Subscriber s) {
        subscribers.add(s);
    }

    @Override
    public void unsubscribe(Subscriber s) {
        subscribers.remove(s);
    }

    @Override
    public void notify(Message message) {
        for(Subscriber sub: subscribers){
            sub.onMessage(message);
        }
    }
}
