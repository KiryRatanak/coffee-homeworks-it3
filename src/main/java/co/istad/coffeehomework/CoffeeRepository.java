package co.istad.coffeehomework;

import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class CoffeeRepository {
    private final List<Coffee> coffees = new ArrayList<>();

    public CoffeeRepository() {
        coffees.add(new Coffee(1, "Espresso", "Strong and bold black coffee", 3.50, 100));
        coffees.add(new Coffee(2, "Latte", "Espresso with steamed milk", 4.75, 80));
        coffees.add(new Coffee(3, "Cappuccino", "Espresso with foamy milk", 4.50, 60));
    }

    public List<Coffee> getAllCoffees() {
        return coffees;
    }
}
