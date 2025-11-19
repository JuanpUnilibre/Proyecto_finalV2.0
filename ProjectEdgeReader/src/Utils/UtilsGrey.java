
package Utils;

import java.awt.image.BufferedImage;

public class UtilsGrey {
    
    public static int[][] convertirAGris(BufferedImage img) {

        int w = img.getWidth();
        int h = img.getHeight();

        int[][] matriz = new int[h][w];

        for (int y = 0; y < h; y++) {
            for (int x = 0; x < w; x++) {

                int rgb = img.getRGB(x, y);

                int r = (rgb >> 16) & 0xFF;
                int g = (rgb >> 8) & 0xFF;
                int b = (rgb & 0xFF);

                // Fórmula estándar NTSC
                int gris = (int)(0.299*r + 0.587*g + 0.114*b);

                matriz[y][x] = gris;
            }
        }

        return matriz;
    }

    
}
