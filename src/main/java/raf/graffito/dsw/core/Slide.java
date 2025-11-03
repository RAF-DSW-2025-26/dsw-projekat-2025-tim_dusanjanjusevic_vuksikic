package raf.graffito.dsw.core;

public class Slide extends GraffLeaf{

    private final String description;

    public Slide(String name, String description){
        super(name);
        this.description = description;
    }

    public String getDescription(){
        return description;
    }
}
