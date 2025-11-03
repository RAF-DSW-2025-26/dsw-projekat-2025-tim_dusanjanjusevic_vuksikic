package raf.graffito.dsw.gui.swing;

import javax.swing.*;
import java.awt.*;

public class ColorTabDecorator extends TabDecoratorBase{
    private final Color color;

    public ColorTabDecorator(TabDecorator delegate, Color color) {
        super(delegate);
        this.color = color;
    }

    @Override
    public void decorate(JTabbedPane tabbedPane, int index) {
        super.decorate(tabbedPane, index);
        tabbedPane.setBackgroundAt(index, color);
        tabbedPane.setForegroundAt(index, Color.BLACK);
        Component component = tabbedPane.getComponentAt(index);
        if (component != null) {
            component.setBackground(color.brighter());
        }
    }

    //test
}
