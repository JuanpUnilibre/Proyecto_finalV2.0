
package Utils;

import java.awt.image.BufferedImage;
import java.io.File;
import javax.imageio.ImageIO;

public class PNGUtils {

    public static void guardarPNG(int[][] matriz, String ruta) {
        try {
            int h = matriz.length;
            int w = matriz[0].length;

            BufferedImage img = new BufferedImage(w, h, BufferedImage.TYPE_BYTE_GRAY);

            for (int y = 0; y < h; y++) {
                for (int x = 0; x < w; x++) {
                    int v = matriz[y][x] == 1 ? 255 : 0;  // Blanco/Negro
                    int rgb = (v << 16) | (v << 8) | v;
                    img.setRGB(x, y, rgb);
                }
            }

            File archivo = new File(ruta);

            // Crear carpeta si no existe
            File carpeta = archivo.getParentFile();
            if (carpeta != null && !carpeta.exists())
                carpeta.mkdirs();

            ImageIO.write(img, "png", archivo);

        } catch (Exception e) {
            throw new RuntimeException("Error guardando PNG: " + e.getMessage());
        }
    }
}