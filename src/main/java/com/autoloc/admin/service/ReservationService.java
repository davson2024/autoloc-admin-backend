package com.autoloc.admin.service;

import com.autoloc.admin.entity.Reservation;
import com.autoloc.admin.entity.Voiture;
import com.autoloc.admin.repository.ReservationRepository;
import com.autoloc.admin.repository.VoitureRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReservationService {

    private final ReservationRepository reservationRepository;
    private final VoitureRepository voitureRepository;

    public ReservationService(ReservationRepository reservationRepository,
                              VoitureRepository voitureRepository) {
        this.reservationRepository = reservationRepository;
        this.voitureRepository = voitureRepository;
    }

    public List<Reservation> getToutesReservations() {
        return reservationRepository.findAll();
    }

    public List<Reservation> getReservationsEnAttente() {
        return reservationRepository.findByStatut("EN_ATTENTE");
    }

    public void accepterReservation(Long id) {
        Reservation reservation = reservationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Réservation non trouvée"));

        reservation.valider();

        Voiture voiture = voitureRepository.findById(reservation.getIdVoiture())
                .orElseThrow(() -> new RuntimeException("Voiture non trouvée"));

        voiture.setDisponible(false);

        reservationRepository.save(reservation);
        voitureRepository.save(voiture);
    }

    public void refuserReservation(Long id) {
        Reservation reservation = reservationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Réservation non trouvée"));

        reservation.refuser();
        reservationRepository.save(reservation);
    }
}
