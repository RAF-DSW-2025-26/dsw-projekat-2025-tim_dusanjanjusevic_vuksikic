package raf.graffito.dsw.controller;

import raf.graffito.dsw.core.ApplicationFramework;
import raf.graffito.dsw.core.tree.GraffTree;
import raf.graffito.dsw.core.tree.model.GraffTreeItem;
import raf.graffito.dsw.gui.swing.MainFrame;

import javax.swing.*;
import javax.swing.tree.DefaultTreeModel;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;
//
public class DeleteNodeAction extends AbstractGraffAction {

    public DeleteNodeAction() {
        putValue(ACCELERATOR_KEY, KeyStroke.getKeyStroke(
                KeyEvent.VK_D, ActionEvent.CTRL_MASK));
        putValue(SMALL_ICON, loadIcon("/images/delete.png"));
        putValue(NAME, "Delete node");
        putValue(SHORT_DESCRIPTION, "Delete node");
    }

    @Override
    public void actionPerformed(ActionEvent arg0) {
        JTree tree = MainFrame.getInstance().getGraffTreeView();
        GraffTreeItem selected = (GraffTreeItem) tree.getLastSelectedPathComponent();

        if (selected == null) {
            ApplicationFramework.getInstance().getMessageGenerator()
                    .error("Morate selektovati cvor da biste ga obrisali!");
            return;
        }

        if (selected.getParent() == null) {
            ApplicationFramework.getInstance().getMessageGenerator()
                    .error("Ne mozete obrisati korenski cvor!");
            return;
        }

        // 🔴 FIX: ako brišemo projekat koji je trenutno otvoren – zatvori ProjectView
        if (selected.getGraffNode() instanceof raf.graffito.dsw.core.Project project) {
            MainFrame.getInstance().closeProjectViewIfOpen(project);
        }

        // normalno brisanje iz tree/modela
        MainFrame.getInstance().getGraffTree().removeNode(selected);
    }

}