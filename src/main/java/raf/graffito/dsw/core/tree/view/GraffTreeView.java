package raf.graffito.dsw.core.tree.view;

import raf.graffito.dsw.core.tree.controller.GraffTreeCellEditor;
import raf.graffito.dsw.core.tree.controller.GraffTreeSelectionListener;

import javax.swing.*;
import javax.swing.tree.DefaultTreeModel;

public class GraffTreeView extends JTree {
    public GraffTreeView(DefaultTreeModel defaultTreeModel) {
        setModel(defaultTreeModel);  // Setujemo model
        GraffTreeCellRenderer ruTreeCellRenderer = new GraffTreeCellRenderer(); // Kreiramo renderer
        addTreeSelectionListener(new GraffTreeSelectionListener());
        setCellEditor(new GraffTreeCellEditor(this, ruTreeCellRenderer));
        setCellRenderer(ruTreeCellRenderer); // Postavljamo renderer
        setEditable(true);
    }
}
