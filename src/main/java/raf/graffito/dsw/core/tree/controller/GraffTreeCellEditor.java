package raf.graffito.dsw.core.tree.controller;

import raf.graffito.dsw.core.ApplicationFramework;
import raf.graffito.dsw.core.tree.model.GraffTreeItem;

import javax.swing.*;
import javax.swing.event.CellEditorListener;
import javax.swing.event.ChangeEvent;
import javax.swing.tree.DefaultMutableTreeNode;
import javax.swing.tree.DefaultTreeCellEditor;
import javax.swing.tree.DefaultTreeCellRenderer;
import javax.swing.tree.DefaultTreeModel;
import java.awt.*;
import java.awt.event.*;
import java.util.EventObject;

public class GraffTreeCellEditor extends DefaultTreeCellEditor implements ActionListener {

    private Object clickedOn = null;
    private JTextField edit = null;

    public GraffTreeCellEditor(JTree tree, DefaultTreeCellRenderer renderer) {
        super(tree, renderer);
        addCellEditorListener(new CellEditorListener() {
            @Override
            public void editingStopped(ChangeEvent e) {
                if (clickedOn instanceof GraffTreeItem item) {
                    String newName = edit.getText();
                    item.setName(newName);
                }
            }

            @Override
            public void editingCanceled(ChangeEvent e) {
                // nije potrebno ništa
            }
        });
    }

    @Override
    public Component getTreeCellEditorComponent(JTree tree, Object value,
                                                boolean isSelected, boolean expanded,
                                                boolean leaf, int row) {
        clickedOn = value;
        String text = "";
        if(value != null){
            text = value.toString();
        }
        edit = new JTextField(text);
        edit.addActionListener(this);
        return edit;
    }

    @Override
    public boolean isCellEditable(EventObject event) {
        if (event == null) return true;

        if (event instanceof ActionEvent) return true;

        if (event instanceof MouseEvent mouseEvent) {
            // dozvoli edit tek na dupli/tripli klik
            if (mouseEvent.getClickCount() == 3) return true;
        }
        return false;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(!(clickedOn instanceof GraffTreeItem item)){
            return;
        }

        String newName = e.getActionCommand().trim();
        if(newName.isEmpty()){
            ApplicationFramework.getInstance().getMessageGenerator().error("Ime ne moze biti prazno");
            return;
        }

        GraffTreeItem parent = (GraffTreeItem) item.getParent();
        if(parent != null && parent.getGraffNode() instanceof raf.graffito.dsw.core.GraffNodeComposite composite){
            for(raf.graffito.dsw.core.GraffNode sibling : composite.getChildren()){
                if(sibling != item.getGraffNode() && sibling.getName().equalsIgnoreCase(newName)){
                    ApplicationFramework.getInstance().getMessageGenerator().
                            error("Vec postoji cvor sa imenom " + newName + " u ovoj grani");
                    return;
                }
            }
        }

        item.setName(newName);
    }

}
