package com.andrea.eCommerce.modele;


import jakarta.persistence.*;
import lombok.Data;

import java.util.Set;

@Entity
@Data
public class Produit {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;

    String nom;
    String description;
    Double prix;
    Long quantité;
    String image_url;

    @OneToMany(mappedBy = "produit")
    private Set<LigneProduit> listeProduits;



}
