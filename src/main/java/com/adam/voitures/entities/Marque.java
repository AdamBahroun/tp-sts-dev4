package com.adam.voitures.entities;

import java.util.List;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Marque {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idmarque")
    private Long idMarque;

    @Column(name = "nommarque")
    private String nomMarque;

    @Column(name = "pays_origine")
    private String paysOrigine;

    @JsonIgnore
    @ToString.Exclude
    @OneToMany(mappedBy = "marque")
    private List<Voiture> voitures;
}