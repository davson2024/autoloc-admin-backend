package com.autoloc.admin.controller;

import com.autoloc.admin.entity.Utilisateur;
import com.autoloc.admin.repository.UtilisateurRepository;
import com.autoloc.admin.repository.ReservationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/utilisateurs")
@CrossOrigin(origins = "http://localhost:5173")
public class UtilisateurController {

    @Autowired
    private UtilisateurRepository utilisateurRepository;

    @Autowired
    private ReservationRepository reservationRepository;

    /**
     * GET /utilisateurs
     * Récupérer tous les utilisateurs avec leur nombre de réservations
     */
    @GetMapping
    public ResponseEntity<List<UtilisateurDTO>> getAllUtilisateurs() {
        List<Utilisateur> utilisateurs = utilisateurRepository.findAll();

        List<UtilisateurDTO> dtos = utilisateurs.stream()
                .map(u -> {
                    long nbReservations = reservationRepository.countByIdUtilisateur(u.getId());
                    return new UtilisateurDTO(u, nbReservations);
                })
                .collect(Collectors.toList());

        return ResponseEntity.ok(dtos);
    }

    /**
     * GET /utilisateurs/{id}
     * Récupérer un utilisateur par ID
     */
    @GetMapping("/{id}")
    public ResponseEntity<UtilisateurDTO> getUtilisateurById(@PathVariable Long id) {
        return utilisateurRepository.findById(id)
                .map(u -> {
                    long nbReservations = reservationRepository.countByIdUtilisateur(id);
                    return ResponseEntity.ok(new UtilisateurDTO(u, nbReservations));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * PUT /utilisateurs/{id}/toggle-actif
     * Note: Pour l'instant retourne juste l'utilisateur car pas de champ actif dans l'entité
     */
    @PutMapping("/{id}/toggle-actif")
    public ResponseEntity<Utilisateur> toggleActif(@PathVariable Long id) {
        return utilisateurRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * DELETE /utilisateurs/{id}
     * Supprimer un utilisateur
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUtilisateur(@PathVariable Long id) {
        if (utilisateurRepository.existsById(id)) {
            utilisateurRepository.deleteById(id);
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.notFound().build();
    }

    /**
     * GET /utilisateurs/stats
     * Statistiques des utilisateurs
     */
    @GetMapping("/stats")
    public ResponseEntity<UtilisateurStats> getStats() {
        long total = utilisateurRepository.count();

        UtilisateurStats stats = new UtilisateurStats(total);
        return ResponseEntity.ok(stats);
    }

    /**
     * DTO pour inclure le nombre de réservations
     */
    public static class UtilisateurDTO {
        private Long id;
        private String nom;
        private String prenom;
        private String email;
        private LocalDate dateInscription;
        private String nomComplet;
        private Long nombreReservations;
        private Boolean actif;

        public UtilisateurDTO(Utilisateur user, long nombreReservations) {
            this.id = user.getId();
            this.nom = user.getNom();
            this.prenom = user.getPrenom();
            this.email = user.getEmail();
            this.dateInscription = user.getDateInscription();
            this.nomComplet = user.getNomComplet();
            this.nombreReservations = nombreReservations;
            this.actif = true; // Par défaut actif (car pas de champ dans l'entité)
        }

        // Getters et Setters
        public Long getId() {
            return id;
        }

        public void setId(Long id) {
            this.id = id;
        }

        public String getNom() {
            return nom;
        }

        public void setNom(String nom) {
            this.nom = nom;
        }

        public String getPrenom() {
            return prenom;
        }

        public void setPrenom(String prenom) {
            this.prenom = prenom;
        }

        public String getEmail() {
            return email;
        }

        public void setEmail(String email) {
            this.email = email;
        }

        public LocalDate getDateInscription() {
            return dateInscription;
        }

        public void setDateInscription(LocalDate dateInscription) {
            this.dateInscription = dateInscription;
        }

        public String getNomComplet() {
            return nomComplet;
        }

        public void setNomComplet(String nomComplet) {
            this.nomComplet = nomComplet;
        }

        public Long getNombreReservations() {
            return nombreReservations;
        }

        public void setNombreReservations(Long nombreReservations) {
            this.nombreReservations = nombreReservations;
        }

        public Boolean getActif() {
            return actif;
        }

        public void setActif(Boolean actif) {
            this.actif = actif;
        }
    }

    /**
     * Classe pour les statistiques
     */
    public static class UtilisateurStats {
        private long total;
        private long actifs;
        private long inactifs;

        public UtilisateurStats(long total) {
            this.total = total;
            this.actifs = total; // Tous actifs par défaut
            this.inactifs = 0;
        }

        public long getTotal() {
            return total;
        }

        public void setTotal(long total) {
            this.total = total;
        }

        public long getActifs() {
            return actifs;
        }

        public void setActifs(long actifs) {
            this.actifs = actifs;
        }

        public long getInactifs() {
            return inactifs;
        }

        public void setInactifs(long inactifs) {
            this.inactifs = inactifs;
        }
    }
}