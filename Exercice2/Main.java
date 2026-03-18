package Exercice2;

public class Main {

    public static void main(String[] args) {

        
        Produit pc = new Produit("Laptop Dell", 1200.0);
        Produit souris = new Produit("souris", 55.0);

        Categorie informatique = new Categorie("informatique");
        informatique.ajouter(pc);
        informatique.ajouter(souris);

        ExternalItem tablette = new ExternalItem("iPad Pro",  1099.0);
        ExternalItem smartphone = new ExternalItem("iPhone 15 Pro", 1299.0);

        CatalogueComponent adapteurTablette   = new ExternalItemAdapter(tablette);
        CatalogueComponent adapteurSmartphone = new ExternalItemAdapter(smartphone);

        Categorie electronique = new Categorie("electronique");
        electronique.ajouter(adapteurTablette);
        electronique.ajouter(adapteurSmartphone);

        Categorie catalogue = new Categorie("catalogue");
        catalogue.ajouter(informatique);
        catalogue.ajouter(electronique);

        System.out.println("Produits internes");
        System.out.println(pc.getNom() + " : " + pc.getPrixTotal()+ "DH");
        System.out.println(souris.getNom() + " : " + souris.getPrixTotal() + "DH");

        System.out.println();
        System.out.println("Produits externes (via Adapter)");
        System.out.println(adapteurTablette.getNom() + " : " + adapteurTablette.getPrixTotal() + "DH");
        System.out.println(adapteurSmartphone.getNom() + " : " + adapteurSmartphone.getPrixTotal() + "DH");

        System.out.println();
        System.out.println("Prix par categorie ");
        System.out.println(informatique.getNom() + " : " + informatique.getPrixTotal()  + " DH");
        System.out.println(electronique.getNom() + " : " + electronique.getPrixTotal()  + "DH");

        System.out.println();
        System.out.println(" Prix total du catalogue");
        System.out.println(catalogue.getNom() + " : " + catalogue.getPrixTotal() + "DH");
    }
}