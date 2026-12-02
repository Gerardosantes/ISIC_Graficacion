
package Unidad_2_Graficacion_2D.src;

import javax.swing.*;
import java.awt.*;

public class Ejercicio3 extends JPanel {

    int[] xOrig = {200, 320, 320, 200};
    int[] yOrig = {180, 180, 210, 210};

    int xp = 200, yp = 195;
    double anguloGrados = 45.0;

    JSlider controlAngulo;
    JLabel etiquetaAngulo;

    JPanel panelDibujo;

    public Ejercicio3() {
        setLayout(new BorderLayout());

        // Modificacion 1: Control deslizante del angulo
        controlAngulo = new JSlider(0, 360, 45);
        etiquetaAngulo = new JLabel("Rotacion: 45 grados",
                SwingConstants.CENTER);

        controlAngulo.addChangeListener(e -> {
            anguloGrados = controlAngulo.getValue();
            etiquetaAngulo.setText(
                    "Rotacion: " + (int) anguloGrados + " grados"
            );
            panelDibujo.repaint();
        });

        // Panel para dibujar
        panelDibujo = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);

                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(
                        RenderingHints.KEY_ANTIALIASING,
                        RenderingHints.VALUE_ANTIALIAS_ON
                );

                // Modificacion 2: Cuadricula de fondo
                g2.setColor(new Color(220, 220, 220));

                for (int x = 0; x < getWidth(); x += 25) {
                    g2.drawLine(x, 0, x, getHeight());
                }

                for (int y = 0; y < getHeight(); y += 25) {
                    g2.drawLine(0, y, getWidth(), y);
                }

                // Ejes de coordenadas
                g2.setColor(Color.BLACK);
                g2.drawLine(0, yp, getWidth(), yp);
                g2.drawLine(xp, 0, xp, getHeight());

                // Dibujar figura original
                g2.setColor(Color.GRAY);
                g2.setStroke(new BasicStroke(2));
                g2.drawPolygon(xOrig, yOrig, 4);

                // Calcular rotacion
                double rad = Math.toRadians(anguloGrados);
                double cos = Math.cos(rad);
                double sin = Math.sin(rad);

                int[] xRot = new int[4];
                int[] yRot = new int[4];

                for (int i = 0; i < 4; i++) {
                    int dx = xOrig[i] - xp;
                    int dy = yOrig[i] - yp;

                    xRot[i] = (int) Math.round(
                            xp + (dx * cos - dy * sin)
                    );

                    yRot[i] = (int) Math.round(
                            yp + (dx * sin + dy * cos)
                    );
                }

                // Modificacion 3: Figura rotada con nuevo estilo
                g2.setColor(new Color(46, 134, 193));
                g2.fillPolygon(xRot, yRot, 4);

                g2.setColor(new Color(20, 70, 120));
                g2.setStroke(new BasicStroke(2));
                g2.drawPolygon(xRot, yRot, 4);

                // Dibujar punto pivote
                g2.setColor(Color.RED);
                g2.fillOval(xp - 5, yp - 5, 10, 10);

                g2.setColor(Color.BLACK);
                g2.drawString(
                        "Pivote: (" + xp + "," + yp + ")",
                        15, 20
                );

                g2.drawString(
                        "Figura original: Gris",
                        15, 40
                );

                g2.drawString(
                        "Figura rotada: Azul",
                        15, 60
                );
            }
        };

        add(panelDibujo, BorderLayout.CENTER);

        JPanel panelControl = new JPanel(new BorderLayout());
        panelControl.add(etiquetaAngulo, BorderLayout.NORTH);
        panelControl.add(controlAngulo, BorderLayout.CENTER);

        add(panelControl, BorderLayout.SOUTH);
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame(
                "Ejercicio 3 - Rotacion 2D Modificada"
        );

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.add(new Ejercicio3());
        frame.setSize(500, 450);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
