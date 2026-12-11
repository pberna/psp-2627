package com.pberna.psp.ut3.practica_base.servidor.info;

public class Partida {
	private Jugador jugador1;
	private Jugador jugador2;
	private Tablero tablero;	
	
	public Partida(Jugador jugador1, Jugador jugador2) {	
		this.jugador1 = jugador1;
		this.jugador2 = jugador2;
		this.tablero = new Tablero();
	}
	
	public boolean esPartidaFinalizada() {
		return tablero.esPartidaFinalizada();
	}
	
}
