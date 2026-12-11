package vista;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionAdapter;
import javax.swing.JPanel;
import modelo.EvaluadorMatematico;

public class PanelPlanoCartesiano extends JPanel {

    private String expresion = "sin(x)";
    private double variableA = 5.0;
    private EvaluadorMatematico.Complejo ultimoAns = new EvaluadorMatematico.Complejo(0, 0);

    private double xMin = -10.0;
    private double xMax = 10.0;
    private double yMin = -6.0;
    private double yMax = 6.0;

    private int mouseX = -1;
    private int mouseY = -1;
    private int dragStartX = 0;
    private int dragStartY = 0;

    public PanelPlanoCartesiano() {
        setBackground(new Color(22, 24, 28));
        setCursor(new Cursor(Cursor.HAND_CURSOR));

        addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                dragStartX = e.getX();
                dragStartY = e.getY();
                setCursor(new Cursor(Cursor.MOVE_CURSOR));
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                setCursor(new Cursor(Cursor.HAND_CURSOR));
            }

            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) {
                    restablecerVista();
                }
            }
        });

        addMouseMotionListener(new MouseMotionAdapter() {
            @Override
            public void mouseDragged(MouseEvent e) {
                int ancho = getWidth();
                int alto = getHeight();
                if (ancho <= 0 || alto <= 0) return;

                double dx = (e.getX() - dragStartX) * ((xMax - xMin) / ancho);
                double dy = (e.getY() - dragStartY) * ((yMax - yMin) / alto);

                xMin -= dx;
                xMax -= dx;
                yMin += dy;
                yMax += dy;

                dragStartX = e.getX();
                dragStartY = e.getY();
                mouseX = e.getX();
                mouseY = e.getY();
                repaint();
            }

            @Override
            public void mouseMoved(MouseEvent e) {
                mouseX = e.getX();
                mouseY = e.getY();
                repaint();
            }
        });

        addMouseWheelListener(e -> {
            int ancho = getWidth();
            int alto = getHeight();
            if (ancho <= 0 || alto <= 0) return;

            double mouseMathX = aValorX(e.getX(), ancho);
            double mouseMathY = aValorY(e.getY(), alto);
            double factor = (e.getWheelRotation() < 0) ? 0.85 : 1.15;

            xMin = mouseMathX + (xMin - mouseMathX) * factor;
            xMax = mouseMathX + (xMax - mouseMathX) * factor;
            yMin = mouseMathY + (yMin - mouseMathY) * factor;
            yMax = mouseMathY + (yMax - mouseMathY) * factor;

            repaint();
        });
    }

    public void graficarFuncion(String expresion, double variableA, EvaluadorMatematico.Complejo ultimoAns) {
        this.expresion = expresion;
        this.variableA = variableA;
        this.ultimoAns = ultimoAns;
        repaint();
    }

    public void aplicarZoom(double factor) {
        double centroX = (xMin + xMax) / 2.0;
        double centroY = (yMin + yMax) / 2.0;
        xMin = centroX + (xMin - centroX) * factor;
        xMax = centroX + (xMax - centroX) * factor;
        yMin = centroY + (yMin - centroY) * factor;
        yMax = centroY + (yMax - centroY) * factor;
        repaint();
    }

    public void restablecerVista() {
        xMin = -10.0;
        xMax = 10.0;
        yMin = -6.0;
        yMax = 6.0;
        repaint();
    }

    private int aPixelX(double x, int ancho) {
        return (int) Math.round(((x - xMin) / (xMax - xMin)) * ancho);
    }

    private int aPixelY(double y, int alto) {
        return (int) Math.round(alto - ((y - yMin) / (yMax - yMin)) * alto);
    }

    private double aValorX(int px, int ancho) {
        return xMin + ((double) px / ancho) * (xMax - xMin);
    }

    private double aValorY(int py, int alto) {
        return yMin + ((double) (alto - py) / alto) * (yMax - yMin);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        int ancho = getWidth();
        int alto = getHeight();
        if (ancho <= 0 || alto <= 0) return;

        g2.setColor(new Color(38, 41, 48));
        g2.setStroke(new BasicStroke(1f));
        g2.setFont(new Font("Segoe UI", Font.PLAIN, 11));

        double paso = calcularPasoCuadricula(xMax - xMin);

        for (double x = Math.ceil(xMin / paso) * paso; x <= xMax; x += paso) {
            int px = aPixelX(x, ancho);
            g2.drawLine(px, 0, px, alto);
        }
        for (double y = Math.ceil(yMin / paso) * paso; y <= yMax; y += paso) {
            int py = aPixelY(y, alto);
            g2.drawLine(0, py, ancho, py);
        }

        int ejeYpx = aPixelX(0, ancho);
        int ejeXpx = aPixelY(0, alto);

        g2.setColor(new Color(130, 135, 145));
        g2.setStroke(new BasicStroke(1.6f));
        if (ejeYpx >= 0 && ejeYpx <= ancho) g2.drawLine(ejeYpx, 0, ejeYpx, alto);
        if (ejeXpx >= 0 && ejeXpx <= alto) g2.drawLine(0, ejeXpx, ancho, ejeXpx);

        g2.setColor(new Color(170, 175, 185));
        for (double x = Math.ceil(xMin / paso) * paso; x <= xMax; x += paso) {
            if (Math.abs(x) > 1e-6) {
                int px = aPixelX(x, ancho);
                int pyTexto = Math.min(Math.max(ejeXpx + 14, 14), alto - 6);
                g2.drawString(formatearEje(x), px + 3, pyTexto);
            }
        }
        for (double y = Math.ceil(yMin / paso) * paso; y <= yMax; y += paso) {
            if (Math.abs(y) > 1e-6) {
                int py = aPixelY(y, alto);
                int pxTexto = Math.min(Math.max(ejeYpx + 5, 5), ancho - 32);
                g2.drawString(formatearEje(y), pxTexto, py - 3);
            }
        }

        if (expresion != null && !expresion.trim().isEmpty()) {
            g2.setColor(new Color(100, 210, 255));
            g2.setStroke(new BasicStroke(2.2f));

            Integer pxAnterior = null;
            Integer pyAnterior = null;

            for (int px = 0; px < ancho; px++) {
                double x = aValorX(px, ancho);
                try {
                    EvaluadorMatematico.Complejo res =
                            EvaluadorMatematico.evaluar(expresion, ultimoAns, variableA, x);

                    if (res.esReal() && !Double.isNaN(res.re) && !Double.isInfinite(res.re)) {
                        int py = aPixelY(res.re, alto);

                        if (pxAnterior != null && pyAnterior != null && Math.abs(py - pyAnterior) < alto / 2) {
                            g2.drawLine(pxAnterior, pyAnterior, px, py);
                        }
                        pxAnterior = px;
                        pyAnterior = py;
                    } else {
                        pxAnterior = null;
                        pyAnterior = null;
                    }
                } catch (Exception ex) {
                    pxAnterior = null;
                    pyAnterior = null;
                }
            }
        }

        if (mouseX >= 0 && mouseY >= 0) {
            double cx = aValorX(mouseX, ancho);
            double cy = aValorY(mouseY, alto);
            g2.setColor(new Color(32, 34, 38, 220));
            g2.fillRoundRect(10, 10, 155, 26, 8, 8);
            g2.setColor(Color.WHITE);
            g2.setFont(new Font("Segoe UI", Font.BOLD, 12));
            g2.drawString(String.format("x: %.2f   y: %.2f", cx, cy), 18, 27);
        }
    }

    private double calcularPasoCuadricula(double rango) {
        if (rango <= 2.5) return 0.25;
        if (rango <= 6) return 0.5;
        if (rango <= 15) return 1.0;
        if (rango <= 40) return 2.0;
        if (rango <= 100) return 5.0;
        return 10.0;
    }

    private String formatearEje(double val) {
        return (Math.abs(val - Math.round(val)) < 1e-6)
                ? String.valueOf((long) Math.round(val))
                : String.format("%.2f", val);
    }
}