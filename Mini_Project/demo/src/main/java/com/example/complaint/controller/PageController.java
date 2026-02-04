package com.example.complaint.controller;

import com.example.complaint.service.ComplaintService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PageController {

    private final ComplaintService complaintService;

    public PageController(ComplaintService complaintService) {
        this.complaintService = complaintService;
    }

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("complaints", complaintService.getAllComplaints());
        return "index";
    }
}
