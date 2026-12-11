package com.pberna.psp.ut3.udp.sumador;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;

public class ClienteUdp {

	private static final int PUERTO_UDP = 7777;

	public static void main(String args[]) {

		String mensajeUsuario;
		BufferedReader cin = new BufferedReader(new InputStreamReader(System.in));
		byte[] bufferRespuesta = new byte[65536];

		try (DatagramSocket datagramSocket = new DatagramSocket();) {
			System.out.println("Introduzca IP o nombre del servidor");
			String nombreHost = cin.readLine();
			InetAddress host = InetAddress.getByName(nombreHost);
			
			//componemos el mensaje para enviar
			int numero1 = (int) (Math.random() * 10000);
			int numero2 = (int) (Math.random() * 10000);
			mensajeUsuario = numero1+ "+" + numero2;			
			echo("Voy a mandar: " + mensajeUsuario);
			
			// crear el datragram packet
			byte[] bufferMensajeEnviado = mensajeUsuario.getBytes();
			DatagramPacket datagramPacketEnviado = new DatagramPacket(bufferMensajeEnviado, bufferMensajeEnviado.length,
					host, PUERTO_UDP);
			datagramSocket.send(datagramPacketEnviado);

			// recibimos la respuesta
			DatagramPacket datagramPacketRespuesta = new DatagramPacket(bufferRespuesta, bufferRespuesta.length);
			datagramSocket.receive(datagramPacketRespuesta);

			// la mostramos al usuario
			byte[] data = datagramPacketRespuesta.getData();
			mensajeUsuario = new String(data, 0, datagramPacketRespuesta.getLength());

			echo(datagramPacketRespuesta.getAddress().getHostAddress() + " : " + datagramPacketRespuesta.getPort()
					+ " - " + mensajeUsuario);

		} catch (IOException e) {
			System.err.println("IOException " + e);
		}
	}

	// función de echo data to terminal
	public static void echo(String msg) {
		System.out.println(msg);
	}
}
