package com.adam.voitures.controllers;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import jakarta.validation.Valid;
import com.adam.voitures.entities.Marque;
import com.adam.voitures.entities.Voiture;
import com.adam.voitures.service.VoitureService;

@Controller
public class VoitureController {

    @Autowired
    VoitureService voitureService;

    @GetMapping("/ListeVoitures")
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

    @GetMapping("/showCreate")
    public String showCreate(ModelMap modelMap) {
        List<Marque> marques = voitureService.getAllMarques();
        modelMap.addAttribute("voiture", new Voiture());
        modelMap.addAttribute("mode", "new");
        modelMap.addAttribute("marques", marques);
        return "formVoiture";
    }

    // @PostMapping uniquement : evite la double soumission si on rafraichit la page
    @PostMapping("/saveVoiture")
    public String saveVoiture(@Valid Voiture voiture, BindingResult bindingResult,
        @RequestParam(name="page", defaultValue="0") int page,
        @RequestParam(name="size", defaultValue="2") int size) {
        if (bindingResult.hasErrors()) return "formVoiture";
        boolean isNew = (voiture.getIdVoiture() == null);
        voitureService.saveVoiture(voiture);
        int currentPage;
        if (isNew) {
            Page<Voiture> prods = voitureService.getAllVoituresParPage(page, size);
            currentPage = prods.getTotalPages() - 1;
        } else {
            currentPage = page;
        }
        return "redirect:/ListeVoitures?page=" + currentPage + "&size=" + size;
    }

    @GetMapping("/modifierVoiture")
    public String editerVoiture(@RequestParam("id") Long id,
        @RequestParam(name="page", defaultValue="0") int page,
        @RequestParam(name="size", defaultValue="2") int size,
        ModelMap modelMap) {
        Voiture v = voitureService.getVoiture(id);
        List<Marque> marques = voitureService.getAllMarques();
        modelMap.addAttribute("voiture", v);
        modelMap.addAttribute("mode", "edit");
        modelMap.addAttribute("marques", marques);
        modelMap.addAttribute("page", page);
        modelMap.addAttribute("size", size);
        return "formVoiture";
    }

    @GetMapping("/supprimerVoiture")
    public String supprimerVoiture(@RequestParam("id") Long id,
        @RequestParam(name="page", defaultValue="0") int page,
        @RequestParam(name="size", defaultValue="2") int size) {
        voitureService.deleteVoitureById(id);
        return "redirect:/ListeVoitures?page=" + page + "&size=" + size;
    }
}