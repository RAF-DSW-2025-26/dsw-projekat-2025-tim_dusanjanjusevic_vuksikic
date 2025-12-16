package raf.graffito.dsw.core.slideElements;

import lombok.*;

@Getter
@Setter
public abstract class SlideElement {

    protected int x, y;
    protected int height, width;
    protected double rotation;

    public abstract SlideElement copy();
}
