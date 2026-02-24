package com.adam.voitures;

import java.util.Date;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import com.adam.voitures.entities.Voiture;
import com.adam.voitures.repos.VoitureRepository;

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
}