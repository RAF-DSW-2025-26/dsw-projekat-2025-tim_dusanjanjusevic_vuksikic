package raf.graffito.dsw.gui.swing.controller.slide;

import raf.graffito.dsw.core.slideElements.SlideElement;

import java.util.ArrayList;
import java.util.List;

public class Clipboard {

    private final List<SlideElement> buffer = new ArrayList<>();

    public void copy(List<SlideElement> selected) {
        buffer.clear();
        if (selected == null) return;

        for (SlideElement el : selected) {
            buffer.add(el.copy());
        }
    }

    public boolean isEmpty() {
        return buffer.isEmpty();
    }

    public List<SlideElement> getCopies() {
        List<SlideElement> copies = new ArrayList<>();
        for (SlideElement el : buffer) {
            copies.add(el.copy());
        }
        return copies;
    }

    public void clear() {
        buffer.clear();
    }
}
