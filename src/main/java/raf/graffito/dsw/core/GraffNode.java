package raf.graffito.dsw.core;

public abstract class GraffNode {
    private String name;
    public GraffNode(String name) {
        this.name = name;
    }

    public abstract GraffNode findByName(String name);

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
