package raf.graffito.dsw.core.tree;

import raf.graffito.dsw.core.*;
import raf.graffito.dsw.core.tree.view.*;
import raf.graffito.dsw.core.tree.model.*;
import raf.graffito.dsw.core.tree.controller.*;

import javax.swing.*;
import javax.swing.tree.DefaultMutableTreeNode;
import javax.swing.tree.DefaultTreeModel;

public class GraffTreeImplementation implements GraffTree{

    private GraffTreeView treeView;
    private DefaultTreeModel treeModel;

    @Override
    public GraffTreeView generateTree(Workspace workspace) {
        GraffTreeItem root = new GraffTreeItem(workspace); // Kreiramo root cvor stabla
        treeModel = new DefaultTreeModel(root); // Kreiramo model stabla sa root cvorom
        treeView = new GraffTreeView(treeModel); // Kreiramo view stabla sa modelom
        return treeView;
    }

    @Override
    public GraffNode createChild(GraffNode parent) {
        return null;
    }

    @Override
    public void addChild(GraffTreeItem parent, GraffTreeItem child) {
        if (!(parent.getGraffNode() instanceof GraffNodeComposite)) {
            ApplicationFramework.getInstance().getMessageGenerator().error("Ne mozete dodati slide na slide!");
        }
    }

    @Override
    public void removeNode(DefaultMutableTreeNode node) {

    }

    @Override
    public void renameNode(DefaultMutableTreeNode node, String newName) {

    }
}
