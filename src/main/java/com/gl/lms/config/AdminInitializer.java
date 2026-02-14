package com.gl.lms.config;

import com.gl.lms.entity.LibraryCards;
import com.gl.lms.entity.Role;
import com.gl.lms.entity.Users;
import com.gl.lms.repository.UsersRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
@RequiredArgsConstructor
public class AdminInitializer implements CommandLineRunner {

    private final UsersRepository usersRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {

        if (usersRepository.findByEmail("admin@gmail.com") == null) {

            LibraryCards card = new LibraryCards();
            card.setIssueDate(LocalDate.now());
            card.setExpiryDate(LocalDate.now().plusYears(5));

            Users admin = new Users();
            admin.setName("System Admin");
            admin.setEmail("admin@gmail.com");
            admin.setPassword(passwordEncoder.encode("admin123")); // BCrypt generated properly
            admin.setRole(Role.ROLE_ADMIN);
            admin.setLibraryCards(card);

            usersRepository.save(admin);

            System.out.println("Admin user created successfully.");
        }
    }
}