package com.example.complaint.controller;

import com.example.complaint.model.Complaint;
import com.example.complaint.service.ComplaintService;
import org.springframework.web.bind.annotation.*;
import org.springframework.stereotype.Controller;

import java.util.List;

@Controller
public class ComplaintController {

    private final ComplaintService complaintService;

    public ComplaintController(ComplaintService complaintService) {
        this.complaintService = complaintService;
    }

    // FORM SUBMIT
    @PostMapping("/submit")
    public String submitComplaint(
            @RequestParam String title,
            @RequestParam String description) {

        Complaint complaint = new Complaint();
        complaint.setTitle(title);
        complaint.setDescription(description);
        complaint.setStatus("OPEN");

        complaintService.saveComplaint(complaint);
        return "redirect:/";
    }

    // REST API (optional)
    @GetMapping("/complaints")
    @ResponseBody
    public List<Complaint> getComplaints() {
        return complaintService.getAllComplaints();
    }
}
