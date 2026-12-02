
package transformaciones2d.ejercicio4;

import javax.swing.*;
import java.awt.*;

public class Ejercicio4Sesgado extends JPanel {

    int[] xOrig = {100, 200, 200, 100};
    int[] yOrig = {200, 200, 100, 100};

    double shx = 0.6;
    int yRef = 200;

    JSlider controlSesgado;
    JLabel etiquetaFactor;
    JPanel panelDibujo;

    public Ejercicio4Sesgado() {

        setLayout(new BorderLayout());

     
        controlSesgado = new JSlider(-100, 100, 60);

        controlSesgado.setMajorTickSpacing(50);
        controlSesgado.setMinorTickSpacing(10);
        controlSesgado.setPaintTicks(true);
        controlSesgado.setPaintLabels(true);

        etiquetaFactor = new JLabel(
                "Factor de sesgado: 0.60",
                SwingConstants.CENTER
        );

        controlSesgado.addChangeListener(e -> {
            shx = controlSesgado.getValue() / 100.0;

            etiquetaFactor.setText(
                    String.format("Factor de sesgado: %.2f", shx)
            );

            panelDibujo.repaint();
        });

        
        panelDibujo = new JPanel() {

            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);

                Graphics2D g2 = (Graphics2D) g;

                g2.setRenderingHint(
                        RenderingHints.KEY_ANTIALIASING,
                        RenderingHints.VALUE_ANTIALIAS_ON
                );

                
                g2.setColor(new Color(225, 225, 225));

                for (int x = 0; x < getWidth(); x += 25) {
                    g2.drawLine(x, 0, x, getHeight());
                }

                for (int y = 0; y < getHeight(); y += 25) {
                    g2.drawLine(0, y, getWidth(), y);
                }

                
                g2.setColor(Color.DARK_GRAY);
                g2.setStroke(new BasicStroke(2));
                g2.drawLine(0, yRef, getWidth(), yRef);

             
                g2.setColor(Color.LIGHT_GRAY);
                g2.fillPolygon(xOrig, yOrig, 4);

                g2.setColor(Color.GRAY);
                g2.drawPolygon(xOrig, yOrig, 4);

           
                int[] xShear = new int[4];
                int[] yShear = new int[4];

                for (int i = 0; i < 4; i++) {

                    xShear[i] = (int) Math.round(
                            xOrig[i] + shx * (yRef - yOrig[i])
                    );

                    yShear[i] = yOrig[i];
                }

               
                g2.setColor(new Color(0, 150, 136, 190));
                g2.fillPolygon(xShear, yShear, 4);

                g2.setColor(new Color(0, 90, 80));
                g2.setStroke(new BasicStroke(2));
                g2.drawPolygon(xShear, yShear, 4);

                g2.setColor(Color.BLACK);
                g2.drawString("Figura original: Gris", 15, 25);

                g2.setColor(new Color(0, 120, 110));
                g2.drawString("Figura sesgada: Verde", 15, 45);

                g2.setColor(Color.BLACK);
                g2.drawString(
                        "Referencia horizontal: y = " + yRef,
                        15, 65
                );

                g2.drawString(
                        String.format("Factor shx = %.2f", shx),
                        15, 85
                );
            }
        };

     
        JPanel panelControl = new JPanel(new BorderLayout());

        panelControl.add(etiquetaFactor, BorderLayout.NORTH);
        panelControl.add(controlSesgado, BorderLayout.CENTER);

        add(panelDibujo, BorderLayout.CENTER);
        add(panelControl, BorderLayout.SOUTH);
    }

    public static void main(String[] args) {

        JFrame frame = new JFrame(
                "Sesgado Horizontal 2D - Nivel Interactivo"
        );

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        frame.add(new Ejercicio4Sesgado());

        frame.setSize(500, 420);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
