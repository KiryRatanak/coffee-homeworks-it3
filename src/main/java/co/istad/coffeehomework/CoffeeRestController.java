package co.istad.coffeehomework;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping ("/api/v1/coffees")
public class CoffeeRestController {
    private final List<Coffee> coffeeList;

    public CoffeeRestController(List<Coffee> coffeeList) {
        this.coffeeList = coffeeList;
    }

    @GetMapping
    public List<Coffee> getAllCoffees() {
        return coffeeList;
    }
}
