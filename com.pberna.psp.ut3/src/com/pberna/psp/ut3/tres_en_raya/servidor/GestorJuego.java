package com.pberna.psp.ut3.tres_en_raya.servidor;

import java.util.LinkedList;
import java.util.List;

public class GestorJuego {
	private List<Jugador> listaJugadoresConectados;
	private List<Partida> listaPartidas;
	private Ranking rankingJugadores;
	
	public GestorJuego() {
		listaJugadoresConectados = new LinkedList<Jugador>();
		listaPartidas = new LinkedList<Partida>();
		rankingJugadores = new Ranking();
	}
	

}
