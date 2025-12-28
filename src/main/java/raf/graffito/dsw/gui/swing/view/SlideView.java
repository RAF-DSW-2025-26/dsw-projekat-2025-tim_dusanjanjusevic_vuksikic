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
import raf.graffito.dsw.gui.swing.MainFrame;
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
import java.awt.geom.Point2D;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

@Getter
@Setter
public class SlideView extends JPanel implements Subscriber {

    private PresentationView presentationView;
    private Slide slide;

    private Point marqueeStart;
    private Point marqueeEnd;

    private double zoom = 1.0;
    private double offsetX = 0.0;
    private double offsetY = 0.0;

    private static final double ZOOM_MIN = 0.5;
    private static final double ZOOM_MAX = 3.0;
    private static final double ZOOM_STEP = 1.1;

    private final Map<String, BufferedImage> imageCache = new HashMap<>();

    private final SlideInteractionController interactionController;

    public SlideView(Slide slide, PresentationView presentationView) {
        setBackground(Color.WHITE);
        setOpaque(true);

        setSlide(slide);
        setPresentationView(presentationView);

        // ✅ fiksna veličina slajda (model)
        setPreferredSize(new Dimension(Slide.WIDTH, Slide.HEIGHT));

        this.interactionController = new SlideInteractionController(this);
        this.interactionController.setMode(new SelectMode(this.interactionController));

        // active slideview
        addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                MainFrame.getInstance().getSlideModeManager().setActiveSlideView(SlideView.this);
            }
        });

        addMouseListener(this.interactionController);
        addMouseMotionListener(this.interactionController);
        addMouseWheelListener(this.interactionController);

        // view-only refit na resize
        addComponentListener(new ComponentAdapter() {
            @Override public void componentResized(ComponentEvent e) { fitToPanel(); }
            @Override public void componentShown(ComponentEvent e) { fitToPanel(); }
        });

        SwingUtilities.invokeLater(this::fitToPanel);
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
        return new Point((int) Math.round(w.x), (int) Math.round(w.y));
    }

    public void zoomAt(int wheelRotation, Point mouseScreen) {
        double oldZoom = zoom;

        double factor = (wheelRotation < 0) ? ZOOM_STEP : (1.0 / ZOOM_STEP);
        double newZoom = clamp(oldZoom * factor, ZOOM_MIN, ZOOM_MAX);
        if (newZoom == oldZoom) return;

        // world tačka ispod miša pre promene zoom-a
        double wx = (mouseScreen.x - offsetX) / oldZoom;
        double wy = (mouseScreen.y - offsetY) / oldZoom;

        // pomeri offset da ostane ispod miša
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

        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        if (slide == null) {
            g2.setColor(Color.LIGHT_GRAY);
            g2.fillRect(0, 0, getWidth(), getHeight());
            g2.setColor(Color.BLACK);
            g2.drawString("Nema slajda za prikaz", getWidth() / 2 - 60, getHeight() / 2);
            return;
        }

        if (slide.getSlideElements() == null) return;

        AffineTransform viewOld = g2.getTransform();
        g2.translate(offsetX, offsetY);
        g2.scale(zoom, zoom);

        for (SlideElement el : slide.getSlideElements()) {
            if (el == null) continue;

            int x = el.getX(), y = el.getY(), w = el.getWidth(), h = el.getHeight();
            int cx = x + w / 2, cy = y + h / 2;

            AffineTransform old = g2.getTransform();

            if (el instanceof ImageElement imgEl) {
                g2.rotate(el.getRotation(), cx, cy);

                BufferedImage img = getImage(imgEl.getImagePath());
                if (img != null) g2.drawImage(img, x, y, w, h, null);
                else {
                    g2.drawRect(x, y, w, h);
                    g2.drawString("Image not found", x + 5, y + 15);
                }
            } else if (el instanceof TextElement textEl) {
                g2.rotate(el.getRotation(), cx, cy);

                String text = textEl.getText();
                if (text == null) text = "";
                g2.drawRect(x, y, w, h);
                g2.drawString(text, x + 5, y + 20);
            } else if (el instanceof LogoElement) {
                // rotaciju radi LogoPainter (da ne bude duplo)
                //g2.drawRect(x, y, w, h);
                LogoPainter.drawAsterisk4(g2, x, y, w, h, el.getRotation());
            } else {
                g2.rotate(el.getRotation(), cx, cy);
                g2.drawRect(x, y, w, h);
                g2.drawString("Unknown element", x + 5, y + 15);
            }

            g2.setTransform(old);

            if (el.isSelected()) {
                AffineTransform selOld = g2.getTransform();
                g2.rotate(el.getRotation(), cx, cy);

                Stroke oldStroke = g2.getStroke();
                g2.setStroke(new BasicStroke(2));
                g2.drawRect(x - 2, y - 2, w + 4, h + 4);
                g2.setStroke(oldStroke);

                g2.setTransform(selOld);
            }
        }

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
        if (message.getContent().equals("slide_changed")) repaint();
    }

    public void fitToPanel() {
        int availW = getWidth();
        int availH = getHeight();
        if (availW <= 0 || availH <= 0) return;

        int slideW = Slide.WIDTH;
        int slideH = Slide.HEIGHT;

        double sx = (double) availW / slideW;
        double sy = (double) availH / slideH;

        double newZoom = Math.min(sx, sy);

        offsetX = (availW - slideW * newZoom) / 2.0;
        offsetY = (availH - slideH * newZoom) / 2.0;
        zoom = newZoom;

        repaint();
    }
}
