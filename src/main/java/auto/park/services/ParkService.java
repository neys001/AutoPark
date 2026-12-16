package auto.park.services;

import auto.park.dto.AddRequestDto;
import auto.park.model.Park;

import java.util.List;

public interface ParkService {

    List<Park> getAllPark();

    int CampusCount();

    Park ParkDetails(String requestName);

    void addRequest(AddRequestDto source);

    void updateRequest(String requestName, AddRequestDto source);

    void removeRequest(String requestName);

}
