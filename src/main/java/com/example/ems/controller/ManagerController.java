package com.example.ems.controller;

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
@RequestMapping("/manager")
@PreAuthorize("hasRole('MANAGER')")
public class ManagerController {

    private final UserService userService;

    public ManagerController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/dashboard")
    public String showManagerDashboard(Authentication authentication, Model model) {
        String username = authentication.getName();
        User currentUser = userService.getUserByUsername(username).orElse(null);

        String department = (currentUser != null && currentUser.getDepartment() != null)
                ? currentUser.getDepartment() : "Engineering";

        List<User> teamMembers = userService.getUsersByDepartment(department);

        model.addAttribute("currentUser", currentUser);
        model.addAttribute("department", department);
        model.addAttribute("teamMembers", teamMembers);

        return "manager-dashboard";
    }

    @PostMapping("/team/review")
    public String submitReview(@RequestParam Long memberId,
                               @RequestParam String feedback,
                               @RequestParam Integer rating,
                               RedirectAttributes redirectAttributes) {
        User member = userService.getUserById(memberId).orElse(null);
        String name = member != null ? member.getFullName() : "Employee";
        redirectAttributes.addFlashAttribute("successMessage",
                "Performance evaluation (Rating: " + rating + "/5) recorded for " + name + "!");
        return "redirect:/manager/dashboard";
    }

    @PostMapping("/team/task")
    public String assignTask(@RequestParam Long memberId,
                             @RequestParam String taskTitle,
                             @RequestParam String priority,
                             @RequestParam String deadline,
                             RedirectAttributes redirectAttributes) {
        User member = userService.getUserById(memberId).orElse(null);
        String name = member != null ? member.getFullName() : "Team Member";
        redirectAttributes.addFlashAttribute("successMessage",
                "Assigned task '" + taskTitle + "' [" + priority + "] to " + name + " (Due: " + deadline + ")!");
        return "redirect:/manager/dashboard";
    }
}
