package com.autoloc.admin.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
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
    private String statut = "EN_ATTENTE";

    @Column(name = "dateReservation", nullable = false)
    private LocalDate dateReservation;

    // Relations - EAGER pour charger automatiquement
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "idUtilisateur", insertable = false, updatable = false)
    @JsonIgnoreProperties({"motDePasse", "dateInscription"})
    private Utilisateur utilisateur;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "idVoiture", insertable = false, updatable = false)
    @JsonIgnoreProperties({"disponible"})
    private Voiture voiture;

    // Méthodes métier
    public int calculerDuree() {
        return (int) ChronoUnit.DAYS.between(dateDebut, dateFin);
    }

    public void valider() {
        this.statut = "VALIDÉE";
    }

    public void refuser() {
        this.statut = "REFUSÉE";
    }

    public void annuler() {
        this.statut = "ANNULEE";
    }

    public boolean estEnAttente() {
        return "EN_ATTENTE".equals(this.statut);
    }

    public boolean estValidee() {
        return "VALIDÉE".equals(this.statut) || "VALIDEE".equals(this.statut);
    }

    public boolean estTerminee() {
        return LocalDate.now().isAfter(dateFin);
    }

    public String getStatutFormate() {
        return switch (statut) {
            case "EN_ATTENTE" -> "En attente";
            case "VALIDÉE", "VALIDEE" -> "Validée";
            case "REFUSÉE", "REFUSEE" -> "Refusée";
            case "ANNULEE" -> "Annulée";
            case "TERMINEE" -> "Terminée";
            default -> statut;
        };
    }
}