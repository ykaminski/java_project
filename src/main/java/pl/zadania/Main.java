package pl.zadania;

import java.util.Locale;

public class Main {
    public static void main(String[] args) {
        StreamTasks tasks = new StreamTasks();

        System.out.println("Zadanie 1 - liczby parzyste:");
        System.out.println(tasks.filterEvenNumbers(InputData.numbers()));

        System.out.println("\nZadanie 2 - droższa elektronika:");
        System.out.println(tasks.getExpensiveElectronics(InputData.products()));

        System.out.println("\nZadanie 3 - średnie pensje powyżej 5000 zł:");
        tasks.getHighPayingDepartments(InputData.employees())
                .forEach((department, salary) ->
                        System.out.printf(Locale.ROOT, "%s = %.2f%n", department, salary));

        System.out.println("\nZadanie 4 - najpopularniejsze produkty według kategorii:");
        tasks.getTopProductsByCategory(InputData.orders())
                .forEach((category, products) -> System.out.println(category + " = " + products));
    }
}
