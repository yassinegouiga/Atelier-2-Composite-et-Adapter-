package Exercice1;

public class Main {
    public static void main(String[] args) {

        Produit ordi  = new Produit("ordinateur", 1200.0);
        Produit souris = new Produit("souris", 30.0);

        Categorie peripheriques = new Categorie("peripheriques");
        peripheriques.add(souris);

        Categorie informatique = new Categorie("informatique");
        informatique.add(ordi);
        informatique.add(peripheriques);

        System.out.println(informatique.getNom() + " : "  + informatique.getPrixTotal() + "DH");
    }
}