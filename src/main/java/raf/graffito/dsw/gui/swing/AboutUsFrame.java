package raf.graffito.dsw.gui.swing;

import javax.swing.*;
import java.awt.*;
import java.net.URL;

public class AboutUsFrame extends JFrame{
    public AboutUsFrame() {
        setSize(500, 400);
        setLocationRelativeTo(MainFrame.getInstance()); // da se otvori u centru glavnog prozora
        setTitle("O nama");

        JPanel mainPanel = new JPanel(new GridLayout(1, 2, 10, 0));

        mainPanel.add(memberPanel("Dusan Janjusevic SI 18/2024", "/images/dusan.png"));
        mainPanel.add(memberPanel("Vuk Sikic RN 80/2025", "/images/vuk.png"));
        add(mainPanel);
        setVisible(true);
    }

    private JPanel memberPanel(String name, String image){
        JPanel member = new JPanel(new BorderLayout());
        member.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JLabel img = new JLabel(loadIcon(image), SwingConstants.CENTER);
        JLabel name1 = new JLabel(name, SwingConstants.CENTER);


        member.add(img, BorderLayout.CENTER);
        member.add(name1, BorderLayout.SOUTH);
        return member;
    }

    private Icon loadIcon(String path) {
        Icon icon = null;
        URL ImageURL = getClass().getResource(path); // URL služi za pronalaženje resursa unutar JAR fajla ili klase
        if (ImageURL != null) {
            Image img = new ImageIcon(ImageURL).getImage(); // Napravimo Image iz ImageIcon
            Image newImg = img.getScaledInstance(200, 200, Image.SCALE_DEFAULT);
            icon = new ImageIcon(newImg);
        } else {
            System.err.println("File " + "images/exit.png" + " not found");
        }
        return icon;
    }
}
