package com.autoloc.admin.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

@Entity
@Table(name = "reservations")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Reservation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idReservation")
    private Long id;

    @Column(name = "idUtilisateur", nullable = false)
    private Long idUtilisateur;

    @Column(name = "idVoiture", nullable = false)
    private Long idVoiture;

    @Column(name = "dateDebut", nullable = false)
    private LocalDate dateDebut;

    @Column(name = "dateFin", nullable = false)
    private LocalDate dateFin;

    @Column(name = "montantTotal", nullable = false)
    private Double montantTotal;

    @Column(nullable = false)
    private String statut = "EN_ATTENTE"; // EN_ATTENTE, VALIDEE, REFUSEE, ANNULEE, TERMINEE

    @Column(name = "dateReservation", nullable = false)
    private LocalDate dateReservation;

    // Relations
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idUtilisateur", insertable = false, updatable = false)
    private Utilisateur utilisateur;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idVoiture", insertable = false, updatable = false)
    private Voiture voiture;

    // Méthodes métier
    public int calculerDuree() {
        return (int) ChronoUnit.DAYS.between(dateDebut, dateFin);
    }

    public void valider() {
        this.statut = "VALIDEE";
    }

    public void refuser() {
        this.statut = "REFUSEE";
    }

    public void annuler() {
        this.statut = "ANNULEE";
    }

    public boolean estEnAttente() {
        return "EN_ATTENTE".equals(this.statut);
    }

    public boolean estValidee() {
        return "VALIDEE".equals(this.statut);
    }

    public boolean estTerminee() {
        return LocalDate.now().isAfter(dateFin);
    }

    public String getStatutFormate() {
        return switch (statut) {
            case "EN_ATTENTE" -> "En attente";
            case "VALIDEE" -> "Validée";
            case "REFUSEE" -> "Refusée";
            case "ANNULEE" -> "Annulée";
            case "TERMINEE" -> "Terminée";
            default -> statut;
        };
    }
}