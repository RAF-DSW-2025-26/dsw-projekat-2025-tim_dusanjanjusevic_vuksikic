package raf.graffito.dsw.gui.swing.controller.slide;

import raf.graffito.dsw.core.Slide;
import raf.graffito.dsw.core.commands.AddElementCommand;
import raf.graffito.dsw.core.commands.DeleteElementCommand;
import raf.graffito.dsw.core.slideElements.LogoElement;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseEvent;

public class AddLogoMode extends AbstractSlideMode {

    public AddLogoMode(SlideInteractionController context) {
        super(context);
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        if (!SwingUtilities.isLeftMouseButton(e)) return;

        Slide slide = context.getSlideView().getSlide();
        if (slide == null) return;

        LogoElement logo = new LogoElement();
        logo.setWidth(50);
        logo.setHeight(50);
        logo.setRotation(0);

        // centriraj na klik
        Point p = context.getSlideView().toWorldPoint(e.getPoint());
        logo.setX(e.getX() - logo.getWidth() / 2);
        logo.setY(e.getY() - logo.getHeight() / 2);

        context.getCommandManager().executeCommand(new AddElementCommand(slide, logo));
    }
}
