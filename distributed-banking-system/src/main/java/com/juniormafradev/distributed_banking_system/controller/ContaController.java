package com.juniormafradev.distributed_banking_system.controller;

import java.time.Duration;

import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.juniormafradev.distributed_banking_system.model.Conta;
import com.juniormafradev.distributed_banking_system.repository.ContaRepository;

@RestController
@RequestMapping("/contas")
public class ContaController {
	private final ContaRepository contaRepository;
	private final RedisTemplate<String, Object> redisTemplate;

	public ContaController(ContaRepository contaRepository, RedisTemplate<String, Object> redisTemplate) {
		this.contaRepository = contaRepository;
		this.redisTemplate = redisTemplate;
	}

	@PostMapping
	public ResponseEntity<Conta> criarConta(@RequestBody Conta conta) {
		return ResponseEntity.ok(contaRepository.save(conta));
	}

	@GetMapping("/{id}/saldo")
	public ResponseEntity<Object> obterSaldo(@PathVariable String id) {
		String cacheKey = "Saldo:" + id;

		Object saldoCache = redisTemplate.opsForValue().get(cacheKey);

		if (saldoCache != null) {
			System.out.println("Retornando saldo...");
			return ResponseEntity.ok("Saldo: (REDIS) R$" + saldoCache);
		}

		Conta conta = contaRepository.findById(id).orElseThrow(() -> new RuntimeException("Conta não encontrada"));

		redisTemplate.opsForValue().set(cacheKey, conta.getSaldo().toString(), Duration.ofSeconds(60));

		return ResponseEntity.ok("Saldo: (POSTGRESS) R$" + conta.getSaldo());
	}

}
