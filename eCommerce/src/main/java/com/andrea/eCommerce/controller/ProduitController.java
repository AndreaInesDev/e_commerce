package com.andrea.eCommerce.controller;

import com.andrea.eCommerce.dto.ProduitDto;
import com.andrea.eCommerce.modele.Produit;
import com.andrea.eCommerce.service.ProduitService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/produit")
@RequiredArgsConstructor
public class ProduitController {
    private final ProduitService produitService;

    @GetMapping("/all")
    public ResponseEntity<?> getAll(){
        List<Produit> list = produitService.getProduit();

        return new ResponseEntity<>(list, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getProduitById(@PathVariable Long id){
        Produit produit = produitService.getProduitById(id);

        return new ResponseEntity<>((produit), HttpStatus.OK);
    }

    @PostMapping
    public  ResponseEntity<?> saveProduit(@RequestBody ProduitDto dto){
        Produit produit = new Produit();

        produit.setId(dto.id());
        produit.setNom(dto.nom());
        produit.setDescription(dto.description());
        produit.setPrix(dto.prix());
        produit.setQuantité(dto.quantité());
        produit.setImage_url(dto.image_url());

        return new ResponseEntity<>(produitService.saveProduit(produit), HttpStatus.CREATED);
    }
}
