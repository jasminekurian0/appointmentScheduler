package com.jasmine.appointmentscheduler.controller;

import com.jasmine.appointmentscheduler.model.User;
import com.jasmine.appointmentscheduler.service.AppointmentService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class AppointmentController {

    private final AppointmentService appointmentService;

    public AppointmentController(AppointmentService appointmentService) {
        this.appointmentService = appointmentService;
    }

    @PostMapping("/book")
    public String bookAppointment(
            @RequestParam int slotId,
            HttpSession session,
            Model model
    ) {
        User user = (User) session.getAttribute("loggedInUser");

        if (user == null) {
            return "redirect:/login";
        }

        String result = appointmentService.bookAppointment(
                user.getUserId(),
                slotId
        );

        if ("SUCCESS".equals(result)) {
            return "confirmation";
        }

        if ("DUPLICATE".equals(result)) {
            model.addAttribute(
                    "errorMessage",
                    "You have already reserved this class. Please choose a different class."
            );
            return "booking-error";
        }

        model.addAttribute(
                "errorMessage",
                "Sorry, this class is full. Please choose another slot."
        );

        return "booking-error";
    }

    @PostMapping("/cancel")
    public String cancelAppointment(
            @RequestParam int appointmentId,
            HttpSession session
    ) {
        User user = (User) session.getAttribute("loggedInUser");

        if (user == null) {
            return "redirect:/login";
        }

        appointmentService.cancelAppointment(
                appointmentId,
                user.getUserId()
        );

        return "redirect:/customer/dashboard";
    }
}