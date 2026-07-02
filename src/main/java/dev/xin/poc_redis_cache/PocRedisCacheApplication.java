package dev.xin.poc_redis_cache;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class PocRedisCacheApplication {
	private static final Logger log = LoggerFactory.getLogger(PocRedisCacheApplication.class);

	public static void main(String[] args) {
		SpringApplication.run(PocRedisCacheApplication.class, args);
	}

	@Bean
	CommandLineRunner initDatabase(UserRepository userRepository) {
		return args -> {
			String userEmail = "juan@example.com";
			if (!userRepository.existsByEmail(userEmail)) {
				userRepository.save(new User("juan_doe", userEmail));
				log.info("Default user initialized.");
			} else {
				log.info(("User already exists, skipping initialization."));
			}
		};
	}
}
