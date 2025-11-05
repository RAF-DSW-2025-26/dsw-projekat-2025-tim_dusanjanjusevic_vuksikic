package raf.graffito.dsw.core;
//
public interface GraffNodeFactory {
    GraffNode createChild(GraffNodeComposite parent);
    GraffNode createNode();
}
