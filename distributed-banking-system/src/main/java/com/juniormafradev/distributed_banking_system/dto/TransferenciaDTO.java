package com.juniormafradev.distributed_banking_system.dto;

import java.io.Serializable;

public record TransferenciaDTO(String contaOrigemId, String contaDestinoId, Double valor) implements Serializable {
}