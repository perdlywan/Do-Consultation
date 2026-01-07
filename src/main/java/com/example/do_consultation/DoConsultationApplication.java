package com.example.do_consultation;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@EnableJpaAuditing(auditorAwareRef = "auditorAware")
@SpringBootApplication
public class DoConsultationApplication {

	public static void main(String[] args) {
		SpringApplication.run(DoConsultationApplication.class, args);
	}

}
