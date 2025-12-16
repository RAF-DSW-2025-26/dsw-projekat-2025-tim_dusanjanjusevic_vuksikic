package raf.graffito.dsw.core.slideElements;


import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ImageElement extends SlideElement{

    private String imagePath;

    public ImageElement() {
    }

    @Override
    public SlideElement copy() {
        ImageElement imageElement = new ImageElement();
        imageElement.x = this.x;
        imageElement.y = this.y;
        imageElement.width = this.width;
        imageElement.height = this.height;
        imageElement.rotation = this.rotation;
        imageElement.imagePath = this.imagePath;
        return imageElement;
    }
}
