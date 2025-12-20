package raf.graffito.dsw.core.commands;

import raf.graffito.dsw.core.Slide;
import raf.graffito.dsw.core.slideElements.SlideElement;

public class DeleteElementCommand implements Command{

    private Slide slide;
    private SlideElement element;
    private int index;

    public DeleteElementCommand(Slide slide, SlideElement element) {
        this.slide = slide;
        this.element = element;
    }

    @Override
    public void execute() {
        index = slide.getSlideElements().indexOf(element);
        slide.removeElement(element);
    }

    @Override
    public void undo() {
        slide.getSlideElements().add(index, element);
        slide.notifySlideChanged();
    }
}
