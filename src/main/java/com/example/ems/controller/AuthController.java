package com.example.ems.controller;

import com.example.ems.dto.SignUpRequest;
import com.example.ems.entity.Role;
import com.example.ems.entity.User;
import com.example.ems.service.UserService;
import jakarta.validation.Valid;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class AuthController {

    private final UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/")
    public String rootRedirect(Authentication authentication) {
        if (authentication != null && authentication.isAuthenticated()) {
            for (GrantedAuthority auth : authentication.getAuthorities()) {
                switch (auth.getAuthority()) {
                    case "ROLE_ADMIN":
                        return "redirect:/admin/dashboard";
                    case "ROLE_HR":
                        return "redirect:/hr/dashboard";
                    case "ROLE_MANAGER":
                        return "redirect:/manager/dashboard";
                    case "ROLE_EMPLOYEE":
                        return "redirect:/employee/dashboard";
                }
            }
        }
        return "redirect:/signin";
    }

    @GetMapping("/signin")
    public String showSignInPage(
            @RequestParam(value = "error", required = false) String error,
            @RequestParam(value = "logout", required = false) String logout,
            @RequestParam(value = "registered", required = false) String registered,
            Authentication authentication,
            Model model) {

        if (authentication != null && authentication.isAuthenticated() && !authentication.getPrincipal().equals("anonymousUser")) {
            return "redirect:/";
        }

        if (error != null) {
            model.addAttribute("errorMessage", "Invalid username or password. Please verify your credentials.");
        }
        if (logout != null) {
            model.addAttribute("successMessage", "You have been logged out safely.");
        }
        if (registered != null) {
            model.addAttribute("successMessage", "Registration successful! You can now sign in with your credentials.");
        }

        return "signin";
    }

    @GetMapping("/signup")
    public String showSignUpPage(Model model, Authentication authentication) {
        if (authentication != null && authentication.isAuthenticated() && !authentication.getPrincipal().equals("anonymousUser")) {
            return "redirect:/";
        }

        if (!model.containsAttribute("signUpRequest")) {
            model.addAttribute("signUpRequest", new SignUpRequest());
        }
        model.addAttribute("roles", Role.values());
        return "signup";
    }

    @PostMapping("/register")
    public String handleRegistration(
            @Valid @ModelAttribute("signUpRequest") SignUpRequest signUpRequest,
            BindingResult bindingResult,
            RedirectAttributes redirectAttributes,
            Model model) {

        if (bindingResult.hasErrors()) {
            model.addAttribute("roles", Role.values());
            return "signup";
        }

        try {
            userService.registerUser(signUpRequest);
            redirectAttributes.addFlashAttribute("successMessage", "Account registered successfully for " + signUpRequest.getUsername() + "! Please sign in.");
            return "redirect:/signin?registered=true";
        } catch (IllegalArgumentException ex) {
            model.addAttribute("roles", Role.values());
            model.addAttribute("errorMessage", ex.getMessage());
            return "signup";
        } catch (Exception ex) {
            model.addAttribute("roles", Role.values());
            model.addAttribute("errorMessage", "An unexpected error occurred during registration. Please try again.");
            return "signup";
        }
    }

    @GetMapping("/access-denied")
    public String showAccessDeniedPage(Authentication authentication, Model model) {
        if (authentication != null) {
            model.addAttribute("username", authentication.getName());
            model.addAttribute("authorities", authentication.getAuthorities());
        }
        return "access-denied";
    }
}
