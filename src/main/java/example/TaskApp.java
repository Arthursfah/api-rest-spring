package example;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.boot.CommandLineRunner;
import example.model.User;
import example.repository.UserRepo;
import org.springframework.security.crypto.password.PasswordEncoder;

@SpringBootApplication
public class TaskApp {

	public static void main(String[] args) {
		SpringApplication.run(TaskApp.class, args);
	}

	// Método para criar um usuário padrão ao iniciar a aplicação
	@Bean
	public CommandLineRunner createInitialUser(UserRepository userRepository, PasswordEncoder passwordEncoder) {
		return args -> {
			if (userRepository.findByUsername("user").isEmpty()) {
				User user = new User();
				user.setUsername("user");
				user.setPassword(passwordEncoder.encode("password"));
				userRepository.save(user);
				System.out.println("Usuário 'user' criado com sucesso. Senha: 'password'");
			}
		};
	}
}