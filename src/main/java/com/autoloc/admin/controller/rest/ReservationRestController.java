package com.autoloc.admin.controller.rest;

import com.autoloc.admin.entity.Reservation;
import com.autoloc.admin.service.ReservationService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/reservations")
@CrossOrigin(origins = "http://localhost:3000")
public class ReservationRestController {

    private final ReservationService reservationService;

    public ReservationRestController(ReservationService reservationService) {
        this.reservationService = reservationService;
    }

    @GetMapping
    public List<Reservation> getReservations() {
        return reservationService.getToutesReservations();
    }

    @GetMapping("/en-attente")
    public List<Reservation> getReservationsEnAttente() {
        return reservationService.getReservationsEnAttente();
    }

    @PostMapping("/{id}/accepter")
    public void accepter(@PathVariable Long id) {
        reservationService.accepterReservation(id);
    }

    @PostMapping("/{id}/refuser")
    public void refuser(@PathVariable Long id) {
        reservationService.refuserReservation(id);
    }
}
