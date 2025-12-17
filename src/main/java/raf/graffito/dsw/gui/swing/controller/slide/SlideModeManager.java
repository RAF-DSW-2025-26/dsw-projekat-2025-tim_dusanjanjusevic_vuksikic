package raf.graffito.dsw.gui.swing.controller.slide;

import raf.graffito.dsw.gui.swing.view.SlideView;

public class SlideModeManager {

    private static SlideModeManager instance;

    private SlideView activeSlideView;

    private SlideModeManager() {}

    public static SlideModeManager getInstance() {
        if (instance == null) instance = new SlideModeManager();
        return instance;
    }

    public void setActiveSlideView(SlideView slideView) {
        this.activeSlideView = slideView;
    }

    public SlideView getActiveSlideView() {
        return activeSlideView;
    }

    public SlideInteractionController getActiveController() {
        if (activeSlideView == null) return null;
        return activeSlideView.getInteractionController();
    }
}
