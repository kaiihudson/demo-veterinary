package com.example.demo.services;

import com.example.demo.model.Patient;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class PatientService {
    private final Map<Long, Patient> patients = new HashMap<>();

    private Long idCounter = 1L;

    public List<Patient> getPatients() {
        return new ArrayList<>(patients.values());
    }

    public Patient getPatient(Long id) {
        return patients.get(id);
    }

    public Patient addPatient(Patient patient) {
        patient.setId(idCounter++);
        patients.put(patient.getId(), patient);
        return patient;
    }

    public void removePatient(Long id) {
        patients.remove(id);
    }
}
