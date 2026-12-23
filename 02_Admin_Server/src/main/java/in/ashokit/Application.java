package in.ashokit;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import de.codecentric.boot.admin.server.config.EnableAdminServer;

@SpringBootApplication
@EnableAdminServer //this application is going to represent as a Admin Server
public class Application {

	public static void main(String[] args) {
		SpringApplication.run(Application.class, args);
	}

}
