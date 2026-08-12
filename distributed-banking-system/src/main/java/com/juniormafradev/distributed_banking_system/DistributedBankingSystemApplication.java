package com.juniormafradev.distributed_banking_system;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching
public class DistributedBankingSystemApplication {

	public static void main(String[] args) {
		SpringApplication.run(DistributedBankingSystemApplication.class, args);
	}

}
