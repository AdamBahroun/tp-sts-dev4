package com.adam.voitures.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import com.adam.voitures.entities.Marque;
import com.adam.voitures.entities.Voiture;
import com.adam.voitures.repos.MarqueRepository;
import com.adam.voitures.repos.VoitureRepository;

@Service
public class VoitureServiceImpl implements VoitureService {

    @Autowired
    VoitureRepository voitureRepository;
    @Autowired
    MarqueRepository marqueRepository;

    @Override
    public Voiture saveVoiture(Voiture v) {
        return voitureRepository.save(v);
    }

    @Override
    public Voiture updateVoiture(Voiture v) {
        return voitureRepository.save(v);
    }

    @Override
    public void deleteVoiture(Voiture v) {
        voitureRepository.delete(v);
    }

    @Override
    public void deleteVoitureById(Long id) {
        voitureRepository.deleteById(id);
    }

    @Override
    public Voiture getVoiture(Long id) {
        return voitureRepository.findById(id).get();
    }

    @Override
    public List<Voiture> getAllVoitures() {
        return voitureRepository.findAll();
    }

    @Override
    public Page<Voiture> getAllVoituresParPage(int page, int size) {
        return voitureRepository.findAll(PageRequest.of(page, size));
    }

    @Override
    public List<Voiture> findByNomVoiture(String nom) {
        return voitureRepository.findByNomVoiture(nom);
    }

    @Override
    public List<Voiture> findByNomVoitureContains(String nom) {
        return voitureRepository.findByNomVoitureContains(nom);
    }

    @Override
    public List<Voiture> findByNomPrix(String nom, Double prix) {
        return voitureRepository.findByNomPrix(nom, prix);
    }

    @Override
    public List<Voiture> findByMarque(Marque marque) {
        return voitureRepository.findByMarque(marque);
    }

    @Override
    public List<Voiture> findByMarqueIdMarque(Long id) {
        return voitureRepository.findByMarqueIdMarque(id);
    }

    @Override
    public List<Voiture> findByOrderByNomVoitureAsc() {
        return voitureRepository.findByOrderByNomVoitureAsc();
    }

    @Override
    public List<Voiture> trierVoituresNomsPrix() {
        return voitureRepository.trierVoituresNomsPrix();
    }
    @Override
    public List<Marque> getAllMarques() {
        return marqueRepository.findAll();
    }
}