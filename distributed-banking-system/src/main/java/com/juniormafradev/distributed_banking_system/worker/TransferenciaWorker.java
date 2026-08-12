package com.juniormafradev.distributed_banking_system.worker;

import java.time.LocalDateTime;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Component;

import com.juniormafradev.distributed_banking_system.config.RabbitMQConfig;
import com.juniormafradev.distributed_banking_system.dto.TransferenciaDTO;
import com.juniormafradev.distributed_banking_system.model.Extrato;
import com.juniormafradev.distributed_banking_system.repository.ContaRepository;
import com.juniormafradev.distributed_banking_system.repository.ExtratoMongoRepository;

import jakarta.transaction.Transactional;

@Component
public class TransferenciaWorker {
	private final ContaRepository contaRepository;
	private final ExtratoMongoRepository extratoMongoRepository;
	private final RedisTemplate<String, Object> redisTemplate;

	public TransferenciaWorker(ContaRepository contaRepository, ExtratoMongoRepository extratoMongoRepository,
			RedisTemplate<String, Object> redisTemplate) {
		this.contaRepository = contaRepository;
		this.extratoMongoRepository = extratoMongoRepository;
		this.redisTemplate = redisTemplate;
	}

	@RabbitListener(queues = RabbitMQConfig.QUEUE)
	@Transactional // Garante consistência no Postgres
	public void processar(TransferenciaDTO dto) {
		System.out.println("⚙️ [WORKER] Processando transferência da conta " + dto.contaOrigemId() + " para "
				+ dto.contaDestinoId());

		// 1. Atualiza Postgres (DB WRITE)
		var origem = contaRepository.findById(dto.contaOrigemId()).orElseThrow();
		var destino = contaRepository.findById(dto.contaDestinoId()).orElseThrow();

		origem.debitar(dto.valor());
		destino.creditar(dto.valor());

		contaRepository.save(origem);
		contaRepository.save(destino);

		// 2. Salva Histórico no MongoDB (NoSQL)

		// public Extrato(String id, String contaOrigemId, String contaDestinoId, Double
		// valor, LocalDateTime dataHora) {

		Extrato log = new Extrato(dto.contaOrigemId(), dto.contaDestinoId(), dto.valor(), LocalDateTime.now());
		extratoMongoRepository.save(log);

		// 3. Invalida os Caches no Redis para forçar releitura na próxima consulta
		redisTemplate.delete("saldo:" + dto.contaOrigemId());
		redisTemplate.delete("saldo:" + dto.contaDestinoId());

		System.out.println("✅ [WORKER] Transferência concluída com sucesso!");
	}

}
