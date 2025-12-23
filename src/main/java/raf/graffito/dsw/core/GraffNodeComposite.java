package raf.graffito.dsw.core;

import com.fasterxml.jackson.annotation.JsonIgnore;
import java.util.ArrayList;
import java.util.List;
//
public abstract class GraffNodeComposite extends GraffNode implements Publisher{

    private List<GraffNode> children;
    @JsonIgnore
    private List<Subscriber> subscribers;

    protected GraffNodeComposite() {
        super();
        this.children = new ArrayList<>();
        this.subscribers = new ArrayList<>();
    }


    public GraffNodeComposite(String name) {
        super(name);
        this.children = new ArrayList<>();
        this.subscribers = new ArrayList<>();
    }

    public abstract void addNode(GraffNode node);

    public abstract void removeNode(GraffNode node);

    @Override
    public GraffNode findByName(String name) {
        if(this.getName().equals(name)) return this;

        for(GraffNode child: this.children){
            if(child.findByName(name) != null) return child.findByName(name);
        }

        return null;
    }

    public List<GraffNode> getChildren() {
        return children;
    }

    @Override
    public void subscribe(Subscriber s) {
        if(s != null && !subscribers.contains(s)){
            subscribers.add(s);
        }
    }

    @Override
    public void unsubscribe(Subscriber s) {
        subscribers.remove(s);
    }

    @Override
    public void notify(Message message) {
        for (Subscriber s : subscribers) {
            s.onMessage(message);
        }
    }

    public List<Subscriber> getSubscribers() {
        return subscribers;
    }
}
