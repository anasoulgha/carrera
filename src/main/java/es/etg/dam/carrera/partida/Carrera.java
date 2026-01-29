package es.etg.dam.carrera.partida;



import java.io.PrintWriter;
import java.util.Random;

public class Carrera implements Runnable {

    private Jugador[] jugadores;
    private final int puntosMax = 100;
    private Random random = new Random();

    public Carrera(Jugador[] jugadores) {
        this.jugadores = jugadores;
    }

    @Override
    public void run() {
        boolean fin = false;
        Jugador ganador = null;

        while (!fin) {
            for (Jugador j : jugadores) {

                int avance = random.nextInt(10) + 1; // random aquí
                j.sumar(avance);

                if (j.hasGanado(puntosMax)) {
                    ganador = j;
                    fin = true;
                    break;
                }
            }

            try {
                Thread.sleep(200); // opcional, para que la carrera no sea instantánea
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        notificar(ganador);
    }

    private void notificar(Jugador ganador) {
        for (Jugador j : jugadores) {
            try {
                PrintWriter out = new PrintWriter(j.getConexion().getOutputStream(), true);

                if (j == ganador) {
                    out.println("HAS GANADO");
                } else {
                    out.println("HAS PERDIDO");
                }

            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
