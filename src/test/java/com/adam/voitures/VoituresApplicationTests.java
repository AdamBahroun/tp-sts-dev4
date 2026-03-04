package com.adam.voitures;

import java.util.Date;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import com.adam.voitures.entities.Voiture;
import com.adam.voitures.repos.VoitureRepository;
import com.adam.voitures.entities.Marque;

@SpringBootTest
class VoituresApplicationTests {

    @Autowired
    private VoitureRepository voitureRepository;

    @Test
    public void testCreateVoiture() {
        Voiture v = new Voiture("Toyota Corolla", 25000.0, new Date());
        voitureRepository.save(v);
    }

    @Test
    public void testFindVoiture() {
        Voiture v = voitureRepository.findById(36L).get();
        System.out.println(v);
    }

    @Test
    public void testUpdateVoiture() {
        Voiture v = voitureRepository.findById(36L).get();
        v.setPrixVoiture(20000.0);
        voitureRepository.save(v);
    }

    @Test
    public void testDeleteVoiture() {
        voitureRepository.deleteById(1L);
    }

    @Test
    public void testListerToutesVoitures() {
        List<Voiture> voitures = voitureRepository.findAll();
        for (Voiture v : voitures) {
            System.out.println(v);
        }
    }
    @Test
    public void testFindByNomVoiture() {
        List<Voiture> voitures = voitureRepository.findByNomVoiture("Toyota Corolla");
        for (Voiture v : voitures) {
            System.out.println(v);
        }
    }

    @Test
    public void testFindByNomVoitureContains() {
        List<Voiture> voitures = voitureRepository.findByNomVoitureContains("Toyota");
        for (Voiture v : voitures) {
            System.out.println(v);
        }
    }
    @Test
    public void testFindByNomPrix() {
        List<Voiture> voitures = voitureRepository.findByNomPrix("Corolla", 20000.0);
        for (Voiture v : voitures) {
            System.out.println(v);
        }
    }
    @Test
    public void testFindByMarque() {
        Marque m = new Marque();
        m.setIdMarque(1L);
        List<Voiture> voitures = voitureRepository.findByMarque(m);
        for (Voiture v : voitures) {
            System.out.println(v);
        }
    }
    @Test
    public void testFindByMarqueIdMarque() {
        List<Voiture> voitures = voitureRepository.findByMarqueIdMarque(1L);
        for (Voiture v : voitures) {
            System.out.println(v);
        }
    }
    @Test
    public void testFindByOrderByNomVoitureAsc() {
        List<Voiture> voitures = voitureRepository.findByOrderByNomVoitureAsc();
        for (Voiture v : voitures) {
            System.out.println(v);
        }
    }

    @Test
    public void testTrierVoituresNomsPrix() {
        List<Voiture> voitures = voitureRepository.trierVoituresNomsPrix();
        for (Voiture v : voitures) {
            System.out.println(v);
        }
    }
}