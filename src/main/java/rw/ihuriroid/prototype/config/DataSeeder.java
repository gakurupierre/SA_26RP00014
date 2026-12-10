
package rw.ihuriroid.prototype.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import rw.ihuriroid.prototype.entity.User;
import rw.ihuriroid.prototype.repository.UserRepository;

@Configuration
public class DataSeeder {

    @Bean
    CommandLineRunner seedUsers(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder) {

        return args -> {

            if (!userRepository.existsByEmail("admin@ihuriroid.rw")) {
                userRepository.save(new User(
                        "System Administrator",
                        "admin@ihuriroid.rw",
                        passwordEncoder.encode("Admin@123"),
                        "ADMINISTRATOR"
                ));
            }

            if (!userRepository.existsByEmail("auditor@ihuriroid.rw")) {
                userRepository.save(new User(
                        "System Auditor",
                        "auditor@ihuriroid.rw",
                        passwordEncoder.encode("Auditor@123"),
                        "AUDITOR"
                ));
            }

            if (!userRepository.existsByEmail("citizen@ihuriroid.rw")) {
                userRepository.save(new User(
                        "Test Citizen",
                        "citizen@ihuriroid.rw",
                        passwordEncoder.encode("Citizen@123"),
                        "CITIZEN"
                ));
            }

            System.out.println("IhuriroID test accounts initialized.");
        };
    }
}
