package app;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.*;
import java.util.stream.Collectors;

public class Zadanie4 {
    public static void main(String[] args) {

        @Setter
        @AllArgsConstructor
        @Getter
        class OrderItem {
            private String productName;
            private String category;
            private int quantity;
            private double price;
        }

        @Setter
        @AllArgsConstructor
        @Getter
        class Order {
            private String orderId;
            private String status; // "ZREALIZOWANE", "W TRAKCIE", "ANULOWANE"
            private List<OrderItem> items;
        }

        List<Order> orders = Arrays.asList(
                new Order("ORD001", "ZREALIZOWANE", Arrays.asList(
                        new OrderItem("Laptop Dell", "Elektronika", 1, 3500),
                        new OrderItem("Mysz Logitech", "Elektronika", 2, 150),
                        new OrderItem("Biurko Ikea", "Meble", 1, 800)
                )),
                new Order("ORD002", "ZREALIZOWANE", Arrays.asList(
                        new OrderItem("Laptop Dell", "Elektronika", 1, 3500),
                        new OrderItem("Monitor Samsung", "Elektronika", 1, 1200),
                        new OrderItem("Krzesło Herman Miller", "Meble", 1, 2500)
                )),
                new Order("ORD003", "W TRAKCIE", Arrays.asList(
                        new OrderItem("Smartfon iPhone", "Elektronika", 1, 4500)
                )),
                new Order("ORD004", "ZREALIZOWANE", Arrays.asList(
                        new OrderItem("Monitor Samsung", "Elektronika", 2, 1200),
                        new OrderItem("Klawiatura Razer", "Elektronika", 1, 450),
                        new OrderItem("Lampa LED", "Oświetlenie", 3, 120)
                )),
                new Order("ORD005", "ZREALIZOWANE", Arrays.asList(
                        new OrderItem("Laptop Dell", "Elektronika", 1, 3500),
                        new OrderItem("Biurko Ikea", "Meble", 1, 800),
                        new OrderItem("Lampa LED", "Oświetlenie", 2, 120)
                )),
                new Order("ORD006", "ZREALIZOWANE", Arrays.asList(
                        new OrderItem("Mysz Logitech", "Elektronika", 1, 150),
                        new OrderItem("Klawiatura Razer", "Elektronika", 1, 450),
                        new OrderItem("Krzesło Herman Miller", "Meble", 1, 2500)
                )),
                new Order("ORD007", "ANULOWANE", Arrays.asList(
                        new OrderItem("Tablet Samsung", "Elektronika", 1, 2200)
                )),
                new Order("ORD008", "ZREALIZOWANE", Arrays.asList(
                        new OrderItem("Monitor Samsung", "Elektronika", 1, 1200),
                        new OrderItem("Lampa LED", "Oświetlenie", 1, 120),
                        new OrderItem("Dywan", "Dekoracje", 1, 350)
                )),
                new Order("ORD009", "ZREALIZOWANE", Arrays.asList(
                        new OrderItem("Mysz Logitech", "Elektronika", 3, 150),
                        new OrderItem("Biurko Ikea", "Meble", 1, 800)
                )),
                new Order("ORD010", "ZREALIZOWANE", Arrays.asList(
                        new OrderItem("Klawiatura Razer", "Elektronika", 1, 450),
                        new OrderItem("Krzesło Herman Miller", "Meble", 1, 2500),
                        new OrderItem("Dywan", "Dekoracje", 1, 350)
                ))
        );

        @Getter
        @Setter
        @AllArgsConstructor
        class ProductStats {
            private String productName;
            private long orderCount; // liczba zamówień zawierających ten produkt

            @Override
            public String toString() {
                return productName + " " + orderCount;
            }
        }

        Map<String, List<ProductStats>> output = orders.stream()
                .filter(x -> x.getStatus().equals("ZREALIZOWANE"))
                .flatMap(x -> x.getItems().stream())
                .collect(Collectors.groupingBy(                 // Grupujemy po kategorii i nazwie produktu
                        OrderItem::getCategory,                 // zliczając liczbę zamówień dla każdego produktu
                        Collectors.groupingBy(
                                OrderItem::getProductName,
                                Collectors.counting()
                        )))
                .entrySet()
                .stream()
                .collect(Collectors.toMap(                      // Tworzymy ostateczną mapę kategorii
                        Map.Entry::getKey,
                        x -> x.getValue()
                                .entrySet()
                                .stream()
                                .sorted(Comparator.comparingLong((Map.Entry<String, Long> e) -> e.getValue()).reversed())       // Sortujemy produkty według liczby zamówień malejąco
                                .limit(3)                                                                                     // Bierzemy top 3 produkty
                                .map(y -> new ProductStats(y.getKey(), y.getValue()))                           // Tworzymy obkiekty ProductStats jako wartości mapy
                                .toList()
                ));

        System.out.println(output);

    }
}
