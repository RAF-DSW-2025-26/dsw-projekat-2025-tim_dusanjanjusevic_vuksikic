package raf.graffito.dsw.gui.swing.view;

import lombok.Getter;
import lombok.Setter;
import raf.graffito.dsw.core.Message;
import raf.graffito.dsw.core.Presentation;
import raf.graffito.dsw.core.Slide;
import raf.graffito.dsw.core.Subscriber;
import raf.graffito.dsw.gui.swing.MainFrame;
import raf.graffito.dsw.gui.swing.controller.slide.SlideModeManager;

import javax.swing.*;
import java.awt.*;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Getter
@Setter
public class PresentationView extends JPanel implements Subscriber {
    private Presentation presentation;
    private ProjectView parentView;

    private JLabel emptyLabel = new JLabel("Prezentacija nema slajdove", SwingConstants.CENTER);

    // ✅ cache po slajdu
    private final Map<Slide, SlideView> slideViewCache = new HashMap<>();
    private SlideView currentSlideView;

    private ImageLibraryPanel imageLibrary;

    public PresentationView(Presentation presentation, ProjectView parentView) {
        this.presentation = presentation;
        this.parentView = parentView;
        this.presentation.subscribe(this);
        setLayout(new BorderLayout());

        imageLibrary = new ImageLibraryPanel(null);
        add(imageLibrary, BorderLayout.EAST);

        Slide active = presentation.getActiveSlide();
        if (active != null) {
            currentSlideView = getOrCreateSlideView(active);
            add(currentSlideView, BorderLayout.CENTER);
            MainFrame.getInstance().getSlideModeManager().setActiveSlideView(currentSlideView);
        }
        else {
            add(emptyLabel);
        }
        add(imageLibrary, BorderLayout.EAST);
    }

    private SlideView getOrCreateSlideView(Slide slide) {
        return slideViewCache.computeIfAbsent(slide, s -> new SlideView(slide, this));
    }

    private void switchToSlide(Slide newSlide) {
        // ✅ FIX: ako nema slajda -> pokaži label
        if (newSlide == null) { // ✅ FIX
            if (currentSlideView != null) remove(currentSlideView);
            currentSlideView = null;
            add(emptyLabel, BorderLayout.CENTER);
            revalidate();
            repaint();
            MainFrame.getInstance().getSlideModeManager().setActiveSlideView(null);
            return;
        }

        SlideView next = getOrCreateSlideView(newSlide);
        if (currentSlideView == next) return;

        // zameni CENTER komponentu
        if (currentSlideView != null) remove(currentSlideView);
        remove(emptyLabel);

        currentSlideView = next;
        add(currentSlideView, BorderLayout.CENTER);

        revalidate();
        repaint();

        MainFrame.getInstance().getSlideModeManager().setActiveSlideView(currentSlideView);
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

}
