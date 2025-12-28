package raf.graffito.dsw.controller;

import raf.graffito.dsw.gui.swing.MainFrame;
import raf.graffito.dsw.gui.swing.controller.slide.*;
import raf.graffito.dsw.gui.swing.view.*;

import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.awt.event.ActionEvent;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class LoadImagesAction extends AbstractGraffAction{
    public LoadImagesAction() {
        putValue(NAME, "Load image");
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        JFileChooser chooser = new JFileChooser();
        chooser.setMultiSelectionEnabled(true);
        chooser.setFileSelectionMode(JFileChooser.FILES_ONLY);

        FileNameExtensionFilter filter = new FileNameExtensionFilter("Image files (*.png, *.jpg, *.jpeg)", "png", "jpg", "jpeg");
        chooser.setFileFilter(filter);
        chooser.setAcceptAllFileFilterUsed(false);

        int res = chooser.showOpenDialog(MainFrame.getInstance()); // ili null
        if (res != JFileChooser.APPROVE_OPTION) return;

        File[] files = chooser.getSelectedFiles();
        if (files == null || files.length == 0) return;

        List<String> paths = new ArrayList<>();
        for (File f : files) {
            if (f != null) paths.add(f.getAbsolutePath());
        }

        SlideInteractionController controller = MainFrame.getInstance().getSlideModeManager().getActiveController();
        if (controller == null) return;

        SlideView sv = controller.getSlideView();
        if (sv == null) return;

        PresentationView pv = sv.getPresentationView();
        if (pv == null) return;

        ImageLibraryPanel library = pv.getImageLibrary();
        if (library == null) return;

        library.loadImages(paths);
    }
}
