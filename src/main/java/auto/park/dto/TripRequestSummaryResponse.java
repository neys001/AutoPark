package auto.park.dto;

import auto.park.models.enums.RequestStatus;

import java.util.UUID;

public record TripRequestSummaryResponse(

        UUID id,

        String name,

        String author,

        RequestStatus status

) {}
