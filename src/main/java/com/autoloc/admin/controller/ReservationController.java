package com.autoloc.admin.controller;

import com.autoloc.admin.entity.Reservation;
import com.autoloc.admin.repository.ReservationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/reservations")
@CrossOrigin(origins = "http://localhost:5173")
public class ReservationController {


    @Autowired
    private ReservationRepository reservationRepository;


    /**
     * GET /reservations
     * Récupérer toutes les réservations
     */
    @GetMapping
    public ResponseEntity<List<Reservation>> getAllReservations() {
        List<Reservation> reservations = reservationRepository.findAll();
        return ResponseEntity.ok(reservations);
    }

    /**
     * GET /reservations/{id}
     * Récupérer une réservation par ID
     */
    @GetMapping("/{id}")
    public ResponseEntity<Reservation> getReservationById(@PathVariable Long id) {
        return reservationRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * PUT /reservations/{id}/valider
     * Valider une réservation
     */
    @PutMapping("/{id}/valider")
    public ResponseEntity<Reservation> validerReservation(@PathVariable Long id) {
        return reservationRepository.findById(id)
                .map(reservation -> {
                    reservation.setStatut("VALIDÉE");
                    Reservation updated = reservationRepository.save(reservation);
                    return ResponseEntity.ok(updated);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * PUT /reservations/{id}/refuser
     * Refuser une réservation
     */
    @PutMapping("/{id}/refuser")
    public ResponseEntity<Reservation> refuserReservation(@PathVariable Long id) {
        return reservationRepository.findById(id)
                .map(reservation -> {
                    reservation.setStatut("REFUSÉE");
                    Reservation updated = reservationRepository.save(reservation);
                    return ResponseEntity.ok(updated);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * GET /reservations/stats
     * Récupérer les statistiques
     */
    @GetMapping("/stats")
    public ResponseEntity<Map<String, Object>> getStats() {
        Map<String, Object> stats = new HashMap<>();

        // Total réservations
        long totalReservations = reservationRepository.count();
        stats.put("totalReservations", totalReservations);

        // Réservations en attente
        long enAttente = reservationRepository.findAll().stream()
                .filter(r -> "EN_ATTENTE".equals(r.getStatut()))
                .count();
        stats.put("reservationsEnAttente", enAttente);

        // Total voitures (à adapter selon votre logique)
        stats.put("totalVoitures", 12);

        // Revenus (somme des montants validés)
        double revenus = reservationRepository.findAll().stream()
                .filter(r -> "VALIDÉE".equals(r.getStatut()) || "VALIDEE".equals(r.getStatut()))
                .mapToDouble(r -> r.getMontantTotal() != null ? r.getMontantTotal() : 0)
                .sum();
        stats.put("revenus", revenus);

        return ResponseEntity.ok(stats);
    }

    /**
     * POST /reservations
     * Créer une nouvelle réservation
     */
    @PostMapping
    public ResponseEntity<Reservation> createReservation(@RequestBody Reservation reservation) {
        reservation.setStatut("EN_ATTENTE");
        Reservation created = reservationRepository.save(reservation);
        return ResponseEntity.ok(created);
    }

    /**
     * DELETE /reservations/{id}
     * Supprimer une réservation
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteReservation(@PathVariable Long id) {
        if (reservationRepository.existsById(id)) {
            reservationRepository.deleteById(id);
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.notFound().build();
    }

}