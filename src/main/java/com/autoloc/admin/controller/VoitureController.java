package com.autoloc.admin.controller;

import com.autoloc.admin.entity.Voiture;
import com.autoloc.admin.repository.VoitureRepository;
import com.autoloc.admin.service.VoitureService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/voitures")
@CrossOrigin(origins = "http://localhost:5173")
public class VoitureController {

    @Autowired
    private VoitureRepository voitureRepository;

    @Autowired
    private VoitureService voitureService;

    /**
     * GET /voitures
     * Récupérer toutes les voitures
     */
    @GetMapping
    public ResponseEntity<List<Voiture>> getAllVoitures() {
        List<Voiture> voitures = voitureRepository.findAll();
        return ResponseEntity.ok(voitures);
    }

    /**
     * GET /voitures/{id}
     * Récupérer une voiture par ID
     */
    @GetMapping("/{id}")
    public ResponseEntity<Voiture> getVoitureById(@PathVariable Long id) {
        return voitureRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * POST /voitures
     * Créer une nouvelle voiture
     */
    @PostMapping
    public ResponseEntity<Voiture> createVoiture(@RequestBody Voiture voiture) {
        Voiture created = voitureRepository.save(voiture);
        return ResponseEntity.ok(created);
    }

    /**
     * PUT /voitures/{id}
     * Mettre à jour une voiture
     */
    @PutMapping("/{id}")
    public ResponseEntity<Voiture> updateVoiture(@PathVariable Long id, @RequestBody Voiture voiture) {
        return voitureRepository.findById(id)
                .map(existing -> {
                    voiture.setId(id);
                    Voiture updated = voitureRepository.save(voiture);
                    return ResponseEntity.ok(updated);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * DELETE /voitures/{id}
     * Supprimer une voiture
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteVoiture(@PathVariable Long id) {
        if (voitureRepository.existsById(id)) {
            voitureRepository.deleteById(id);
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.notFound().build();
    }

    /**
     * PUT /voitures/{id}/disponibilite
     * Changer la disponibilité d'une voiture (toggle)
     */
    @PutMapping("/{id}/disponibilite")
    public ResponseEntity<Voiture> changerDisponibilite(@PathVariable Long id) {
        try {
            Voiture voiture = voitureService.changerDisponibilite(id);
            return ResponseEntity.ok(voiture);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    /**
     * GET /voitures/disponibles
     * Récupérer uniquement les voitures disponibles (pour l'app mobile)
     */
    @GetMapping("/disponibles")
    public ResponseEntity<List<Voiture>> getVoituresDisponibles() {
        List<Voiture> voitures = voitureService.getVoituresDisponibles();
        return ResponseEntity.ok(voitures);
    }

    /**
     * GET /voitures/stats
     * Statistiques sur les voitures
     */
    @GetMapping("/stats")
    public ResponseEntity<VoitureStats> getStats() {
        long total = voitureService.countVoitures();
        long disponibles = voitureService.countVoituresDisponibles();

        VoitureStats stats = new VoitureStats(total, disponibles);
        return ResponseEntity.ok(stats);
    }

    // Classe interne pour les statistiques
    public static class VoitureStats {
        private long total;
        private long disponibles;
        private long indisponibles;

        public VoitureStats(long total, long disponibles) {
            this.total = total;
            this.disponibles = disponibles;
            this.indisponibles = total - disponibles;
        }

        public long getTotal() {
            return total;
        }

        public void setTotal(long total) {
            this.total = total;
        }

        public long getDisponibles() {
            return disponibles;
        }

        public void setDisponibles(long disponibles) {
            this.disponibles = disponibles;
        }

        public long getIndisponibles() {
            return indisponibles;
        }

        public void setIndisponibles(long indisponibles) {
            this.indisponibles = indisponibles;
        }
    }
}
