package com.pberna.psp.ut3.tcp.ejemplo_cuentas;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;

public class ClienteTcp {
	public static void main(String args[]) {
		//abre comunicación con el servidor 
		try (Socket socket = new Socket("localhost",8888);
				BufferedReader streamLeeServidor = new 
						BufferedReader(new InputStreamReader(socket.getInputStream()));
				PrintWriter streamMandaCliente = new
						PrintWriter(new OutputStreamWriter(socket.getOutputStream()));) {
					
			try(Scanner scanner = new Scanner(System.in)) {
				while(true) {
					//leemos el mensaje para convertir
					System.out.println("Escribe un mensaje para mandar al servidor bancario");
					String mensaje = scanner.nextLine();
					
					//mandamos el texto que queremos convertir 
					streamMandaCliente.println(mensaje);
					streamMandaCliente.flush();
					
					if(mensaje.equalsIgnoreCase("QUIT")) {
						System.out.println("Mando QUIT y cierro conexión");
						break;
					}
					
					//luego leemos el texto convertido
					String mensajeRespuesta = streamLeeServidor.readLine();
					System.out.println("El mensaje del servidor bancario es  " + 
							mensajeRespuesta);					
				}
			}			
			
		} catch (IOException e) {
			System.err.println("No se ha podido conectar con el servidor");
			e.printStackTrace();
		} 
	}
}
