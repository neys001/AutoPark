package auto.park.dto;

import auto.park.models.enums.RequestStatus;

import java.math.BigDecimal;
import java.util.UUID;

public record TripRequestDetailsResponse(

        UUID id,

        String name,

        String author,

        String department,

        String description,

        String category,

        BigDecimal budget,

        RequestStatus status

) {}