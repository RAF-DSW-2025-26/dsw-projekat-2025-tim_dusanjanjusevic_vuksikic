package raf.graffito.dsw.core.tree;

import raf.graffito.dsw.core.GraffNode;
import raf.graffito.dsw.core.Workspace;
import raf.graffito.dsw.core.tree.model.GraffTreeItem;
import raf.graffito.dsw.core.tree.view.*;

import javax.swing.*;
import javax.swing.tree.*;

public interface GraffTree {
    GraffTreeView generateTree(Workspace workspace);
    GraffNode createChild(GraffNode parent);
    void addChild(GraffTreeItem parent);
    void removeNode(GraffNode node);
    void renameNode(DefaultMutableTreeNode node, String newName);
    GraffTreeItem getSelectedNode();

    Object getTreeView();
}
