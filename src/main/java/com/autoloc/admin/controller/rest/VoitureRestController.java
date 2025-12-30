package com.autoloc.admin.controller.rest;

import com.autoloc.admin.entity.Voiture;
import com.autoloc.admin.service.VoitureService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/voitures")
@CrossOrigin(origins = "http://localhost:3000")
public class VoitureRestController {

    private final VoitureService voitureService;

    public VoitureRestController(VoitureService voitureService) {
        this.voitureService = voitureService;
    }

    @GetMapping
    public List<Voiture> getVoitures() {
        return voitureService.getAllVoitures();
    }

    @PatchMapping("/{id}/disponibilite")
    public void changerDisponibilite(@PathVariable Long id) {
        voitureService.changerDisponibilite(id);
    }
}
