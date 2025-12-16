package raf.graffito.dsw.core;
import lombok.*;
import raf.graffito.dsw.core.slideElements.*;

import java.util.ArrayList;

@Getter
@Setter
public class Slide extends GraffLeaf implements Publisher{

    ArrayList<SlideElement> slideElements;
    ArrayList<Subscriber> subscribers;

    public static final int width = 500;
    public static final int height = 400;

    public Slide(String name){
        super(name);
        this.slideElements = new ArrayList<>();
        this.subscribers = new ArrayList<>();
    }

     public void addElement(SlideElement element){
        slideElements.add(element);
        notify(new Message("Dodan je novi element na slide.", MessageType.INFO));
     }

     public void removeElement(SlideElement element){
        slideElements.remove(element);
        notify(new Message("Uklonjen je element sa slide-a.", MessageType.INFO));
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
