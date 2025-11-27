package com.adam.voiture.restcontrollers;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import com.adam.voiture.entities.Voiture;
import com.adam.voiture.service.VoitureService;
@RestController
@RequestMapping("/api")
@CrossOrigin
public class VoitureRESTController {
@Autowired
VoitureService voitureservice;
//@RequestMapping(method = RequestMethod.GET)
 @GetMapping()
public List<Voiture> getAllvoiture() {
return voitureservice.getAllVoitures();
}
//@RequestMapping(value="/{id}",method = RequestMethod.GET)
@GetMapping("/{id}")
public Voiture getVoitureById(@PathVariable("id") Long id) {
return voitureservice.getVoiture(id);
}
//@RequestMapping(method = RequestMethod.POST)
@PostMapping()
public Voiture createVoiture(@RequestBody Voiture voiture) {
return voitureservice.saveVoiture(voiture);
}
//@RequestMapping(method = RequestMethod.PUT)
@PutMapping()
public Voiture updateVoiture(@RequestBody Voiture voiture) {
return voitureservice.updateVoiture(voiture);
}
//@RequestMapping(value="/{id}",method = RequestMethod.DELETE)
@DeleteMapping("/{id}")
public void deleteVoiture(@PathVariable("id") Long id)
{
voitureservice.deleteVoitureById(id);
}
//@RequestMapping(value="/marque/{idmarque}",method = RequestMethod.GET)
@GetMapping("/marque/{idmarque}")
public List<Voiture> getVoituresByCatId(@PathVariable("idmarque") Long idmarque) {
return voitureservice.findByMarqueIdmarque(idmarque);
}


}