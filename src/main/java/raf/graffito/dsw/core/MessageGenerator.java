package raf.graffito.dsw.core;

import java.util.ArrayList;
import java.util.List;

public class MessageGenerator implements Publisher{
    private List<Subscriber> subscribers = new ArrayList<>();

    @Override
    public void subscribe(Subscriber s) {
        if(!subscribers.contains(s)){
            subscribers.add(s);
        }
    }

    @Override
    public void unsubscribe(Subscriber s) {
            subscribers.remove(s);
    }

    @Override
    public void notify(Message message) {
        for(Subscriber s : subscribers){
            s.onMessage(message);
        }
    }

    public void error(String content){
        Message m = new Message(content, MessageType.ERROR);
        notify(m);
    }

    public void warning(String content) {
        Message m = new Message(content, MessageType.WARNING);
        notify(m);
    }

    public void info(String content) {
        Message m = new Message(content, MessageType.INFO);
        notify(m);
    }
}
