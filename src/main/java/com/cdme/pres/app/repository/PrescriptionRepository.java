package com.cdme.pres.app.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.cdme.pres.app.model.Prescription;

public interface PrescriptionRepository extends JpaRepository<Prescription, Long> {
	
    List<Prescription> findByPrescriptionDateBetween(LocalDate start, LocalDate end);
    
    @Query("SELECT p.prescriptionDate, COUNT(p) " +
            "FROM Prescription p " +
            "WHERE p.prescriptionDate BETWEEN :startDate AND :endDate " +
            "GROUP BY p.prescriptionDate " +
            "ORDER BY p.prescriptionDate ASC")
     List<Object[]> countPrescriptionsByDate(LocalDate startDate, LocalDate endDate);
     
}