package raf.graffito.dsw.gui.swing.view;

import raf.graffito.dsw.core.Message;
import raf.graffito.dsw.core.Presentation;
import raf.graffito.dsw.core.Slide;
import raf.graffito.dsw.core.Subscriber;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class PresentationView extends JPanel implements Subscriber {
    private Presentation presentation;
    private ProjectView parentView;

    private SlideView slideView;
    private ImageLibraryPanel imageLibrary;

    public PresentationView(Presentation presentation, ProjectView parentView) {
        this.presentation = presentation;
        this.parentView = parentView;
        this.presentation.subscribe(this);
        setLayout(new BorderLayout());

        slideView = new SlideView(presentation.getActiveSlide());
        add(slideView, BorderLayout.CENTER);

        imageLibrary = new ImageLibraryPanel(List.of("src/main/resources/images/dusan.png", "src/main/resources/images/vuk.png", "src/main/resources/images/delete.png"));
        add(imageLibrary, BorderLayout.EAST);
    }

    @Override
    public void onMessage(Message message) {
        if (message.getContent().equals("presentation_renamed")) {
            int index = parentView.getTabbedPane().indexOfComponent(this);
            if (index >= 0) {
                parentView.getTabbedPane().setTitleAt(index, presentation.getName());
            }
        }
        if(message.getContent().equals("active_slide_changed")){
            Slide newSlide = presentation.getActiveSlide();
            slideView.setSlide(newSlide);
        }
    }
}
