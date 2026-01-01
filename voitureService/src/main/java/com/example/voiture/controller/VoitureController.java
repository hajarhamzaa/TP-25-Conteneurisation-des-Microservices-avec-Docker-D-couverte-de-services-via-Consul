package com.example.voiture.controller;

import com.example.voiture.model.Voiture;
import com.example.voiture.repository.VoitureRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/voitures")
public class VoitureController {

    @Autowired
    private VoitureRepository voitureRepository;

    @GetMapping
    public List<Voiture> getAllVoitures() {
        return voitureRepository.findAll();
    }

    @GetMapping("/{id}")
    public Voiture getVoitureById(@PathVariable Long id) {
        return voitureRepository.findById(id).orElse(null);
    }

    @GetMapping("/client/{clientId}")
    public List<Voiture> getVoituresByClientId(@PathVariable Long clientId) {
        return voitureRepository.findAll().stream()
                .filter(voiture -> clientId.equals(voiture.getClientId()))
                .toList();
    }

    @PostMapping
    public Voiture createVoiture(@RequestBody Voiture voiture) {
        return voitureRepository.save(voiture);
    }

    @PutMapping("/{id}")
    public Voiture updateVoiture(@PathVariable Long id, @RequestBody Voiture voiture) {
        Voiture existingVoiture = voitureRepository.findById(id).orElse(null);
        if (existingVoiture != null) {
            existingVoiture.setMarque(voiture.getMarque());
            existingVoiture.setModele(voiture.getModele());
            existingVoiture.setImmatriculation(voiture.getImmatriculation());
            existingVoiture.setClientId(voiture.getClientId());
            return voitureRepository.save(existingVoiture);
        }
        return null;
    }

    @DeleteMapping("/{id}")
    public void deleteVoiture(@PathVariable Long id) {
        voitureRepository.deleteById(id);
    }
}
