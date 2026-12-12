# Stream API w Javie

Jeden projekt z rozwiązaniami czterech zadań. Wymaga JDK 17. Maven Wrapper pobiera Mavena przy pierwszym uruchomieniu.

## Uruchomienie w IntelliJ IDEA

1. Otwórz katalog projektu lub plik `pom.xml` jako projekt Maven.
2. Wybierz JDK 17 w ustawieniach projektu i poczekaj na import Mavena.
3. Uruchom klasę `pl.zadania.Main` lub zapisaną konfigurację `Main`.

Z terminala PowerShell (zmienna `JAVA_HOME` powinna wskazywać JDK 17):

```shell
.\mvnw.cmd clean package
java "-Dfile.encoding=UTF-8" -jar target/java_project-1.0-SNAPSHOT.jar
```

Na Linuxie i macOS użyj `sh mvnw clean package`. Jeśli masz już Mavena, możesz też użyć `mvn clean package`.

## Pliki

- `StreamTasks` — cztery metody rozwiązujące zadania przy użyciu Stream API.
- `InputData` — wszystkie dane wejściowe skopiowane z polecenia.
- `Product`, `Employee`, `OrderItem`, `Order`, `ProductStats` — klasy modeli z konstruktorami, getterami i setterami.
- `Main` — wyświetlenie wyników w konsoli.

Zgodnie z poleceniem projekt nie zawiera testów JUnit ani innych testów automatycznych.

W zadaniu 4 liczone są zamówienia zawierające produkt, a nie liczba sztuk z pola `quantity`. Powtórzenie produktu w tym samym zamówieniu nie zwiększa licznika. Przy takiej samej liczbie zamówień zachowana jest kolejność pierwszego wystąpienia produktu. Cztery produkty z elektroniki mają po 3 wystąpienia, więc limit 3 pomija klawiaturę. Kolejność myszy i monitora może różnić się od przykładu w poleceniu, który nie określa kolejności przy remisie.

## Wyniki dla danych z polecenia

```text
Zadanie 1 - liczby parzyste:
[2, 4, 6, 8, 16, 28, 30, 42]

Zadanie 2 - droższa elektronika:
[Smartfon iPhone, Laptop Dell, Tablet Samsung, Monitor Samsung]

Zadanie 3 - średnie pensje powyżej 5000 zł:
IT = 8250.00
Sprzedaż = 5875.00
Marketing = 6750.00

Zadanie 4 - najpopularniejsze produkty według kategorii:
Elektronika = [ProductStats("Laptop Dell", 3), ProductStats("Mysz Logitech", 3), ProductStats("Monitor Samsung", 3)]
Meble = [ProductStats("Biurko Ikea", 3), ProductStats("Krzesło Herman Miller", 3)]
Oświetlenie = [ProductStats("Lampa LED", 3)]
Dekoracje = [ProductStats("Dywan", 2)]
```
