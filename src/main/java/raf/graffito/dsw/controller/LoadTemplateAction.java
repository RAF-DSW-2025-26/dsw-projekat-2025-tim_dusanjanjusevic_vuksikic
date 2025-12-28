package raf.graffito.dsw.controller;

import raf.graffito.dsw.core.*;
import raf.graffito.dsw.core.tree.GraffTreeImplementation;
import raf.graffito.dsw.core.tree.model.GraffTreeItem;
import raf.graffito.dsw.gui.swing.MainFrame;

import javax.swing.*;
import javax.swing.tree.TreeNode;
import java.awt.event.ActionEvent;
import java.io.File;

public class LoadTemplateAction extends AbstractGraffAction {

    private static final String TEMPLATES_DIR = "templates";

    public LoadTemplateAction() {
        putValue(NAME, "Load Template");
        putValue(SHORT_DESCRIPTION, "Load a template (JSON) from templates/ into selected project");
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        // target project
        GraffTreeItem selectedItem = MainFrame.getInstance().getGraffTree().getSelectedNode();
        Project target = getSelectedProject();
        if (target == null || selectedItem == null) {
            ApplicationFramework.getInstance().getMessageGenerator()
                    .warning("Selektuj projekat (ili neki njegov čvor) u koji učitavaš šablon.");
            return;
        }

        File dir = new File(TEMPLATES_DIR);
        if (!dir.exists()) dir.mkdirs();

        JFileChooser chooser = new JFileChooser(dir);
        chooser.setDialogTitle("Load Template (JSON)");
        int res = chooser.showOpenDialog(MainFrame.getInstance());
        if (res != JFileChooser.APPROVE_OPTION) return;

        File file = chooser.getSelectedFile();

        try {
            Project template = ApplicationFramework.getInstance().getSerializer().loadProject(file);

            // stvarni rad: prebacivanje sadržaja
            applyTemplateToProject(template, target);

            // refresh tree prikaza: rebuild subtree od targeta
            rebuildTreeSubtreeForTarget(selectedItem, target);

            ApplicationFramework.getInstance().getMessageGenerator()
                    .info("Šablon učitan u projekat: " + target.getName());
        } catch (Exception ex) {
            ApplicationFramework.getInstance().getMessageGenerator()
                    .error("Greška pri učitavanju šablona: " + ex.getMessage());
        }
    }

    private Project getSelectedProject() {
        GraffTreeItem selectedItem = MainFrame.getInstance().getGraffTree().getSelectedNode();
        if (selectedItem == null) return null;

        GraffNode node = selectedItem.getGraffNode();
        while (node != null && !(node instanceof Project)) node = node.getParent();
        return (node instanceof Project) ? (Project) node : null;
    }

    private void applyTemplateToProject(Project template, Project target) {
        if (template == null || target == null) return;

        // 1) obriši postojeće prezentacije
        if (target.getChildren() != null) {
            target.getChildren().clear();
        }

        // 2) dodaj prezentacije iz template-a
        if (template.getChildren() != null) {
            for (GraffNode child : template.getChildren()) {
                if (child == null) continue;

                // očekujemo Presentation kao child, ali ne škodi check
                if (child instanceof Presentation) {
                    target.addNode(child); // addNode kod vas setuje parent itd.
                }
            }
        }

        // 3) mark dirty (jer je promenjeno)
        target.setChanged(true);
    }

    private void rebuildTreeSubtreeForTarget(GraffTreeItem selectedItem, Project target) {
        // selectedItem može biti presentation/slide... pa nađi item koji je baš Project u tree-u
        GraffTreeItem projectItem = selectedItem;
        while (projectItem != null && !(projectItem.getGraffNode() instanceof Project)) {
            TreeNode parent = projectItem.getParent();
            projectItem = (parent instanceof GraffTreeItem) ? (GraffTreeItem) parent : null;
        }
        if (projectItem == null) return;

        // rebuild decu u JTree item-u
        projectItem.removeAllChildren();
        if (target.getChildren() != null) {
            for (GraffNode child : target.getChildren()) {
                projectItem.add(buildTreeItem(child));
            }
        }

        GraffTreeImplementation tree = (GraffTreeImplementation) MainFrame.getInstance().getGraffTree();
        tree.getTreeModel().reload(projectItem);
        SwingUtilities.updateComponentTreeUI(tree.getTreeView());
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
