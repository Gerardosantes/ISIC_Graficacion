
package Unidad_2_Graficacion_2D.src;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.AffineTransform;
import java.awt.geom.Path2D;

public class Ejercicio8 extends JPanel implements MouseMotionListener {

    private double shx = 0.5;
    private double shy = 0.0;

    public Ejercicio8() {
        addMouseMotionListener(this);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(
            RenderingHints.KEY_ANTIALIASING,
            RenderingHints.VALUE_ANTIALIAS_ON
        );

        int origenX = getWidth() / 2;
        int origenY = getHeight() / 2 + 50;

        // Suelo
        g2d.setColor(Color.LIGHT_GRAY);
        g2d.drawLine(0, origenY, getWidth(), origenY);

       
        Path2D casa = new Path2D.Double();

        casa.moveTo(-60, -100);
        casa.lineTo(0, -160);
        casa.lineTo(60, -100);
        casa.lineTo(60, 0);
        casa.lineTo(-60, 0);
        casa.closePath();

       
        AffineTransform atSombra = new AffineTransform();
        atSombra.translate(origenX, origenY);
        atSombra.shear(shx, 0);
        atSombra.scale(1.0, 0.4);

        g2d.setColor(new Color(50, 50, 50, 90));
        g2d.fill(atSombra.createTransformedShape(casa));

       
        AffineTransform atCasa = new AffineTransform();
        atCasa.translate(origenX, origenY);
        atCasa.shear(shx, shy);

        Shape casaTransformada =
            atCasa.createTransformedShape(casa);

        
        g2d.setColor(new Color(230, 126, 34));
        g2d.fill(casaTransformada);

        g2d.setColor(Color.BLACK);
        g2d.draw(casaTransformada);

     
        AffineTransform atDetalles = new AffineTransform();
        atDetalles.translate(origenX, origenY);
        atDetalles.shear(shx, shy);

        Graphics2D detalles = (Graphics2D) g2d.create();
        detalles.transform(atDetalles);

 
        Path2D techo = new Path2D.Double();
        techo.moveTo(-60, -100);
        techo.lineTo(0, -160);
        techo.lineTo(60, -100);
        techo.closePath();

        detalles.setColor(new Color(192, 57, 43));
        detalles.fill(techo);
        detalles.setColor(Color.BLACK);
        detalles.draw(techo);

   
        detalles.setColor(new Color(52, 152, 219));
        detalles.fillRect(-45, -85, 25, 25);
        detalles.fillRect(20, -85, 25, 25);

      
        detalles.setColor(new Color(101, 67, 33));
        detalles.fillRect(-15, -55, 30, 55);

        detalles.dispose();

      
        g2d.setColor(Color.BLACK);
        g2d.setFont(new Font("SansSerif", Font.BOLD, 14));

        g2d.drawString(
            String.format("Sesgado X: %.2f", shx),
            20, 25
        );

        g2d.drawString(
            String.format("Sesgado Y: %.2f", shy),
            20, 45
        );

        g2d.drawString(
            "Mueve el raton para deformar la casa",
            20, 65
        );
    }

    @Override
    public void mouseMoved(MouseEvent e) {

        shx = (e.getX() - getWidth() / 2.0) / 150.0;
        shy = (e.getY() - getHeight() / 2.0) / 300.0;

        repaint();
    }

    @Override
    public void mouseDragged(MouseEvent e) {}

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            JFrame frame = new JFrame(
                "Ejercicio 8 - Sesgado de una Casa 2D"
            );

            Ejercicio8 panel = new Ejercicio8();

            JButton reiniciar = new JButton("Restablecer sesgado");

            reiniciar.addActionListener(e -> {
                panel.shx = 0.5;
                panel.shy = 0.0;
                panel.repaint();
            });

            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setLayout(new BorderLayout());

            frame.add(panel, BorderLayout.CENTER);
            frame.add(reiniciar, BorderLayout.SOUTH);

            frame.setSize(650, 450);
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}
