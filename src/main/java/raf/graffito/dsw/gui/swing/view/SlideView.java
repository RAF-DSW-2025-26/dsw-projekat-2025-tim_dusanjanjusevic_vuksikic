package raf.graffito.dsw.gui.swing.view;

import lombok.Getter;
import lombok.Setter;
import raf.graffito.dsw.core.*;
import raf.graffito.dsw.core.slideElements.*;

import javax.imageio.*;
import javax.swing.*;
import java.awt.*;
import java.awt.geom.AffineTransform;
import java.awt.image.*;
import java.io.*;
import java.util.*;

@Getter
@Setter
public class SlideView extends JPanel implements Subscriber {
    private Slide slide;

    private final Map<String, BufferedImage> imageCache = new HashMap<>();

    public SlideView(Slide slide) {
        setPreferredSize(new Dimension(Slide.width, Slide.height));
        setBackground(Color.WHITE);
        setOpaque(true);

        setSlide(slide);
    }

    public void setSlide(Slide newSlide) {
        if (this.slide != null) this.slide.unsubscribe(this);
        this.slide = newSlide;
        if (this.slide != null) this.slide.subscribe(this);

        repaint();
    }

    private BufferedImage getImage(String path) {
        if (path == null) return null;

        BufferedImage cached = imageCache.get(path);
        if (cached != null) return cached;

        try {
            BufferedImage img = ImageIO.read(new File(path));
            imageCache.put(path, img);
            return img;
        } catch (IOException e) {
            imageCache.put(path, null);
            return null;
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        if (slide == null){
            {

                g2.setColor(Color.LIGHT_GRAY);
                g2.fillRect(0, 0, getWidth(), getHeight());


                g2.setColor(Color.BLACK);
                g2.drawString("Nema slajdova u prezentaciji", getWidth()/2 - 100, getHeight()/2);

                return;
            }
        }


        addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent e) {
                if (slide == null) return;
                if (!javax.swing.SwingUtilities.isLeftMouseButton(e)) return;

                LogoElement logo = new LogoElement();
                logo.setWidth(50);
                logo.setHeight(50);
                logo.setRotation(0);

                // da bude centriran na klik
                logo.setX(e.getX() - logo.getWidth() / 2);
                logo.setY(e.getY() - logo.getHeight() / 2);

                slide.addElement(logo);
            }
        });


        for (SlideElement el : slide.getSlideElements()) {
            if (el instanceof LogoElement) {
                LogoPainter.drawAsterisk4(g2, el.getX(), el.getY(), el.getWidth(), el.getHeight(), el.getRotation());
            } else if (el instanceof TextElement t) {
                g2.drawString(t.getText(), el.getX(), el.getY());
            } else if (el instanceof ImageElement imgEl) {
                BufferedImage img = getImage(imgEl.getImagePath());

                int x = el.getX(), y = el.getY(), w = el.getWidth(), h = el.getHeight();
                int cx = x + w / 2, cy = y + h / 2;

                AffineTransform old = g2.getTransform();
                g2.rotate(el.getRotation(), cx, cy);

                if (img != null) {
                    g2.drawImage(img, x, y, w, h, null);
                } else {
                    g2.drawRect(x, y, w, h);
                    g2.drawString("Image not found", x + 5, y + 15);
                }

                g2.setTransform(old);
            }
        }
    }

    @Override
    public void onMessage(Message message) {
        if (message == null || message.getContent() == null) return;
        if (message.getContent().equals("slide_changed")) {
            repaint();
        }
    }
}

