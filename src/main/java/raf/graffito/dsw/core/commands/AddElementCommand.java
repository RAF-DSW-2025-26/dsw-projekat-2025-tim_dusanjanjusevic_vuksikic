package raf.graffito.dsw.core.commands;

import raf.graffito.dsw.core.Slide;
import raf.graffito.dsw.core.slideElements.SlideElement;

public class AddElementCommand implements Command{

    private Slide slide;
    private SlideElement element;

    public AddElementCommand(Slide slide, SlideElement element) {
        this.slide = slide;
        this.element = element;
    }

    @Override
    public void execute() {
        slide.addElement(element);
    }

    @Override
    public void undo() {
        slide.removeElement(element);
    }
}
