package pharmacie.dao;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import pharmacie.entity.Commande;

public interface CommandeRepository extends JpaRepository<Commande, Integer> {

    /**
     * Trouve toutes les commandes saisies après une date donnée
     * @param date date minimale
     * @return liste des commandes
     */
    List<Commande> findByDateSaisieAfter(LocalDate date);
}