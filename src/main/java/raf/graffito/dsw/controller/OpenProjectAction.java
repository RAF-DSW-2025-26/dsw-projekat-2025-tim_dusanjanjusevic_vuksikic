package raf.graffito.dsw.controller;

import raf.graffito.dsw.core.*;
import raf.graffito.dsw.core.tree.GraffTreeImplementation;
import raf.graffito.dsw.core.tree.model.GraffTreeItem;
import raf.graffito.dsw.gui.swing.MainFrame;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.io.File;

public class OpenProjectAction extends AbstractGraffAction {

    public OpenProjectAction() {
        putValue(NAME, "Open...");
        putValue(SHORT_DESCRIPTION, "Open project from JSON");
        // putValue(SMALL_ICON, loadIcon("/images/open.png"));
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        JFileChooser chooser = new JFileChooser();
        chooser.setDialogTitle("Open Project (JSON)");

        int result = chooser.showOpenDialog(MainFrame.getInstance());
        if (result != JFileChooser.APPROVE_OPTION) return;

        File file = chooser.getSelectedFile();

        try {
            Project loaded = ApplicationFramework.getInstance().getSerializer().loadProject(file);


            if (loaded == null) {
                ApplicationFramework.getInstance().getMessageGenerator()
                        .warning("Open je spreman, ali Serializer još nije implementiran.");
                return;
            }

            // postavi meta
            loaded.setFilePath(file.getAbsolutePath());
            loaded.setChanged(false);

            // ubaci u Workspace model
            Workspace ws = ApplicationFramework.getInstance()
                    .getGraffRepositoryImplementation().getWorkspace();
            ws.addNode(loaded);
            loaded.setParent(ws);

            // ubaci i u JTree (model)
            GraffTreeImplementation tree = (GraffTreeImplementation) MainFrame.getInstance().getGraffTree();
            GraffTreeItem root = (GraffTreeItem) tree.getTreeModel().getRoot();
            GraffTreeItem loadedItem = buildTreeItem(loaded);
            root.add(loadedItem);
            tree.getTreeModel().reload(root);


            SwingUtilities.updateComponentTreeUI(tree.getTreeView());

            ApplicationFramework.getInstance().getMessageGenerator()
                    .info("Projekat otvoren: " + file.getAbsolutePath());

        } catch (Exception ex) {
            ApplicationFramework.getInstance().getMessageGenerator()
                    .error("Greška pri učitavanju: " + ex.getMessage());
        }
    }

    private GraffTreeItem buildTreeItem(GraffNode node) {
        GraffTreeItem item = new GraffTreeItem(node);

        if (node instanceof GraffNodeComposite comp && comp.getChildren() != null) {
            for (GraffNode child : comp.getChildren()) {
                item.add(buildTreeItem(child));
            }
        }

        return item;
    }

}
