package com.andrea.eCommerce.modele;

import jakarta.persistence.*;
import lombok.Data;

import java.util.Date;
import java.util.Set;

@Data
@Entity
public class Commande {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;

    Date date;
    Double prixTotal;
    String methodePayement;

    @ManyToOne
    @JoinColumn(name = "utilisateur_id")
    private Utilisateur utilisateur;

    @Enumerated(EnumType.STRING)
    private  StatusCommande status;

    @OneToMany(mappedBy = "commande")
    private Set<LigneProduit> produits;
}
