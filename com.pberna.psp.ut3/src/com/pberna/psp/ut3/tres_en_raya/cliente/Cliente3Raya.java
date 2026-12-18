package com.pberna.psp.ut3.tres_en_raya.cliente;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.net.Socket;

public class Cliente3Raya {

	private static final int PUERTO_TCP = 8888;
	private static final int PUERTO_UDP = 7777;

	public static void main(String args[]) {
		// abre comunicación con el servidor
		try (Socket socket = new Socket("localhost", PUERTO_TCP);
				BufferedReader streamLeeServidor = new BufferedReader(new InputStreamReader(socket.getInputStream()));
				PrintWriter streamMandaCliente = new PrintWriter(new OutputStreamWriter(socket.getOutputStream()));) {

			

		} catch (IOException e) {
			System.err.println("No se ha podido conectar con el servidor TCP en el puerto " + PUERTO_TCP);
			e.printStackTrace();
		}
	}
}
