package com.cdme.pres.app.service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.cdme.pres.app.model.Prescription;
import com.cdme.pres.app.repository.PrescriptionRepository;

@Service
public class PrescriptionService {

    private final PrescriptionRepository repository;

    public PrescriptionService(PrescriptionRepository repository) {
        this.repository = repository;
    }

    public List<Prescription> findAll() {
        return repository.findAll();
    }

    public Optional<Prescription> findById(Long id) {
        return repository.findById(id);
    }

    public Prescription save(Prescription prescription) {
        return repository.save(prescription);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }

    public List<Prescription> findByDateRange(LocalDate start, LocalDate end) {
        return repository.findByPrescriptionDateBetween(start, end);
    }
}