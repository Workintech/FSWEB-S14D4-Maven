package org.example.model;

public class Chocolate extends ProductForSale {
    private boolean containsHazelnut;

    public Chocolate(String type, double price, String description) {
        super(type, price, description);
    }

    public Chocolate(String type, double price, String description, boolean containsHazelnut) {
        super(type, price, description);
        this.containsHazelnut = containsHazelnut;
    }

    public boolean isContainsHazelnut() {
        return containsHazelnut;
    }

    @Override
    public void showDetails() {
        System.out.println("Type: " + getType() + ", Price: " + getPrice() +
                ", Description: " + getDescription() +
                ", Contains Hazelnut: " + containsHazelnut);
    }
}