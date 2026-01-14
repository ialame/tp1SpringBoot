package com.boutique.tp2simple.service;

import com.boutique.tp2simple.model.Produit;
import com.boutique.tp2simple.repository.ProduitRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class ProduitService {

    @Autowired
    private ProduitRepository produitRepository;

    public List<Produit> getAllProduits() {
        return produitRepository.findAll();
    }

    public Optional<Produit> getProduitById(Long id) {
        return produitRepository.findById(id);
    }

    public Produit createProduit(Produit produit) {
        if (produit.getPrix() == null || produit.getPrix() <= 0) {
            throw new IllegalArgumentException("Le prix doit etre positif");
        }
        if (produit.getStock() == null) {
            produit.setStock(0);
        }
        return produitRepository.save(produit);
    }

    public Produit ajouterStock(Long id, Integer quantite) {
        if (quantite <= 0) {
            throw new IllegalArgumentException("La quantite doit etre positive");
        }
        Produit produit = produitRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Produit non trouve: " + id));
        produit.setStock(produit.getStock() + quantite);
        return produitRepository.save(produit);
    }

    public Produit retirerStock(Long id, Integer quantite) {
        if (quantite <= 0) {
            throw new IllegalArgumentException("La quantite doit etre positive");
        }
        Produit produit = produitRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Produit non trouve: " + id));
        if (produit.getStock() < quantite) {
            throw new IllegalStateException(
                    "Stock insuffisant. Disponible: " + produit.getStock());
        }
        produit.setStock(produit.getStock() - quantite);
        return produitRepository.save(produit);
    }
}
