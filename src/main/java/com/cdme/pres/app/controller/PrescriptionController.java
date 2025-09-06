package com.cdme.pres.app.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.cdme.pres.app.model.Prescription;
import com.cdme.pres.app.service.PrescriptionService;

import jakarta.validation.Valid;

@Controller
@RequestMapping("/prescriptions")
public class PrescriptionController {

    private final PrescriptionService service;

    public PrescriptionController(PrescriptionService service) {
        this.service = service;
    }

    // List prescriptions (with optional date filter)
    @GetMapping
    public String listPrescriptions(
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate,
            Model model) {

        List<Prescription> prescriptions;

        if (startDate != null && endDate != null) {
            prescriptions = service.findByDateRange(startDate, endDate);
        } else {
            // default: prescriptions from the current month
            LocalDate firstDay = LocalDate.now().withDayOfMonth(1);
            LocalDate lastDay = firstDay.plusMonths(1).minusDays(1);
            prescriptions = service.findByDateRange(firstDay, lastDay);
            startDate = firstDay;
            endDate = lastDay;
        }

        model.addAttribute("prescriptions", prescriptions);
        model.addAttribute("startDate", startDate);
        model.addAttribute("endDate", endDate);

        return "prescriptions";
    }

    // Show create form
    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("prescription", new Prescription());
        return "prescription-form";
    }

    // Save new prescription
    @PostMapping
    public String savePrescription(@Valid @ModelAttribute Prescription prescription) {
        service.save(prescription);
        return "redirect:/prescriptions";
    }

    // Edit form
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        Prescription prescription = service.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid prescription ID: " + id));
        model.addAttribute("prescription", prescription);
        return "prescription-form";
    }

    // Update
    @PostMapping("/update/{id}")
    public String updatePrescription(@PathVariable Long id, @Valid @ModelAttribute Prescription prescription) {
        prescription.setId(id);
        service.update(prescription);
        return "redirect:/prescriptions";
    }

    // Delete
    @GetMapping("/delete/{id}")
    public String deletePrescription(@PathVariable Long id) {
        service.delete(id);
        return "redirect:/prescriptions";
    }
}
