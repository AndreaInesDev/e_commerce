package com.andrea.eCommerce.modele;

import jakarta.persistence.*;
import lombok.Data;

import java.util.Set;

@Entity
@Data
public class Utilisateur {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;

    String email;
    String motsDePasse;
    String roles;
    String numerosTele;

    @OneToMany(mappedBy = "utilisateur")
    private Set<Commande> commandes;
}
