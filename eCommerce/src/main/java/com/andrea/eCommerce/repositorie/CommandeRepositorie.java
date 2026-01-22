package com.andrea.eCommerce.repositorie;

import com.andrea.eCommerce.modele.Commande;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CommandeRepositorie extends JpaRepository<Commande, Long> {
}
