package raf.graffito.dsw.gui.swing.view;

import lombok.Getter;
import lombok.Setter;
import raf.graffito.dsw.core.Message;
import raf.graffito.dsw.core.Slide;
import raf.graffito.dsw.core.Subscriber;
import raf.graffito.dsw.core.slideElements.ImageElement;
import raf.graffito.dsw.core.slideElements.LogoElement;
import raf.graffito.dsw.core.slideElements.SlideElement;
import raf.graffito.dsw.core.slideElements.TextElement;
import raf.graffito.dsw.gui.swing.controller.slide.AddLogoMode;
import raf.graffito.dsw.gui.swing.controller.slide.SelectMode;
import raf.graffito.dsw.gui.swing.controller.slide.SlideInteractionController;
import raf.graffito.dsw.gui.swing.controller.slide.SlideModeManager;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.geom.AffineTransform;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.awt.geom.Point2D;



@Getter
@Setter
public class SlideView extends JPanel implements Subscriber {

    private PresentationView presentationView;
    private Slide slide;
    private java.awt.Point marqueeStart;
    private java.awt.Point marqueeEnd;
    private double zoom = 1.0;
    private double offsetX = 0.0;
    private double offsetY = 0.0;

    private static final double ZOOM_MIN = 0.5;
    private static final double ZOOM_MAX = 3.0;
    private static final double ZOOM_STEP = 1.1; // faktor po "tick"-u



    private final Map<String, BufferedImage> imageCache = new HashMap<>();

    // Controller koji hvata sve mouse događaje i delegira na trenutni mode
    private final SlideInteractionController interactionController;

    public SlideView(Slide slide, PresentationView presentationView) {
        setBackground(Color.WHITE);
        setOpaque(true);

        setSlide(slide);
        setPresentationView(presentationView);

        this.interactionController = new SlideInteractionController(this);

        this.interactionController.setMode(new SelectMode(this.interactionController));

        // ✅ Kad klikneš na ovaj SlideView, on postaje "active" za toolbar akcije
        addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                System.out.println("ACTIVE SlideView set: " + SlideView.this);

                SlideModeManager.getInstance().setActiveSlideView(SlideView.this);
            }
        });

        addMouseListener(this.interactionController);
        addMouseMotionListener(this.interactionController);
        addMouseWheelListener(this.interactionController);
        // ✅ FIX: kad se panel realno izračuna / promeni – upiši tu veličinu u model Slide
        addComponentListener(new ComponentAdapter() { // ✅ FIX
            @Override
            public void componentResized(ComponentEvent e) {
                syncSlideSizeToView();
            }

            @Override
            public void componentShown(ComponentEvent e) {
                syncSlideSizeToView();
            }
        });

    }

    // ✅ FIX: Slide.width/height == SlideView.getWidth/Height (uvek)
    private void syncSlideSizeToView() { // ✅ FIX
        if (slide == null) return;
        int w = getWidth();
        int h = getHeight();
        if (w <= 0 || h <= 0) return;
        slide.setSize(w, h); // ✅ FIX
    }

    public void setSlide(Slide newSlide) {
        if (this.slide != null) this.slide.unsubscribe(this);
        this.slide = newSlide;
        if (this.slide != null) this.slide.subscribe(this);

        // ✅ FIX: čim dobiješ slide, probaj odmah da sinhronizuješ (ako su dimenzije već poznate)
        syncSlideSizeToView(); // ✅ FIX

        repaint();
    }

    private BufferedImage getImage(String path) {
        if (path == null) return null;

        BufferedImage cached = imageCache.get(path);
        if (cached != null || imageCache.containsKey(path)) return cached;

        try {
            BufferedImage img = ImageIO.read(new File(path));
            imageCache.put(path, img);
            return img;
        } catch (IOException e) {
            imageCache.put(path, null);
            return null;
        }
    }

    public Point2D.Double toWorld(Point screen) {
        return new Point2D.Double(
                (screen.x - offsetX) / zoom,
                (screen.y - offsetY) / zoom
        );
    }

    public Point toWorldPoint(Point screen) {
        Point2D.Double w = toWorld(screen);
        return new Point((int)Math.round(w.x), (int)Math.round(w.y));
    }

    public void zoomAt(int wheelRotation, Point mouseScreen) {
        double oldZoom = zoom;

        double factor = (wheelRotation < 0) ? ZOOM_STEP : (1.0 / ZOOM_STEP);
        double newZoom = clamp(oldZoom * factor, ZOOM_MIN, ZOOM_MAX);

        if (newZoom == oldZoom) return;

        // world koordinata tačke ispod miša pre promene zoom-a
        double wx = (mouseScreen.x - offsetX) / oldZoom;
        double wy = (mouseScreen.y - offsetY) / oldZoom;

        // pomeri offset da ta world tačka ostane ispod miša i posle zoom-a
        offsetX = mouseScreen.x - wx * newZoom;
        offsetY = mouseScreen.y - wy * newZoom;

        zoom = newZoom;
        repaint();
    }

    private double clamp(double v, double min, double max) {
        return Math.max(min, Math.min(max, v));
    }


    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;

        // anti-alias (lepše)
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        if (slide == null) {
            g2.setColor(Color.LIGHT_GRAY);
            g2.fillRect(0, 0, getWidth(), getHeight());

            g2.setColor(Color.BLACK);
            g2.drawString("Nema slajda za prikaz", getWidth() / 2 - 60, getHeight() / 2);
            return;
        }

        // Ako nema elemenata, samo ostaje bela pozadina
        if (slide.getSlideElements() == null) return;

        AffineTransform viewOld = g2.getTransform();
        g2.translate(offsetX, offsetY);
        g2.scale(zoom, zoom);

        for (SlideElement el : slide.getSlideElements()) {
            if (el == null) continue;

            int x = el.getX(), y = el.getY(), w = el.getWidth(), h = el.getHeight();
            int cx = x + w / 2, cy = y + h / 2;

            AffineTransform old = g2.getTransform();
            g2.rotate(el.getRotation(), cx, cy);

            // IMAGE
            if (el instanceof ImageElement imgEl) {
                BufferedImage img = getImage(imgEl.getImagePath());
                if (img != null) {
                    g2.drawImage(img, x, y, w, h, null);
                } else {
                    g2.drawRect(x, y, w, h);
                    g2.drawString("Image not found", x + 5, y + 15);
                }
            }
            // TEXT
            else if (el instanceof TextElement textEl) {
                String text = textEl.getText();
                if (text == null) text = "";
                g2.drawRect(x, y, w, h);
                g2.drawString(text, x + 5, y + 20);
            }
            // LOGO (tvoj custom painter)
            else if (el instanceof LogoElement) {
                g2.drawRect(x, y, w, h);
                LogoPainter.drawAsterisk4(g2, x, y, w, h, el.getRotation());
            }
            // fallback
            else {
                g2.drawRect(x, y, w, h);
                g2.drawString("Unknown element", x + 5, y + 15);
            }

            g2.setTransform(old);

            // ✅ SELECTION BORDER (crta se u "normalnim" koordinatama, bez rotacije)
            if (el.isSelected()) {
                Stroke oldStroke = g2.getStroke();
                g2.setStroke(new BasicStroke(2));
                g2.drawRect(x - 2, y - 2, w + 4, h + 4);
                g2.setStroke(oldStroke);
            }

            if (el.isSelected()) {
                int hs = 12;
                int hx = x + w - hs;
                int hy = y + h - hs;
                g2.fillRect(hx, hy, hs, hs); // mali kvadratić kao handle
            }

        }

        // ✅ MARQUEE (pravougaonik selekcije dok vučeš mišem)
        if (marqueeStart != null && marqueeEnd != null) {
            int mx = Math.min(marqueeStart.x, marqueeEnd.x);
            int my = Math.min(marqueeStart.y, marqueeEnd.y);
            int mw = Math.abs(marqueeStart.x - marqueeEnd.x);
            int mh = Math.abs(marqueeStart.y - marqueeEnd.y);

            Stroke oldStroke = g2.getStroke();
            g2.setStroke(new BasicStroke(1));
            g2.drawRect(mx, my, mw, mh);
            g2.setStroke(oldStroke);
        }

        g2.setTransform(viewOld);
    }

    @Override
    public void onMessage(Message message) {
        if (message == null || message.getContent() == null) return;
        if (message.getContent().equals("slide_changed")) {
            repaint();
        }
    }
}
