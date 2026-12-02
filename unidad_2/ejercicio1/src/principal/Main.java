
package principal;

import java.awt.Color;
import java.awt.image.BufferedImage;
import java.io.File;
import javax.imageio.ImageIO;



public class Main {
    
    
    public static void main(String[] args) {
        
        try {
   
            BufferedImage imagen = ImageIO.read(new File("base.jpg"));

            int ancho = imagen.getWidth();
            int alto = imagen.getHeight();

            BufferedImage cmyk = new BufferedImage(
                ancho, alto, BufferedImage.TYPE_INT_RGB);

            BufferedImage hsv = new BufferedImage(
                ancho, alto, BufferedImage.TYPE_INT_RGB);

          
            for (int y = 0; y < alto; y++) {
                for (int x = 0; x < ancho; x++) {

                    Color color = new Color(imagen.getRGB(x, y));

                    int r = color.getRed();
                    int g = color.getGreen();
                    int b = color.getBlue();

                   
                    double R = r / 255.0;
                    double G = g / 255.0;
                    double B = b / 255.0;

                    double K = 1 - Math.max(R,
                              Math.max(G, B));

                    double C = 0, M = 0, Y = 0;

                    if (K < 1) {
                        C = (1 - R - K) / (1 - K);
                        M = (1 - G - K) / (1 - K);
                        Y = (1 - B - K) / (1 - K);
                    }

               
                    int nuevoR = (int)(255 * (1 - C) * (1 - K));
                    int nuevoG = (int)(255 * (1 - M) * (1 - K));
                    int nuevoB = (int)(255 * (1 - Y) * (1 - K));

                 
                 float[] cmykHSV = Color.RGBtoHSB(
                   nuevoR, nuevoG, nuevoB, null);

                  cmykHSV[1] = cmykHSV[1] * 0.75f;
                  cmykHSV[2] = cmykHSV[2] * 0.95f;

                 int colorFinal = Color.HSBtoRGB(
                 cmykHSV[0], cmykHSV[1], cmykHSV[2]);

                     cmyk.setRGB(x, y, colorFinal);
                     
                     float[] valores = Color.RGBtoHSB(
                    r, g, b, null);


                 valores[1] = Math.min(1.0f,
                 valores[1] * 1.5f);

                   
                    int nuevoColor = Color.HSBtoRGB(
                        valores[0], valores[1], valores[2]);

                    hsv.setRGB(x, y, nuevoColor);
                }
            }

      
            ImageIO.write(cmyk, "jpg",
                new File("resultado_cmyk.jpg"));

            ImageIO.write(hsv, "jpg",
                new File("resultado_hsv.jpg"));

            System.out.println("Proceso terminado correctamente.");
            System.out.println("Imagen CMYK guardada.");
            System.out.println("Imagen HSV guardada.");

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    

        
       
        
    }
 
    
    
}
