package app;

import model.LooseLeafTea;
import model.TeaProduct;
import service.TeaShopService;

import java.util.Optional;

public class Main {
    public static void main(String[] args) {
        System.out.println("== TeaShop IS ==");

        TeaShopService shopService = new TeaShopService();

        TeaProduct matcha = new LooseLeafTea("TEA-01", "Matcha Ceremonial", "Japan", 349.0, 30, 50, 70);
        TeaProduct assam = new LooseLeafTea("TEA-02", "Assam", "India", 149.0, 55, 100, 95);

        shopService.addProduct(matcha);
        shopService.addProduct(assam);
        System.out.println("Catalog successfully filled.");

        String searchName = "Matcha Ceremonial";
        System.out.println("\nLooking up product: " + searchName);
        Optional<TeaProduct> foundProduct = shopService.findByName(searchName);

        if (foundProduct.isPresent()) {
            System.out.println("Product found:");
            System.out.println(foundProduct.get());
        } else {
            System.out.println("Product not found!");
        }
    }
    //Pá 1. 1.: model
    //TODO: Do TeaProduct přidat abstraktní metodu (např. getDetails()), ať je polymorfismus dobře vidět.
}