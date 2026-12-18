package com.pberna.psp.ut3.multicast_udp;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.InetSocketAddress;
import java.net.MulticastSocket;
import java.net.NetworkInterface;

public class UDPClienteMulticast {
	final static String DIRECCION_IP_MULTICAST = "224.0.0.3";
	final static int PUERTO = 8889;
	final static String NOMBRE_INTERFAZ_RED = "eno1"; 

	public static void main(String[] args) {

		// buffer para almacenar los datos que nos llegan
		byte[] buffer = new byte[512];
		
		try (MulticastSocket multicastSocket = new MulticastSocket(PUERTO)) {
			
			InetSocketAddress direccionSocket = new InetSocketAddress(DIRECCION_IP_MULTICAST, PUERTO);
			NetworkInterface interfazRed = NetworkInterface.getByName(NOMBRE_INTERFAZ_RED); 
			multicastSocket.joinGroup(direccionSocket, interfazRed);
			
			while (true) {
				// Recibir paquete
				DatagramPacket datagramPacket = new DatagramPacket(buffer, buffer.length);
				multicastSocket.receive(datagramPacket);
				
				// convertir bytes to string
				String mensaje = new String(buffer, 0, buffer.length);
				System.out.println("Mensaje recibido :" + mensaje);
			}
		} catch (IOException ex) {
			System.err.println("Error de comunicaciones al intentar recibir mensajes multicast desde "
					+ DIRECCION_IP_MULTICAST + ":" + PUERTO);
			ex.printStackTrace();
		}
	}
}
