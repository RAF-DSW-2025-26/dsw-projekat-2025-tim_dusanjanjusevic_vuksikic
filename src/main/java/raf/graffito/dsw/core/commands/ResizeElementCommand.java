package raf.graffito.dsw.core.commands;

import raf.graffito.dsw.core.Slide;
import raf.graffito.dsw.core.slideElements.SlideElement;

public class ResizeElementCommand implements Command {

    private final Slide slide;
    private final SlideElement element;

    private final int startW;
    private final int startH;
    private final int endW;
    private final int endH;

    public ResizeElementCommand(Slide slide, SlideElement element,
                                int startW, int startH,
                                int endW, int endH) {
        this.slide = slide;
        this.element = element;
        this.startW = startW;
        this.startH = startH;
        this.endW = endW;
        this.endH = endH;
    }

    @Override
    public void execute() {
        element.setWidth(endW);
        element.setHeight(endH);
        slide.notifySlideChanged();
    }

    @Override
    public void undo() {
        element.setWidth(startW);
        element.setHeight(startH);
        slide.notifySlideChanged();
    }
}
