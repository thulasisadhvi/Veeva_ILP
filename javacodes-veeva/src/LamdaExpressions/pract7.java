package src.LamdaExpressions;

import java.util.ArrayList;
import java.util.Comparator;

class Product {
int id;
String name;
double price;

Product(int id, String name, double price) {
    this.id = id;
    this.name = name;
    this.price = price;
}

public String toString() {
    return id + " " + name + " " + price;
}
}

public class pract7 {
    public static void main(String[] args) {

        ArrayList<Product> products = new ArrayList<>();

        products.add(new Product(1, "Laptop", 55000));
        products.add(new Product(2, "Mouse", 500));
        products.add(new Product(3, "Keyboard", 1500));
        products.sort((p1, p2) ->
                Double.compare(p1.price, p2.price)
        );
        products.forEach(p -> System.out.println(p));
    }
}