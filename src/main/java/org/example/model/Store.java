package org.example.model;

public class Store {
    public static void main(String[] args) {
        ProductForSale[] products = new ProductForSale[3];
        products[0] = new Chocolate("Snack", 15.5, "Delicious Milk Chocolate", true);
        products[1] = new Coke("Beverage", 25.0, "Cold Soda", 0.5);
        products[2] = new Bread("Bakery", 10.0, "Fresh Whole Wheat Bread", "Wheat");

        listProducts(products);
    }

    public static void listProducts(ProductForSale[] products) {
        if (products != null) {
            for (ProductForSale product : products) {
                if (product != null) {
                    product.showDetails();
                }
            }
        }
    }
}