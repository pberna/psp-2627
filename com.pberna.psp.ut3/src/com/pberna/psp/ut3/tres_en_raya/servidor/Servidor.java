package com.pberna.psp.ut3.tres_en_raya.servidor;

public class Servidor {
	public static void main(String args[]) {
		GestorJuego gestorJuego = new GestorJuego();
		ServidorTcp servidorTcp = new ServidorTcp(gestorJuego);
		ServidorUdp servidorUdp = new ServidorUdp(gestorJuego);
		
		//arrancamos los servidores
		servidorTcp.start();
		servidorUdp.start();
		
	}
}
