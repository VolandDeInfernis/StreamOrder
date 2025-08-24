package org.StreamOrder;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

class Order {
    private String product;
    private double cost;

    public Order(String product, double cost) {
        this.product = product;
        this.cost = cost;
    }

    public String getProduct() {
        return product;
    }

    public double getCost() {
        return cost;
    }
}

public class Main {
    public static void main(String[] args) {
        List<Order> orders = List.of(
                new Order("Laptop", 1200.0),
                new Order("Smartphone", 800.0),
                new Order("Laptop", 1500.0),
                new Order("Tablet", 500.0),
                new Order("Smartphone", 900.0),
                new Order("Monitor", 300.0),
                new Order("Keyboard", 100.0),
                new Order("Mouse", 50.0),
                new Order("Monitor", 400.0)
        );

        Map<String, Double> productTotalCost = orders.stream()
                .collect(Collectors.groupingBy(
                        Order::getProduct,
                        Collectors.summingDouble(Order::getCost)
                ));

        List<Map.Entry<String, Double>> top3Products = productTotalCost.entrySet().stream()
                .sorted(Map.Entry.<String, Double>comparingByValue(Comparator.reverseOrder()))
                .limit(3)
                .collect(Collectors.toList());

        System.out.println("Три самых дорогих продукта:");
        System.out.println("===========================");

        double totalTop3Cost = top3Products.stream()
                .mapToDouble(Map.Entry::getValue)
                .sum();

        for (int i = 0; i < top3Products.size(); i++) {
            Map.Entry<String, Double> entry = top3Products.get(i);
            System.out.printf("%d. %s: %.2f руб.%n",
                    i + 1, entry.getKey(), entry.getValue());
        }
        System.out.println("===========================");
        System.out.printf("Общая стоимость топ-3 продуктов: %.2f руб.%n", totalTop3Cost);
    }
}