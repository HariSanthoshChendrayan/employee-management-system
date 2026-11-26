package com.example.ems.controller;

import com.example.ems.dto.SignUpRequest;
import com.example.ems.entity.Role;
import com.example.ems.entity.User;
import com.example.ems.service.UserService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Controller
@RequestMapping("/hr")
@PreAuthorize("hasRole('HR')")
public class HrController {

    private final UserService userService;

    public HrController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/dashboard")
    public String showHrDashboard(Authentication authentication, Model model) {
        String username = authentication.getName();
        User currentUser = userService.getUserByUsername(username).orElse(null);

        List<User> employees = userService.getAllUsers();
        Map<String, Long> departmentDistribution = employees.stream()
                .filter(u -> u.getDepartment() != null)
                .collect(Collectors.groupingBy(User::getDepartment, Collectors.counting()));

        double totalPayroll = employees.stream()
                .filter(u -> u.getSalary() != null)
                .mapToDouble(User::getSalary)
                .sum();

        model.addAttribute("currentUser", currentUser);
        model.addAttribute("employees", employees);
        model.addAttribute("deptCounts", departmentDistribution);
        model.addAttribute("totalPayroll", totalPayroll);
        model.addAttribute("roles", Role.values());

        return "hr-dashboard";
    }

    @PostMapping("/employee/onboard")
    public String onboardEmployee(@ModelAttribute SignUpRequest request,
                                  RedirectAttributes redirectAttributes) {
        try {
            userService.registerUser(request);
            redirectAttributes.addFlashAttribute("successMessage", "New employee " + request.getFullName() + " onboarded successfully!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
        }
        return "redirect:/hr/dashboard";
    }

    @PostMapping("/employee/update")
    public String updateEmployeeProfile(@RequestParam Long id,
                                        @RequestParam String department,
                                        @RequestParam String designation,
                                        @RequestParam Double salary,
                                        @RequestParam String phone,
                                        RedirectAttributes redirectAttributes) {
        try {
            User existing = userService.getUserById(id).orElseThrow();
            existing.setDepartment(department);
            existing.setDesignation(designation);
            existing.setSalary(salary);
            existing.setPhone(phone);
            userService.updateUser(id, existing);
            redirectAttributes.addFlashAttribute("successMessage", "Employee profile updated successfully.");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
        }
        return "redirect:/hr/dashboard";
    }
}
