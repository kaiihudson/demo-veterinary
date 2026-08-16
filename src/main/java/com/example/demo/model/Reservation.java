package com.example.demo.model;

import java.time.LocalDateTime;

public class Reservation {
    private LocalDateTime date;
    private Patient patient;
    public Reservation() {
    }
    public Reservation(LocalDateTime date, Patient patient) {
        this.date = date;
        this.patient = patient;
    }
    public LocalDateTime getDate() {
        return date;
    }

    public void setDate(LocalDateTime date) {
        this.date = date;
    }

    public Patient getPatient() {
        return patient;
    }

    public void setPatient(Patient patient) {
        this.patient = patient;
    }
}
