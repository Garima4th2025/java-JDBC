import java.util.*;
import java.util.stream.*;

class Product {
    String name;
    double price;
    String category;

    Product(String name, double price, String category) {
        this.name = name;
        this.price = price;
        this.category = category;
    }
}

public class ProductStream {
    public static void main(String[] args) {
        List<Product> products = Arrays.asList(
                new Product("Laptop", 80000, "Electronics"),
                new Product("Phone", 50000, "Electronics"),
                new Product("Shirt", 1500, "Clothing"),
                new Product("Jeans", 2000, "Clothing"),
                new Product("Refrigerator", 30000, "Electronics"),
                new Product("Shoes", 2500, "Clothing")
        );

        Map<String, List<Product>> grouped = products.stream()
                .collect(Collectors.groupingBy(p -> p.category));

        System.out.println("Products Grouped by Category:");
        grouped.forEach((cat, list) -> {
            System.out.println(cat + ": " + list.stream().map(p -> p.name).collect(Collectors.joining(", ")));
        });

        Map<String, Optional<Product>> expensive = products.stream()
                .collect(Collectors.groupingBy(
                        p -> p.category,
                        Collectors.maxBy(Comparator.comparingDouble(p -> p.price))
                ));

        System.out.println("\nMost Expensive Product in Each Category:");
        expensive.forEach((cat, prod) -> 
            System.out.println(cat + ": " + prod.get().name + " (" + prod.get().price + ")")
        );

        double avgPrice = products.stream()
                .collect(Collectors.averagingDouble(p -> p.price));

        System.out.println("\nAverage Price of All Products: " + avgPrice);
    }
}
