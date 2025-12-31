package com.autoloc.admin.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "voitures")
@Data
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class Voiture {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(nullable = false, length = 50)
    private String marque;

    @Column(nullable = false, length = 50)
    private String modele;

    @Column(name = "prix_par_jour", nullable = false)
    private Double prixParJour;

    @Column(nullable = false)
    private Boolean disponible = true;

    @Column(length = 500)
    private String image; // URL de l'image (optionnel)

    @Column(length = 1000)
    private String description; // Description de la voiture (optionnel)

    @Column(name = "annee_fabrication")
    private Integer anneeFabrication; // Année (optionnel)

    @Column(length = 20)
    private String carburant; // Essence, Diesel, Électrique... (optionnel)

    @Column(name = "nombre_places")
    private Integer nombrePlaces; // 2, 5, 7... (optionnel)

    // Méthodes métier utiles

    /**
     * Retourne le nom complet de la voiture (Marque Modèle)
     */
    public String getNomComplet() {
        return marque + " " + modele;
    }

    /**
     * Vérifie si la voiture est disponible
     */
    public boolean estDisponible() {
        return disponible != null && disponible;
    }

    /**
     * Rend la voiture indisponible
     */
    public void marquerIndisponible() {
        this.disponible = false;
    }

    /**
     * Rend la voiture disponible
     */
    public void marquerDisponible() {
        this.disponible = true;
    }

    /**
     * Calcule le prix pour un nombre de jours donné
     */
    public Double calculerPrixTotal(int nombreJours) {
        if (prixParJour == null || nombreJours <= 0) {
            return 0.0;
        }
        return prixParJour * nombreJours;
    }

    /**
     * Retourne une description formatée pour l'affichage
     */
    public String getDescriptionComplete() {
        StringBuilder sb = new StringBuilder();
        sb.append(getNomComplet());

        if (anneeFabrication != null) {
            sb.append(" (").append(anneeFabrication).append(")");
        }

        if (carburant != null) {
            sb.append(" - ").append(carburant);
        }

        if (nombrePlaces != null) {
            sb.append(" - ").append(nombrePlaces).append(" places");
        }

        return sb.toString();
    }
}