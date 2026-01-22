package com.andrea.eCommerce.repositorie;

import com.andrea.eCommerce.modele.LigneProduit;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LigneproduitRepositorie extends JpaRepository<LigneProduit, Long> {
}
