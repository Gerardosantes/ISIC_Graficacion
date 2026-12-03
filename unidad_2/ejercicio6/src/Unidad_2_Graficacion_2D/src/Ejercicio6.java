
package Unidad_2_Graficacion_2D.src;

import javax.swing.*;
import java.awt.*;
import java.awt.geom.*;

public class Ejercicio6 extends JFrame {

    private double sx = 1.0, sy = 1.0;
    private JPanel lienzo;
    private JSlider sliderX, sliderY;

    public Ejercicio6() {
        setTitle("Escalamiento No Uniforme - Modificado");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(600, 500);
        setLayout(new BorderLayout());

        lienzo = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);

                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(
                    RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON
                );

                int cx = getWidth() / 2;
                int cy = getHeight() / 2;

              
                g2d.setColor(Color.LIGHT_GRAY);
                g2d.drawLine(cx, 0, cx, getHeight());
                g2d.drawLine(0, cy, getWidth(), cy);

          
                Path2D estrella = new Path2D.Double();

                for (int i = 0; i < 10; i++) {
                    double angulo = Math.PI * i / 5 - Math.PI / 2;
                    double radio = (i % 2 == 0) ? 60 : 25;

                    double x = Math.cos(angulo) * radio;
                    double y = Math.sin(angulo) * radio;

                    if (i == 0) {
                        estrella.moveTo(x, y);
                    } else {
                        estrella.lineTo(x, y);
                    }
                }

                estrella.closePath();

               
                AffineTransform at = new AffineTransform();
                at.translate(cx, cy);
                at.scale(sx, sy);

                Shape figura = at.createTransformedShape(estrella);

             
                g2d.setPaint(new GradientPaint(
                    cx - 60, cy - 60, Color.BLUE,
                    cx + 60, cy + 60, Color.MAGENTA
                ));

                g2d.fill(figura);

                g2d.setColor(Color.BLACK);
                g2d.draw(figura);
            }
        };

       
        JPanel controles = new JPanel(new GridLayout(3, 2, 5, 5));

        sliderX = new JSlider(20, 300, 100);
        sliderY = new JSlider(20, 300, 100);

        sliderX.setMajorTickSpacing(50);
        sliderY.setMajorTickSpacing(50);

        sliderX.setPaintTicks(true);
        sliderY.setPaintTicks(true);

        sliderX.addChangeListener(e -> {
            sx = sliderX.getValue() / 100.0;
            lienzo.repaint();
        });

        sliderY.addChangeListener(e -> {
            sy = sliderY.getValue() / 100.0;
            lienzo.repaint();
        });

        JButton btnRestablecer = new JButton("Restablecer escala");

        btnRestablecer.addActionListener(e -> {
            sliderX.setValue(100);
            sliderY.setValue(100);
            sx = 1.0;
            sy = 1.0;
            lienzo.repaint();
        });

        controles.add(new JLabel("Escala X (Sx):"));
        controles.add(sliderX);
        controles.add(new JLabel("Escala Y (Sy):"));
        controles.add(sliderY);
        controles.add(new JLabel("Configuración:"));
        controles.add(btnRestablecer);

        add(lienzo, BorderLayout.CENTER);
        add(controles, BorderLayout.SOUTH);

        setLocationRelativeTo(null);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() ->
            new Ejercicio6().setVisible(true)
        );
    }
}
