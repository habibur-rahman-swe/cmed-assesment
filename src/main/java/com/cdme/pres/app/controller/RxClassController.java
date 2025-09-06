package com.cdme.pres.app.controller;


import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.cdme.pres.app.model.RxClassResponse;
import com.cdme.pres.app.service.RxClassService;

@Controller
public class RxClassController {

 private final RxClassService rxClassService;

 public RxClassController(RxClassService rxClassService) {
     this.rxClassService = rxClassService;
 }

 @GetMapping("/rxclasses")
 public String showRxClasses(Model model) {
     RxClassResponse response = rxClassService.getRxClasses();
     model.addAttribute("rxClasses", response.getRxclassMinConceptList().getRxclassMinConcept());
     return "rxclasses";
 }
}
