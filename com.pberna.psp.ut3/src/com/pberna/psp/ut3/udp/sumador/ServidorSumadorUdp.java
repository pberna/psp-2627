package com.pberna.psp.ut3.udp.sumador;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.UnknownHostException;

public class ServidorSumadorUdp {
	
	private static final int PUERTO_UDP = 7777;
	
	public static void main(String args[])	{		 
		
		//1. Crear un server socket, local port number
		InetAddress direccionIP = null;
		try {
			direccionIP = InetAddress.getByName("172.16.6.100");
		} catch (UnknownHostException e) {
			System.err.println("Error al intentar obtener la IP");
			return;
		}
		
		try(DatagramSocket datagramSocket = new DatagramSocket(								
				PUERTO_UDP, direccionIP);)
		{
			//buffer para incoming data
			byte[] buffer = new byte[65536];
			DatagramPacket datagramPacket = new DatagramPacket(
					buffer, buffer.length);			
	
			//2. Esperar incoming data
			echo("Server socket creado. Esperando datos sumas...");
	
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
				
				String mensajeRespuesta = "Mensaje genérico";
				
				String[] partes = mensajeRecibido.split("\\+");				
				try {
					
					if(partes.length != 2) {
						//el mensaje no lleva un +
						throw new FormatoMensajeIncorrectoException(
								"El mensaje recibido es incorrecto , debe ser <numero1>+<numero2>");
					}
					
					int numero1 = Integer.parseInt(partes[0].trim());
					int numero2 = Integer.parseInt(partes[1].trim());
					
					mensajeRespuesta = numero1 + numero2 + "";
					
				} catch(NumberFormatException e) {
					mensajeRespuesta = "El mensaje recibido es incorrecto , alguno de los números no es un entero";
				}				
				catch (FormatoMensajeIncorrectoException e) {
					mensajeRespuesta = e.getMessage();
				}
				
				//creamos la respuesta 				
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
