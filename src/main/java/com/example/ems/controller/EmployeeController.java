package com.example.ems.controller;

import com.example.ems.entity.User;
import com.example.ems.service.UserService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/employee")
@PreAuthorize("hasRole('EMPLOYEE')")
public class EmployeeController {

    private final UserService userService;

    public EmployeeController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/dashboard")
    public String showEmployeeDashboard(Authentication authentication, Model model) {
        String username = authentication.getName();
        User currentUser = userService.getUserByUsername(username).orElse(null);

        model.addAttribute("currentUser", currentUser);
        return "employee-dashboard";
    }

    @PostMapping("/profile/update")
    public String updateSelfProfile(@RequestParam String phone,
                                    Authentication authentication,
                                    RedirectAttributes redirectAttributes) {
        String username = authentication.getName();
        User currentUser = userService.getUserByUsername(username).orElse(null);
        if (currentUser != null) {
            currentUser.setPhone(phone);
            userService.updateUser(currentUser.getId(), currentUser);
            redirectAttributes.addFlashAttribute("successMessage", "Your contact number has been updated successfully.");
        }
        return "redirect:/employee/dashboard";
    }

    @PostMapping("/leave/request")
    public String submitLeaveRequest(@RequestParam String leaveType,
                                     @RequestParam String startDate,
                                     @RequestParam String endDate,
                                     @RequestParam String reason,
                                     RedirectAttributes redirectAttributes) {
        redirectAttributes.addFlashAttribute("successMessage",
                "Leave request for " + leaveType + " (" + startDate + " to " + endDate + ") submitted to your Manager for approval.");
        return "redirect:/employee/dashboard";
    }
}
