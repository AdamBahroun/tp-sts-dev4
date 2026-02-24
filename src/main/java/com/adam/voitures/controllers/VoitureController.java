package com.adam.voitures.controllers;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import com.adam.voitures.entities.Voiture;
import com.adam.voitures.service.VoitureService;

@Controller
public class VoitureController {

    @Autowired
    VoitureService voitureService;

    @RequestMapping("/ListeVoitures")
    public String listeVoitures(ModelMap modelMap,
        @RequestParam(name="page", defaultValue="0") int page,
        @RequestParam(name="size", defaultValue="2") int size) {
        Page<Voiture> voitures = voitureService.getAllVoituresParPage(page, size);
        modelMap.addAttribute("voitures", voitures);
        modelMap.addAttribute("pages", new int[voitures.getTotalPages()]);
        modelMap.addAttribute("currentPage", page);
        modelMap.addAttribute("size", size);
        return "listeVoitures";
    }

    @RequestMapping("/showCreate")
    public String showCreate() {
        return "createVoiture";
    }

    @RequestMapping("/saveVoiture")
    public String saveVoiture(@ModelAttribute("voiture") Voiture voiture,
            @RequestParam("date") String date,
            ModelMap modelMap) throws ParseException {
        SimpleDateFormat dateformat = new SimpleDateFormat("yyyy-MM-dd");
        Date dateCreation = dateformat.parse(String.valueOf(date));
        voiture.setDateCreation(dateCreation);
        Voiture savedVoiture = voitureService.saveVoiture(voiture);
        String msg = "Voiture enregistrée avec Id " + savedVoiture.getIdVoiture();
        modelMap.addAttribute("msg", msg);
        return "createVoiture";
    }

    @RequestMapping("/supprimerVoiture")
    public String supprimerVoiture(@RequestParam("id") Long id,
        ModelMap modelMap,
        @RequestParam(name="page", defaultValue="0") int page,
        @RequestParam(name="size", defaultValue="2") int size) {
        voitureService.deleteVoitureById(id);
        Page<Voiture> voitures = voitureService.getAllVoituresParPage(page, size);
        modelMap.addAttribute("voitures", voitures);
        modelMap.addAttribute("pages", new int[voitures.getTotalPages()]);
        modelMap.addAttribute("currentPage", page);
        modelMap.addAttribute("size", size);
        return "listeVoitures";
    }

    @RequestMapping("/modifierVoiture")
    public String editerVoiture(@RequestParam("id") Long id,
            ModelMap modelMap) {
        Voiture v = voitureService.getVoiture(id);
        modelMap.addAttribute("voiture", v);
        return "editerVoiture";
    }

    @RequestMapping("/updateVoiture")
    public String updateVoiture(@ModelAttribute("voiture") Voiture voiture,
            @RequestParam("date") String date,
            ModelMap modelMap) throws ParseException {
        SimpleDateFormat dateformat = new SimpleDateFormat("yyyy-MM-dd");
        Date dateCreation = dateformat.parse(String.valueOf(date));
        voiture.setDateCreation(dateCreation);
        voitureService.updateVoiture(voiture);
        Page<Voiture> voitures = voitureService.getAllVoituresParPage(0, 2);
        modelMap.addAttribute("voitures", voitures);
        modelMap.addAttribute("pages", new int[voitures.getTotalPages()]);
        modelMap.addAttribute("currentPage", 0);
        modelMap.addAttribute("size", 2);
        return "listeVoitures";
    }
}