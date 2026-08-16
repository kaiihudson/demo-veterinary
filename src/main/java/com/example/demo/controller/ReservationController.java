package com.example.demo.controller;

import com.example.demo.model.Patient;
import com.example.demo.model.Reservation;
import com.example.demo.services.PatientService;
import com.example.demo.services.ReservationService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/reservations")
public class ReservationController {

    private final ReservationService reservationService;
    private final PatientService patientService;

    public ReservationController(ReservationService reservationService, PatientService patientService) {
        this.reservationService = reservationService;
        this.patientService = patientService;
    }

    @GetMapping
    public String reservations(Model model) {
        model.addAttribute(
                "reservations",
                reservationService.getReservations()
        );
        model.addAttribute("patients", patientService.getPatients());

        return "reservations";
    }

    @GetMapping("/new")
    public String newReservation(Model model) {
        List<Patient> patients = patientService.getPatients();
        if (patients.isEmpty()) {
            model.addAttribute("error", "No existen pacientes reservados");
            return "reservation-form";
        }
        model.addAttribute("patients", patients);
        model.addAttribute("reservation", new Reservation());

        return "reservation-form";
    }

    @PostMapping
    public String addReservation(
            @ModelAttribute Reservation reservation,
            @RequestParam Long patientId,
            Model model
    ) {
        Patient patient = patientService.getPatient(patientId);
        reservation.setPatient(patient);
        try {
            reservationService.addReservation(reservation);
            return "redirect:/reservations";

        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
            return "reservation-form";
        }
    }
}