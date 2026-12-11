package com.pberna.psp.ut3.practica_base.servidor.info;

public class Jugador {
	private String nick;

	public String getNick() {
		return nick;
	}

	public void setNick(String nick) {
		this.nick = nick;
	}

	public Jugador(String nick) {
		super();
		this.nick = nick;
	}
}
