package com.pberna.psp.ut3.udp.ejemplo1;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;

public class ServidorUdp {
	
	private static final int PUERTO_UDP = 7777;
	
	public static void main(String args[])	{		 
		
		//1. Crear un server socket, local port number
		try(DatagramSocket datagramSocket = new DatagramSocket(PUERTO_UDP);)
		{
			//buffer para incoming data
			byte[] buffer = new byte[65536];
			DatagramPacket datagramPacket = new DatagramPacket(
					buffer, buffer.length);			
	
			//2. Esperar incoming data
			echo("Server socket creado. Esperando datos entrantes...");
	
			//communication loop
			while(true)
			{
				//esperamos a leer información enviada al socket
				datagramSocket.receive(datagramPacket);				
				
				//leer la información como texto
				byte[] data = datagramPacket.getData();
				String mensajeRecibido = new String(data, 0, datagramPacket.getLength());
								
				//echo incoming data - client ip : client port - client message
				echo(datagramPacket.getAddress().getHostAddress() + " : " +
				datagramPacket.getPort() + " - " + mensajeRecibido);
				
				//creamos la respuesta 
				String mensajeRespuesta = "OK : " + mensajeRecibido;
				DatagramPacket datagramPacketRespuesta = new DatagramPacket(
						mensajeRespuesta.getBytes(),			
						mensajeRespuesta.getBytes().length, 
						datagramPacket.getAddress(), 
						datagramPacket.getPort());				
				
				//enviamos la respuesta
				datagramSocket.send(datagramPacketRespuesta);
			}
		}
		catch(IOException e)
		{
			System.err.println("IOException " + e);
		}
	}
	
	//Función para echo data a terminal
	public static void echo(String msg)
	{
		System.out.println(msg);
	}
}
