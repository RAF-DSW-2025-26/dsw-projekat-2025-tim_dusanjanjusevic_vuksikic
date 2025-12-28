package raf.graffito.dsw.core.tree.view;

import raf.graffito.dsw.core.tree.controller.GraffTreeCellEditor;
import raf.graffito.dsw.core.tree.controller.GraffTreeSelectionListener;

import javax.swing.*;
import javax.swing.tree.DefaultTreeModel;

public class GraffTreeView extends JTree {
    public GraffTreeView(DefaultTreeModel defaultTreeModel) {
        setModel(defaultTreeModel);
        GraffTreeCellRenderer ruTreeCellRenderer = new GraffTreeCellRenderer();
        addTreeSelectionListener(new GraffTreeSelectionListener());
        setCellEditor(new GraffTreeCellEditor(this, ruTreeCellRenderer));
        setCellRenderer(ruTreeCellRenderer);
        setEditable(true);
    }
}
