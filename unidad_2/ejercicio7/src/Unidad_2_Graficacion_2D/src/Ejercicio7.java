
package Unidad_2_Graficacion_2D.src;

import javax.swing.*;
import java.awt.*;
import java.awt.geom.AffineTransform;

public class Ejercicio7 extends JFrame {

    private double theta1 = -30;
    private double theta2 = 45;

    private JPanel canvas;
    private JSlider s1, s2;

    public Ejercicio7() {

        setTitle("Brazo Robotico - Rotacion Jerarquica 2D");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(650, 500);
        setLayout(new BorderLayout());

        canvas = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);

                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(
                    RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON
                );

                int baseX = getWidth() / 2;
                int baseY = getHeight() - 100;

                int largoBrazo = 130;
                int largoAntebrazo = 100;

                // Base del robot
                g2d.setColor(Color.DARK_GRAY);
                g2d.fillRoundRect(baseX - 50, baseY, 100, 25, 10, 10);

                AffineTransform inicial = g2d.getTransform();

                // Hombro
                g2d.translate(baseX, baseY);
                g2d.rotate(Math.toRadians(theta1));

                g2d.setColor(new Color(52, 152, 219));
                g2d.fillRoundRect(0, -15, largoBrazo, 30, 15, 15);

                // Detalles del brazo
                g2d.setColor(Color.WHITE);
                g2d.fillOval(20, -5, 10, 10);
                g2d.fillOval(90, -5, 10, 10);

                // Articulacion del hombro
                g2d.setColor(Color.BLACK);
                g2d.fillOval(-10, -10, 20, 20);

                // Codo: hereda la rotacion del hombro
                g2d.translate(largoBrazo, 0);
                g2d.rotate(Math.toRadians(theta2));

                g2d.setColor(new Color(46, 204, 113));
                g2d.fillRoundRect(0, -12, largoAntebrazo, 24, 12, 12);

                // Detalles del antebrazo
                g2d.setColor(Color.WHITE);
                g2d.fillOval(25, -4, 8, 8);
                g2d.fillOval(65, -4, 8, 8);

                // Articulacion del codo
                g2d.setColor(Color.RED);
                g2d.fillOval(-9, -9, 18, 18);

                // Pinza robotica
                g2d.translate(largoAntebrazo, 0);

                g2d.setColor(Color.ORANGE);
                g2d.fillOval(-7, -7, 14, 14);

                g2d.setColor(Color.BLACK);
                g2d.setStroke(new BasicStroke(5));

                g2d.drawLine(0, -5, 20, -20);
                g2d.drawLine(0, 5, 20, 20);

                // Restaurar transformacion
                g2d.setTransform(inicial);
            }
        };

        // Controles
        JPanel sliders = new JPanel(new GridLayout(3, 2, 5, 5));

        s1 = new JSlider(-180, 0, -30);
        s2 = new JSlider(-150, 150, 45);

        s1.setMajorTickSpacing(30);
        s2.setMajorTickSpacing(50);

        s1.setPaintTicks(true);
        s2.setPaintTicks(true);

        s1.addChangeListener(e -> {
            theta1 = s1.getValue();
            canvas.repaint();
        });

        s2.addChangeListener(e -> {
            theta2 = s2.getValue();
            canvas.repaint();
        });

        JButton reiniciar = new JButton("Restablecer angulos");

        reiniciar.addActionListener(e -> {
            s1.setValue(-30);
            s2.setValue(45);
            theta1 = -30;
            theta2 = 45;
            canvas.repaint();
        });

        sliders.add(new JLabel("Angulo del hombro:"));
        sliders.add(s1);

        sliders.add(new JLabel("Angulo del codo:"));
        sliders.add(s2);

        sliders.add(new JLabel("Configuracion:"));
        sliders.add(reiniciar);

        add(canvas, BorderLayout.CENTER);
        add(sliders, BorderLayout.SOUTH);

        setLocationRelativeTo(null);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() ->
            new Ejercicio7().setVisible(true)
        );
    }
}
