package raf.graffito.dsw.core.decorator;

import raf.graffito.dsw.core.GraffNode;

public abstract class NodeDecorartor extends GraffNode {
    protected GraffNode node;

    public NodeDecorartor(String name, GraffNode node) {
        super(name);
        this.node = node;
    }

    @Override
    public GraffNode findByName(String name) {
        return null;
    }

    //testaddad
}
