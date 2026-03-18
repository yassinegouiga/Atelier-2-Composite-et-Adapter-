package Exercice2;

public class ExternalItem {

    private String label;
    private double cost;

    public ExternalItem(String label, double cost) {
        this.label = label;
        this.cost  = cost;
    }

    public String getLabel() { return label; }
    public double getCost()  { return cost;  }
}