package es.etg.dam.carrera.partida;

import java.net.Socket;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Jugador {

    protected String Nombre;
    protected int Puntos;
    protected Socket Socket;

    public void sumar(int p) {
        this.Puntos += p;
    }

    public boolean hasGanado(int puntosMax) {
        return this.Puntos >= puntosMax;
    }
}
