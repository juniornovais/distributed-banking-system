package com.juniormafradev.distributed_banking_system.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.juniormafradev.distributed_banking_system.model.Conta;

public interface ContaRepository extends JpaRepository<Conta, String> {
}
