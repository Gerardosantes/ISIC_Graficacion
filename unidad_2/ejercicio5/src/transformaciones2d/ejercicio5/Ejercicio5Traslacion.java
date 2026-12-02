
package transformaciones2d.ejercicio5;

import javax.swing.*;
import java.awt.*;
import java.awt.geom.*;
import java.awt.event.*;
import java.util.ArrayList;

public class Ejercicio5Traslacion extends JPanel {

    private double posX = 300;
    private double posY = 200;

    private final double PASO = 15.0;

    private ArrayList<Point2D.Double> historial =
            new ArrayList<>();

    private JPanel panelDibujo;
    private JLabel etiquetaPosicion;

    public Ejercicio5Traslacion() {

        setLayout(new BorderLayout());

        historial.add(new Point2D.Double(posX, posY));

      
        panelDibujo = new JPanel() {

            @Override
            protected void paintComponent(Graphics g) {

                super.paintComponent(g);

                Graphics2D g2d = (Graphics2D) g;

                g2d.setRenderingHint(
                        RenderingHints.KEY_ANTIALIASING,
                        RenderingHints.VALUE_ANTIALIAS_ON
                );

                
                g2d.setColor(new Color(225, 225, 225));

                for (int x = 0; x < getWidth(); x += 25) {
                    g2d.drawLine(x, 0, x, getHeight());
                }

                for (int y = 0; y < getHeight(); y += 25) {
                    g2d.drawLine(0, y, getWidth(), y);
                }

                
                g2d.setColor(Color.GRAY);
                g2d.drawLine(0, getHeight() / 2,
                        getWidth(), getHeight() / 2);

                g2d.drawLine(getWidth() / 2, 0,
                        getWidth() / 2, getHeight());

                
                g2d.setColor(new Color(150, 150, 150, 120));

                for (Point2D.Double p : historial) {

                    AffineTransform rastro =
                            AffineTransform.getTranslateInstance(
                                    p.x, p.y
                            );

                    g2d.draw(
                            rastro.createTransformedShape(crearNave())
                    );
                }

            
                AffineTransform transform =
                        new AffineTransform();

                transform.translate(posX, posY);

                Shape naveTransformada =
                        transform.createTransformedShape(crearNave());

            
                g2d.setColor(new Color(52, 152, 219));
                g2d.fill(naveTransformada);

                g2d.setColor(Color.BLUE);
                g2d.setStroke(new BasicStroke(2));
                g2d.draw(naveTransformada);

                g2d.setColor(Color.BLACK);

                g2d.drawString(
                        "Traslacion 2D - Usa las flechas",
                        15, 25
                );

                g2d.drawString(
                        "Posicion: (" + (int) posX +
                        ", " + (int) posY + ")",
                        15, 45
                );
            }
        };

       
        configurarTeclas();

        add(panelDibujo, BorderLayout.CENTER);

   
        JPanel panelInferior = new JPanel();

        etiquetaPosicion = new JLabel(
                "Posicion actual: (300, 200)"
        );

        
        JButton botonReiniciar =
                new JButton("Reiniciar movimiento");

        botonReiniciar.addActionListener(e -> {

            posX = 300;
            posY = 200;

            historial.clear();

            historial.add(
                    new Point2D.Double(posX, posY)
            );

            actualizarPantalla();
        });

        panelInferior.add(etiquetaPosicion);
        panelInferior.add(botonReiniciar);

        add(panelInferior, BorderLayout.SOUTH);
    }

  
    private Shape crearNave() {

        Path2D nave = new Path2D.Double();

        nave.moveTo(0, -25);
        nave.lineTo(20, 20);
        nave.lineTo(0, 10);
        nave.lineTo(-20, 20);
        nave.closePath();

        return nave;
    }

   
    private void configurarTeclas() {

        String[] direcciones = {
            "UP", "DOWN", "LEFT", "RIGHT"
        };

        int[] teclas = {
            KeyEvent.VK_UP,
            KeyEvent.VK_DOWN,
            KeyEvent.VK_LEFT,
            KeyEvent.VK_RIGHT
        };

        for (int i = 0; i < teclas.length; i++) {

            final int tecla = teclas[i];

            panelDibujo.getInputMap(
                    JComponent.WHEN_IN_FOCUSED_WINDOW
            ).put(
                    KeyStroke.getKeyStroke(tecla, 0),
                    direcciones[i]
            );

            panelDibujo.getActionMap().put(
                    direcciones[i],
                    new AbstractAction() {

                @Override
                public void actionPerformed(ActionEvent e) {
                    moverNave(tecla);
                }
            });
        }
    }

    private void moverNave(int tecla) {

        double nuevaX = posX;
        double nuevaY = posY;

        switch (tecla) {

            case KeyEvent.VK_UP:
                nuevaY -= PASO;
                break;

            case KeyEvent.VK_DOWN:
                nuevaY += PASO;
                break;

            case KeyEvent.VK_LEFT:
                nuevaX -= PASO;
                break;

            case KeyEvent.VK_RIGHT:
                nuevaX += PASO;
                break;
        }

        
        nuevaX = Math.max(25,
                Math.min(panelDibujo.getWidth() - 25, nuevaX));

        nuevaY = Math.max(25,
                Math.min(panelDibujo.getHeight() - 25, nuevaY));

        posX = nuevaX;
        posY = nuevaY;

        historial.add(
                new Point2D.Double(posX, posY)
        );

        actualizarPantalla();
    }

    private void actualizarPantalla() {

        etiquetaPosicion.setText(
                "Posicion actual: (" +
                (int) posX + ", " + (int) posY + ")"
        );

        panelDibujo.repaint();
    }

    public static void main(String[] args) {

        JFrame frame = new JFrame(
                "Sistema de Traslacion 2D Interactivo"
        );

        frame.setDefaultCloseOperation(
                JFrame.EXIT_ON_CLOSE
        );

        frame.add(new Ejercicio5Traslacion());

        frame.setSize(650, 500);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
