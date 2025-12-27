package raf.graffito.dsw.core.strategy;

import raf.graffito.dsw.core.Slide;
import raf.graffito.dsw.core.slideElements.SlideElement;
import raf.graffito.dsw.core.strategy.*;

public class SumAreaSpaceCheckStrategy implements SpaceCheckStrategy {

    @Override
    public boolean hasEnoughSpace(Slide slide, SlideElement candidate, double minFreeRatio) {
        long total = (long) slide.getWidth() * (long) slide.getHeight();

        long used = 0;
        for (SlideElement el : slide.getSlideElements()) {
            used += areaOf(el);
        }
        used += areaOf(candidate);

        long free = total - used;
        double freeRatio = free / (double) total;
        return freeRatio >= minFreeRatio;
    }

    private long areaOf(SlideElement el) {
        int w = el.getWidth();
        int h = el.getHeight();
        return (long) w * (long) h;
    }

}
