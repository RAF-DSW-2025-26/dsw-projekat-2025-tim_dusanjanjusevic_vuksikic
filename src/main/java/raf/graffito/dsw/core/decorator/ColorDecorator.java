package raf.graffito.dsw.core.decorator;

import raf.graffito.dsw.core.GraffNode;

import javax.swing.*;
import java.awt.*;

public class ColorDecorator extends NodeDecorartor{
    private Color color;


    public ColorDecorator(String name, GraffNode node, Color color) {
        super(name, node);
        this.color = color;
    }

    public Color getColor() {
        return color;
    }

    public void setColor(Color color) {
        this.color = color;
    }

    //testdadad
}
