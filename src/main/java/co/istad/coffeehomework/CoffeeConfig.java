package co.istad.coffeehomework;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.ArrayList;
import java.util.List;

@Configuration
public class CoffeeConfig {
    @Bean
    public Coffee espresso() {
        return new Coffee(1, "Espresso", "Strong and bold", 3.50, 100);
    }

    @Bean
    public Coffee latte() {
        return new Coffee(2, "Latte", "Smooth with milk", 4.75, 80);
    }

    @Bean
    public Coffee cappuccino() {
        return new Coffee(3, "Cappuccino", "Rich and foamy", 4.50, 60);
    }

    @Bean
    public List<Coffee> coffeeList(Coffee espresso, Coffee latte, Coffee cappuccino) {
        List<Coffee> coffees = new ArrayList<>();
        coffees.add(espresso);
        coffees.add(latte);
        coffees.add(cappuccino);
        return coffees;
    }
}
