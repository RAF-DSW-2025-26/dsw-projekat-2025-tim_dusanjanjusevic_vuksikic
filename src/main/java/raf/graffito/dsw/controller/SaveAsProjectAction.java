package raf.graffito.dsw.controller;

import raf.graffito.dsw.core.ApplicationFramework;
import raf.graffito.dsw.core.GraffNode;
import raf.graffito.dsw.core.Project;
import raf.graffito.dsw.core.Serializer;
import raf.graffito.dsw.core.tree.model.GraffTreeItem;
import raf.graffito.dsw.gui.swing.MainFrame;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.io.File;

public class SaveAsProjectAction extends AbstractGraffAction {

    public SaveAsProjectAction() {
        putValue(NAME, "Save As...");
        putValue(SHORT_DESCRIPTION, "Save selected project as JSON");
        // putValue(SMALL_ICON, loadIcon("/images/saveas.png"));
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Project project = getSelectedProject();
        if (project == null) {
            ApplicationFramework.getInstance().getMessageGenerator()
                    .warning("Selektuj projekat (ili neki njegov čvor) pa probaj ponovo.");
            return;
        }

        JFileChooser chooser = new JFileChooser();
        chooser.setDialogTitle("Save Project As (JSON)");

        int result = chooser.showSaveDialog(MainFrame.getInstance());
        if (result != JFileChooser.APPROVE_OPTION) return;

        File file = chooser.getSelectedFile();
        if (!file.getName().toLowerCase().endsWith(".json")) {
            file = new File(file.getAbsolutePath() + ".json");
        }

        try {
            ApplicationFramework.getInstance().getSerializer().saveProject(project, file);
            project.setFilePath(file.getAbsolutePath());
            project.setChanged(false);

            ApplicationFramework.getInstance().getMessageGenerator()
                    .info("Projekat sačuvan: " + file.getAbsolutePath());
        } catch (Exception ex) {
            ApplicationFramework.getInstance().getMessageGenerator()
                    .error("Greška pri snimanju: " + ex.getMessage());
        }
    }

    private Project getSelectedProject() {
        GraffTreeItem selectedItem = MainFrame.getInstance().getGraffTree().getSelectedNode();
        if (selectedItem == null) return null;

        GraffNode node = selectedItem.getGraffNode();
        while (node != null && !(node instanceof Project)) {
            node = node.getParent();
        }
        return (node instanceof Project) ? (Project) node : null;
    }
}
