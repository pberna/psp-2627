package com.pberna.psp.ut3.tcp.ejemplo_cuentas;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.LinkedList;
import java.util.List;

public class ServidorBancario {
	
	private List<CuentaBancaria> listaCuentas;
	
	public ServidorBancario() {
		listaCuentas = new LinkedList<CuentaBancaria> ();
	}
	
	public void esperarConexiones() {
			
		//esperamos peticiones tcp en el puerto 8888	
		try (ServerSocket servidor = new ServerSocket(8888);){
								
			while(true) {
				System.out.println("Esperando conexiones al servidor bancario");
				Socket socket = servidor.accept();
				
				System.out.println("Llega una nueva conexión");
				ConexionServicioBancario conexion = 
						new ConexionServicioBancario(socket, listaCuentas);
				conexion.start();
			}
			
			
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
}
