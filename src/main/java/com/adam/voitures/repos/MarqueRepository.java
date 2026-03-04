package com.adam.voitures.repos;

import org.springframework.data.jpa.repository.JpaRepository;
import com.adam.voitures.entities.Marque;

public interface MarqueRepository extends JpaRepository<Marque, Long> {
}