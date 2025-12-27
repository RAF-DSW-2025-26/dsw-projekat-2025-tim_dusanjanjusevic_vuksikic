package raf.graffito.dsw.core.strategy;

import raf.graffito.dsw.core.Slide;
import raf.graffito.dsw.core.slideElements.SlideElement;

import java.awt.Rectangle;

public class MatrixSpaceCheckStrategy implements SpaceCheckStrategy {

    @Override
    public boolean hasEnoughSpace(Slide slide, SlideElement candidate, double minFreeRatio) {
        int w = slide.getWidth();
        int h = slide.getHeight();
        long total = (long) w * (long) h;

        boolean[][] occ = new boolean[h][w]; // [y][x]

        // markiraj postojeće elemente
        for (SlideElement el : slide.getSlideElements()) {
            mark(occ, w, h, boundsOf(el));
        }

        long used = countOccupied(occ);
        long free = total - used;
        double freeRatio = free / (double) total;

        return freeRatio >= minFreeRatio;
    }

    private void mark(boolean[][] occ, int slideW, int slideH, Rectangle r) {
        if (r == null) return;

        int x0 = Math.max(0, r.x);
        int y0 = Math.max(0, r.y);
        int x1 = Math.min(slideW, r.x + r.width);
        int y1 = Math.min(slideH, r.y + r.height);

        for (int y = y0; y < y1; y++) {
            for (int x = x0; x < x1; x++) {
                occ[y][x] = true; // “posećen / zauzet čvor”
            }
        }
    }

    private long countOccupied(boolean[][] occ) {
        long cnt = 0;
        for (int y = 0; y < occ.length; y++) {
            for (int x = 0; x < occ[0].length; x++) {
                if (occ[y][x]) cnt++;
            }
        }
        return cnt;
    }

    private Rectangle boundsOf(SlideElement el) {
        return new Rectangle(el.getX(), el.getY(), el.getWidth(), el.getHeight());
    }
}
