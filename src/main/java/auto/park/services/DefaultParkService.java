package auto.park.services;


import auto.park.catalog.ParkCatalog;
import auto.park.model.Park;
import auto.park.services.exceptions.RequestNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;

@Service
public class DefaultParkService implements ParkService {

    private final ParkCatalog parkCatalog;

    public DefaultParkService(ParkCatalog parkCatalog){
        this.parkCatalog = parkCatalog;

    }

    @Override
    public List<Park> getAllPark(){

        return parkCatalog.findAll().stream().sorted(Comparator.comparing(Park::id)).toList();
    }

    @Override
    public int CampusCount(){
        return parkCatalog.findAll().size();
    }

    @Override
    public Park ParkDetails(String requestName) {
        return parkCatalog.findAll().stream()
                .filter(park -> park.name().equals(requestName))
                .findFirst()
                .orElseThrow(() -> new RequestNotFoundException(requestName));
    }
}
