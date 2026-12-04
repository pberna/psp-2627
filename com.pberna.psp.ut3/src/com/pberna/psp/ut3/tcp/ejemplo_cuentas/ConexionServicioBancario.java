package com.pberna.psp.ut3.tcp.ejemplo_cuentas;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.List;

public class ConexionServicioBancario extends Thread {

	private Socket socket;
	private List<CuentaBancaria> listaCuentas;

	public ConexionServicioBancario(Socket socket, List<CuentaBancaria> listaCuentas) {
		this.socket = socket;
		this.listaCuentas = listaCuentas;
	}

	@Override
	public void run() {		
		try {
			InputStream streamInformacionDesdeCliente = socket.getInputStream();
			OutputStream streamInformacionMandaServidor = socket.getOutputStream();

			// creamos los streams de tipo texto
			try (BufferedReader streamDesdeCliente = new BufferedReader(
					new InputStreamReader(streamInformacionDesdeCliente));
					PrintWriter streamMandaServidor = new PrintWriter(
							new OutputStreamWriter(streamInformacionMandaServidor));) {
				comunicacionClienteServidor(streamDesdeCliente, streamMandaServidor);
			}
		} catch (IOException e) {
			System.err.println("Error en la comunicación. Termina conexión cliente");
			e.printStackTrace();
		} finally {
			if(socket != null) {
				try {
					socket.close();
				} catch (IOException e) {
					System.err.println("Error al cerrar el socket");
					e.printStackTrace();
				}
			}
		}
	}

	private void comunicacionClienteServidor(
			BufferedReader streamDesdeCliente, PrintWriter streamMandaServidor) {
		
		try {
			String mensajeRespuesta = "Mensaje genérico";
			while(true) {
				
				//leemos el mensaje del cliente
				String mensajeCliente = streamDesdeCliente.readLine();
				System.out.println("Cliente manda: " + mensajeCliente);
				
				if(mensajeCliente.equalsIgnoreCase("QUIT")) {
					System.out.println(
							"El cliente ha mandado QUIT y cerramos conexión");
					break;
				}
				
				String[] partesMensaje = mensajeCliente.split("\\s+");				
				if(mensajeCliente.toLowerCase().startsWith("balance")) {
					if(partesMensaje.length != 2) {
						mensajeRespuesta = "El mensaje es incorrecto. El formato es: Balance n, donde n es el número cuenta";
					} else {
						CuentaBancaria cuenta = obtenerCuenta(partesMensaje[1]);
						mensajeRespuesta = "La cuenta " + cuenta.getNumeroCuenta() + 
								" tiene saldo " + cuenta.getSaldo(); 
					}
				}
								
				//mandamos respuesta al cliente
				streamMandaServidor.println(mensajeRespuesta);
				streamMandaServidor.flush();
			}
			
		} catch (IOException e) {			
			e.printStackTrace();
		}
	}

	private synchronized CuentaBancaria obtenerCuenta(String numeroCuenta) {
		for(CuentaBancaria cuenta: listaCuentas) {
			if(cuenta.getNumeroCuenta().equals(numeroCuenta)) {
				return cuenta;
			}
		}
		
		CuentaBancaria cuentaBancaria = new CuentaBancaria(numeroCuenta, Math.random() * 1000);
		listaCuentas.add(cuentaBancaria);		
		return cuentaBancaria;
	}

}
