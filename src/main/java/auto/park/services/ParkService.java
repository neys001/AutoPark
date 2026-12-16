package auto.park.services;

import auto.park.dto.AddRequestDto;
import auto.park.models.entities.TripRequest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.UUID;

public interface ParkService {

    List<TripRequest> getAllPark();

    long requestCount();

    TripRequest parkDetails(UUID id);

    TripRequest addRequest(AddRequestDto source);

    TripRequest updateRequest(UUID id, AddRequestDto source);

    void removeRequest(UUID id);

    Page<TripRequest> getPage(Pageable pageable);


}
