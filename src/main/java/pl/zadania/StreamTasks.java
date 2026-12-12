package pl.zadania;

import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class StreamTasks {

    public List<Integer> filterEvenNumbers(List<Integer> numbers) {
        return numbers.stream()
                .filter(number -> number % 2 == 0)
                .sorted()
                .collect(Collectors.toList());
    }

    public List<String> getExpensiveElectronics(List<Product> products) {
        return products.stream()
                .filter(product -> "Elektronika".equals(product.getCategory()))
                .filter(product -> product.getPrice() > 1000)
                .sorted(Comparator.comparingDouble(Product::getPrice).reversed())
                .map(Product::getName)
                .collect(Collectors.toList());
    }

    public Map<String, Double> getHighPayingDepartments(List<Employee> employees) {
        Map<String, Double> averages = employees.stream()
                .collect(Collectors.groupingBy(
                        Employee::getDepartment,
                        LinkedHashMap::new,
                        Collectors.averagingDouble(Employee::getSalary)
                ));

        return averages.entrySet().stream()
                .filter(entry -> entry.getValue() > 5000)
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        entry -> Math.round(entry.getValue() * 100.0) / 100.0,
                        (first, second) -> first,
                        LinkedHashMap::new
                ));
    }

    public Map<String, List<ProductStats>> getTopProductsByCategory(List<Order> orders) {
        Map<String, Map<String, Long>> productCounts = orders.stream()
                .filter(order -> "ZREALIZOWANE".equals(order.getStatus()))
                .flatMap(order -> order.getItems().stream()
                        // Ten sam produkt liczymy tylko raz w jednym zamówieniu.
                        .collect(Collectors.groupingBy(
                                OrderItem::getCategory,
                                LinkedHashMap::new,
                                Collectors.toMap(
                                        OrderItem::getProductName,
                                        item -> item,
                                        (first, second) -> first,
                                        LinkedHashMap::new
                                )
                        ))
                        .values().stream()
                        .flatMap(items -> items.values().stream()))
                .collect(Collectors.groupingBy(
                        OrderItem::getCategory,
                        LinkedHashMap::new,
                        Collectors.groupingBy(
                                OrderItem::getProductName,
                                LinkedHashMap::new,
                                Collectors.counting()
                        )
                ));

        return productCounts.entrySet().stream()
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        entry -> entry.getValue().entrySet().stream()
                                .map(product -> new ProductStats(product.getKey(), product.getValue()))
                                // Przy remisie zostaje kolejność z danych wejściowych.
                                .sorted(Comparator.comparingLong(ProductStats::getOrderCount).reversed())
                                .limit(3)
                                .collect(Collectors.toList()),
                        (first, second) -> first,
                        LinkedHashMap::new
                ));
    }
}
