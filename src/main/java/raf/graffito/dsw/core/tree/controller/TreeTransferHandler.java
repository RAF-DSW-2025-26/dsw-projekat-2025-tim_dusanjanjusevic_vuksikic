package raf.graffito.dsw.core.tree.controller;

import raf.graffito.dsw.core.ApplicationFramework;
import raf.graffito.dsw.core.Slide;
import raf.graffito.dsw.core.tree.model.GraffTreeItem;
import raf.graffito.dsw.gui.swing.MainFrame;

import javax.swing.*;
import javax.swing.tree.*;
import java.awt.datatransfer.*;
public class TreeTransferHandler extends TransferHandler {

    private DefaultMutableTreeNode draggedNode;
    private DefaultMutableTreeNode draggedParent;
    private int draggedIndex;

    @Override
    protected Transferable createTransferable(JComponent c) {
        JTree tree = (JTree) c;
        draggedNode = (DefaultMutableTreeNode) tree.getLastSelectedPathComponent();

        if (draggedNode == null || draggedNode.getParent() == null)
            return null;

        draggedParent = (DefaultMutableTreeNode) draggedNode.getParent();
        draggedIndex = draggedParent.getIndex(draggedNode);

        return new StringSelection(draggedNode.toString()); // ne koristimo stvarni objekat
    }

    @Override
    public int getSourceActions(JComponent c) {
        return MOVE;
    }

    @Override
    public boolean canImport(TransferSupport support) {
        return support.getComponent() instanceof JTree && support.isDrop();
    }

    public boolean importData(TransferSupport support) {
        if (!canImport(support)) return false;

        JTree.DropLocation dl = (JTree.DropLocation) support.getDropLocation();
        TreePath destPath = dl.getPath();
        if (destPath == null || draggedNode == null) return false;

        JTree tree = MainFrame.getInstance().getGraffTreeView();

        GraffTreeItem dragged = (GraffTreeItem) draggedNode;
        GraffTreeItem target = (GraffTreeItem) destPath.getLastPathComponent();
        DefaultTreeModel model = (DefaultTreeModel) tree.getModel();
        GraffTreeItem oldParent = (GraffTreeItem) dragged.getParent();

        if(!(((GraffTreeItem) draggedNode).getGraffNode() instanceof Slide)){
            ApplicationFramework.getInstance().getMessageGenerator().error("Mogu se premestati samo slajdovi!");
            return false;
        }

        // 1. Sprečava dodavanje slide-a na slide
        if (oldParent != target.getParent()) {
            ApplicationFramework.getInstance().getMessageGenerator().error("Redosled slajdova mozete menjati samo unutar iste prezentacile/projekta!");
            return false;
        }

        model.removeNodeFromParent(dragged);
        int newIndex = oldParent.getIndex(target);
        model.insertNodeInto(dragged, oldParent, newIndex);

        tree.scrollPathToVisible(new TreePath(draggedNode.getPath()));
        tree.setSelectionPath(new TreePath(draggedNode.getPath()));

        return true;
    }
}
