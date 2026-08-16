package com.example.demo.services;

import com.example.demo.model.Reservation;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.*;

@Service
public class ReservationService {
    private final Map<LocalDateTime, Reservation> reservations = new HashMap<>();

    public Reservation getReservation(LocalDateTime date) {
        return reservations.get(date);
    }

    public Reservation addReservation(Reservation reservation) throws Exception {
        if (reservations.containsKey(reservation.getDate())) {
            throw  new Exception("Reservation already exists");
        } else {
            reservations.put(reservation.getDate(), reservation);
        };
        return reservation;
    }

    public List<Reservation> getReservations() {
        return new ArrayList<>(reservations.values());
    }

    public void removeReservation(Reservation reservation) {
        reservations.remove(reservation.getDate());
    }
}
