package raf.graffito.dsw.core.slideElements;
import lombok.*;

@Getter
@Setter
public class TextElement extends SlideElement{

    private String text;

    public TextElement() {
    }

    @Override
    public SlideElement copy() {
        TextElement textElement = new TextElement();
        textElement.x = this.x;
        textElement.y = this.y;
        textElement.width = this.width;
        textElement.height = this.height;
        textElement.rotation = this.rotation;
        textElement.text = this.text;
        return textElement;
    }
}
