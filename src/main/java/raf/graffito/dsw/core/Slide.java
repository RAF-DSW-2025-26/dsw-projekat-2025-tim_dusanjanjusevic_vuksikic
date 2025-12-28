package raf.graffito.dsw.core;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.Getter;
import lombok.Setter;
import raf.graffito.dsw.core.slideElements.SlideElement;

import java.util.ArrayList;

@Getter
@Setter
public class Slide extends GraffLeaf implements Publisher {

    // ✅ stabilne javne konstante (koristi ih View)
    public static final int WIDTH = 500;
    public static final int HEIGHT = 400;

    private ArrayList<SlideElement> slideElements = new ArrayList<>();

    @JsonIgnore
    private ArrayList<Subscriber> subscribers = new ArrayList<>();

    public Slide() {
        super();
        // slideElements/subscribers već inicijalizovani gore
    }

    public Slide(String name) {
        super(name);
        // slideElements/subscribers već inicijalizovani gore
    }

    private void markProjectChanged() {
        GraffNodeComposite p = getParent();
        while (p != null && !(p instanceof Project)) {
            p = p.getParent();
        }
        if (p instanceof Project proj) {
            proj.setChanged(true);
        }
    }


    public void addElement(SlideElement element) {
        if (element == null) return;
        slideElements.add(element);
        markProjectChanged();
        notify(new Message("slide_changed", MessageType.INFO));
    }

    public void removeElement(SlideElement element) {
        if (element == null) return;
        slideElements.remove(element);
        markProjectChanged();
        notify(new Message("slide_changed", MessageType.INFO));
    }

    public void notifySlideChanged() {
        markProjectChanged();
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
        if (s == null) return;
        subscribers.add(s);
    }

    @Override
    public void unsubscribe(Subscriber s) {
        subscribers.remove(s);
    }

    @Override
    public void notify(Message message) {
        for (Subscriber sub : subscribers) {
            sub.onMessage(message);
        }
    }
}
