package raf.graffito.dsw.controller;

import raf.graffito.dsw.core.tree.model.GraffTreeItem;
import raf.graffito.dsw.gui.swing.MainFrame;

import javax.swing.*;
import javax.swing.tree.TreePath;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;

public class RenameNodeAction extends AbstractGraffAction{

    public RenameNodeAction() {
        putValue(ACCELERATOR_KEY, KeyStroke.getKeyStroke(
                KeyEvent.VK_R, ActionEvent.CTRL_MASK));
        putValue(SMALL_ICON, loadIcon("/images/rename.png"));
        putValue(NAME, "Rename node");
        putValue(SHORT_DESCRIPTION, "Rename node");
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        var graffTree = MainFrame.getInstance().getGraffTree();
        var selected = (GraffTreeItem) graffTree.getSelectedNode();

        if (selected == null) {
            JOptionPane.showMessageDialog(null, "Nijedan čvor nije selektovan!");
            return;
        }

        TreePath path = new TreePath(selected.getPath());
        JTree tree = MainFrame.getInstance().getGraffTreeView();

        tree.setSelectionPath(path);
        tree.scrollPathToVisible(path);
        tree.requestFocusInWindow();
        tree.startEditingAtPath(path);
    }
}
