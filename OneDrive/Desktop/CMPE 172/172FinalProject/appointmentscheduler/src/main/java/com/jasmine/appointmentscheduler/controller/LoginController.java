package com.jasmine.appointmentscheduler.controller;

import com.jasmine.appointmentscheduler.model.User;
import com.jasmine.appointmentscheduler.repository.UserRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class LoginController {

    private final UserRepository userRepository;

    public LoginController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }

    @PostMapping("/login")
    public String login(
            @RequestParam String email,
            @RequestParam String password,
            HttpSession session,
            Model model
    ) {
        User user = userRepository.findByEmailAndPassword(email, password);

        if (user == null) {
            model.addAttribute("errorMessage", "Invalid email or password.");
            return "login";
        }

        session.setAttribute("loggedInUser", user);

        if ("INSTRUCTOR".equals(user.getRole())) {
            return "redirect:/admin/dashboard";
        }

        return "redirect:/customer/dashboard";
    }

    @GetMapping("/register")
    public String registerPage() {
        return "register";
    }

    @PostMapping("/register")
    public String register(
            @RequestParam String name,
            @RequestParam String email,
            @RequestParam String password,
            @RequestParam String role,
            @RequestParam(required = false) String specialty,
            Model model
    ) {
        if (userRepository.emailExists(email)) {
            model.addAttribute("errorMessage", "An account with this email already exists.");
            return "register";
        }

        int userId = userRepository.createUser(name, email, password, role);

        if ("INSTRUCTOR".equals(role)) {
            userRepository.createInstructor(userId, specialty);
        } else {
            userRepository.createCustomer(userId);
        }

        model.addAttribute("successMessage", "Account created successfully. Please log in.");
        return "login";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/";
    }
}