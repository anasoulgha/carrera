package es.etg.dam.carrera.servidor;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.ServerSocket;
import java.net.Socket;

import es.etg.dam.carrera.partida.Carrera;
import es.etg.dam.carrera.partida.Jugador;

public class Servidor {

    public static void main(String[] args) {
        final int PUERTO = 8080;

        try (ServerSocket server = new ServerSocket(PUERTO)) {

            Jugador[] jugadores = new Jugador[4];
            int contador = 0;

            System.out.println("Servidor esperando jugadores...");

            while (contador < 4) {

                Socket socket = server.accept();
                BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));

                String nombre = in.readLine();

                
                Jugador jugador = new Jugador(nombre, 0, socket);
                jugadores[contador] = jugador;

                socket.getOutputStream().write("OK\n".getBytes());

                System.out.println("Jugador conectado: " + nombre);
                contador++;
            }

            System.out.println("Comienza la carrera...");
            Thread hiloCarrera = new Thread(new Carrera(jugadores));
            hiloCarrera.start();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

