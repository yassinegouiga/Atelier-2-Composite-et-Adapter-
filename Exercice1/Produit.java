package Exercice1;

public class Produit implements CatalogueComponent{
    private String nom;
    private double prix;

    public Produit(String nom, double prix) {
        this.nom = nom;
        this.prix = prix;
    }
    
    @Override
    public String getNom() { return nom; }

    @Override
    public double getPrixTotal() { return prix; }  
}
