package Exercice2;

import java.util.ArrayList;
import java.util.List;


public class Categorie implements CatalogueComponent {

    private String nom;
    private List<CatalogueComponent> enfants = new ArrayList<>();

    public Categorie(String nom) { this.nom = nom; }

    public void ajouter(CatalogueComponent composant) {
        enfants.add(composant);
    }

    public void supprimer(CatalogueComponent composant) {
        enfants.remove(composant);
    }

    @Override
    public String getNom() { return nom; }

    @Override
    public double getPrixTotal() {
        return enfants.stream()
                      .mapToDouble(CatalogueComponent::getPrixTotal)
                      .sum();
    }
}