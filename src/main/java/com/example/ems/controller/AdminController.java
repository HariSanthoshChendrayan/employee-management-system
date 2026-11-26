package com.example.ems.controller;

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

@Controller
@RequestMapping("/admin")
@PreAuthorize("hasRole('ADMIN')")
public class AdminController {

    private final UserService userService;

    public AdminController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/dashboard")
    public String showAdminDashboard(Authentication authentication, Model model) {
        String username = authentication.getName();
        User currentUser = userService.getUserByUsername(username).orElse(null);

        List<User> allUsers = userService.getAllUsers();

        model.addAttribute("currentUser", currentUser);
        model.addAttribute("users", allUsers);
        model.addAttribute("stats", userService.getSystemStats());
        model.addAttribute("roles", Role.values());

        return "admin-dashboard";
    }

    @PostMapping("/user/toggle/{id}")
    public String toggleUserStatus(@PathVariable Long id,
                                   Authentication authentication,
                                   RedirectAttributes redirectAttributes) {
        User target = userService.getUserById(id).orElse(null);
        if (target != null && target.getUsername().equals(authentication.getName())) {
            redirectAttributes.addFlashAttribute("errorMessage", "You cannot deactivate your own administrative account.");
            return "redirect:/admin/dashboard";
        }

        try {
            userService.toggleUserStatus(id);
            redirectAttributes.addFlashAttribute("successMessage", "User status changed successfully.");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
        }
        return "redirect:/admin/dashboard";
    }

    @PostMapping("/user/delete/{id}")
    public String deleteUser(@PathVariable Long id,
                             Authentication authentication,
                             RedirectAttributes redirectAttributes) {
        User target = userService.getUserById(id).orElse(null);
        if (target != null && target.getUsername().equals(authentication.getName())) {
            redirectAttributes.addFlashAttribute("errorMessage", "You cannot delete your own administrative account.");
            return "redirect:/admin/dashboard";
        }

        try {
            userService.deleteUser(id);
            redirectAttributes.addFlashAttribute("successMessage", "User deleted successfully.");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
        }
        return "redirect:/admin/dashboard";
    }

    @PostMapping("/user/update")
    public String updateUser(@RequestParam Long id,
                             @RequestParam String fullName,
                             @RequestParam String phone,
                             @RequestParam String department,
                             @RequestParam String designation,
                             @RequestParam Double salary,
                             @RequestParam Role role,
                             RedirectAttributes redirectAttributes) {
        try {
            User updateData = new User();
            updateData.setFullName(fullName);
            updateData.setPhone(phone);
            updateData.setDepartment(department);
            updateData.setDesignation(designation);
            updateData.setSalary(salary);
            updateData.setRole(role);

            userService.updateUser(id, updateData);
            redirectAttributes.addFlashAttribute("successMessage", "User details updated successfully.");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
        }
        return "redirect:/admin/dashboard";
    }
}
