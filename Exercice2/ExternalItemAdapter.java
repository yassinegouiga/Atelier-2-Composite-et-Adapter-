package Exercice2;

public class ExternalItemAdapter implements CatalogueComponent {

    private ExternalItem externalItem;

    public ExternalItemAdapter(ExternalItem externalItem) {
        this.externalItem = externalItem;
    }

    @Override
    public String getNom() {
      
        return externalItem.getLabel();
    }

    @Override
    public double getPrixTotal() {
        
        return externalItem.getCost();
    }
}