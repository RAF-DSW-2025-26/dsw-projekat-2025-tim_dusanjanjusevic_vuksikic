package raf.graffito.dsw.core.tree;


import raf.graffito.dsw.core.*;
import raf.graffito.dsw.core.tree.view.*;
import raf.graffito.dsw.core.tree.model.*;
import raf.graffito.dsw.core.tree.controller.*;
import raf.graffito.dsw.gui.swing.DialogFrame;

import javax.swing.*;
import javax.swing.tree.DefaultMutableTreeNode;
import javax.swing.tree.DefaultTreeModel;
import java.awt.event.MouseAdapter;
import java.util.Random;

public class GraffTreeImplementation implements GraffTree{

    private GraffTreeView treeView;
    private DefaultTreeModel treeModel;

    @Override
    public GraffTreeView generateTree(Workspace workspace) {
        GraffTreeItem root = new GraffTreeItem(workspace); // Kreiramo root cvor stabla
        treeModel = new DefaultTreeModel(root); // Kreiramo model stabla sa root cvorom
        treeView = new GraffTreeView(treeModel); // Kreiramo view stabla sa modelom
        treeView.setDragEnabled(true);
        treeView.setDropMode(DropMode.ON_OR_INSERT);
        treeView.setTransferHandler(new TreeTransferHandler());
        treeView.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent e) {
                if (e.getClickCount() == 2) { // dupli klik
                    var path = treeView.getSelectionPath();
                    if (path == null) return;

                    Object selected = ((javax.swing.tree.DefaultMutableTreeNode) path.getLastPathComponent()).getUserObject();

                    if (selected instanceof Project) {
                        handleProjectDoubleClick((Project) selected);
                    }
                }
            }
        });
        return treeView;
    }



    @Override
    public GraffNode createChild(GraffNode parent) {
        Random random = new Random();
        if(parent instanceof Workspace){
            return new Project("Projekat " + random.nextInt() % 1001, "Projekat " + random.nextInt() % 1001, "Autor: " + random.nextInt() % 1001);
        }
        if (parent instanceof Project) {
            DialogFrame dialog = new DialogFrame(null);
            dialog.setVisible(true);

            String selected = dialog.getSelectedType();

            if (selected == null) return null;

            if (selected.equals("presentation")) {
                return new Presentation("Prezentacija " + random.nextInt() % 1001);
            } else if (selected.equals("slide")) {
                return new Slide("Slajd " + random.nextInt() % 1001);
            } else {
                return null;
            }
        }

        if(parent instanceof Presentation){
            return new Slide("Novi slajd" + random.nextInt() % 1001);
        }

        return null;
    }

    @Override
    public void addChild(GraffTreeItem parent) {
        if(parent == null){
            ApplicationFramework.getInstance().getMessageGenerator().error("Morate selektovati cvor da biste dodali novi!");
        }
        if (!(parent.getGraffNode() instanceof GraffNodeComposite)) {
            ApplicationFramework.getInstance().getMessageGenerator().info("Ne mozete dodati slide na slide!");
        }
        GraffNode child = createChild(parent.getGraffNode());
        parent.add(new GraffTreeItem(child));
        ((GraffNodeComposite) parent.getGraffNode()).addNode(child);
        treeView.expandPath(treeView.getSelectionPath());
        SwingUtilities.updateComponentTreeUI(treeView);
    }

    @Override
    public void removeNode(GraffNode node) {

    }

    @Override
    public void renameNode(DefaultMutableTreeNode node, String newName) {

    }

    @Override
    public GraffTreeItem getSelectedNode() {
        return (GraffTreeItem) treeView.getLastSelectedPathComponent();
    }

    @Override
    public GraffTreeView getTreeView() {
        return treeView;
    }

    public DefaultTreeModel getTreeModel() {
        return treeModel;
    }

    private void handleProjectDoubleClick(Project project) {
        java.awt.Color chosenColor = javax.swing.JColorChooser.showDialog(null, "Izaberi boju projekta", java.awt.Color.WHITE);
        if (chosenColor == null) return;

        if (!raf.graffito.dsw.core.ColorRegistry.isAvailable(chosenColor)) {
            ApplicationFramework.getInstance()
                    .getMessageGenerator()
                    .error("Boja već zauzeta!");

            return;
        }

        raf.graffito.dsw.core.ColorRegistry.reserve(chosenColor);

        raf.graffito.dsw.gui.swing.MainFrame.getInstance().openProjectView(project, chosenColor);
        System.out.println("Double click detected on project: " + project.getName());

    }
}

