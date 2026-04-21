package Elementos;

import javax.swing.*;
import java.awt.*;
import java.io.Serializable;

public class Jugador implements Serializable {
    private int x, y, width, height;
    private ImageIcon imagen;

    public Jugador(int x, int y, ImageIcon imagen) {
        this.x = x;
        this.y = y;
        this.imagen = imagen;
        this.width = imagen.getIconWidth();
        this.height = imagen.getIconHeight();
    }

    public void dibujar(Graphics g){
        Graphics2D g2d = (Graphics2D) g;
        g2d.drawImage(imagen.getImage(), x, y, width, height, null);
    }

    public void moverArriba(int delta){
        this.y -= delta;
    }

    public void moverAbajo(int delta){
        this.y += delta;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public int getHeight() {
        return height;
    }

    public int getWidth() {
        return width;
    }
}
