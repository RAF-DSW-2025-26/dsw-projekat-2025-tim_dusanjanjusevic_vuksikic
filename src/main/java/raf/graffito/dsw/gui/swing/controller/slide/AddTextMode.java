package raf.graffito.dsw.gui.swing.controller.slide;

import raf.graffito.dsw.core.Slide;
import raf.graffito.dsw.core.commands.AddElementCommand;
import raf.graffito.dsw.core.slideElements.TextElement;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseEvent;

public class AddTextMode extends AbstractSlideMode {

    public AddTextMode(SlideInteractionController context) {
        super(context);
    }

    @Override
    public void mousePressed(MouseEvent e) {
        Slide slide = context.getSlideView().getSlide();
        if (slide == null) return;

        String input = JOptionPane.showInputDialog(
                context.getSlideView(),
                "Unesi tekst:",
                "Dodaj tekst",
                JOptionPane.PLAIN_MESSAGE
        );

        if (input == null) return;
        input = input.trim();
        if (input.isEmpty()) return;

        TextElement textEl = new TextElement();
        textEl.setText(input);
        textEl.setRotation(0);

        Point p = context.getSlideView().toWorldPoint(e.getPoint());

        FontMetrics fm = context.getSlideView().getFontMetrics(context.getSlideView().getFont());
        textEl.setWidth(Math.max(40, fm.stringWidth(input) + 10));
        textEl.setHeight(Math.max(20, fm.getHeight()));


        textEl.setWidth(Math.max(80, input.length() * 10));
        textEl.setHeight(30);

        textEl.setX(p.x - textEl.getWidth() / 2);
        textEl.setY(p.y - textEl.getHeight() / 2);

        context.getCommandManager().executeCommand(new AddElementCommand(slide, textEl));
    }
}
