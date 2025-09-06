package com.cdme.pres.app.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.cdme.pres.app.model.DayWiseReport;
import com.cdme.pres.app.service.PrescriptionService;

@Controller
public class ReportController {

    private final PrescriptionService service;

    public ReportController(PrescriptionService service) {
        this.service = service;
    }

    @GetMapping("/reports/daywise")
    public String dayWiseReport(
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate,
            Model model) {

        if (startDate == null || endDate == null) {
            startDate = LocalDate.now().withDayOfMonth(1);
            endDate = startDate.plusMonths(1).minusDays(1);
        }

        List<DayWiseReport> report = service.getDayWiseReport(startDate, endDate);

        model.addAttribute("report", report);
        model.addAttribute("startDate", startDate);
        model.addAttribute("endDate", endDate);

        return "daywise-report";
    }
}
