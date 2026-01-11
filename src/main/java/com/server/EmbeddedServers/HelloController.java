package com.server.EmbeddedServers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {
	
	private final AppConfig config;
	
	public HelloController(AppConfig config) {
		this.config=config;
	}
	
	@GetMapping("/config")
	public Object getConfig() {
		return config;
	}
	// Yes — returning the whole bean is allowed because:
	// ✔ Boot auto-serializes it to JSON via Jackson
	
	@GetMapping("/hello")
	public String sayHello() {
		return "Hello from Spring Boot!";
	}
}
