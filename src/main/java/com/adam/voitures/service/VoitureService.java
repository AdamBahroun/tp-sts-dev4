package com.adam.voitures.service;

import java.util.List;
import org.springframework.data.domain.Page;
import com.adam.voitures.entities.Marque;
import com.adam.voitures.entities.Voiture;

public interface VoitureService {
    Voiture saveVoiture(Voiture v);
    Voiture updateVoiture(Voiture v);
    void deleteVoiture(Voiture v);
    void deleteVoitureById(Long id);
    Voiture getVoiture(Long id);
    List<Voiture> getAllVoitures();
    Page<Voiture> getAllVoituresParPage(int page, int size);
    List<Voiture> findByNomVoiture(String nom);
    List<Voiture> findByNomVoitureContains(String nom);
    List<Voiture> findByNomPrix(String nom, Double prix);
    List<Voiture> findByMarque(Marque marque);
    List<Voiture> findByMarqueIdMarque(Long id);
    List<Voiture> findByOrderByNomVoitureAsc();
    List<Voiture> trierVoituresNomsPrix();
    List<Marque> getAllMarques();
}