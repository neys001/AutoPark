package auto.park.services;


import auto.park.catalog.InMemoryParkCatalog;
import auto.park.catalog.ParkCatalog;
import auto.park.dto.AddRequestDto;
import auto.park.model.Park;
import auto.park.services.exceptions.RequestNotFoundException;
import org.apache.coyote.Request;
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

    @Override
    public void addRequest(AddRequestDto source){
        String normalizedName = source.getName().trim();
        if (parkCatalog.existsByName(normalizedName)){
            throw new IllegalArgumentException("Завка с таким названием уже существует");
        }

        parkCatalog.add(new Park(
                parkCatalog.nextId(),
                normalizedName,
                source.getAuthor().trim(),
                source.getDepartament().trim(),
                source.getDescription().trim(),
                source.getCategory().trim(),
                source.getBudget(),
                "В ожидании"
        ));
    }


    @Override
    public void updateRequest(String requestName, AddRequestDto source) {
        throw new UnsupportedOperationException("Редактирование пока не реализовано");
    }

    @Override
    public void removeRequest(String requestName) {
        throw new UnsupportedOperationException("Удаление пока не реализовано");
    }
}
