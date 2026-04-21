import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Pantalla extends JFrame {
    int cantidadLobos;
    Globo[] columnas;
    Timer timer;
    int segundosTranscurridos, scoreNivel;
    JLabel timeLabel;
    Flecha flecha;
    JPanel componentes;

    public Pantalla() {
        // config para la ventana
        setTitle("Ascensor - Game");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(this);
        setResizable(false);
        setSize(600, 600);

        // establecer el timer
        timer = new Timer(120, new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                segundosTranscurridos++;

                int minutos =  segundosTranscurridos / 60;
                int segundos = segundosTranscurridos % 60;

                timeLabel.setText(String.format("%d: %02d", minutos, segundos));
            }
        });
        timer.start();
    }

    // si seg trans es un mult de 25, cae globo de color naranja

    public void iniciarJuego(){

    }

    public void cargarLobos(Globo[] columnas){

    }


}
