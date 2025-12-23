package raf.graffito.dsw.core;

public class GraffLeaf extends GraffNode{

    protected GraffLeaf() {
        super();
    }

    public GraffLeaf(String name) {
        super(name);
    }

    @Override
    public GraffNode findByName(String name) {
        if(this.getName().equals(name)) return this;
        return null;
    }

}
