package com.pberna.psp.ut3.tcp.ejemplo_cuentas;

public class MainEjemploBancario {

	public static void main(String[] args) {
		ServidorBancario servidor = new ServidorBancario();
		servidor.esperarConexiones();
	}

}
