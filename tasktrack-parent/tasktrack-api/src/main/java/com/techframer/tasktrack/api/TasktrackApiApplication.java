package com.techframer.tasktrack.api;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@SpringBootApplication
public class TasktrackApiApplication {

	public static void main(String[] args) {
		SpringApplication.run(TasktrackApiApplication.class, args);
	}

	@GetMapping("/tasks")
	public List<String> tasks() {
		return List.of("Buy bread", "Learn Maven");
	}
}
