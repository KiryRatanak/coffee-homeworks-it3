package co.istad.coffeehomework;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Coffee {
    private Integer id;
    private String name;
    private String description;
    private Double price;
    private Integer quantity;
}
