package raf.graffito.dsw.gui.swing;

import raf.graffito.dsw.core.ApplicationFramework;
import raf.graffito.dsw.core.Message;
import raf.graffito.dsw.core.Subscriber;
import raf.graffito.dsw.core.MessageType;

import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame implements Subscriber {

    // Buduća polja za sve komponente view-a na glavnom prozoru

    private static MainFrame mainFrame;


    private MainFrame() {
        initialize();
        ApplicationFramework.getInstance().getMessageGenerator().subscribe(this); // MainFrame se pretplacuje na MessageGenerator da bi primao sistemske poruke
    }

    public static MainFrame getInstance(){
        if(mainFrame == null)
            mainFrame = new MainFrame();
        return mainFrame;
    }

    private void initialize() {
        Toolkit kit = Toolkit.getDefaultToolkit(); // Toolkit omogućava interakciju sa platformom
        Dimension screenSize = kit.getScreenSize(); // Veličina ekrana
        int screenHeight = screenSize.height;
        int screenWidth = screenSize.width;
        setSize(screenWidth / 2, screenHeight / 2);
        setLocationRelativeTo(null); // Centriranje prozora na ekranu
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // Zatvaranje aplikacije pri zatvaranju prozora
        setTitle("Graffito"); // Naslov prozora

        MyMenuBar menu = new MyMenuBar(); // Kreiranje menija
        setJMenuBar(menu); // Postavljanje menija na prozor

        MyToolBar toolBar = new MyToolBar(); // Kreiranje toolbar-a
        add(toolBar, BorderLayout.NORTH); // Postavljanje toolbar-a na vrh prozora
    }

    @Override
    public void onMessage(Message message) {
        if(message == null || message.getType() == null){
            return;
        }

        if(message.getType() == MessageType.ERROR){
            JOptionPane.showMessageDialog(this, message.getContent(), "Greska", JOptionPane.ERROR_MESSAGE);
        }
        else if(message.getType() == MessageType.INFO){
            JOptionPane.showMessageDialog(this, message.getContent(), "Obavestenje", JOptionPane.INFORMATION_MESSAGE);
        }

    }
}
