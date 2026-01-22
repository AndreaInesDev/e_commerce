package com.andrea.eCommerce.dto;



public record ProduitDto(Long id,
        String nom,
        String description,
        Double prix,
        Long quantité,
        String image_url) {
}
