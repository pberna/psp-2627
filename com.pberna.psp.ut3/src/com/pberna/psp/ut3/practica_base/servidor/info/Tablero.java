package com.pberna.psp.ut3.practica_base.servidor.info;

public class Tablero {

	private static final int TAMANIO_TABLERO = 3;

	private int tamanioTablero;
	private Casilla casillas[][];
	
	public int getTamanioTablero() {
		return tamanioTablero;
	}

	public Tablero() {
		this(TAMANIO_TABLERO);
	}

	public Tablero(int tamanioTablero) {
		this.tamanioTablero = tamanioTablero;
		casillas = new Casilla[tamanioTablero][tamanioTablero];

		resetTablero();
	}

	private void resetTablero() {
		for (int i = 0; i < casillas.length; i++) {
			for (int j = 0; j < casillas[i].length; j++) {
				casillas [i][j] = Casilla.Libre;
			}
		}
	}	
	
	public boolean esPartidaFinalizada() {
		return false;
	}

}
