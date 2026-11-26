package com.example.ems;

import com.example.ems.dto.SignUpRequest;
import com.example.ems.entity.Role;
import com.example.ems.entity.User;
import com.example.ems.repository.UserRepository;
import com.example.ems.service.CustomUserDetailsService;
import com.example.ems.service.UserService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.context.ActiveProfiles;

@SpringBootTest
public class EmsTests {

    @Autowired
    private UserService userService;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private CustomUserDetailsService userDetailsService;

    @Test
    void testSignUpAndBcrypt() {
        SignUpRequest req = new SignUpRequest();
        req.setUsername("tester1");
        req.setEmail("tester1@ems.local");
        req.setPassword("PlainSecret123");
        req.setFullName("Test User");
        req.setRole(Role.ROLE_EMPLOYEE);
        req.setDepartment("Quality Assurance");
        req.setDesignation("QA Engineer");
        req.setSalary(60000.0);

        User saved = userService.registerUser(req);
        Assertions.assertNotNull(saved.getId());
        Assertions.assertNotEquals("PlainSecret123", saved.getPassword());
        Assertions.assertTrue(passwordEncoder.matches("PlainSecret123", saved.getPassword()));

        UserDetails details = userDetailsService.loadUserByUsername("tester1");
        Assertions.assertEquals("tester1", details.getUsername());
        Assertions.assertTrue(details.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_EMPLOYEE")));
    }

    @Test
    void testInitialRolesSeeded() {
        Assertions.assertTrue(userRepository.existsByUsername("admin"));
        Assertions.assertTrue(userRepository.existsByUsername("hr_sarah"));
        Assertions.assertTrue(userRepository.existsByUsername("mgr_john"));
        Assertions.assertTrue(userRepository.existsByUsername("emp_emma"));
    }
}
