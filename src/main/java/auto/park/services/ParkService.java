package auto.park.services;

import auto.park.model.Park;

import java.util.List;

public interface ParkService {

    List<Park> getAllPark();

    int CampusCount();

    Park ParkDetails(String requestName);

}
