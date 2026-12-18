package com.pberna.psp.ut3.multicast_udp;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;

public class UDPServidorMulticast {

	// Dirección multicast seleccionada
	private final static String DIRECCION_IP_MULTICAST = "224.0.0.3";
	private final static int PUERTO = 8889;

	public static void main(String[] args) {
		
		try (DatagramSocket datagramSocket = new DatagramSocket()) {
			InetAddress direccionIP = InetAddress.getByName(DIRECCION_IP_MULTICAST);
			
			for (int i = 0; i < 255; i++) {
				String mensaje = "Mensaje n.-> " + i;
				DatagramPacket datagramPacket = new DatagramPacket(mensaje.getBytes(), mensaje.getBytes().length, 
						direccionIP, PUERTO);
				datagramSocket.send(datagramPacket);
				System.out.println("El servidor ha enviado el mensaje multicast: " + mensaje);
				Thread.sleep(1000);
			}
			
		} catch (InterruptedException e) {
			System.err.println("El servidor ha sido interrumpido");
			e.printStackTrace();
		} catch (IOException e) {
			System.err.println("Error de comunicaciones al intentar enviar mensaje multicast a " + 
					DIRECCION_IP_MULTICAST + ":" + PUERTO);
			e.printStackTrace();
		}
		
		System.out.println("Servidor multicast finalizado");
	}

}
