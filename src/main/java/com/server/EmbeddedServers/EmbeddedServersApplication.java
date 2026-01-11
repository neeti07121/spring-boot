package com.server.EmbeddedServers;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

@SpringBootApplication
@EnableConfigurationProperties(AppConfig.class)
public class EmbeddedServersApplication {

	public static void main(String[] args) {
		SpringApplication.run(EmbeddedServersApplication.class, args);
	}

}
