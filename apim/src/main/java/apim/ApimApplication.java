package apim;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ApimApplication {

	public static void main(String[] args) {
		System.out.println("JWT_SECRET: " + System.getenv("JWT_SECRET"));
		SpringApplication.run(ApimApplication.class, args);
	}

}
