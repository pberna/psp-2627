package com.pberna.psp.ut3.tres_en_raya.servidor;

public class Partida {
	private Jugador jugador1;
	private Jugador jugador2;	
	private EstadoPartida estado;
	private ResultadoPartida resultado;
	private Tablero tablero;
	
	
	public Partida(Jugador jugadorCreadorPartida) {	
		this.jugador1 = jugadorCreadorPartida;
		jugador2 = null;
		estado =  EstadoPartida.Creada;
		resultado = ResultadoPartida.Empate;
		tablero = new Tablero();
	}
	
	
	
}
