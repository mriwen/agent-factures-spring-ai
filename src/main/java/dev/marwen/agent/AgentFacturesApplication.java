package dev.marwen.agent;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Profile;


@SpringBootApplication
public class AgentFacturesApplication {

	@Profile("!test")
	@Bean
	CommandLineRunner question(ChatClient.Builder builder, FactureOutils outils) {
		return args -> System.out.println(builder.build()
				.prompt("Quel est le montant de la facture F-2026-001 ?")
				.tools(outils)
				.call()
				.content());
	}

	public static void main(String[] args) {
		SpringApplication.run(AgentFacturesApplication.class, args);
	}

}
