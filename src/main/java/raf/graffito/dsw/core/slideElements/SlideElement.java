package raf.graffito.dsw.core.slideElements;

import lombok.*;

@Getter
@Setter
public abstract class SlideElement {

    protected int x, y;
    protected int height, width;
    protected double rotation;
    protected boolean selected = false;
    public static final int MIN_W = 20;
    public static final int MIN_H = 20;


    public abstract SlideElement copy();
}
