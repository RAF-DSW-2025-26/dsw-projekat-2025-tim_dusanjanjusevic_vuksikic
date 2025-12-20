package raf.graffito.dsw.core.commands;

import raf.graffito.dsw.core.Slide;
import raf.graffito.dsw.core.slideElements.SlideElement;

import java.util.ArrayList;
import java.util.List;

public class MoveElementCommand implements Command {

    private Slide slide;
    private List<SlideElement> elements;

    private List<Integer> startX = new ArrayList<>();
    private List<Integer> startY = new ArrayList<>();

    private List<Integer> endX = new ArrayList<>();
    private List<Integer> endY = new ArrayList<>();

    public MoveElementCommand(Slide slide, List<SlideElement> elements,
                              List<Integer> startX, List<Integer> startY,
                              List<Integer> endX, List<Integer> endY) {
        this.slide = slide;
        this.elements = new ArrayList<>(elements);

        this.startX = new ArrayList<>(startX);
        this.startY = new ArrayList<>(startY);
        this.endX = new ArrayList<>(endX);
        this.endY = new ArrayList<>(endY);
    }

    @Override
    public void execute() {
        for (int i = 0; i < elements.size(); i++) {
            SlideElement el = elements.get(i);
            el.setX(endX.get(i));
            el.setY(endY.get(i));
        }
        slide.notifySlideChanged();
    }

    @Override
    public void undo() {
        for (int i = 0; i < elements.size(); i++) {
            SlideElement el = elements.get(i);
            el.setX(startX.get(i));
            el.setY(startY.get(i));
        }
        slide.notifySlideChanged();
    }
}
