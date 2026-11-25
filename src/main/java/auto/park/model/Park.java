package auto.park.model;

import java.math.BigDecimal;

public record Park(
        int id,
        String name,
        String author,
        String departament,
        String description,
        String category,
        BigDecimal budget,
        String status
) {}
