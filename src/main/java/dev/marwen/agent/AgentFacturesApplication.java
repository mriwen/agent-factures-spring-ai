package dev.marwen.agent;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Profile;

import java.util.Scanner;

import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.ai.tool.method.MethodToolCallbackProvider;


@SpringBootApplication
public class AgentFacturesApplication {

	@Profile("!test & !mcp")
	@Bean
	CommandLineRunner question(ChatClient.Builder builder, FactureOutils outils) {
		return args -> System.out.println(builder.build()
				.prompt("Marque la facture F-2026-001 comme payée.")
				.tools(outils)
				.call()
				.content());
	}

	@Bean
	Confirmation confirmationConsole() {
		var clavier = new Scanner(System.in);
		return question -> {
			System.out.print(question + " (o/N) ");
			System.out.flush();
			return clavier.hasNextLine() && clavier.nextLine().trim().equalsIgnoreCase("o");
		};
	}

	@Bean
	ToolCallbackProvider outilsMcp(FactureOutils outils) {
		return MethodToolCallbackProvider.builder().toolObjects(outils).build();
	}

	public static void main(String[] args) {
		SpringApplication.run(AgentFacturesApplication.class, args);
	}

}
