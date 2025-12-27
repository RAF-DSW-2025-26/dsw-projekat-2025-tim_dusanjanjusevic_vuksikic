package raf.graffito.dsw.core.strategy;

import raf.graffito.dsw.core.*;
import raf.graffito.dsw.core.slideElements.*;

public interface SpaceCheckStrategy {

    boolean hasEnoughSpace(Slide slide, SlideElement candidate, double minFreeRatio);
}
