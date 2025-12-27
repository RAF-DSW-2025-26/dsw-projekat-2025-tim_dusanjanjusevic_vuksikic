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

    private int width = 500;
    private int height = 400;

    public Slide() {
        super();
        // ✅ FIX: inicijalizuj liste i u praznom konstruktoru
        this.slideElements = new ArrayList<>(); // ✅ FIX
        this.subscribers = new ArrayList<>();   // ✅ FIX
    }

    public Slide(String name){
        super(name);
        this.slideElements = new ArrayList<>();
        this.subscribers = new ArrayList<>();
    }

    // ✅ FIX: centralizovan setter dimenzija (zove ga SlideView na resize)
    public void setSize(int w, int h) { // ✅ FIX
        if (w <= 0 || h <= 0) return;   // ✅ FIX: ignorisi nule
        if (this.width == w && this.height == h) return; // ✅ FIX: bez spamovanja
        this.width = w;
        this.height = h;
        notify(new Message("slide_changed", MessageType.INFO)); // ✅ FIX: repaint/refresh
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
