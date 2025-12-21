package raf.graffito.dsw.core.commands;

import raf.graffito.dsw.controller.AbstractGraffAction;
import raf.graffito.dsw.core.Slide;
import raf.graffito.dsw.core.slideElements.SlideElement;

import java.util.ArrayList;
import java.util.List;

public class PasteElementCommand implements Command{

    private Slide slide;
    private List<SlideElement> elements;

    public PasteElementCommand(Slide slide, List<SlideElement> elements) {
        this.slide = slide;
        this.elements = new ArrayList<>(elements);
    }

    @Override
    public void execute() {
        for(SlideElement element: elements){
            slide.addElement(element);
        }
        slide.notifySlideChanged();
    }

    @Override
    public void undo() {
        for(SlideElement element: elements){
            slide.removeElement(element);
        }
        slide.notifySlideChanged();
    }
}
