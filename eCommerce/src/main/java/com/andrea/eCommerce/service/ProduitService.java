package com.andrea.eCommerce.service;

import com.andrea.eCommerce.modele.Produit;
import com.andrea.eCommerce.repositorie.ProduitRepositorie;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ProduitService {
    private final ProduitRepositorie produitRepositorie;

    public List<Produit> getProduit(){
        List<Produit> list = produitRepositorie.findAll();
        return list;
    }

    public Produit saveProduit(Produit produit){
        Produit produit1 = produitRepositorie.save(produit);

        return produit1;
    }

    public Produit getProduitById(Long id){
        Optional<Produit> optionalProduit = produitRepositorie.findById(id);

        if (!optionalProduit.isPresent()){
            throw new RuntimeException("Ce produit n'existe pas");
        }

        Produit produit = optionalProduit.get();

        return produit;
    }
}
