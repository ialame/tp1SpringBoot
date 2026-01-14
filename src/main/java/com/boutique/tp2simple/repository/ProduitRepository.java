package com.boutique.tp2simple.repository;

import com.boutique.tp2simple.model.Produit;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ProduitRepository extends JpaRepository<Produit, Long> {

    List<Produit> findByNomContainingIgnoreCase(String motCle);

    List<Produit> findByActifTrue();

    List<Produit> findByPrixLessThanEqual(Double prixMax);

    List<Produit> findByActifTrueAndStockGreaterThan(Integer stock);

    List<Produit> findByPrixBetween(Double min, Double max);
}
