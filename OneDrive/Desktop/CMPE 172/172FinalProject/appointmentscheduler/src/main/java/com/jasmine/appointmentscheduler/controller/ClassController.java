package com.jasmine.appointmentscheduler.controller;

import com.jasmine.appointmentscheduler.service.ClassSlotService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ClassController {

    private final ClassSlotService classSlotService;

    public ClassController(ClassSlotService classSlotService) {
        this.classSlotService = classSlotService;
    }

    @GetMapping("/classes")
    public String viewClasses(Model model) {
        model.addAttribute("slots", classSlotService.getAllClassSlots());
        return "classes";
    }

    @GetMapping("/book")
    public String bookPage(Model model) {
        model.addAttribute("slots", classSlotService.getAllClassSlots());
        return "book";
    }
}