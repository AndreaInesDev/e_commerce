package com.andrea.eCommerce.service;


import com.andrea.eCommerce.modele.Utilisateur;
import com.andrea.eCommerce.repositorie.UtilisateurRepositorie;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UtilisateurService {
    private final UtilisateurRepositorie utilisateurRepositorie;
    private final PasswordEncoder passwordEncoder;

    public Utilisateur inscription(Utilisateur utilisateur){



        //on masque le mot de passe dans la base de donnée
        String hachage = passwordEncoder.encode(utilisateur.getMotsDePasse());
        utilisateur.setMotsDePasse(hachage);

        //definir le role de l'utilisateur
        utilisateur.setRoles("CLIENT");

        return utilisateur;
    }
}
