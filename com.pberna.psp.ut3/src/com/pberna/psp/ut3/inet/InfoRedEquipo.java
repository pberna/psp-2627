package com.pberna.psp.ut3.inet;

import java.net.InetAddress;
import java.net.UnknownHostException;

public class InfoRedEquipo {

	public static void main(String[] args) {
		try {
			InetAddress equipo = InetAddress.getLocalHost();
			
			System.out.println("Mi equipo es: "+equipo);
			System.out.println("Mi dirección IP es: "+equipo.getHostAddress());
			System.out.println("Mi nombre es: "+equipo.getHostName());
			System.out.println("Mi nombre canónico es: "+equipo.getCanonicalHostName());			
			
		} catch (UnknownHostException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

}
