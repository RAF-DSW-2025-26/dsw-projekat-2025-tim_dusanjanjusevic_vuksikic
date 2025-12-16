package raf.graffito.dsw.core.slideElements;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LogoElement extends SlideElement{

    public LogoElement() {
    }

    @Override
    public SlideElement copy() {
        LogoElement logoElement = new LogoElement();
        logoElement.x = this.x;
        logoElement.y = this.y;
        logoElement.width = this.width;
        logoElement.height = this.height;
        logoElement.rotation = this.rotation;
        return logoElement;
    }
}

