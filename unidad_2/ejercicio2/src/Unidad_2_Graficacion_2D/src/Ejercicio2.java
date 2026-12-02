
package Unidad_2_Graficacion_2D.src;

import javax.swing.*;
import java.awt.*;

public class Ejercicio2 extends JPanel {

    int[] xOrig = {80, 160, 160, 80};
    int[] yOrig = {80, 80, 130, 130};

    double sx = 1.8, sy = 1.8;

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Original
        g.setColor(Color.BLUE);
        g.drawPolygon(xOrig, yOrig, 4);
        g.drawString("Original", 80, 75);

        // Escalamiento respecto al origen (0,0)
        int[] xOrigen = new int[4];
        int[] yOrigen = new int[4];

        for (int i = 0; i < 4; i++) {
            xOrigen[i] = (int) (xOrig[i] * sx);
            yOrigen[i] = (int) (yOrig[i] * sy);
        }

        g.setColor(Color.RED);
        g.drawPolygon(xOrigen, yOrigen, 4);
        g.drawString("Respecto a (0,0)", xOrigen[0], yOrigen[0] - 5);

        // Escalamiento respecto al centroide
        int xf = 120, yf = 105;
        int[] xFijo = new int[4];
        int[] yFijo = new int[4];

        for (int i = 0; i < 4; i++) {
            xFijo[i] = (int) (xf + (xOrig[i] - xf) * sx);
            yFijo[i] = (int) (yf + (yOrig[i] - yf) * sy);
        }

        g.setColor(new Color(39, 174, 96));
        g.drawPolygon(xFijo, yFijo, 4);
        g.drawString("Respecto al centro", xFijo[0], yFijo[2] + 15);

        // Segunda modificación: Nuevo escalamiento
        double nuevoS = 1.3;
        int[] xNuevo = new int[4];
        int[] yNuevo = new int[4];

        for (int i = 0; i < 4; i++) {
            xNuevo[i] = (int) (120 + (xOrig[i] - 120) * nuevoS);
            yNuevo[i] = (int) (105 + (yOrig[i] - 105) * nuevoS);
        }

        g.setColor(Color.MAGENTA);
        g.drawPolygon(xNuevo, yNuevo, 4);
        g.drawString("Nuevo escalamiento", xNuevo[0], yNuevo[0] - 5);
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Escalamiento 2D - Modificado");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.add(new Ejercicio2());
        frame.setSize(650, 550);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
