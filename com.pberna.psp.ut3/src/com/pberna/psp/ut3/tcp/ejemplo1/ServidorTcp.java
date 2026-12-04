package com.pberna.psp.ut3.tcp.ejemplo1;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

public class ServidorTcp {

	public static void main (String args[]) {
		Socket socket = null;
		try {
			//esperamos peticiones tcp en el puerto 8888
			ServerSocket servidor = new ServerSocket(8888);
			System.out.println("Esperando conexiones");
			socket = servidor.accept();
			
			//escribimos port y local port
			System.out.println("Port:" + socket.getPort());
			System.out.println("LocalPort:" + socket.getLocalPort());			
			
			//tenemos el socket para comunicar y los streams de tipo carácter
			InputStream streamInformacionDesdeCliente = socket.getInputStream();
			OutputStream streamInformacionMandaServidor = socket.getOutputStream();
			
			//creamos los streams de tipo texto
			try(BufferedReader streamDesdeCliente = new 
					BufferedReader(new InputStreamReader(streamInformacionDesdeCliente));
			PrintWriter streamMandaServidor = new
					PrintWriter(new OutputStreamWriter(streamInformacionMandaServidor));) {
				comunicacionClienteServidor(streamDesdeCliente, streamMandaServidor);	
			}										
			
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} finally {
			if(socket != null) {
				try {
					socket.close();
				} catch (IOException e) {					
					e.printStackTrace();
				}
			}
		}
	}

	private static void comunicacionClienteServidor(
			BufferedReader streamDesdeCliente,
			PrintWriter streamMandaServidor) {		
		
		try {
			while(true) {				
				//leemos un texto en minúsculas
				String textoMinusculas = streamDesdeCliente.readLine();
				
				System.out.println("He recibido: " + textoMinusculas);
				
				//devolvemos un texto en mayúsculas
				String textoMayusculas = textoMinusculas.toUpperCase();
				streamMandaServidor.println(textoMayusculas);
				streamMandaServidor.flush();
				
				System.out.println("Escribo: " + textoMayusculas);
			}
			
		} catch (IOException e) {			
			e.printStackTrace();
		}
		
	}
}
