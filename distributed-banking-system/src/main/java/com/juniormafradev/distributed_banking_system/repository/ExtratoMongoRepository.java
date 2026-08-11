package com.juniormafradev.distributed_banking_system.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.juniormafradev.distributed_banking_system.model.Extrato;

public interface ExtratoMongoRepository extends MongoRepository<Extrato, String> {
}
