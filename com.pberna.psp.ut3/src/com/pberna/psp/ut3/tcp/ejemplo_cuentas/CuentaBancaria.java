package com.pberna.psp.ut3.tcp.ejemplo_cuentas;

public class CuentaBancaria {
	private String numeroCuenta;
	private double saldo;
	
	public CuentaBancaria(String numeroCuenta, double saldo) {
		super();
		this.numeroCuenta = numeroCuenta;
		this.saldo = saldo;
	}
	
	public void deposit(double cantidad) {
		saldo += cantidad;
	}
	
	public void withdraw(double cantidad) {
		saldo -= cantidad;
	}
	
	public String getNumeroCuenta() {
		return numeroCuenta;
	}
	
	public void setNumeroCuenta(String numeroCuenta) {
		this.numeroCuenta = numeroCuenta;
	}
	
	public double getSaldo() {
		return saldo;
	}
	
	public void setSaldo(double saldo) {
		this.saldo = saldo;
	}
	
}
