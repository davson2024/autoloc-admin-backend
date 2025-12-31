package com.autoloc.admin.service;

import com.autoloc.admin.entity.Voiture;
import com.autoloc.admin.repository.VoitureRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class VoitureService {

    private final VoitureRepository voitureRepository;

    public VoitureService(VoitureRepository voitureRepository) {
        this.voitureRepository = voitureRepository;
    }

    /**
     * Récupère toutes les voitures
     */
    public List<Voiture> getAllVoitures() {
        return voitureRepository.findAll();
    }

    /**
     * Récupère une voiture par son ID
     */
    public Optional<Voiture> getVoitureById(Long id) {
        return voitureRepository.findById(id);
    }

    /**
     * Récupère uniquement les voitures disponibles
     */
    public List<Voiture> getVoituresDisponibles() {
        return voitureRepository.findAll().stream()
                .filter(Voiture::estDisponible)
                .toList();
    }

    /**
     * Crée une nouvelle voiture
     */
    public Voiture creerVoiture(Voiture voiture) {
        if (voiture.getDisponible() == null) {
            voiture.setDisponible(true);
        }
        return voitureRepository.save(voiture);
    }

    /**
     * Met à jour une voiture existante
     */
    public Voiture updateVoiture(Long id, Voiture voitureDetails) {
        Voiture voiture = voitureRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Voiture non trouvée avec l'ID : " + id));

        voiture.setMarque(voitureDetails.getMarque());
        voiture.setModele(voitureDetails.getModele());
        voiture.setPrixParJour(voitureDetails.getPrixParJour());
        voiture.setDisponible(voitureDetails.getDisponible());

        // Champs optionnels
        if (voitureDetails.getImage() != null) {
            voiture.setImage(voitureDetails.getImage());
        }
        if (voitureDetails.getDescription() != null) {
            voiture.setDescription(voitureDetails.getDescription());
        }
        if (voitureDetails.getAnneeFabrication() != null) {
            voiture.setAnneeFabrication(voitureDetails.getAnneeFabrication());
        }
        if (voitureDetails.getCarburant() != null) {
            voiture.setCarburant(voitureDetails.getCarburant());
        }
        if (voitureDetails.getNombrePlaces() != null) {
            voiture.setNombrePlaces(voitureDetails.getNombrePlaces());
        }

        return voitureRepository.save(voiture);
    }

    /**
     * Change la disponibilité d'une voiture
     */
    public Voiture changerDisponibilite(Long id) {
        Voiture voiture = voitureRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Voiture non trouvée avec l'ID : " + id));

        // Utilise les méthodes de l'entité Voiture
        if (voiture.estDisponible()) {
            voiture.marquerIndisponible();
        } else {
            voiture.marquerDisponible();
        }

        return voitureRepository.save(voiture);
    }

    /**
     * Marque une voiture comme disponible
     */
    public Voiture marquerDisponible(Long id) {
        Voiture voiture = voitureRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Voiture non trouvée avec l'ID : " + id));

        voiture.marquerDisponible();
        return voitureRepository.save(voiture);
    }

    /**
     * Marque une voiture comme indisponible
     */
    public Voiture marquerIndisponible(Long id) {
        Voiture voiture = voitureRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Voiture non trouvée avec l'ID : " + id));

        voiture.marquerIndisponible();
        return voitureRepository.save(voiture);
    }

    /**
     * Supprime une voiture
     */
    public void deleteVoiture(Long id) {
        if (!voitureRepository.existsById(id)) {
            throw new RuntimeException("Voiture non trouvée avec l'ID : " + id);
        }
        voitureRepository.deleteById(id);
    }

    /**
     * Compte le nombre total de voitures
     */
    public long countVoitures() {
        return voitureRepository.count();
    }

    /**
     * Compte le nombre de voitures disponibles
     */
    public long countVoituresDisponibles() {
        return voitureRepository.findAll().stream()
                .filter(Voiture::estDisponible)
                .count();
    }

    /**
     * Vérifie si une voiture existe
     */
    public boolean voitureExists(Long id) {
        return voitureRepository.existsById(id);
    }
}