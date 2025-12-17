package raf.graffito.dsw.gui.swing.view;

import raf.graffito.dsw.core.Message;
import raf.graffito.dsw.core.Presentation;
import raf.graffito.dsw.core.Slide;
import raf.graffito.dsw.core.Subscriber;
import raf.graffito.dsw.gui.swing.controller.slide.SlideModeManager;

import javax.swing.*;
import java.awt.*;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class PresentationView extends JPanel implements Subscriber {
    private Presentation presentation;
    private ProjectView parentView;

    // ✅ cache po slajdu
    private final Map<Slide, SlideView> slideViewCache = new HashMap<>();
    private SlideView currentSlideView;

    private ImageLibraryPanel imageLibrary;

    public PresentationView(Presentation presentation, ProjectView parentView) {
        this.presentation = presentation;
        this.parentView = parentView;
        this.presentation.subscribe(this);
        setLayout(new BorderLayout());

        // ✅ init current slide view iz cache-a
        currentSlideView = getOrCreateSlideView(presentation.getActiveSlide());
        add(currentSlideView, BorderLayout.CENTER);

        // desno ostaje isto
        imageLibrary = new ImageLibraryPanel(List.of(
                "src/main/resources/images/dusan.png",
                "src/main/resources/images/vuk.png",
                "src/main/resources/images/delete.png"
        ));
        add(imageLibrary, BorderLayout.EAST);

        // ✅ postavi active za toolbar
        SlideModeManager.getInstance().setActiveSlideView(currentSlideView);
    }

    private SlideView getOrCreateSlideView(Slide slide) {
        if (slide == null) return new SlideView(null); // fallback, ne bi trebalo često
        return slideViewCache.computeIfAbsent(slide, SlideView::new);
    }

    private void switchToSlide(Slide newSlide) {
        SlideView next = getOrCreateSlideView(newSlide);

        if (currentSlideView == next) return;

        // zameni CENTER komponentu
        if (currentSlideView != null) remove(currentSlideView);
        currentSlideView = next;
        add(currentSlideView, BorderLayout.CENTER);

        revalidate();
        repaint();

        // ✅ active za toolbar
        SlideModeManager.getInstance().setActiveSlideView(currentSlideView);
    }

    @Override
    public void onMessage(Message message) {
        if (message.getContent().equals("presentation_renamed")) {
            int index = parentView.getTabbedPane().indexOfComponent(this);
            if (index >= 0) {
                parentView.getTabbedPane().setTitleAt(index, presentation.getName());
            }
        }

        if (message.getContent().equals("active_slide_changed")) {
            Slide newSlide = presentation.getActiveSlide();
            switchToSlide(newSlide);
        }
    }

    public SlideView getCurrentSlideView() {
        return currentSlideView;
    }
}
