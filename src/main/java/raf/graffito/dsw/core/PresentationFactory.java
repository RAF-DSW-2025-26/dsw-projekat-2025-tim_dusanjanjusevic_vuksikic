package raf.graffito.dsw.core;

import lombok.Getter;

import java.util.Random;

@Getter
//
public class PresentationFactory implements GraffNodeFactory{


    public PresentationFactory() {
    }

    @Override
    public GraffNode createChild(GraffNodeComposite parent) {
        Random random = new Random();
        Slide slide = new Slide("Slajd " + random.nextInt(1001));
        parent.addNode(slide);
        slide.setParent(parent);
        return slide;
    }

    @Override
    public GraffNode createNode() {
        Random random = new Random();
        int ime = random.nextInt(1001);
        return new Presentation("Prezentacija " + ime);
    }
}
