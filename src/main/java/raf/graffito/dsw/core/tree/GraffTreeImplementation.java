package raf.graffito.dsw.core.tree;


import lombok.Getter;
import lombok.Setter;
import raf.graffito.dsw.core.*;
import raf.graffito.dsw.core.tree.view.*;
import raf.graffito.dsw.core.tree.model.*;
import raf.graffito.dsw.core.tree.controller.*;
import raf.graffito.dsw.gui.swing.MainFrame;
import raf.graffito.dsw.gui.swing.view.ProjectView;

import javax.swing.*;
import javax.swing.tree.DefaultMutableTreeNode;
import javax.swing.tree.DefaultTreeModel;
import java.awt.event.MouseAdapter;
import javax.swing.tree.MutableTreeNode;
import javax.swing.tree.TreePath;
import java.util.Random;
//
@Getter
@Setter
public class GraffTreeImplementation implements GraffTree{

    private GraffTreeView treeView;
    private DefaultTreeModel treeModel;

    @Override
    public GraffTreeView generateTree(Workspace workspace) {
        GraffTreeItem root = new GraffTreeItem(workspace);
        treeModel = new DefaultTreeModel(root);
        treeView = new GraffTreeView(treeModel);
        treeView.setDragEnabled(true);
        treeView.setDropMode(DropMode.ON_OR_INSERT);
        treeView.setTransferHandler(new TreeTransferHandler());
        treeView.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent e) {
                if (e.getClickCount() == 2) {
                    var path = treeView.getSelectionPath();
                    if (path == null) {
                        return;
                    }

                    GraffTreeItem item = (GraffTreeItem) path.getLastPathComponent();
                    Object selected = item.getGraffNode();

                    if (selected instanceof Project) {
                        handleProjectDoubleClick((Project) selected);
                    }
                }
            }
        });
        treeView.getCellEditor().addCellEditorListener(new javax.swing.event.CellEditorListener() {
            @Override
            public void editingStopped(javax.swing.event.ChangeEvent e) {
                Object selected = treeView.getLastSelectedPathComponent();
                if (selected instanceof GraffTreeItem item) {
                    GraffNode node = item.getGraffNode();
                    String newName = treeView.getCellEditor().getCellEditorValue().toString();
                    node.setName(newName);
                }
            }

            @Override
            public void editingCanceled(javax.swing.event.ChangeEvent e) {
            }
        });

        if (treeView.getCellEditor().getTreeCellEditorComponent(treeView, null, false, false, false, 0) instanceof JTextField editorField) {
            editorField.addKeyListener(new java.awt.event.KeyAdapter() {
                @Override
                public void keyPressed(java.awt.event.KeyEvent e) {
                    if (e.getKeyCode() == java.awt.event.KeyEvent.VK_ENTER) {
                        if (treeView.isEditing()) {
                            treeView.getCellEditor().stopCellEditing();
                        }
                    }
                }
            });
        }

        return treeView;
    }


    @Override
    public void addChild(GraffTreeItem parent) {
        if (!(parent.getGraffNode() instanceof GraffNodeComposite)) {
            ApplicationFramework.getInstance().getMessageGenerator().info("Ne mozete dodati slide na slide!");
            return;
        }

        GraffNodeFactory factory = null;

        if (parent.getGraffNode() instanceof Presentation) {
            factory = ApplicationFramework.getInstance().getGraffRepositoryImplementation().getPresentationFactory();
        } else if (parent.getGraffNode() instanceof Project) {
            factory = ApplicationFramework.getInstance().getGraffRepositoryImplementation().getProjectFactory();
        } else if (parent.getGraffNode() instanceof Workspace) {
            factory = ApplicationFramework.getInstance().getGraffRepositoryImplementation().getWorkspace();
        }

        GraffNode child = factory.createChild((GraffNodeComposite) parent.getGraffNode());
        parent.add(new GraffTreeItem(child));
        //((GraffNodeComposite) parent.getGraffNode()).addNode(child);dd
        treeView.expandPath(treeView.getSelectionPath());
        SwingUtilities.updateComponentTreeUI(treeView);
    }

    @Override
    public void removeNode(GraffTreeItem node) {
        if (node == null) return;

        GraffNode child = node.getGraffNode();

        javax.swing.tree.TreeNode treeParent = node.getParent();
        if (treeParent instanceof GraffTreeItem parentItem) {
            GraffNode parentDomain = parentItem.getGraffNode();
            if (parentDomain instanceof GraffNodeComposite composite) {
                composite.removeNode(child);
            }
            treeModel.removeNodeFromParent(node);
            if (parentDomain instanceof Project project && child instanceof Presentation) {
                project.notify(new Message("removed_presentation", MessageType.INFO));
            }

            SwingUtilities.updateComponentTreeUI(treeView);
        }
    }


    @Override
    public void renameNode(DefaultMutableTreeNode node) {
        TreePath path = new TreePath(node.getPath());

        treeView.setSelectionPath(path);
        treeView.scrollPathToVisible(path);
        treeView.requestFocusInWindow();
        treeView.startEditingAtPath(path);

    }

    @Override
    public GraffTreeItem getSelectedNode() {
        return (GraffTreeItem) treeView.getLastSelectedPathComponent();
    }

    @Override
    public GraffTreeView getTreeView() {
        return treeView;
    }

    private void handleProjectDoubleClick(Project project) {

        java.awt.Color chosenColor;

        if (project.getColorRGB() != null) {
            chosenColor = new java.awt.Color(project.getColorRGB(), true);
        } else {
            chosenColor = javax.swing.JColorChooser.showDialog(
                    null, "Izaberi boju projekta", java.awt.Color.WHITE
            );
            if (chosenColor == null) return;

            if (!raf.graffito.dsw.core.ColorRegistry.isAvailable(chosenColor)) {
                ApplicationFramework.getInstance()
                        .getMessageGenerator()
                        .error("Boja već zauzeta!");
                return;
            }

            project.setColorRGB(chosenColor.getRGB());
        }

        if (raf.graffito.dsw.core.ColorRegistry.isAvailable(chosenColor)) {
            raf.graffito.dsw.core.ColorRegistry.reserve(chosenColor);
        }

        raf.graffito.dsw.gui.swing.MainFrame.getInstance().openProjectView(project, chosenColor);
    }

}

