package raf.graffito.dsw.gui.swing;

import javax.swing.*;

public abstract class TabDecoratorBase implements TabDecorator {
    protected final TabDecorator delegate;

    protected TabDecoratorBase(TabDecorator delegate) {
        this.delegate = delegate;
    }

    @Override
    public void decorate(JTabbedPane tabbedPane, int index) {
        if (delegate != null) {
            delegate.decorate(tabbedPane, index);
        }
    }

    //test
}
