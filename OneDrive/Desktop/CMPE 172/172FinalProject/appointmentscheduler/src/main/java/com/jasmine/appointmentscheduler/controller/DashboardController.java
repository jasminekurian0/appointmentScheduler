package com.jasmine.appointmentscheduler.controller;

import com.jasmine.appointmentscheduler.model.User;
import com.jasmine.appointmentscheduler.service.AppointmentService;
import com.jasmine.appointmentscheduler.service.ClassSlotService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class DashboardController {

    private final AppointmentService appointmentService;
    private final ClassSlotService classSlotService;

    public DashboardController(
            AppointmentService appointmentService,
            ClassSlotService classSlotService
    ) {
        this.appointmentService = appointmentService;
        this.classSlotService = classSlotService;
    }

    @GetMapping("/customer/dashboard")
    public String customerDashboard(HttpSession session, Model model) {
        User user = (User) session.getAttribute("loggedInUser");

        if (user == null) {
            return "redirect:/login";
        }

        model.addAttribute("user", user);
        model.addAttribute("appointments", appointmentService.getAppointmentsForCustomer(user.getUserId()));

        return "customer-dashboard";
    }

    @GetMapping("/admin/dashboard")
    public String adminDashboard(HttpSession session, Model model) {
        User user = (User) session.getAttribute("loggedInUser");

        if (user == null) {
            return "redirect:/login";
        }

        if (!"INSTRUCTOR".equals(user.getRole())) {
            return "redirect:/customer/dashboard";
        }

        model.addAttribute("user", user);
        model.addAttribute("appointments", appointmentService.getAllAppointments());

        return "admin-dashboard";
    }

    @GetMapping("/admin/slots")
    public String manageSlots(HttpSession session, Model model) {
        User user = (User) session.getAttribute("loggedInUser");

        if (user == null) {
            return "redirect:/login";
        }

        if (!"INSTRUCTOR".equals(user.getRole())) {
            return "redirect:/customer/dashboard";
        }

        model.addAttribute("user", user);
        model.addAttribute("slots", classSlotService.getAllClassSlots());
        model.addAttribute("danceClasses", classSlotService.getAllDanceClasses());

        return "admin-slots";
    }

    @PostMapping("/admin/slots/add")
    public String addSlot(
            @RequestParam int classId,
            @RequestParam String classDate,
            @RequestParam String startTime,
            @RequestParam String endTime,
            @RequestParam int capacity,
            HttpSession session
    ) {
        User user = (User) session.getAttribute("loggedInUser");

        if (user == null) {
            return "redirect:/login";
        }

        if (!"INSTRUCTOR".equals(user.getRole())) {
            return "redirect:/customer/dashboard";
        }

        classSlotService.addClassSlot(
                classId,
                user.getUserId(),
                classDate,
                startTime,
                endTime,
                capacity
        );

        return "redirect:/admin/slots";
    }

    @PostMapping("/admin/slots/cancel")
    public String cancelSlot(
            @RequestParam int slotId,
            HttpSession session
    ) {
        User user = (User) session.getAttribute("loggedInUser");

        if (user == null) {
            return "redirect:/login";
        }

        if (!"INSTRUCTOR".equals(user.getRole())) {
            return "redirect:/customer/dashboard";
        }

        classSlotService.cancelClassSlot(slotId, user.getUserId());

        return "redirect:/admin/slots";
    }
}