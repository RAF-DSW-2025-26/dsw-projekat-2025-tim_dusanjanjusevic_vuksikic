package raf.graffito.dsw.core.tree.model;

import lombok.Getter;
import raf.graffito.dsw.core.GraffNode;
import raf.graffito.dsw.core.GraffNodeComposite;

import javax.swing.tree.DefaultMutableTreeNode;
//
@Getter
public class GraffTreeItem extends DefaultMutableTreeNode {

    private GraffNode graffNode;

    public GraffTreeItem(GraffNode graffNode) {
        this.graffNode = graffNode;
    }

    @Override
    public String toString() {
        return graffNode.getName();
    }

    public void setName(String name) {
        this.graffNode.setName(name);
    }

    public GraffNode getGraffNode() {
        return graffNode;
    }
}
