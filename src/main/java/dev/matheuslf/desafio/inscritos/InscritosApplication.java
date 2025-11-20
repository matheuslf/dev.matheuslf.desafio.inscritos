package dev.matheuslf.desafio.inscritos;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing
public class InscritosApplication {

	public static void main(String[] args) {
		SpringApplication.run(InscritosApplication.class, args);
	}

}
