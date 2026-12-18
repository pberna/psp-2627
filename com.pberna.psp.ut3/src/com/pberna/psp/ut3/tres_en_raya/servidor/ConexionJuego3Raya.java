package com.pberna.psp.ut3.tres_en_raya.servidor;

import java.net.Socket;

public class ConexionJuego3Raya extends Thread {

	private GestorJuego gestorJuego;
	
	public ConexionJuego3Raya(Socket socket, GestorJuego gestorJuego) {
		this.gestorJuego = gestorJuego;
	}
	
	@Override
	public void run() {
		
	}

}
