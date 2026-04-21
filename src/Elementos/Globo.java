package Elementos;

import Pantallas.Constantes;

import javax.swing.*;
import java.awt.*;

public class Globo{
    private int x, y;
    private int width, height;
    private boolean reventado;
    private boolean desaparece;
    private ImageIcon imagen;
    private int puntos;


    public Globo(int x, int y, int puntos, ImageIcon imagen) {
        this.x = x;
        this.y = y;
        this.puntos = puntos;
        this.width = imagen.getIconWidth();
        this.height = imagen.getIconHeight();
        this.imagen = imagen;
        this.reventado = false;
        this.desaparece = false;
    }

    public void dibujar(Graphics g){
        Graphics2D g2d = (Graphics2D) g;
        g2d.drawImage(imagen.getImage(), x, y, width, height, null);
    }

    public void caerGlobo(int delta){
        y += delta;
    }

    public boolean isCaido(){
        return !reventado && getY() > Constantes.ALTO;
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

    public ImageIcon getImagen() {
        return imagen;
    }

    public boolean isReventado() {
        return reventado;
    }

    public void setReventado(boolean reventado) {
        this.reventado = reventado;
    }

    public boolean isDesaparecido() {
        return desaparece;
    }

    public void setDesaparece(boolean desaparece) {
        this.desaparece = desaparece;
    }

    public int getPuntos() {
        return this.puntos;
    }


}
