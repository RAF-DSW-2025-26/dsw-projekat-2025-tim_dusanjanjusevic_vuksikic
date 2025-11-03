package raf.graffito.dsw.core;


import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public abstract class GraffNode {
    private String name;
    public GraffNode(String name) {
        this.name = name;
    }

    public abstract GraffNode findByName(String name);
}
