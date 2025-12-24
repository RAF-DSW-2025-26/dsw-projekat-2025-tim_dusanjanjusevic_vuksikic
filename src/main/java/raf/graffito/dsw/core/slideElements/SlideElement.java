package raf.graffito.dsw.core.slideElements;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import lombok.*;

@Getter
@Setter
@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, include = JsonTypeInfo.As.PROPERTY, property = "elementType")
@JsonSubTypes({
        @JsonSubTypes.Type(value = TextElement.class, name = "Text"),
        @JsonSubTypes.Type(value = ImageElement.class, name = "Image"),
        @JsonSubTypes.Type(value = LogoElement.class, name = "Logo")
})
public abstract class SlideElement {

    protected int x, y;
    protected int height, width;
    protected double rotation;
    @JsonIgnore
    protected boolean selected = false;
    public static final int MIN_W = 20;
    public static final int MIN_H = 20;


    public abstract SlideElement copy();
}
