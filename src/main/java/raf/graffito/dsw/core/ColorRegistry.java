package raf.graffito.dsw.core;

import java.awt.*;
import java.util.HashSet;
import java.util.Set;

public class ColorRegistry {
    private static Set<Color> usedColors = new HashSet<>();
dad
    public static boolean isAvailable(Color c){
        return !usedColors.contains(c);
    }

    public static void reserve(Color c){
        usedColors.add(c);
    }

    public static void release(Color c){
        usedColors.remove(c);
    }

    //testadda
}
