package raf.graffito.dsw.gui.swing.view;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.List;

import raf.graffito.dsw.core.commands.AddElementCommand;
import raf.graffito.dsw.gui.swing.MainFrame;
import raf.graffito.dsw.gui.swing.controller.slide.SlideModeManager;
import raf.graffito.dsw.core.Slide;
import raf.graffito.dsw.core.slideElements.ImageElement;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;


public class ImageLibraryPanel extends JPanel {

    private final DefaultListModel<ImageItem> model = new DefaultListModel<>();
    private final JList<ImageItem> list = new JList<>(model);

    public ImageLibraryPanel(List<String> imagePaths) {
        setLayout(new BorderLayout());
        setPreferredSize(new Dimension(150, 0));

        add(new JLabel("Image Library", SwingConstants.CENTER), BorderLayout.NORTH);

        list.setCellRenderer(new ImageItemRenderer());
        list.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        add(new JScrollPane(list), BorderLayout.CENTER);

        list.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                // dupli klik je najbezbedniji (da ne ubacuje na svaki click dok samo biraš)
                if (e.getClickCount() == 2 && SwingUtilities.isLeftMouseButton(e)) {
                    addSelectedImageToActiveSlide();
                }
            }
        });

    }

    public void loadImages(List<String> imagePaths) {
        if (imagePaths == null) return;
        for (String p : imagePaths) {
            model.addElement(new ImageItem(p));
        }
        list.revalidate();
        list.repaint();
    }

    public String getSelectedImagePath() {
        ImageItem item = list.getSelectedValue();
        return item == null ? null : item.path;
    }

    private void addSelectedImageToActiveSlide() {
        String path = getSelectedImagePath();
        if (path == null) return;

        SlideView sv = MainFrame.getInstance().getSlideModeManager().getActiveSlideView();
        if (sv == null) return;

        Slide slide = sv.getSlide();
        if (slide == null) return;

        // očisti selekciju (opciono, ali je lep UX)
        slide.clearSelection();

        ImageElement img = new ImageElement();
        img.setImagePath(path);

        // default dimenzije (možeš promeniti)
        img.setWidth(140);
        img.setHeight(100);
        img.setRotation(0);

        // centar trenutnog pogleda (screen -> world, da radi i kad si zoomovao)
        Point screenCenter = new Point(sv.getWidth() / 2, sv.getHeight() / 2);
        Point worldCenter = sv.toWorldPoint(screenCenter);

        img.setX(worldCenter.x - img.getWidth() / 2);
        img.setY(worldCenter.y - img.getHeight() / 2);

        img.setSelected(true);

        MainFrame.getInstance().getSlideModeManager().getActiveController().getCommandManager().executeCommand(new AddElementCommand(slide, img));
    }


    private static class ImageItem {
        final String path;
        final ImageIcon thumb;

        ImageItem(String path) {
            this.path = path;
            this.thumb = new ImageIcon(makeThumb(path, 110, 80));
        }

        private static Image makeThumb(String path, int w, int h) {
            try {
                BufferedImage img = ImageIO.read(new File(path));
                if (img == null) {
                    return new BufferedImage(w, h, BufferedImage.TYPE_INT_ARGB);
                }
                return img.getScaledInstance(w, h, Image.SCALE_SMOOTH);
            } catch (IOException e) {
                return new BufferedImage(w, h, BufferedImage.TYPE_INT_ARGB);
            }
        }
    }


    private static class ImageItemRenderer extends JPanel implements ListCellRenderer<ImageItem> {

        private final JLabel icon = new JLabel();

        ImageItemRenderer() {
            setLayout(new BorderLayout());
            setBorder(BorderFactory.createEmptyBorder(6, 6, 6, 6));
            icon.setHorizontalAlignment(SwingConstants.CENTER);
            add(icon, BorderLayout.CENTER);
        }

        @Override
        public Component getListCellRendererComponent(
                JList<? extends ImageItem> list,
                ImageItem value,
                int index,
                boolean isSelected,
                boolean cellHasFocus) {

            icon.setIcon(value.thumb);

            if (isSelected) {
                setBackground(list.getSelectionBackground());
            } else {
                setBackground(list.getBackground());
            }
            return this;
        }
    }
}
