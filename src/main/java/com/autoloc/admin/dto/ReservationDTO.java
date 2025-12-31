package com.autoloc.admin.dto;

import com.autoloc.admin.entity.Reservation;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

/**
 * DTO pour envoyer les réservations au frontend
 * avec les informations du client et de la voiture
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ReservationDTO {

    private Long id;
    private String client;
    private String voiture;
    private LocalDate dateDebut;
    private LocalDate dateFin;
    private String statut;
    private Double montant;

    /**
     * Constructeur depuis une entité Reservation
     */
    public ReservationDTO(Reservation reservation) {
        this.id = reservation.getId();

        // Client : nom complet ou "Client inconnu"
        if (reservation.getUtilisateur() != null) {
            this.client = reservation.getUtilisateur().getNomComplet();
        } else {
            this.client = "Client inconnu";
        }

        // Voiture : marque + modèle
        if (reservation.getVoiture() != null) {
            this.voiture = reservation.getVoiture().getMarque() + " " +
                    reservation.getVoiture().getModele();
        } else {
            this.voiture = "Voiture inconnue";
        }

        this.dateDebut = reservation.getDateDebut();
        this.dateFin = reservation.getDateFin();
        this.statut = reservation.getStatut();
        this.montant = reservation.getMontantTotal();
    }
}