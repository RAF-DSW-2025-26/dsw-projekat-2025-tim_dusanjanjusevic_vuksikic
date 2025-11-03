package raf.graffito.dsw.gui.swing;

import raf.graffito.dsw.core.Presentation;
import raf.graffito.dsw.core.Project;
import raf.graffito.dsw.core.Slide;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.time.format.DateTimeFormatter;

public class PresentationTabPanel extends JPanel {

    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("dd.MM.yyyy. HH:mm");
    private final DefaultListModel<String> slideModel = new DefaultListModel<>();

    public PresentationTabPanel(Project project, Presentation presentation) {
        setLayout(new BorderLayout(10, 10));
        setBorder(new EmptyBorder(15, 15, 15, 15));

        JPanel infoPanel = new JPanel(new GridLayout(0, 1, 5, 5));
        infoPanel.setOpaque(false);
        infoPanel.add(createLabel("Naziv prezentacije: " + presentation.getName()));
        infoPanel.add(createLabel("Naslov: " + presentation.getTitle()));
        infoPanel.add(createLabel("Autor: " + presentation.getAuthor()));
        infoPanel.add(createLabel("Projektni autor: " + project.getAuthor()));
        infoPanel.add(createLabel("Opis: " + presentation.getDescription()));
        infoPanel.add(createLabel("Datum izrade: " + presentation.getCreatedAt().format(DATE_FORMATTER)));

        add(infoPanel, BorderLayout.NORTH);

        populateSlides(presentation);
        JList<String> slideList = new JList<>(slideModel);
        slideList.setBorder(BorderFactory.createTitledBorder("Slajdovi"));
        add(new JScrollPane(slideList), BorderLayout.CENTER);

        JLabel hintLabel = new JLabel("Dupli klik na tab za promenu boje.", SwingConstants.RIGHT);
        hintLabel.setFont(hintLabel.getFont().deriveFont(Font.ITALIC, 11f));
        add(hintLabel, BorderLayout.SOUTH);
    }

    private JLabel createLabel(String text) {
        JLabel label = new JLabel(text);
        label.setOpaque(false);
        return label;
    }

    private void populateSlides(Presentation presentation) {
        slideModel.clear();
        for (Slide slide : presentation.getSlides()) {
            slideModel.addElement(slide.getName() + " - " + slide.getDescription());
        }
        if (slideModel.isEmpty()) {
            slideModel.addElement("Prezentacija ne sadrži slajdove.");
        }
    }

    //test
}