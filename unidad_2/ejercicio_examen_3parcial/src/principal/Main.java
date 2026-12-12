

package principal;

import javax.swing.*;
import java.awt.*;
import java.awt.geom.AffineTransform;

public class Main extends JPanel {

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g;

       
        g2.setColor(Color.decode("#0A192F"));
        g2.fillRect(0, 0, 500, 500);

   
        int[] x = {250, 320, 250, 180};
        int[] y = {100, 200, 300, 200};

        g2.setColor(new Color(0, 255, 255));
        g2.fillPolygon(x, y, 4);

       
        g2.setColor(Color.WHITE);
        g2.setStroke(new BasicStroke(2));
        g2.drawOval(130, 80, 240, 240);

       
        g2.setColor(Color.ORANGE);
        g2.fillRect(40, 40, 40, 40);

  
        AffineTransform transformacion = new AffineTransform();
        transformacion.translate(300, 0);
        transformacion.scale(0.5, 0.5);

        Shape cuadrado = transformacion.createTransformedShape(
            new Rectangle(40, 40, 40, 40)
        );

        g2.setColor(Color.GREEN);
        g2.fill(cuadrado);

     
        g2.setColor(Color.YELLOW);
        g2.setFont(new Font("Arial", Font.BOLD, 16));
        g2.drawString("24ISICM011", 20, 480);
    }

    public static void main(String[] args) {
        JFrame ventana = new JFrame("Primitivas y Transformaciones 2D");
        ventana.add(new Main());
        ventana.setSize(516, 539);
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ventana.setLocationRelativeTo(null);
        ventana.setResizable(false);
        ventana.setVisible(true);
    }
}
