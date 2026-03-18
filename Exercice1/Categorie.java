package Exercice1;

import java.util.ArrayList;
import java.util.List;

public class Categorie implements CatalogueComponent {
     private String nom;
    private List<CatalogueComponent> enfants = new ArrayList<>();

    public Categorie(String nom) { this.nom = nom; }

    public void add(CatalogueComponent c) { enfants.add(c); }

    @Override
    public String getNom() { return nom; }

    @Override
    public double getPrixTotal() {
        double total = 0;
        for (CatalogueComponent c : enfants) {
            total += c.getPrixTotal();
        }
        return total;
    }
}
