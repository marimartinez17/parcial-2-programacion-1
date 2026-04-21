import Pantallas.Partida;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Pantalla extends JFrame {
    private Timer timer;
    private JLabel timerLbl;
    private JPanel timerPanel;
    private Partida partida;
    private int segundosRestantes;

    public Pantalla() {
        Partida p = new Partida();

        setTitle("Monos y globos");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(this);
        setResizable(false);
        setSize(600, 600);
        setBackground(Color.blue);
        setLayout(new BorderLayout());

        timerLbl.setHorizontalAlignment(JLabel.CENTER);

        setVisible(true);

        // inicializar timer
        this.timer = new Timer(1000, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                segundosRestantes--;
                int min = segundosRestantes / 60;
                int seg = segundosRestantes % 60;
                timerLbl.setText(String.format("%02d:%02d",min,seg));

                repaint();

                if (segundosRestantes <= 0) {
                    timer.stop();
                    JOptionPane.showMessageDialog(Ventana.this, "¡Tiempo agotado!");

                }
            }
        });
        timer.start();

        timerPanel.setSize(Constantes.ANCHO_CASILLA*tablero.getMatriz().length, 40);
        timerPanel.add(timerLbl, BorderLayout.CENTER);
        add(timerPanel, BorderLayout.NORTH);
        add(tablero, BorderLayout.CENTER);
        pack();

        inicializarVentana(Constantes.ANCHO_CASILLA*tablero.getMatriz().length,Constantes.ALTO_CASILLA * tablero.getMatriz().length + 40);

        setVisible(true);
    }
}
