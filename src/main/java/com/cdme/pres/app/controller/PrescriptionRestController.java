package com.cdme.pres.app.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cdme.pres.app.model.Prescription;
import com.cdme.pres.app.service.PrescriptionService;

@RestController
@RequestMapping("/api/v1/prescriptions")
public class PrescriptionRestController {

    private final PrescriptionService service;

    public PrescriptionRestController(PrescriptionService service) {
        this.service = service;
    }

    // Get all prescriptions
    @GetMapping
    public List<Prescription> getAllPrescriptions() {
        return service.findAll();
    }

    // Get prescription by ID
    @GetMapping("/{id}")
    public Prescription getPrescription(@PathVariable Long id) {
        return service.findById(id)
                .orElseThrow(() -> new RuntimeException("Prescription not found with id: " + id));
    }

    // Create new prescription
    @PostMapping
    public Prescription createPrescription(@RequestBody Prescription prescription) {
        return service.save(prescription);
    }

    // Update prescription
    @PutMapping("/{id}")
    public Prescription updatePrescription(@PathVariable Long id, @RequestBody Prescription updatedPrescription) {
        updatedPrescription.setId(id);
        return service.save(updatedPrescription);
    }

    // Delete prescription
    @DeleteMapping("/{id}")
    public String deletePrescription(@PathVariable Long id) {
        service.delete(id);
        return "Prescription deleted successfully";
    }
}
