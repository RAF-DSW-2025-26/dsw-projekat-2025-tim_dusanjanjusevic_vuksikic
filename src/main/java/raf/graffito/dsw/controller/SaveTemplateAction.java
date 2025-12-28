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
import java.text.SimpleDateFormat;
import java.util.Date;

public class SaveTemplateAction extends AbstractGraffAction {

    private static final String TEMPLATES_DIR = "templates";

    public SaveTemplateAction() {
        putValue(NAME, "Save as Template");
        putValue(SHORT_DESCRIPTION, "Save selected project as a template (JSON) in templates/");
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Project project = getSelectedProject();
        if (project == null) {
            ApplicationFramework.getInstance().getMessageGenerator()
                    .warning("Selektuj projekat (ili neki njegov čvor) pa probaj ponovo.");
            return;
        }

        File dir = new File(TEMPLATES_DIR);
        if (!dir.exists() && !dir.mkdirs()) {
            ApplicationFramework.getInstance().getMessageGenerator()
                    .error("Ne mogu da napravim folder: " + dir.getAbsolutePath());
            return;
        }

        String defaultName = safeFileName(project.getName()) + "_" +
                new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());

        String input = JOptionPane.showInputDialog(MainFrame.getInstance(),
                "Naziv šablona (bez ekstenzije):", defaultName);

        if (input == null) return; // cancel
        input = input.trim();
        if (input.isEmpty()) input = defaultName;

        File out = new File(dir, safeFileName(input) + ".json");

        try {
            ApplicationFramework.getInstance().getSerializer().saveProject(project, out);
            ApplicationFramework.getInstance().getMessageGenerator()
                    .info("Šablon sačuvan: " + out.getAbsolutePath());
        } catch (Exception ex) {
            ApplicationFramework.getInstance().getMessageGenerator()
                    .error("Greška pri snimanju šablona: " + ex.getMessage());
        }
    }

    private Project getSelectedProject() {
        GraffTreeItem selectedItem = MainFrame.getInstance().getGraffTree().getSelectedNode();
        if (selectedItem == null) return null;

        GraffNode node = selectedItem.getGraffNode();
        while (node != null && !(node instanceof Project)) node = node.getParent();
        return (node instanceof Project) ? (Project) node : null;
    }

    private String safeFileName(String s) {
        if (s == null) return "template";
        return s.replaceAll("[\\\\/:*?\"<>|]", "_");
    }
}
