package com.juniormafradev.distributed_banking_system.model;

import java.time.LocalDateTime;

import org.springframework.data.mongodb.core.mapping.Document;

import jakarta.persistence.Id;

@Document(collection = "historico_transacoes")
public class Extrato {
	@Id
	private String id;
	private String contaOrigemId;
	private String contaDestinoId;
	private Double valor;
	private LocalDateTime dataHora;

	public Extrato(String id, String contaOrigemId, String contaDestinoId, Double valor, LocalDateTime dataHora) {
		this.id = id;
		this.contaOrigemId = contaOrigemId;
		this.contaDestinoId = contaDestinoId;
		this.valor = valor;
		this.dataHora = dataHora;
	}

	public String getId() {
		return id;
	}

	public String getContaOrigemId() {
		return contaOrigemId;
	}

	public String getContaDestinoId() {
		return contaDestinoId;
	}

	public Double getValor() {
		return valor;
	}

	public LocalDateTime getDataHora() {
		return dataHora;
	}

}
