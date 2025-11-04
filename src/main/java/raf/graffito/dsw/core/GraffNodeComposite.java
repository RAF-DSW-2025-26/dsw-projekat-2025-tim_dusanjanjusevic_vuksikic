package raf.graffito.dsw.core;

import java.util.ArrayList;
import java.util.List;

public abstract class GraffNodeComposite extends GraffNode{

    private List<GraffNode> children;

    public GraffNodeComposite(String name) {
        super(name);
        this.children = new ArrayList<>();
    }

    public abstract void addNode(GraffNode node);

    public void removeNode(GraffNode node){
        children.remove(node);
    }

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
}
