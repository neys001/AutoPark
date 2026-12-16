package auto.park.services;

import auto.park.dto.AddRequestDto;
import auto.park.models.entities.TripRequest;

import java.util.List;
import java.util.UUID;

public interface ParkService {

    List<TripRequest> getAllPark();

    long requestCount();

    TripRequest parkDetails(UUID id);

    void addRequest(AddRequestDto source);

    void updateRequest(UUID id, AddRequestDto source);

    void removeRequest(UUID id);

}
