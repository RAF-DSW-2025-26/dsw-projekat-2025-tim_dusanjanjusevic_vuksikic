package raf.graffito.dsw.core;

import java.util.ArrayList;
import java.util.List;

public class GraffNodeComposite extends GraffNode{

    private List<GraffNode> children;

    public GraffNodeComposite(String name) {
        super(name);
        this.children = new ArrayList<>();
    }


}
