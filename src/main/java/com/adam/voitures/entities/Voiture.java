package com.adam.voitures.entities;

import java.util.Date;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import org.springframework.format.annotation.DateTimeFormat;
import jakarta.validation.constraints.PastOrPresent;

@Entity
public class Voiture {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idVoiture;

    @NotNull
    @Size(min = 2, max = 30)
    private String nomVoiture;

    @Min(value = 1000)
    @Max(value = 500000)
    private Double prixVoiture;

    @Temporal(TemporalType.DATE)
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @PastOrPresent
    private Date dateCreation;

    @ManyToOne
    @JoinColumn(name = "marque_idmarque")
    private Marque marque;

    public Voiture() { super(); }

    public Voiture(String nomVoiture, Double prixVoiture, Date dateCreation) {
        super();
        this.nomVoiture = nomVoiture;
        this.prixVoiture = prixVoiture;
        this.dateCreation = dateCreation;
    }

    public Long getIdVoiture() { return idVoiture; }
    public void setIdVoiture(Long idVoiture) { this.idVoiture = idVoiture; }

    public String getNomVoiture() { return nomVoiture; }
    public void setNomVoiture(String nomVoiture) { this.nomVoiture = nomVoiture; }

    public Double getPrixVoiture() { return prixVoiture; }
    public void setPrixVoiture(Double prixVoiture) { this.prixVoiture = prixVoiture; }

    public Date getDateCreation() { return dateCreation; }
    public void setDateCreation(Date dateCreation) { this.dateCreation = dateCreation; }

    public Marque getMarque() { return marque; }
    public void setMarque(Marque marque) { this.marque = marque; }

    @Override
    public String toString() {
        return "Voiture [idVoiture=" + idVoiture + ", nomVoiture=" + nomVoiture
            + ", prixVoiture=" + prixVoiture + ", dateCreation=" + dateCreation
            + ", marque=" + marque + "]";
    }
}