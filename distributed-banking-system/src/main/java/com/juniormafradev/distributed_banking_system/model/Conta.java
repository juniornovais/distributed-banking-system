package com.juniormafradev.distributed_banking_system.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "tb_contas")
public class Conta {

	@Id
	private String id;
	private String titular;
	private Double saldo;

	public Conta() {

	}

	public Conta(String id, String titular, Double saldo) {
		this.id = id;
		this.titular = titular;
		this.saldo = saldo;
	}

	public void debitar(Double valor) {
		if (valor <= 0 || valor == null)
			throw new IllegalArgumentException("Valor para debito inválido.");

		if (valor > this.saldo)
			throw new IllegalArgumentException("Saldo insuficiente.");

		this.saldo -= valor;
	}

	public void creditar(Double valor) {
		if (valor <= 0 || valor == null)
			throw new IllegalArgumentException("Valor para debito inválido.");

		this.saldo += valor;
	}

	public String getId() {
		return id;
	}

	public String getTitular() {
		return titular;
	}

	public Double getSaldo() {
		return saldo;
	}

}
