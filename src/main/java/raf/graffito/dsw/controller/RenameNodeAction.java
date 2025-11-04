package raf.graffito.dsw.controller;

import raf.graffito.dsw.core.ApplicationFramework;
import raf.graffito.dsw.core.tree.GraffTree;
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
        GraffTree graffTree = MainFrame.getInstance().getGraffTree();
        GraffTreeItem selected = graffTree.getSelectedNode();

        if (selected == null) {
            ApplicationFramework.getInstance().getMessageGenerator().error("Morate selektovati cvor da biste promenili ime!");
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
