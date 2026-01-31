package app;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.Arrays;
import java.util.List;

public class Zadanie2 {
    public static void main(String[] args) {

        @Getter
        @Setter
        @AllArgsConstructor
        class Product {
            private String name;
            private String category;
            private double price;
        }

        List<Product> products = Arrays.asList(
                new Product("Laptop Dell", "Elektronika", 3500.00),
                new Product("Mysz Logitech", "Elektronika", 150.00),
                new Product("Monitor Samsung", "Elektronika", 1200.00),
                new Product("Klawiatura Razer", "Elektronika", 450.00),
                new Product("Smartfon iPhone", "Elektronika", 4500.00),
                new Product("Krzesło biurowe", "Meble", 800.00),
                new Product("Słuchawki Sony", "Elektronika", 350.00),
                new Product("Tablet Samsung", "Elektronika", 2200.00),
                new Product("Biurko", "Meble", 1500.00),
                new Product("Drukarka HP", "Elektronika", 900.00)
        );

        String[] output = products.stream()
                .filter(x -> x.getCategory().equals("Elektronika") && x.getPrice() > 1000.00)
                .sorted((x, y) -> Double.compare(y.getPrice(), x.getPrice()))
                .map(Product::getName)
                .toArray(String[]::new);

        System.out.println(Arrays.toString(output));
    }
}
