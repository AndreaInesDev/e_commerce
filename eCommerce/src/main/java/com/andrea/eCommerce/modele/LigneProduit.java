package com.andrea.eCommerce.modele;

import jakarta.persistence.*;
import lombok.Data;

import java.util.Set;


@Data
@Entity
public class LigneProduit {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;

    Double quantité;
    Double prixUnitaire;

    @ManyToOne
    @JoinColumn(name = "commandeId")
    private Commande commande;

    @ManyToOne
    @JoinColumn(name = "produitId")
    private Produit produit;
}
