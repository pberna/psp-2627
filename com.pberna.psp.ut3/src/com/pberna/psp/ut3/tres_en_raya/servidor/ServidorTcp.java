package com.pberna.psp.ut3.tres_en_raya.servidor;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class ServidorTcp extends Thread {
	
	private static final int PUERTO_TCP = 8888;

	private GestorJuego gestorJuego;

	public ServidorTcp(GestorJuego gestorJuego) {
		this.gestorJuego = gestorJuego;
	}

	@Override
	public void run() {
		// esperamos peticiones tcp en el puerto 8888
		try (ServerSocket servidor = new ServerSocket(PUERTO_TCP);) {

			while (true) {
				System.out.println("Esperando conexiones al servidor de 3 en raya");
				Socket socket = servidor.accept();

				System.out.println("Llega una nueva conexión");
				ConexionJuego3Raya conexion = new ConexionJuego3Raya(socket, gestorJuego);
				conexion.start();
			}

		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}
