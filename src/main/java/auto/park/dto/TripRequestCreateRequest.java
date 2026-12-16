package auto.park.dto;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;

public record TripRequestCreateRequest(

        @NotBlank
        @Size(max = 30)
        String name,

        @NotBlank
        @Size(max = 50)
        String author,

        @NotBlank
        @Size(max = 50)
        String department,

        @NotBlank
        @Size(min = 3, max = 100)
        String description,

        @NotBlank
        @Size(max = 30)
        String category,

        @NotNull
        @DecimalMin("0.01")
        @Digits(integer = 10, fraction = 2)
        BigDecimal budget

) {}
