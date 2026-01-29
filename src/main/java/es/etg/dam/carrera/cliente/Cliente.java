package es.etg.dam.carrera.cliente;



import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class Cliente {

    public static void main(String[] args) throws Exception {
        try (Socket socket = new Socket("localhost", 8080)) {
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            
            out.println(args[0]); // nombre del jugador por argumento
            
            System.out.println(in.readLine()); // OK
            
            System.out.println(in.readLine()); // HAS GANADO / HAS PERDIDO
        }
    }
}
