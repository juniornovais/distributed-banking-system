package com.juniormafradev.distributed_banking_system.controller;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.juniormafradev.distributed_banking_system.config.RabbitMQConfig;
import com.juniormafradev.distributed_banking_system.dto.TransferenciaDTO;

@RestController
@RequestMapping("/transferencias")
public class TransferenciaController {
	private final RabbitTemplate rabbitTemplate;

	public TransferenciaController(RabbitTemplate rabbitTemplate, RabbitMQConfig rabbitMQConfig) {
		this.rabbitTemplate = rabbitTemplate;
	}

	@PostMapping
	public ResponseEntity<String> transferir(@RequestBody TransferenciaDTO trasnferDTO) {
		rabbitTemplate.convertAndSend(RabbitMQConfig.EXCHENGE, RabbitMQConfig.ROUTING_KEY, trasnferDTO);

		return ResponseEntity.status(HttpStatus.ACCEPTED).body("Transação recebida! Processando...");
	}
}
