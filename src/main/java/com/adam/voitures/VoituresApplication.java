package com.adam.voitures;

import java.util.Date;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import com.adam.voitures.entities.Voiture;
import com.adam.voitures.service.VoitureService;

@SpringBootApplication
public class VoituresApplication implements CommandLineRunner {

    @Autowired
    VoitureService voitureService;

    public static void main(String[] args) {
        SpringApplication.run(VoituresApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        voitureService.saveVoiture(new Voiture("Toyota Corolla", 25000.0, new Date()));
        voitureService.saveVoiture(new Voiture("Renault Clio", 18000.0, new Date()));
        voitureService.saveVoiture(new Voiture("Peugeot 208", 20000.0, new Date()));
        voitureService.saveVoiture(new Voiture("BMW X5", 75000.0, new Date()));
        voitureService.saveVoiture(new Voiture("Mercedes C200", 55000.0, new Date()));
    }
}