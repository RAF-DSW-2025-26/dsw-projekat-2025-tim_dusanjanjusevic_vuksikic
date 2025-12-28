package raf.graffito.dsw.gui.swing.controller.slide;

import raf.graffito.dsw.gui.swing.view.SlideView;

public class SlideModeManager {
    private SlideView activeSlideView;

    public SlideModeManager() {}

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
