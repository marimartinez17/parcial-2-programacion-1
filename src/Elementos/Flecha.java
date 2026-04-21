package Elementos;

import javax.swing.*;
import java.awt.*;

public class Flecha {
    private int x;
    private int y;
    private int width;
    private int height;
    private boolean lanzada;
    private boolean usada;
    private ImageIcon imagen;
    private Jugador jugador;

    public Flecha(Jugador jugador, ImageIcon imagen) {
        this.jugador = jugador;
        this.imagen = imagen;
        this.width = imagen.getIconWidth();
        this.height = imagen.getIconHeight();

        this.x = jugador.getX();
        this.y = jugador.getY() + (jugador.getHeight()/2);

        this.lanzada = false;
    }

    public void moverIzquierda(int delta) {
        this.x -= delta;
    }

    public void moverArriba(int delta) {
        this.y -= delta;
    }

    public void moverAbajo(int delta) {
        this.y += delta;
    }

    public void dibujar(Graphics g) {
        Graphics2D g2d = (Graphics2D) g;
        g2d.drawImage(imagen.getImage(), x, y, width, height, null);
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public boolean isLanzada() {
        return lanzada;
    }

    public void setLanzada(boolean lanzada) {
        this.lanzada = lanzada;
    }

    public boolean isUsada() {
        return usada;
    }

    public void setUsada(boolean usada) {
        this.usada = usada;
    }


}