package com.andrea.eCommerce.repositorie;

import com.andrea.eCommerce.modele.Produit;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProduitRepositorie extends JpaRepository<Produit, Long>{
}
