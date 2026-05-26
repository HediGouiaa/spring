package com.example.banque;

import com.example.banque.model.Client;
import com.example.banque.model.Compte;
import com.example.banque.model.Role;
import com.example.banque.model.User;
import com.example.banque.repository.ClientRepository;
import com.example.banque.repository.CompteRepository;
import com.example.banque.repository.RoleRepository;
import com.example.banque.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initData(ClientRepository clientRepository, 
                              CompteRepository compteRepository,
                              UserRepository userRepository,
                              RoleRepository roleRepository,
                              PasswordEncoder passwordEncoder) {
        return args -> {
            // Initialize roles
            if (roleRepository.count() == 0) {
                roleRepository.save(new Role("admin"));
                roleRepository.save(new Role("user"));
            }

            // Initialize users
            if (userRepository.count() == 0) {
                Role adminRole = roleRepository.findByName("admin").orElse(null);
                Role userRole = roleRepository.findByName("user").orElse(null);

                User admin = new User("admin", passwordEncoder.encode("admin"), "Admin", "System");
                admin.getRoles().add(adminRole);
                userRepository.save(admin);

                User hedi = new User("hedi", passwordEncoder.encode("hedi"), "Gouiaa", "Hedi");
                hedi.getRoles().add(userRole);
                userRepository.save(hedi);
            }

            // Initialize clients and comptes
            if (clientRepository.count() == 0) {
                Client c1 = clientRepository.save(new Client("Dupont", "Jean"));
                Client c2 = clientRepository.save(new Client("Martin", "Alice"));
                Client c3 = clientRepository.save(new Client("Gouiaa", "Hedi"));
                compteRepository.save(new Compte("RIB001", 1000.0, c1));
                compteRepository.save(new Compte("RIB002", 250.5, c1));
                compteRepository.save(new Compte("RIB003", 500.0, c2));
                compteRepository.save(new Compte("RIB_HEDI_001", 5000.0, c3));
                compteRepository.save(new Compte("RIB_HEDI_002", 3000.0, c3));
            }
        };
    }
}
