package com.autoloc.admin.service;

import com.autoloc.admin.entity.Voiture;
import com.autoloc.admin.repository.VoitureRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VoitureService {

    private final VoitureRepository voitureRepository;

    public VoitureService(VoitureRepository voitureRepository) {
        this.voitureRepository = voitureRepository;
    }

    public List<Voiture> getAllVoitures() {
        return voitureRepository.findAll();
    }

    public void changerDisponibilite(Long id) {
        Voiture voiture = voitureRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Voiture non trouvée"));

        voiture.setDisponible(!voiture.isDisponible());
        voitureRepository.save(voiture);
    }
}
