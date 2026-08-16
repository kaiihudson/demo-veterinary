package com.example.demo.controller;

import com.example.demo.model.Patient;
import com.example.demo.services.PatientService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/fichas")
public class FichasWeb {

    private final PatientService patientService;
    public FichasWeb(PatientService patientService) {
        this.patientService = patientService;
    }

    @GetMapping
    public String fichas(Model model) {
        model.addAttribute(
                "patients",
                patientService.getPatients()
        );
        return "fichas";
    }

    @GetMapping("/new")
    public String newPatient(Model model){
        model.addAttribute("patient", new Patient());
        return "patient-form";
    }

    @PostMapping
    public String newPatient(@ModelAttribute Patient patient){
        patientService.addPatient(patient);
        return "redirect:/fichas";
    }
}
