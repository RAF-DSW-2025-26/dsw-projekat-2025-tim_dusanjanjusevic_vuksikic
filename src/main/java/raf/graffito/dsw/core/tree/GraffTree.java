package raf.graffito.dsw.core.tree;

import raf.graffito.dsw.core.GraffNode;
import raf.graffito.dsw.core.Workspace;
import raf.graffito.dsw.core.tree.model.GraffTreeItem;
import raf.graffito.dsw.core.tree.view.*;

import javax.swing.*;
import javax.swing.tree.*;
//
public interface GraffTree {
    GraffTreeView generateTree(Workspace workspace);
    void addChild(GraffTreeItem parent);
    void removeNode(GraffTreeItem node);
    void renameNode(DefaultMutableTreeNode node);
    GraffTreeItem getSelectedNode();

    Object getTreeView();
}
