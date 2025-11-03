package raf.graffito.dsw.controller;

import raf.graffito.dsw.gui.swing.AboutUsFrame;
import raf.graffito.dsw.gui.swing.MainFrame;

import java.awt.event.ActionEvent;
import java.awt.*;
import javax.swing.*;

public class AboutUsAction extends AbstractGraffAction{

    public AboutUsAction() {
        putValue(SMALL_ICON, loadIcon("/images/aboutUs.jpeg")); // Postavljanje ikonice
        putValue(NAME, "O nama"); // Ime akcije
        putValue(SHORT_DESCRIPTION, "O nama");
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        AboutUsFrame aboutUsFrame = new AboutUsFrame();
    }
}
