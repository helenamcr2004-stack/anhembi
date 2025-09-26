package com.anhembi.coa;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication

@EnableJpaRepositories("com.anhembi.coa")
@ComponentScan(basePackages = { "com.anhembi.coa" })
@EntityScan("com.anhembi.coa")
public class CoaApplication {

	public static void main(String[] args) {
		SpringApplication.run(CoaApplication.class, args);
	}

}
