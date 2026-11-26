package com.example.ems.config;

import com.example.ems.entity.Role;
import com.example.ems.entity.User;
import com.example.ems.repository.UserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    private static final Logger log = LoggerFactory.getLogger(DataInitializer.class);

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public DataInitializer(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {
        // Seed default users for each of the 4 roles if they don't already exist
        seedUserIfNotFound(
                "admin",
                "admin@ems.com",
                "admin123",
                "Alexander Wright",
                "+1-555-0101",
                "IT & Administration",
                "Super Administrator",
                120000.0,
                Role.ROLE_ADMIN
        );

        seedUserIfNotFound(
                "hr_sarah",
                "sarah.hr@ems.com",
                "hr123",
                "Sarah Jenkins",
                "+1-555-0102",
                "Human Resources",
                "Lead HR Business Partner",
                85000.0,
                Role.ROLE_HR
        );

        seedUserIfNotFound(
                "mgr_john",
                "john.mgr@ems.com",
                "mgr123",
                "Johnathan Miller",
                "+1-555-0103",
                "Engineering",
                "Engineering Manager",
                105000.0,
                Role.ROLE_MANAGER
        );

        seedUserIfNotFound(
                "emp_emma",
                "emma.emp@ems.com",
                "emp123",
                "Emma Watson",
                "+1-555-0104",
                "Engineering",
                "Senior Software Engineer",
                92000.0,
                Role.ROLE_EMPLOYEE
        );

        seedUserIfNotFound(
                "emp_alex",
                "alex.emp@ems.com",
                "emp123",
                "Alex Rivera",
                "+1-555-0105",
                "Design",
                "UI/UX Product Designer",
                78000.0,
                Role.ROLE_EMPLOYEE
        );

        log.info("EMS Database initialized with default RBAC accounts for Admin, HR, Manager, and Employee.");
    }

    private void seedUserIfNotFound(String username, String email, String rawPassword,
                                    String fullName, String phone, String department,
                                    String designation, Double salary, Role role) {
        if (!userRepository.existsByUsername(username)) {
            User user = new User();
            user.setUsername(username);
            user.setEmail(email);
            // Save securely using BCrypt
            user.setPassword(passwordEncoder.encode(rawPassword));
            user.setFullName(fullName);
            user.setPhone(phone);
            user.setDepartment(department);
            user.setDesignation(designation);
            user.setSalary(salary);
            user.setRole(role);
            user.setActive(true);

            userRepository.save(user);
            log.info("Seeded [{}] account: username={}, password={}", role.getDisplayName(), username, rawPassword);
        }
    }
}
