package auto.park.repositories;

import auto.park.models.entities.TripRequest;
import auto.park.models.enums.RequestStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface TripRequestRepository extends JpaRepository<TripRequest, UUID> {

    List<TripRequest> findByStatus(RequestStatus status);

    List<TripRequest> findByDepartment(String department);

    List<TripRequest> findByAuthor(String author);
}
