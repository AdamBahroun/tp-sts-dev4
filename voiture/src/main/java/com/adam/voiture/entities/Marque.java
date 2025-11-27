package com.adam.voiture.entities;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Data;
@Data
@AllArgsConstructor
@Entity
public class Marque {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long idmarque;
private String nommarque;
private String descriptionmarque;
@JsonIgnore
@OneToMany(mappedBy = "marque")

private List<Voiture> voitures;
public Marque() {}
public Marque(String nommarque, String descriptionmarque, List<Voiture> voitures)
{
super();
this.nommarque = nommarque;
this.descriptionmarque = descriptionmarque;
this.voitures = voitures;
}
public Long getIdmarque() {
return idmarque;
}
public void setIdmarque(Long idmarque) {
this.idmarque = idmarque;
}
public String getNommarque() {
return nommarque;
}
public void setNommarque(String nommarque) {
this.nommarque = nommarque;
}
public String getDescriptionmarque() {
return descriptionmarque;
}
public void setDescriptionmarque(String descriptionmarque) {
this.descriptionmarque = descriptionmarque;
}
public List<Voiture> getvoitures() {
return voitures;
}
public void setvoitures(List<Voiture> voitures) {
this.voitures = voitures;
}
}