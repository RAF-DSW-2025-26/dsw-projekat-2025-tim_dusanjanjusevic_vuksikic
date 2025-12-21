package raf.graffito.dsw.core.commands;

import raf.graffito.dsw.core.Slide;
import raf.graffito.dsw.core.slideElements.SlideElement;

import java.util.ArrayList;
import java.util.List;

public class RotateRightElementCommand implements Command{

    private Slide slide;
    private List<SlideElement> elements;

    private List<Double> before = new ArrayList<>();
    private final List<Double> after = new ArrayList<>();

    private static final double DELTA = Math.PI / 2;

    public RotateRightElementCommand(Slide slide, List<SlideElement> elements) {
        this.slide = slide;
        this.elements = new ArrayList<>(elements);

        for(SlideElement element : this.elements){
            double rotation = element.getRotation();
            before.add(rotation);
            after.add(rotation + DELTA);
        }
    }

    @Override
    public void execute() {
        for (int i = 0; i < elements.size(); i++) {
            elements.get(i).setRotation(after.get(i));
        }
        slide.notifySlideChanged();
    }

    @Override
    public void undo() {
        for (int i = 0; i < elements.size(); i++) {
            elements.get(i).setRotation(before.get(i));
        }
        slide.notifySlideChanged();
    }
}
