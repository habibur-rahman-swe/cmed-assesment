package com.cdme.pres.app.service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.cdme.pres.app.model.DayWiseReport;
import com.cdme.pres.app.model.Prescription;
import com.cdme.pres.app.repository.PrescriptionRepository;

import jakarta.validation.Valid;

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
    
    public List<DayWiseReport> getDayWiseReport(LocalDate startDate, LocalDate endDate) {
        List<Object[]> results = repository.countPrescriptionsByDate(startDate, endDate);
        return results.stream()
                .map(r -> new DayWiseReport((LocalDate) r[0], (Long) r[1]))
                .toList();
    }

	public void update(@Valid Prescription prescription) {
		Prescription existing = repository.findById(prescription.getId())
				.orElseThrow(() -> new RuntimeException("Prescription not found with id: " + prescription.getId()));
		existing.setPatientName(prescription.getPatientName());
		existing.setPatientAge(prescription.getPatientAge());
		existing.setPatientGender(prescription.getPatientGender());
		existing.setDiagnosis(prescription.getDiagnosis());
		existing.setMedicines(prescription.getMedicines());
		existing.setNextVisitDate(prescription.getNextVisitDate());
		existing.setPrescriptionDate(prescription.getPrescriptionDate());
		repository.save(existing);
	}
}